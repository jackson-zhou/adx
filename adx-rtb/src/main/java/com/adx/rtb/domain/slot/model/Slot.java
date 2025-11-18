package com.adx.rtb.domain.slot.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 广告位信息实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Slot {
    private Integer slotId;
    private Integer appId;
    private Integer channelId;
    private Integer slotTypeId;
    private String slotName;
    private String slotDesc;
    private Integer isEnable;
    private Integer isTest;
    private Integer slotType;
    private Integer sizeId;
    private String customizeSize;
    private String slotPv;
    private Integer billingType;
    private Integer settlementType;
    private Integer lowPrice;
    private Integer isDp;
    private Integer isDownload;
    private String budget;
    private String imageUrl;
    private String reason;
    private Long onTheOrder;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String mapSlotId;
    private String slotExt;
}

