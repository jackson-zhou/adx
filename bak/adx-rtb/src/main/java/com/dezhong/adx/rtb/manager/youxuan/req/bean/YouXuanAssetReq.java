package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:41
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanAssetReq {
    /**
     * 物料ID，自增
     */
    private Integer id;
    /**
     * 1：表示该物料必需
     */
    private Integer isrequired;
    /**
     * Title,img,data，video四者必须存在一个，
     * 且只有一个
     */
    private YouXuanTitleReq title;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private YouXuanImgReq img;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private YouXuanVideoExtReq video;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private YouXuanDataReq data;
}
