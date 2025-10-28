package com.dezhong.adx.rtb.manager.dayima.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.dayima.req.bean.DaYiMaAppReq;
import com.dezhong.adx.rtb.manager.dayima.req.bean.DaYiMaDeviceReq;
import com.dezhong.adx.rtb.manager.dayima.req.bean.DaYiMaImpressionReq;
import com.dezhong.adx.rtb.manager.dayima.req.bean.DaYiMaUserReq;
import lombok.*;

/**
 * @author Szl
 * @date 2022/4/24 14:46
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaReq  extends BasicBidRequest {
    /**
     * 本次请求的唯一标识，由媒体侧生成，请确保全局唯一
     */
    private String reqid;
    /**
     * 协议版本，如 1.0.0
     */
    private String ver;
    /**
     * 应用信息
     */
    private DaYiMaAppReq app;
    /**
     * 广告位描述数组，目前只支持一个
     */
    private DaYiMaImpressionReq imps;
    /**
     * 设备信息
     */
    private DaYiMaDeviceReq device;
    /**
     * 用户信息
     */
    private DaYiMaUserReq user;
    /**
     * 当前请求是否是test
     * 0-正式请求（默认）
     * 1-测试请求
     */
    private Integer test;
}
