package com.dezhong.adx.rtb.manager.liuyi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/29 16:14.
 */
@Data
public class LiuYiMaterialRes {
    /**
     * GROUP_IMG(组图), SMALL_IMG(小图), BIG_IMG(大图), SPLASH_IMG(开屏图), BANNER_IMG(banner图) ,SPLASH_VIDEO(开屏视频),VIDEO(视频)，HTML
     */
    private String type;
    /**
     * 图片素材列表
     */
    private List<String> materialUrls;
    /**
     * 标题
     */
    private String title;
    /**
     * 子标题
     */
    private String subtitle;
}
