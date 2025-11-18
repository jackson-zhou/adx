package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交易信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Deal {
    private String id;
    private Integer bidfloor;
}

