package com.adx.admin.domain.plan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 广告计划列表响应
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlanListResponse {
    private List<PlanListItem> items;
    private Long total;
    private Integer page;
    private Integer pageSize;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PlanListItem {
        private Integer planId;
        private String planName;
        private Integer dailyWeight;
        private String startTime;
        private String endTime;
        private String putTime;
        private String createTime;
        private Integer reqSmt; // 请求数
        private Integer resSmt; // 返回数（填充数）
        private Integer showSmt; // 展示数
        private Integer clkSmt; // 点击数
        private Double clkSmtRate; // 点击率
        private Integer dpSmt; // 唤醒数
        private Double dpSmtRate; // 唤醒率
        private Integer state;
    }
}

