package com.adx.admin.domain.slot.dto;

import lombok.Data;

/**
 * 广告位列表查询请求
 */
@Data
public class SlotListRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private Integer channelId;
    private Integer slotId;
    private String slotName;
    private Integer isEnable;
}

