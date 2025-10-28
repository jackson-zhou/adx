package com.dezhong.adx.rtb.controller.fangge.req;

import com.dezhong.adx.rtb.controller.fangge.req.bean.*;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/13 17:36.
 */
@Data
public class FangGeReq {
    /**
     * 请求唯⼀标识
     */
    private String id;
    /**
     * 展现位信息
     */
    private List<FangGeImpReq> imp;
    /**
     * 设备信息
     */
    private FangGeDeviceReq device;
    /**
     * app信息
     */
    private FangGeAppReq app;
    /**
     * ⽤户信息
     */
    private FangGeUserReq user;
    /**
     * 站点信息对
     */
    private FangGeSiteReq site;
    /**
     * 超时时间（毫秒)
     */
    private Integer timeout;
    /**
     * 测试模式，默认false
     */
    private Boolean debug;
    /**
     * 是否只⽀持https,0-⽆要求，http和https都⽀持；1-只⽀持https
     */
    private Integer secure;
}
