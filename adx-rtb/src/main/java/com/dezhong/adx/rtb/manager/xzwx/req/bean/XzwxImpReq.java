package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 12:29.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxImpReq {
    /**
     * 曝光 ID
     */
    private String id;
    /**
     * 底价
     */
    private Integer bid_floor;
}
