package com.dezhong.adx.rtb.bean.index;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/12/28
 */
@Data
@Builder
public class UniformPutDauConfig {
    private Integer dauId;
    private Long dauNum;
    private String dauName;
}
