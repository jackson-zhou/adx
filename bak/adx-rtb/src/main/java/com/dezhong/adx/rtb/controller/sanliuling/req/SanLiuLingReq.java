package com.dezhong.adx.rtb.controller.sanliuling.req;

import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingAppReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingDeviceReq;
import com.dezhong.adx.rtb.controller.sanliuling.req.bean.SanLiuLingImpReq;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/22 20:36
 */
@Data
public class SanLiuLingReq {
    /**
     * 唯一请求 ID
     */
    private String requestId;
    /**
     * 鉴权字符串，详见 2.1.1.3
     */
    private String auth;
    /**
     * 设备相关信息
     */
    private SanLiuLingDeviceReq device;
    /**
     * 广告位请求信息，一个广告请求对应一个组广告信息，至少应该填一个，目前暂时仅支持一
     * 个广告请求
     */
    private List<SanLiuLingImpReq> imps;
    /**
     * app 信息
     */
    private SanLiuLingAppReq app;
    /**
     * 请求超时毫秒数
     */
    private Integer timeout;
    /**
     * 广告接口版本号
     */
    private String version;
}
