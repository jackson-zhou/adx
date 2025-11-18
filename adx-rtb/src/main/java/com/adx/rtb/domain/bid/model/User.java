package com.adx.rtb.domain.bid.model;

import lombok.Builder;
import lombok.Data;

/**
 * 用户信息
 */
@Data
@Builder
public class User {
    private String id; // 用户ID
    private String idmd5; // 用户ID MD5
    private Integer yob; // 出生年份
    private String gender; // 性别 (M/F)
}

