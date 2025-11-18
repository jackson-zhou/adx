package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiProducerReq {
    /**
     * 内容生产者标识
     */
    private String id;
    /**
     * 内容提供者名称（例如，“WarnerBros"）
     */
    private String name;
    /**
     * 内容提供者的 IAB 内容类型数组
     */
    private List<String> cat;
    /**
     * 根域名
     */
    private String domain;
}
