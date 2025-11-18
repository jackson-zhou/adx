package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/13 17:42.
 */
@Data
public class FangGeDealReq {
    /**
     * deal id
     */
    private Integer id;
    /**
     * deal底价,单位分
     */
    private Float bid_floor;
}
