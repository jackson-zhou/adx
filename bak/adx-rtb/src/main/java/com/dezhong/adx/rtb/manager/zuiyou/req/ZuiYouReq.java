package com.dezhong.adx.rtb.manager.zuiyou.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.zuiyou.protobuf.ZuiYouRtb;
import lombok.*;

/**
 * @author Szl
 * @date 2022/1/24 12:07
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZuiYouReq extends BasicBidRequest {
    private ZuiYouRtb.VulcanRequest.Builder req;

}
