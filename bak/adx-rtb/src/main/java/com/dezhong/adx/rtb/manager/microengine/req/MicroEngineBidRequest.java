package com.dezhong.adx.rtb.manager.microengine.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * MicroEngine BidRequest
 *
 * @author jackson
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineBidRequest extends BasicBidRequest {

    private String id;
    private Boolean test;
    private List<MicroEngineImp> imp;
    private MicroEngineApp app;
    private MicroEngineDevice device;
    private MicroEngineUser user;
}

