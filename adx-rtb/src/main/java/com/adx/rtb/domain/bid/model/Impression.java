package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 广告位展示信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Impression {
    private String id; // 曝光ID
    private String tagid; // 广告位标签ID
    private Integer w; // 宽度
    private Integer h; // 高度
    private BigDecimal bidfloor; // 底价
    private Integer rofit; // 利润
    private Pmp pmp; // 私有市场交易
    private List<Deal> deals; // 交易列表
}

