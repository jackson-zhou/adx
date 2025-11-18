package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 完整的竞价请求
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FullBidRequest {
    private String id; // 请求ID
    private List<Impression> imp; // 广告位列表
    private Device device; // 设备信息
    private App app; // 应用信息
    private User user; // 用户信息
    private Integer test; // 测试模式
    private Integer nocheck; // 跳过检查
    private String userId; // 用户ID
    private String userIdMd5; // 用户ID MD5
    private Boolean isDividedinto; // 是否分成
    private Boolean isFixedPrice; // 是否固价
    private String dealid; // 交易ID
    private Long reqStartTime; // 请求开始时间
    private Boolean flagLog; // 是否记录日志
    private String checkInfo; // 检查信息
    private String province; // 省份
    private String city; // 城市
    private Boolean rtaExecFlag; // RTA 执行标记
    private Boolean rtaUserBlackFlag; // RTA 用户黑名单标记
    private Boolean dauStorageFlag; // DAU 存储标记
    private Integer dauConfigId; // DAU 配置ID
}

