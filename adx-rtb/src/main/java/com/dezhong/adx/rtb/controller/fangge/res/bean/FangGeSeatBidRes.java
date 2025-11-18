package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/3/13 18:17.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeSeatBidRes {
    /**
     * adx为⼴告主分配的⼴告主id
     */
    private String seat;
    /**
     * 竞价信息
     */
    private List<FangGeBidRes> bid;
}
