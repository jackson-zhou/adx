package com.dezhong.adx.rtb.manager.didi.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.didi.protobuf.DidiRtb;
import lombok.*;

/**
 * @author by cjf on 2021/08/11.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DiDiReq extends BasicBidRequest {
    private DidiRtb.BidRequest.Builder req;
}
