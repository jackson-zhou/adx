package com.dezhong.adx.rtb.manager.jumai.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.jumai.req.bean.JuMaiAppReq;
import com.dezhong.adx.rtb.manager.jumai.req.bean.JuMaiDeviceReq;
import lombok.*;

/**
 * @author Szl
 * @date 2022/1/6 15:55
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JuMaiReq extends BasicBidRequest {
    /**
     * 请求唯一 ID
     */
    private String rid;
    /**
     * 媒体 ID，请联系商务/渠道人员获取
     */
    private String pid;
    /**
     * 请求接口的时间戳，精确到毫秒
     */
    private Long time;
    /**
     * 加密 签名，规则 ：md5(pid+key+time) 大写, 媒体 KEY 请联系商务/渠道人员获取
     */
    private String token;
    /**
     * App 相关信息
     */
    private JuMaiAppReq appinfo;
    /**
     * 设备信息
     */
    private JuMaiDeviceReq deviceinfo;
}
