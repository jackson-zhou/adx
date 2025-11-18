package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/5/23 18:28
 */
@Data
public class KuaiShouMaterialFeatureBeanRes {
    /**
     * 当前素材类型 1：视频2：图片
     */
    private Integer featureType;
    /**
     * 素材url
     */
    private String materialUrl;
    /**
     * 视频 id
     */
    private Long photoId;
    /**
     * 视频素材封面
     */
    private String coverUrl;
    /**
     * 视频第一帧
     */
    private String firstFrame;
    /**
     * 视频素材播放时长
     */
    private Integer videoDuration;
    /**
     * 视频宽度
     */
    private Integer videoWidth;
    /**
     * 视频高度
     */
    private Integer videoHeight;
    /**
     * 素材尺寸
     */
    private KuaiShouMaterialSizeBeanRes materialSize;
}
