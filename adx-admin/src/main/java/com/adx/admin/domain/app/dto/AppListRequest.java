package com.adx.admin.domain.app.dto;

import lombok.Data;

/**
 * 应用列表请求
 */
@Data
public class AppListRequest {
    private Integer page = 1;
    private Integer pageSize = 20;
    private Integer channelId;
    private Integer appType;
    private Integer isEnable;
    private String searchKey;
}

