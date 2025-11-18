package com.dezhong.adx.rtb.bean.index;

import lombok.Builder;
import lombok.Data;

import java.math.BigInteger;

/**
 * @author by wenfang.shen on 2022/12/5
 */
@Data
@Builder
public class DspDauConfig {
    private Integer dspSlotId;
    private Integer dauId;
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
    private Long dauProportion;
    private Long dauProportionNum;
    private Integer dauProportionSet;
}
