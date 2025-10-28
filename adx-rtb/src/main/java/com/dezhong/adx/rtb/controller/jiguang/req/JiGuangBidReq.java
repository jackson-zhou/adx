package com.dezhong.adx.rtb.controller.jiguang.req;

import com.dezhong.adx.rtb.controller.jiguang.req.bean.JiGuangAppBeanReq;
import com.dezhong.adx.rtb.controller.jiguang.req.bean.JiGuangDeviceBeanReq;
import com.dezhong.adx.rtb.controller.jiguang.req.bean.JiGuangImpressionBeanReq;
import com.dezhong.adx.rtb.controller.jiguang.req.bean.JiGuangUserBeanReq;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/6 14:47
 */
@Data
public class JiGuangBidReq {
    /**
     * 请求id
     */
    private String req_id;
    /**
     * 是否为测试流量
     */
    private Boolean test;
    /**
     * 每个impression代表一个曝光机会，目前只有一个impression对象
     */
    private List<JiGuangImpressionBeanReq> impressions;
    /**
     * 移动设备信息
     */
    private JiGuangDeviceBeanReq device;
    /**
     * 用户信息，暂未开放
     */
    private JiGuangUserBeanReq user;
    /**
     * app信息
     */
    private JiGuangAppBeanReq app;
}
