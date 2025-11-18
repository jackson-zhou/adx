package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 13:58
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanValueReq {
    /**
     * 用户标签枚举值 id，id 和 name 一一对应
     */
    private String id;
    /**
     * 用户标签枚举值名称，如：汽车品牌 A。
     */
    private String name;
    /**
     * 用户标签枚举值置信度打分值，范围在 0~1 之
     * 间，0 代表置信度最低，1 代表置信度最高
     */
    private Double weight;
}
