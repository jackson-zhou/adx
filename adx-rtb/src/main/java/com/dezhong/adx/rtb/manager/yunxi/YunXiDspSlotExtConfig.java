package com.dezhong.adx.rtb.manager.yunxi;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/11/3
 */
@Data
@AllArgsConstructor
@Builder
public class YunXiDspSlotExtConfig {
    public String appId;
    private Integer width;
    private Integer height;
}
