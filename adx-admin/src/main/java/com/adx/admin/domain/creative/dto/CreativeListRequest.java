package com.adx.admin.domain.creative.dto;

import lombok.Data;

/**
 * 创意列表查询请求
 */
@Data
public class CreativeListRequest {
    private Integer page = 1;
    private Integer pageSize = 10;
    private Integer slotId;
    private Integer dspId;
    private Integer creativeStatus;
    private String crid;
}

