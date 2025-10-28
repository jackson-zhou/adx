package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:20.
 */
@Data
public class HongTuDongLiAssetRes {
    /**
     * 资产ID，与请求的对应
     */
    private Integer id;
    /**
     * 默认为0，1表示必需
     */
    private Integer isrequired;
    private HongTuDongLiTitleRes title;
    private HongTuDongLiImgRes img;
    private HongTuDongLiVideoRes video;
    private HongTuDongLiAssetDataRes data;
}
