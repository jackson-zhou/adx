package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:09
 */
@Data
public class YouXuanButtonRes {
    /**
     * 点击按钮后的目标地址
     */
    private String url;
    /**
     * 若无返回，下载类默认“免费下载”，跳转类默
     * 认“查看详情”
     */
    private String text;
}
