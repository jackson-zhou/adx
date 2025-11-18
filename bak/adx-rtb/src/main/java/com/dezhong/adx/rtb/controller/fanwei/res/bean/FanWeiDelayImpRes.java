package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 12:09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiDelayImpRes {
    /**
     * 延迟时间（0秒1帧填0）
     */
    private Integer delay_time;
    /**
     * 延迟监测链接，宏支持见2.5章
     */
    private String url;
}
