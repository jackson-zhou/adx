package com.dezhong.adx.rtb.manager.meitu.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.meitu.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/1/9 10:48.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuReq  extends BasicBidRequest {
    /**
     * 请求唯一标识，长度在 10~64 个字符，推荐使用 UUID
     */
    private String request_id;
    private MeiTuAuthReq auth;
    private MeiTuDeviceReq device;
    private MeiTuAppReq app;
    private MeiTuUserReq user;
    private MeiTuAdSlotReq ad_slot;
}
