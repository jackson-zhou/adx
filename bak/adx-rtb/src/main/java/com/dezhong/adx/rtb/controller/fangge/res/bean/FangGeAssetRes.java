package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeAssetRes {
    /**
     * ⻅Image对象定义
     */
    private FangGeImageRes image;
    /**
     * ⻅Video对象定义
     */
    private FangGeVideoRes video;
    /**
     * 标题描述
     */
    private FangGeDataRes data;
}
