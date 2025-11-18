package com.dezhong.adx.admin.service.impl.log;

import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.bean.DspUserReqLimitAddReq;
import com.dezhong.adx.admin.bean.DspUserReqLimitData;
import com.dezhong.adx.admin.bean.DspUserUnLimitByDateTimeReq;
import com.dezhong.adx.admin.bean.DspUserUnLimitReq;
import com.dezhong.adx.admin.bean.UserLimitSelectReq;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.DbTypeConstants;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.SystemConstants;
import com.dezhong.adx.admin.dao.mapper.DspUserReqLimitCKMapper;
import com.dezhong.adx.admin.dao.mapper.DspUserReqLimitMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.DspUserReqLimitService;
import com.dezhong.adx.admin.util.StringUtil;
import com.xxl.job.core.context.XxlJobHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2023/1/4
 */
@Slf4j
@Service
public class DspUserReqLimitServiceImpl implements DspUserReqLimitService {

    @Value("${business.db-type}")
    private String dbType;
    @Resource
    private DspUserReqLimitCKMapper dspUserReqLimitCKMapper;

    @Resource
    private DspUserReqLimitMapper dspUserReqLimitMapper;

    @Override
    public void addDspUserReqLimit(Integer limitCount, Integer fillFlag,int limitDays,Long pageSize) {
        if (Objects.equals(DbTypeConstants.ck, dbType)) {
            DspUserReqLimitAddReq addReq = new DspUserReqLimitAddReq();
            addReq.setLimitCount(limitCount).setFillFlag(fillFlag).setLimitDays(limitDays).setPageSize(pageSize);
            //计算分页
            Long total = dspUserReqLimitCKMapper.getTotalRows();
            if(Objects.isNull(total)){
                XxlJobHelper.log("total is null");
                return;
            }
            Long pages = total%pageSize == 0 ? total/pageSize: total/pageSize + 1;
            XxlJobHelper.log("total:{},pages:{}",total,pages);

            // 分批执行,
            if (total >= 700000000L) {
                BigDecimal middleVal = BigDecimal.valueOf(pages).divide(BigDecimal.valueOf(2L), 0, BigDecimal.ROUND_HALF_UP);
                int middleNum = middleVal.intValue();
                for (int page = middleNum; page < pages; page++) {
                    batchSaveUserLimit(addReq, page, pageSize);
                }
                pages = middleVal.longValue();
                XxlJobHelper.log("first batch save finish,second start pages:{}",pages);
            }

            for (int page = 0; page < pages; page++) {
                batchSaveUserLimit(addReq, page, pageSize);
            }

            // 强制合并内存
            String partitionId = DateUtil.format(new Date(), DatePatternExpand.PURE_DATETIME_HOUR_DD);
            dspUserReqLimitCKMapper.optimizeUserLimit(partitionId);

        } else {
            dspUserReqLimitMapper.addDspUserReqLimit(limitCount,fillFlag,limitDays);
        }
    }

    private void batchSaveUserLimit(DspUserReqLimitAddReq addReq, int page, Long pageSize) {
        long offSetNum = page * pageSize;
        addReq.setOffSetNum(offSetNum);
        long bTime = System.currentTimeMillis();
        dspUserReqLimitCKMapper.addDspUserReqLimit(addReq);
        long eTime = System.currentTimeMillis();
        XxlJobHelper.log("offSetNum:{},pageSize:{},save time:{} ms", offSetNum, pageSize, (eTime - bTime));
    }

    @Override
    public void optimizeUserLimit(String partitionId) {
        dspUserReqLimitCKMapper.optimizeUserLimit(partitionId);
    }

    @Override
    public String getNextTime(String createTime){
        if(Objects.equals(DbTypeConstants.ck,dbType)){
            return dspUserReqLimitCKMapper.getNextTime(createTime);
        }else{
            return dspUserReqLimitMapper.getNextTime(createTime);
        }
    }

    @Override
    public Long getLimitDspUserSize(String disableBeginTime){
        if(Objects.equals(DbTypeConstants.ck,dbType)){
            return dspUserReqLimitCKMapper.getLimitDspUserSize(disableBeginTime);
        }else {
            return dspUserReqLimitMapper.getLimitDspUserSize(disableBeginTime);
        }
    }

    @Override
    public Long getLimitDspUserTotal(String beginCreateTime, String endCreateTime) {
        return dspUserReqLimitCKMapper.getLimitDspUserTotal(beginCreateTime,endCreateTime);
    }

    @Override
    public List<DspUserReqLimitData> selectLimitDspUser(UserLimitSelectReq req){
        return dspUserReqLimitCKMapper.selectLimitDspUser(req);
    }

    @Override
    public void mergePartition(){
        dspUserReqLimitCKMapper.mergePartition();
    }

    @Override
    public Long getUnLimitDspUserTotal(int limitDays, String disableEndTime) {
        return dspUserReqLimitCKMapper.getUnLimitDspUserTotal(limitDays,disableEndTime);
    }

    @Override
    public Long getUnLimitDspUserTotalByDateTime(String tableName,String beginTime, String endTime) {
        return dspUserReqLimitCKMapper.getUnLimitDspUserTotalByDateTime(tableName,beginTime, endTime);
    }

    @Override
    public List<DspUserReqLimitData> selectUnLimitDspUser(DspUserUnLimitReq dspUserUnLimitReq) {
        if(Objects.equals(DbTypeConstants.ck,dbType)){
            return dspUserReqLimitCKMapper.selectUnLimitDspUser(dspUserUnLimitReq);
        }else{
            return dspUserReqLimitMapper.selectUnLimitDspUser(dspUserUnLimitReq.getLimitDays(),dspUserUnLimitReq.getDisableEndTime());
        }
    }

    @Override
    public List<DspUserReqLimitData> selectUnLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq) {
        return dspUserReqLimitCKMapper.selectUnLimitDspUserByDateTime(dspUserUnLimitByDateTimeReq);
    }

    @Override
    public void delLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq){
        dspUserReqLimitCKMapper.delLimitDspUserByDateTime(dspUserUnLimitByDateTimeReq);
    }

    @Override
    public Long countDelLimitDspUserByDateTime(DspUserUnLimitByDateTimeReq dspUserUnLimitByDateTimeReq) {
        Long rows = dspUserReqLimitCKMapper.countDelLimitDspUserByDateTime(dspUserUnLimitByDateTimeReq);
        return Objects.isNull(rows) ? 0L : rows;
    }

    @Override
    public void delDspUserFreqUnLimit(String disableEndTime) {
        if(Objects.equals(DbTypeConstants.ck,dbType)){
            dspUserReqLimitCKMapper.delDspUserFreqUnLimit(disableEndTime);
        }else{
            dspUserReqLimitMapper.delDspUserFreqUnLimit(disableEndTime);
        }
    }

    @Override
    public Long countDelDspUserFreqUnLimit(String disableEndTime) {
        Long rows = dspUserReqLimitCKMapper.countDelDspUserFreqUnLimit(disableEndTime);
        return Objects.isNull(rows) ? 0L : rows;
    }

    @Override
    public void renameTab(){
        dspUserReqLimitCKMapper.renameTab();
    }

    @Override
    public void createTab(){
        dspUserReqLimitCKMapper.createTab();
    }

    @Override
    public Integer getTable(String tabName){
        return dspUserReqLimitCKMapper.getTable(tabName);
    }

    @Override
    public void addOldDataToNewTab(String beginTime,String endTime,String tabName){
        dspUserReqLimitCKMapper.addOldDataToNewTab(beginTime,endTime,tabName);
    }

    @Override
    public void delUserReqLimitView(){
        dspUserReqLimitCKMapper.delUserReqLimitView();
    }

    @Override
    public void createUserReqLimitView(){
        dspUserReqLimitCKMapper.createUserReqLimitView();
    }

    @Override
    public void dropTab(String tabName){
        dspUserReqLimitCKMapper.dropTab(tabName);
    }

    @Override
    public String hashBigKey(String userId) {
        return RedisConstants.DSP_USER + StringUtil.hashModulo(userId, SystemConstants.DSP_USER_BUCKET);
    }

    @Override
    public byte[] hashSmallKey(String userId) {
        return DigestUtils.md5Digest(userId.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public byte[] hashVal(List<Integer> dspSlotList) {
        BitSet valBitSet = new BitSet();
        dspSlotList.forEach(dspSlotId -> valBitSet.set(bitSetIdx(dspSlotId), true));
        return valBitSet.toByteArray();
    }

    @Override
    public byte[] appendHashVal(List<Integer> dspSlotList, Object bitSetObj) {
        BitSet valBitSet = BitSet.valueOf((byte[]) bitSetObj);
        dspSlotList.forEach(dspSlotId -> valBitSet.set(bitSetIdx(dspSlotId), true));
        return valBitSet.toByteArray();
    }


    @Override
    public Integer bitSetIdx(Integer dspSlotId) {
        return dspSlotId % 512;
    }

}
