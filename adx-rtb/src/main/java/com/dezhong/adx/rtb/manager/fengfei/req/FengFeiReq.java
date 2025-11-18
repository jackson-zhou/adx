package com.dezhong.adx.rtb.manager.fengfei.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiDeviceReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiImpReq;
import com.dezhong.adx.rtb.manager.fengfei.req.bean.FengFeiUserReq;
import lombok.*;

import java.util.List;

/**
 * @author by szl Created on 2022/11/21 10:38.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FengFeiReq extends BasicBidRequest {
    /**
     * 应用 ID
     */
    private String appid;
    /**
     * 应用版本号
     */
    private String appver;
    /**
     * 应用编译版本号
     */
    private String versioncode;
    /**
     * 应用渠道
     */
    private String channel;
    /**
     * 标明响应是否需要是 https。
     * 0：均可(默认)，1：https，2： http
     */
    private Integer secure;
    /**
     * 广告位对象(Imp)数组，至少有一个
     */
    private List<FengFeiImpReq> imps;
    /**
     * 设备信息对象
     */
    private FengFeiDeviceReq device;
    /**
     * 用户对象，建议提供已增加优化效果
     */
    private FengFeiUserReq user;
}
