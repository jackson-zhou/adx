package com.dezhong.adx.rtb.controller.fanwei.req;

import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiAppReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiDeviceReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiImpReq;
import com.dezhong.adx.rtb.controller.fanwei.req.bean.FanWeiUserReq;
import lombok.Data;

/**
 * @author by szl on 2023/3/7 11:20.
 */

@Data
public class FanWeiReq{
    /**
     * 请求唯一标识
     */
    private String id;
    /**
     * client 端IP。
     */
    private String ip;
    /**
     * 客户端User-Agent
     */
    private String ua;
    /**
     * 媒体的用户id
     */
    private String uid;
    /**
     * 页面来源
     */
    private String ref;
    /**
     * 页面URL
     */
    private String url;
    /**
     * 设备类型，定义见2.1.1.4
     */
    private Integer device_type;
    /**
     * 设备信息
     */
    private FanWeiDeviceReq device;
    /**
     * 展现位信息
     */
    private FanWeiImpReq imp;
    /**
     * 详细定义见2.1.1.3
     */
    private FanWeiAppReq app;
    /**
     * 用户信息
     */
    private FanWeiUserReq user;
    /**
     * 版本号
     */
    private String version;
    /**
     * 响应SSL规范见2.1.1.4
     */
    private Integer https;
    /**
     * 媒体在FTX系统中标识ID
     */
    private Integer source;
}
