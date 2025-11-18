package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuPmpBeanReq {
    /** 一组Deal对象， 用于传输适用于本次展示的交易信息 */
    private List<HuPuDealBeanReq> deals;
}
