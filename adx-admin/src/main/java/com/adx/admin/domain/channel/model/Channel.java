package com.adx.admin.domain.channel.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

/**
 * 渠道实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Channel {
    private Integer channelId;
    private Integer accountId;
    private String ekey;
    private String uri;
    private String macroParams;
    private String channelName;
    private Integer accountNature;
    private String companyName;
    private String contactName;
    private String contactPhone;
    private Integer channelType;
    private String imageUrl;
    private String taxPoint;
    private BigInteger onTheOrder;
    private String bankName;
    private String bank;
    private String bankAccount;
    private Integer subjectId;
    private Integer channelSubject;
}

