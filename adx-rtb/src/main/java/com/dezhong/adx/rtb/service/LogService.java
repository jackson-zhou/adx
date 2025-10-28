package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;

public interface LogService {

    /**
     * 处理请求日志记录
     *
     * @param slot       广告位信息
     * @param bidRequest 请求实体
     * @param dspReqJson dsp 请求实体json
     */
    void headerReqLog(Slot slot, BidRequest bidRequest, String dspReqJson);

    /**
     * 处理响应日志记录
     *
     * @param slot  广告位信息
     * @param bidResponse  响应JSON
     * @param res dsp 响应JSON
     */
    void materialLog(Slot slot, BidResponse bidResponse, String res);
}
