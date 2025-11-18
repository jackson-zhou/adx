package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2022/11/22 17:41.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiAssetReq {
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
    private HongTuDongLiAssetTitleReq title;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private HongTuDongLiAssetImgReq img;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private HongTuDongLiAssetVideoReq video;
    /**
     * Title,img,data,video四者必须存在一个，且
     * 只有一个
     */
    private HongTuDongLiAssetDataReq data;
}
