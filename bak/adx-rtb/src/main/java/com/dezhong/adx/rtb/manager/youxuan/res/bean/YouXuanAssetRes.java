package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:17
 */
@Data
public class YouXuanAssetRes {
    /**
     * 资产ID，与请求的对应
     */
    private Integer id;
    /**
     * 默认为0，1表示必需
     */
    private Integer isrequired;
private YouXuanTitleRes title;
private YouXuanImgRes img;
private YouXuanVideoExtRes video;
private YouXuanDataRes data;
}
