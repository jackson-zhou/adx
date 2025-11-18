package com.dezhong.adx.admin.jobhandler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.bean.DspUserUnLimitByDateTimeReq;
import com.dezhong.adx.admin.bean.DspUserUnLimitReq;
import com.dezhong.adx.admin.bean.UserLimitSelectReq;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.jobhandler.param.DspUserReqLimitParam;
import com.dezhong.adx.admin.jobhandler.param.DspUserReqLimitToRedisParam;
import com.dezhong.adx.admin.jobhandler.param.DspUserReqUnLimitToRedisByCondParam;
import com.dezhong.adx.admin.jobhandler.param.DspUserReqUnLimitToRedisParam;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.DspUserReqLimitService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 用户频次控制定时任务
 * @author by wenfang.shen on 2023/1/4
 */
@Slf4j
@Component
public class DspUserReqJob {

    private final Logger elog = LoggerFactory.getLogger("error");

    @Resource
    private DspUserReqLimitService userLimitService;

    @Resource
    private StringRedisTemplate redis;

    @Resource(name = "byteRedisTemplate")
    private RedisTemplate<String, byte[]> byteRedis;

    /**
     * 控频-新增限制用户Clickhouse
     */
    @XxlJob("dspUserReqLimit")
    public void dspUserReqLimit() {
        XxlJobHelper.log("dspUserReqLimit begin");

        String lockKey = "rtb{dspUserReqLimit}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 90, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            XxlJobHelper.log("dspUserReqLimit executeing");
            return;
        }

        if(!StringUtils.hasText(XxlJobHelper.getJobParam())){
            XxlJobHelper.log("配置参数不能为空");
            return;
        }

        /*默认：一天内同一个dsp用户请求一直没填充超过3次，限制用户7天,*/
        DspUserReqLimitParam param = JSON.parseObject(XxlJobHelper.getJobParam(), DspUserReqLimitParam.class);

        try {
            userLimitService.addDspUserReqLimit(param.getLimitCount(),param.getFillFlag(),param.getLimitDays(),param.getPageSize());
            redis.delete(lockKey);
            XxlJobHelper.handleSuccess("dspUserReqLimit execute end");
        } catch (Exception e) {
            XxlJobHelper.log(e);
            redis.delete(lockKey);
            XxlJobHelper.handleFail(e.getMessage());
            elog.error("dspUserReqLimit error:{}", e.getMessage(), e);
        }
    }

    /**
     * 控频-新增限制用户Redis
     */
    @XxlJob("dspUserReqLimitToRedis")
    //@Scheduled(cron = "0/5 * * * * ?")
    public void dspUserReqLimitToRedis() {
        XxlJobHelper.log("dspUserReqLimitToRedis begin");

        String lockKey = "rtb{dspUserReqLimitToRedis}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 30, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        if (!StringUtils.hasText(XxlJobHelper.getJobParam())) {
            return;
        }
        DspUserReqLimitToRedisParam param = JSON.parseObject(XxlJobHelper.getJobParam(), DspUserReqLimitToRedisParam.class);
        try {

            Long pageSize = param.getPageSize();

            // 执行时间1分钟
            String lastTime = redis.opsForValue().get(RedisConstants.DSP_USER_ADD_TIME);
            XxlJobHelper.log("lastTime:{}",lastTime);

            UserLimitSelectReq userLimitSelectReq = new UserLimitSelectReq();
            String lastTimeAddMinute = LocalDateTimeUtil.offset(LocalDateTimeUtil.parse(lastTime,DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)
                    ,1, ChronoUnit.MINUTES).format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS));
            userLimitSelectReq.setBeginCreateTime(lastTime);
            userLimitSelectReq.setEndCreateTime(lastTimeAddMinute);

            // 分页取数据
            Long total = userLimitService.getLimitDspUserTotal(lastTime,lastTimeAddMinute);
            if(Objects.isNull(total) || total == 0L){
                XxlJobHelper.log("total is null");
                XxlJobHelper.handleSuccess("total is null");
            }
            Long pages = total%pageSize == 0 ? total/pageSize: total/pageSize + 1;
            XxlJobHelper.log("total:{},pages:{}",total,pages);

            long bTime = System.currentTimeMillis();
            for (int page = 0; page < pages; page++) {
                Long offSetNum = page * pageSize;

                XxlJobHelper.log("offSetNum:{},pageNum:{}", offSetNum, (page + 1));

                userLimitSelectReq.setOffSetNum(offSetNum);
                userLimitSelectReq.setPageSize(pageSize);
                List<DspUserReqLimitData> dspUserReqLimitCKDataList = userLimitService.selectLimitDspUser(userLimitSelectReq);
                if(CollectionUtils.isEmpty(dspUserReqLimitCKDataList)){
                    continue;
                }

                Map<String, List<DspUserReqLimitData>> dspUserFreqLimitMap = dspUserReqLimitCKDataList.stream().collect(Collectors.groupingBy(DspUserReqLimitData::getUserId));
                XxlJobHelper.log("dataListSize:{} groupingSize:{}",dspUserReqLimitCKDataList.size(),dspUserFreqLimitMap.size());
                dspUserFreqLimitMap.forEach((userId,dspUserList)->{
                    List<Integer> dspSlotList = dspUserList.stream().map(DspUserReqLimitData::getDspSlotId).collect(Collectors.toList());
                    Object existBitSetObj = byteRedis.opsForHash().get(userLimitService.hashBigKey(userId), userLimitService.hashSmallKey(userId));
                    byte[] hashVal = null;
                    if (Objects.nonNull(existBitSetObj)) {
                        hashVal = userLimitService.appendHashVal(dspSlotList,existBitSetObj);
                    }else {
                        hashVal  = userLimitService.hashVal(dspSlotList);
                    }
                    if(Objects.nonNull(hashVal)){
                        byteRedis.opsForHash().put(userLimitService.hashBigKey(userId),userLimitService.hashSmallKey(userId), hashVal);
                    }
                });
            }

            // 设置下次执行时间
            redis.opsForValue().set(RedisConstants.DSP_USER_ADD_TIME,lastTimeAddMinute);
            XxlJobHelper.log("to redis times:{}ms DSP_USER_LIMIT_ADD_TIME:{}",(System.currentTimeMillis() - bTime),lastTimeAddMinute);

        } catch (Exception e) {
            elog.error("dspUserReqLimitToRedis error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dspUserReqLimitToRedis end");
        }
    }


    @XxlJob("dspUserReqUnLimitToRedisByDateTime")
    public void dspUserReqUnLimitToRedisByDateTime(){
        XxlJobHelper.log("dspUserReqUnLimitToRedisByDateTime begin");

        try {
            if (!StringUtils.hasText(XxlJobHelper.getJobParam())) {
                XxlJobHelper.log("参数不能为空！");
            }
            DspUserReqUnLimitToRedisByCondParam jobParam = JSON.parseObject(XxlJobHelper.getJobParam(), DspUserReqUnLimitToRedisByCondParam.class);
            long pageSize = jobParam.getPageSize();
            String tableName = StringUtils.hasText(jobParam.getTableName())?jobParam.getTableName():"dsp_user_req_limit";

            // 分页取数据
            Long total = userLimitService.getUnLimitDspUserTotalByDateTime(tableName,jobParam.getBeginTime(), jobParam.getEndTime());
            if (Objects.isNull(total) || total == 0L) {
                XxlJobHelper.log("total:{} is null or zero",total);
                return;
            }

            DspUserUnLimitByDateTimeReq dspUserUnLimitReq = new DspUserUnLimitByDateTimeReq();
            dspUserUnLimitReq.setTableName(tableName).setBeginTime(jobParam.getBeginTime()).setEndTime(jobParam.getEndTime()).setPageSize(pageSize);

            Long pages = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
            XxlJobHelper.log("total:{},pages:{}", total, pages);

            for (int page = 0; page < pages; page++) {
                Long offSetNum = page * pageSize;
                dspUserUnLimitReq.setOffSetNum(offSetNum);
                XxlJobHelper.log("page:{},offSet:{}", (page + 1), offSetNum);

                List<DspUserReqLimitData> dspUserReqLimitCKList = userLimitService.selectUnLimitDspUserByDateTime(dspUserUnLimitReq);
                if (CollectionUtils.isEmpty(dspUserReqLimitCKList)) {
                    continue;
                }
                Map<String, List<DspUserReqLimitData>> dspUserFreqLimitMap = dspUserReqLimitCKList.stream().collect(Collectors.groupingBy(DspUserReqLimitData::getUserId));
                XxlJobHelper.log("listSize:{},mapSize:{}", dspUserReqLimitCKList.size(), dspUserFreqLimitMap.size());
                XxlJobHelper.log("nextTime beginTime:{}",LocalDateTimeUtil.format(dspUserReqLimitCKList.get(dspUserReqLimitCKList.size()-1).getDisableBeginTime(),DatePatternExpand.NORM_DATETIME_PATTERN));
                dspUserFreqLimitMap.forEach((userId, userLimitList) -> {
                    String bigKey = userLimitService.hashBigKey(userId);
                    byte[] smallKey = userLimitService.hashSmallKey(userId);
                    Object hashValueObj = byteRedis.opsForHash().get(bigKey, smallKey);

                    if (Objects.nonNull(hashValueObj)) {
                        BitSet hashVal = BitSet.valueOf((byte[]) hashValueObj);
                        userLimitList.forEach(userLimit -> hashVal.flip(userLimitService.bitSetIdx(userLimit.getDspSlotId())));
                        byteRedis.opsForHash().put(bigKey, smallKey, hashVal.toByteArray());
                    }
                });
            }

            // 删除 clickhouse 数据
            int i = 1;
            while (userLimitService.countDelLimitDspUserByDateTime(dspUserUnLimitReq) > 0L) {
                userLimitService.delLimitDspUserByDateTime(dspUserUnLimitReq);
                XxlJobHelper.log("第{}次,删除", i++);
            }

        } catch (Exception e) {
            elog.error("dspUserReqUnLimitToRedisByDateTime error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            XxlJobHelper.log("dspUserReqUnLimitToRedisByDateTime end");
        }

    }

    /**
     * 控频-删除限制用户Redis
     */
    @XxlJob("dspUserReqUnLimitToRedis")
    public void dspUserReqUnLimitToRedis() {
        XxlJobHelper.log("dspUserReqUnLimitToRedis begin");

        String lockKey = "rtb{dspUserReqUnLimitToRedis}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 120, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }

        try {
            if (!StringUtils.hasText(XxlJobHelper.getJobParam())) {
                XxlJobHelper.log("参数不能为空！");
            }

            DspUserReqUnLimitToRedisParam jobParam = JSON.parseObject(XxlJobHelper.getJobParam(), DspUserReqUnLimitToRedisParam.class);

            int limitDays = jobParam.getLimitDays();
            long pageSize = jobParam.getPageSize();
            String nowTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern(DatePatternExpand.NORM_DATETIME_PATTERN));

            // 分页取数据
            Long total = userLimitService.getUnLimitDspUserTotal(limitDays, nowTime);
            if (Objects.isNull(total) || total == 0L) {
                XxlJobHelper.log("total:{} is null or zero",total);
                return;
            }

            DspUserUnLimitReq dspUserUnLimitReq = new DspUserUnLimitReq();
            dspUserUnLimitReq.setLimitDays(limitDays).setDisableEndTime(nowTime).setPageSize(pageSize);

            Long pages = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
            XxlJobHelper.log("total:{},pages:{}", total, pages);

            for (int page = 0; page < pages; page++) {
                Long offSetNum = page * pageSize;
                dspUserUnLimitReq.setOffSetNum(offSetNum);
                XxlJobHelper.log("page:{},offSet:{}", (page + 1), offSetNum);

                List<DspUserReqLimitData> dspUserReqLimitCKList = userLimitService.selectUnLimitDspUser(dspUserUnLimitReq);
                if (CollectionUtils.isEmpty(dspUserReqLimitCKList)) {
                    continue;
                }
                Map<String, List<DspUserReqLimitData>> dspUserFreqLimitMap = dspUserReqLimitCKList.stream().collect(Collectors.groupingBy(DspUserReqLimitData::getUserId));
                XxlJobHelper.log("listSize:{},mapSize:{}", dspUserReqLimitCKList.size(), dspUserFreqLimitMap.size());
                dspUserFreqLimitMap.forEach((userId, userLimitList) -> {
                    String bigKey = userLimitService.hashBigKey(userId);
                    byte[] smallKey = userLimitService.hashSmallKey(userId);
                    Object hashValueObj = byteRedis.opsForHash().get(bigKey, smallKey);

                    if (Objects.nonNull(hashValueObj)) {
                        BitSet hashVal = BitSet.valueOf((byte[]) hashValueObj);
                        userLimitList.forEach(userLimit -> hashVal.flip(userLimitService.bitSetIdx(userLimit.getDspSlotId())));
                        if (hashVal.cardinality() > 0){
                            byteRedis.opsForHash().put(bigKey, smallKey, hashVal.toByteArray());
                        }else {
                            byteRedis.opsForHash().delete(bigKey,smallKey);
                        }
                    }
                });

                // 记录删除数据标记
                LocalDateTime maxDateTime = Collections.max(dspUserReqLimitCKList.stream().map(DspUserReqLimitData::getDisableEndTime).collect(Collectors.toList()));
                String delCKTime = maxDateTime.format(DateTimeFormatter.ofPattern(DatePatternExpand.NORM_DATETIME_PATTERN));
                redis.opsForValue().set(RedisConstants.DSP_USER_DEL_TIME, delCKTime);
                XxlJobHelper.log("set redis DSP_USER_LIMIT_DEL_TIME:{}",delCKTime);
            }
        } catch (Exception e) {
            elog.error("dspUserReqUnLimitToRedis error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dspUserReqUnLimitToRedis end");
        }
    }


    /**
     * 控频-删除限制用户Clickhouse
     */
    @XxlJob("dspUserReqUnLimitDel")
    public void dspUserReqUnLimitDel() {
        XxlJobHelper.log("dspUserReqUnLimitDel begin");

        String lockKey = "rtb{dspUserReqUnLimitDel}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 120, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            String disableEndTime = redis.opsForValue().get(RedisConstants.DSP_USER_DEL_TIME);
            if (Objects.isNull(disableEndTime)) {
                return;
            }
            int i = 1;
            while (userLimitService.countDelDspUserFreqUnLimit(disableEndTime) > 0L) {
                userLimitService.delDspUserFreqUnLimit(disableEndTime);
                XxlJobHelper.log("第{}次，删除",i++);
            }
        } catch (Exception e) {
            elog.error("dspUserReqUnLimitDel error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dspUserReqUnLimitDel end");
        }
    }

    /**
     * 凌晨1点
     */
    @XxlJob("createTabLogDspUserReq")
    public void createTabLogDspUserReq() {
        XxlJobHelper.log("createTabLogDspUserReq begin");

        String lockKey = "admin{createTabLogDspUserReq}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            // rename table log_dsp_user_req to log_dsp_user_req_cp
            userLimitService.renameTab();
            // 创建 log_dsp_user_req 表
            userLimitService.createTab();
            // 复制当天数据到新表
            String beginTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + " 00:00:00";
            String endTime = LocalDateTimeUtil.now().format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS));
            userLimitService.addOldDataToNewTab(beginTime,endTime,"log_dsp_user_req_cp");
        } catch (Exception e) {
            elog.error("createTabLogDspUserReq error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("createTabLogDspUserReq end");
        }
    }

    @XxlJob("createDspUserLimitView")
    public void createDspUserLimitView() {
        XxlJobHelper.log("createDspUserLimitView begin");

        String lockKey = "admin{createDspUserLimitView}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            userLimitService.delUserReqLimitView();
            userLimitService.createUserReqLimitView();
        } catch (Exception e) {
            elog.error("createDspUserLimitView error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("createDspUserLimitView end");
        }
    }

    @XxlJob("dropTabLogDspUserReq")
    public void delTabLogDspUserReq() {
        XxlJobHelper.log("dropTabLogDspUserReq begin");

        String lockKey = "admin{dropTabLogDspUserReq}";
        Boolean check = redis.opsForValue().setIfAbsent(lockKey, "1", 15, TimeUnit.MINUTES);
        if (ObjectUtils.isNotEmpty(check) && !check) {
            return;
        }
        try {
            String tabName = StringUtils.hasText(XxlJobHelper.getJobParam())?XxlJobHelper.getJobParam():"log_dsp_user_req_cp";
            userLimitService.dropTab(tabName);
        } catch (Exception e) {
            elog.error("dropTabLogDspUserReq error:{}", e.getMessage(), e);
            XxlJobHelper.log(e);
            XxlJobHelper.handleFail(e.getMessage());
        } finally {
            redis.delete(lockKey);
            XxlJobHelper.log("dropTabLogDspUserReq end");
        }
    }

}
