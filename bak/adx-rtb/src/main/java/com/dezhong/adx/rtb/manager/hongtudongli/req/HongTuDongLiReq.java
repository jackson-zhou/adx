package com.dezhong.adx.rtb.manager.hongtudongli.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.hongtudongli.req.bean.HongTuDongLiAppReq;
import com.dezhong.adx.rtb.manager.hongtudongli.req.bean.HongTuDongLiDeviceReq;
import com.dezhong.adx.rtb.manager.hongtudongli.req.bean.HongTuDongLiImpReq;
import com.dezhong.adx.rtb.manager.hongtudongli.req.bean.HongTuDongLiUserReq;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2022/11/22 16:17.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiReq extends BasicBidRequest {
    /**
     * 请求 id，唯一标识一次广告请求
     */
    private String id;
    /**
     * 协议版本，此处填写：1.0
     */
    private String version;
    /**
     * 展现广告资源位描述
     */
    private List<HongTuDongLiImpReq> imp;
    /**
     * App 信息
     */
    private HongTuDongLiAppReq app;
    /**
     * 设备信息
     */
    private HongTuDongLiDeviceReq device;
    /**
     * 用户信息
     */
    private HongTuDongLiUserReq user;
}
