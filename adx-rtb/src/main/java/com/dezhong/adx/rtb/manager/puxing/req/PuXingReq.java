package com.dezhong.adx.rtb.manager.puxing.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.puxing.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/3/27 11:58.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingReq extends BasicBidRequest {
    /**
     * 必填，媒体id不可以为空，由我⽅普星提供
     */
    private String mediaId;
    /**
     * 忽略，不传。要传特殊参数时需要'param':{}
     */
    private Object param;
    /**
     * 必填，广告位id不可以为空，由我⽅普星提供
     */
    private String posId;
    /**
     * 必填，⼴告唯⼀请求id不可为空，32位，请尽量保证每次请求唯⼀
     */
    private String reqId;
    private PuXingAppReq app;
    private PuXingDeviceReq device;
    private PuXingExtReq ext;
    private PuXingNetworkReq network;
    private PuXingProfileReq profile;
    private PuXingSlotReq slot;
}
