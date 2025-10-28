package com.dezhong.adx.rtb.manager.jumai.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 16:10
 */
@Data
public class JuMaiPlaypercentageRes {
    /**
     * 时间（秒）
     */
    private Integer checkpoint;
    /**
     * 跟踪上报地址
     */
    private List<String> urls;
}
