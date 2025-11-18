package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/07/27.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pmp {
    private Integer private_auction;
    private List<Deal> deals;
}
