package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 私有市场交易
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pmp {
    private List<Deal> deals;
}

