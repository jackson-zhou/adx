package com.dezhong.adx.rtb.manager.dayima.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/24 15:44
 */
@Data
public class DaYiMaPlayRes {
    /**
     * 播放进度百分比，取值范围0-100
     */
    private Integer percent;
    /**
     * 统计地址
     */
    private List<String> urls;
}
