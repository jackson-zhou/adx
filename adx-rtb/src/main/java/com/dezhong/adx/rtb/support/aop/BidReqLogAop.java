package com.dezhong.adx.rtb.support.aop;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.service.LogService;
import com.dezhong.adx.rtb.support.SystemMemory;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.MessageOrBuilder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;

/**
 * 请求参数抓取
 *
 * @author by cjf on 2022/02/26.
 */
@Slf4j
@Aspect
@Component
@DependsOn("applicationUtil")
public class BidReqLogAop {

    @Resource
    private LogService logService;

    @AfterReturning(value = "execution(*  com.dezhong.adx.rtb.manager.BasicParamAdapter.getRequest (..)) && args(bidRequest,slot)"
            , argNames = "bidRequest,slot,result", returning = "result")
    public void afterReturning(BidRequest bidRequest, Slot slot, Object result) {
        if (ObjectUtil.isNotEmpty(result) && SystemMemory.checkUserLog(slot.getSlotId(), slot.getDspSlotId(), "_req")) {
            if (result instanceof BasicBidRequest) {
                BasicBidRequest basicBidRequest = (BasicBidRequest) result;
                if (ObjectUtil.isNotEmpty(basicBidRequest.getPdFormat())) {
                    MessageOrBuilder messageOrBuilder = basicBidRequest.getPdFormat();
                    logService.headerReqLog(slot, bidRequest, StringUtil.pdJsonPrint(messageOrBuilder));
                } else {
                    logService.headerReqLog(slot, bidRequest, JSON.toJSONString(result));
                }
            } else {
                logService.headerReqLog(slot, bidRequest, JSON.toJSONString(result));
            }
        }
    }


    @AfterReturning(value = "execution(*  com.dezhong.adx.rtb.manager.BasicParamAdapter.getResponse (..)) && args(req,res,bidRequest,slot)"
            , argNames = "req,res,bidRequest,slot,result", returning = "result")
    public void afterMaterial(Object req, Object res, BidRequest bidRequest, Slot slot, Object result) {
        if (ObjectUtil.isNotEmpty(res) && ObjectUtil.isNotEmpty(req) && SystemMemory.checkUserLog(slot.getSlotId(), slot.getDspSlotId(),"_res")) {
            BidResponse bidResponse = (BidResponse) result;
            if (req instanceof BasicBidRequest) {
                //利用 req判断是否使用了 google框架
                BasicBidRequest basicBidRequest = (BasicBidRequest) req;
                if (ObjectUtil.isNotEmpty(basicBidRequest.getPdFormat())) {
                    MessageOrBuilder messageOrBuilder = (MessageOrBuilder) res;
                    logService.materialLog(slot, bidResponse, StringUtil.pdJsonPrint(messageOrBuilder));
                } else {
                    logService.materialLog(slot, bidResponse, JSON.toJSONString(res));
                }
            } else {
                logService.materialLog(slot, bidResponse, JSON.toJSONString(res));
            }
        }
    }
}
