package com.dezhong.adx.rtb.manager.jinyimu.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.jinyimu.req.bean.JinYiMuAppReq;
import com.dezhong.adx.rtb.manager.jinyimu.req.bean.JinYiMuDeviceReq;
import com.dezhong.adx.rtb.manager.jinyimu.req.bean.JinYiMuExtReq;
import com.dezhong.adx.rtb.manager.jinyimu.req.bean.JinYiMuImpReq;
import lombok.*;

import java.util.List;

/**
 * @author Szl Create on 2022/08/22 12:08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuReq extends BasicBidRequest {
    /**
     * 标识一次请求的唯一id
     */
    private String id;
    /**
     * eg:2.3.5,当前协议的版本号、默认不传最新版本
     */
    private String ver;
    /**
     * 媒体方的广告位信息
     */
    private List<JinYiMuImpReq> imp;
    /**
     * app信息
     */
    private JinYiMuAppReq app;
    /**
     * 设备信息
     */
    private JinYiMuDeviceReq device;
    /**
     * 扩展字段
     */
    private JinYiMuExtReq ext;
}
