package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 应用信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class App {
    private String id; // 应用ID
    private String bundle; // 包名
    private String name; // 应用名称
    private String ver; // 版本
}

