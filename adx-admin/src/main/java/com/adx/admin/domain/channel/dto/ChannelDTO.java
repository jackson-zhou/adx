package com.adx.admin.domain.channel.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

/**
 * 渠道 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChannelDTO {
    private Integer channelId;
    private Integer accountId;
    private String ekey;
    private String uri;
    private String macroParams;
    private String channelName;
    private Integer accountNature; // 1-企业 2-个人
    private String companyName;
    private String contactName;
    private String contactPhone;
    private Integer channelType; // 1-cpm 2-cpd 3-通用
    private String imageUrl;
    private String taxPoint; // 收益分成
    private BigInteger onTheOrder; // 热度排序
    private String bankName;
    private String bank;
    private String bankAccount;
    private Integer subjectId;
    private Integer channelSubject;
    private Integer isEnable; // 0-禁用 1-正常
    private String accountName; // 登录用户名
    private String account; // 账户
    private String mailBox; // 联系邮箱
}

