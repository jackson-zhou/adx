package com.adx.admin.domain.slot.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 广告位 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlotDTO {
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
    private Integer billingType;
    private Integer settlementType;
    private Integer lowPrice;
    private Integer isDp;
    private Integer isDownload;
    private String budget;
    private String imageUrl;
    private String reason;
    private Long onTheOrder;
    private String mapSlotId;
    private String slotExt;
}

