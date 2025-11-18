package com.dezhong.adx.rtb.bean.index;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by wenfang.shen on 2022/12/5
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DspDauProportionConfig {
    private Integer dspSlotId;
    private Integer dauId;
    private String dauName;
    private Long dauNum;
    /**
     * 是否匀速投放，默认24小时均匀投放
     * 0 是 1否
     */
    private Integer uniformPut;

    /**
     * 是否无视qps配置
     * 0 是 1否
     */
    private Integer ignoreQps;
    /**
     * dau共享比例。 10为百分之十  99为百分之九十九。
     */
    private Long dauProportion;
    /** 此字段不是数据库中的字段，用于存储计算共享比例百分比后的个数 */
    private Long dauProportionNum;
    private Integer dauProportionSet;
}
