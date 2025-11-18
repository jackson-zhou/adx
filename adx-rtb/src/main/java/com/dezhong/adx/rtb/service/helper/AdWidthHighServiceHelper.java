package com.dezhong.adx.rtb.service.helper;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.LogData;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.dao.entity.LogErrAdWidthHigh;
import com.dezhong.adx.rtb.service.LogErrAdWidthHighService;
import com.dezhong.adx.rtb.util.NumberUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author by wenfang.shen on 2023/3/16
 */
@Slf4j
@Service
public class AdWidthHighServiceHelper {

    @Resource
    private LogErrAdWidthHighService logErrAdWidthHighService;

    @Resource
    private StringRedisTemplate redis;

    public void saveErrorData(List<LogData> datas) {
        if (CollectionUtils.isEmpty(datas)) {
            return;
        }
        List<LogErrAdWidthHigh> dataList = new ArrayList<>();
        try {
            List<LogData> errorDataList = datas.stream().filter(this::isExceptionData).collect(Collectors.toList());
            int dataSize = datas.size();
            int errorDataSize = errorDataList.size();
            Long batchNum = redis.opsForValue().increment(RedisConstants.AD_WIDTH_HIGH_BATCH_NUM, 1);
            log.info("logErrAdWidthHigh handle dataSize:{},errorDataSize:{}", dataSize, errorDataSize);
            if (CollectionUtils.isEmpty(errorDataList)) {
                logErrAdWidthHighService.addTotalRecord(dataSize, batchNum);
                return;
            }

            for (LogData logData : errorDataList) {
                dataList.add(LogErrAdWidthHigh.builder()
                        .timeKeyReq(logData.getTimeKeyReq())
                        .timeKeyRes(logData.getTimeKeyRes())
                        .dspId(logData.getDspId())
                        .dspSlotId(logData.getDspSlotId())
                        .channelId(logData.getChannelId())
                        .slotId(logData.getSlotId())
                        .appId(logData.getAppId())
                        .sw(logData.getSw())
                        .sh(logData.getSh())
                        .dx(logData.getDxOrig())
                        .dy(logData.getDyOrig())
                        .ux(logData.getUxOrig())
                        .uy(logData.getUyOrig())
                        .errType(logData.getErrType())
                        .batchRows(dataSize)
                        .batchNum(batchNum)
                        .build());
            }
            long b = System.currentTimeMillis();
            Long addRows = logErrAdWidthHighService.batchAdd(dataList);
            log.info("logErrAdWidthHigh save addRows:{}, time:{} ms", addRows, (System.currentTimeMillis() - b));
        } catch (Exception e) {
            log.error("logErrAdWidthHigh errorDate:{}", JSON.toJSONString(dataList));
            log.error("logErrAdWidthHigh error :{}", e.getMessage());
        }
    }

    /**
     * 校验是否异常数据
     * 1未替换｜2值超出范围｜3非数字|4浮点数值
     */
    private boolean isExceptionData(LogData logData) {
        int marcoReplResult = checkMarcoRepl(logData);
        if (marcoReplResult > 0) {
            logData.setErrType(marcoReplResult);
            return true;
        }
        int numResult = checkNum(logData);
        if (numResult > 0) {
            logData.setErrType(numResult);
            return true;
        }
        int floatResult = checkFloat(logData);
        if (floatResult > 0) {
            logData.setErrType(floatResult);
            return true;
        }
        int rangeResult = checkRange(logData);
        if (rangeResult > 0) {
            logData.setErrType(rangeResult);
            return true;
        }
        return false;
    }

    /**
     * 检查是否数字
     */
    private static int checkNum(LogData logData) {
        if (!NumberUtil.isNumber(logData.getDxOrig())
                || !NumberUtil.isNumber(logData.getDyOrig())
                || !NumberUtil.isNumber(logData.getUxOrig())
                || !NumberUtil.isNumber(logData.getUyOrig())) {
            return 3;
        }
        return 0;
    }

    /**
     * 检查是否浮点类型
     */
    private int checkFloat(LogData logData) {
        if (NumberUtil.isFloat(logData.getDxOrig())
                || NumberUtil.isFloat(logData.getDyOrig())
                || NumberUtil.isFloat(logData.getUxOrig())
                || NumberUtil.isFloat(logData.getUyOrig())) {
            return 4;
        }
        return 0;
    }

    /**
     * 检查是否在广告位x,y范围
     */
    private int checkRange(LogData logData) {
        if (!inRange(Integer.valueOf(logData.getUxOrig()), logData.getSw())
                || !inRange(Integer.valueOf(logData.getDxOrig()), logData.getSw())
                || !inRange(Integer.valueOf(logData.getUyOrig()), logData.getSh())
                || !inRange(Integer.valueOf(logData.getDyOrig()), logData.getSh())) {
            return 2;
        }
        return 0;
    }

    /**
     * 检查是否宏替换
     */
    private int checkMarcoRepl(LogData logData) {
        if (logData.getUxOrig().contains("_")
                || logData.getUyOrig().contains("_")
                || logData.getDxOrig().contains("_")
                || logData.getDyOrig().contains("_")) {
            return 1;
        }
        return 0;
    }

    private boolean inRange(Integer xy, Integer slotWH) {
        if (-999 == xy) {
            return true;
        }
        if(xy < 0){
            return false;
        }
        return slotWH >= xy;
    }

}
