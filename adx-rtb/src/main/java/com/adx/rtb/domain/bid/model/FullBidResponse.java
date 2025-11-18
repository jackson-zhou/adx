package com.adx.rtb.domain.bid.model;

import com.adx.rtb.domain.slot.model.Slot;
import com.adx.rtb.domain.creative.model.Creative;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 完整的竞价响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FullBidResponse {
    private String id; // 响应ID
    private String bidid; // 竞价ID
    private String impid; // 广告位ID
    private String tagid; // 广告位标签ID
    private BigDecimal bidPrice; // 出价
    private BigDecimal basePrice; // 底价
    private Integer rofit; // 利润
    private Slot slot; // 广告位
    private Creative creative; // 创意
    private String nurl; // 胜出通知URL
    private List<String> nurls; // 胜出通知URL列表
    private Boolean isDividedInto; // 是否分成
    private Boolean isFixedPrice; // 是否固价
    private String dealid; // 交易ID
    private Integer dauConfId; // DAU 配置ID
}

