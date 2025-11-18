package com.dezhong.adx.rtb.manager.dayima.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/25 15:21
 */
@Data
public class DaYiMaDataRes {
    /**
     * 请求id
     */
    private String reqid;
    /**
     * DSP生成的竞价 id
     */
    private String bidid;
    /**
     * 扩展信息
     */
    private List<DaYiMaBidRes> bidList;
}
