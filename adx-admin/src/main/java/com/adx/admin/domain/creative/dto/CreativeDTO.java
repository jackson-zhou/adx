package com.adx.admin.domain.creative.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 创意 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreativeDTO {
    private Integer creativeId;
    private String crid;
    private Integer slotId;
    private Integer dspId;
    private Integer dspSlotId;
    private Integer contentType;
    private Integer creativeStatus;
    private Integer cert;
    private String refuseReason;
    private String deeplink;
    private String landingPage;
    private String appPkg;
    private String imgUrl;
    private String videoUrl;
    private Integer videoSize;
    private Integer duration;
    private String width;
    private String height;
    private String imgSize;
    private String title;
    private String textDesc;
    private String brand;
    private Integer videoWidth;
    private Integer videoHeight;
    private String videoType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime createTime;
    private LocalDateTime lastUpdateTime;
    private String crmd5;
    private Integer planId;
    private Integer creativeType;
    private Integer tpid;
    private String dpAddress;
    private Integer creativeSet;
    private String creativeDescribe;
}

