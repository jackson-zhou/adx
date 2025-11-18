package com.dezhong.adx.rtb.manager.yidianzixun.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yidianzixun.protobuf.YizxRtb;
import lombok.*;

/**
 * @author by cjf on 2021/09/22.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YizxReq extends BasicBidRequest {
    private YizxRtb.BidRequest.Builder req;
}
