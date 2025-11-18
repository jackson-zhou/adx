package com.adx.admin.domain.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;

/**
 * 应用实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class App {
    private Integer appId;
    private Integer channelId;
    private Integer appType;
    private String appUrl;
    private String appName;
    private String appBundle;
    private String appDesc;
    private Integer cat;
    private Integer secondCat;
    private Integer isEnable;
    private String appDau;
    private String auditDesc;
    private BigInteger onTheOrder;
    private Date createTime;
    private Date updateTime;
}

