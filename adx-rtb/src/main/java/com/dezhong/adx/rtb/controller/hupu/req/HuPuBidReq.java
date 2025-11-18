package com.dezhong.adx.rtb.controller.hupu.req;

import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuAppBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuDeviceBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuImpBeanReq;
import com.dezhong.adx.rtb.controller.hupu.req.bean.HuPuUserBeanReq;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuBidReq {

    /** 竞价请求的唯一ID */
    private String id;
    /** 曝光对象 */
    private List<HuPuImpBeanReq> imp;
    /** 移动app对象 */
    private HuPuAppBeanReq app;
    /** 设备对象 */
    private HuPuDeviceBeanReq device;
    /** 用户对象 */
    private HuPuUserBeanReq user;
}
