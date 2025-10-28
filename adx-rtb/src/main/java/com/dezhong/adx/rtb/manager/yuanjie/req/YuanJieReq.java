package com.dezhong.adx.rtb.manager.yuanjie.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yuanjie.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/3/1 15:07.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieReq extends BasicBidRequest {
private YuanJieAdSlotReq adslot;
private YuanJieAppReq app;
private YuanJieDeviceReq device;
private YuanJieNetworkReq network;
private YuanJieLocationReq location;
private YuanJieScenesReq scenes;
}
