package com.adx.admin.domain.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;

/**
 * 应用 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppDTO {
    private Integer appId;
    private Integer channelId;
    private Integer appType; // 1-Android 2-iOS 3-鸿蒙 4-其他
    private String appUrl;
    private String appName;
    private String appBundle;
    private String appDesc;
    private Integer cat; // 一级分类
    private Integer secondCat; // 二级分类
    private Integer isEnable; // 0-启用 1-禁用 2-未审核
    private String appDau; // 活跃度
    private String auditDesc; // 审核不通过原因
    private BigInteger onTheOrder; // 热度排序
    private Date createTime;
    private Date updateTime;
}

