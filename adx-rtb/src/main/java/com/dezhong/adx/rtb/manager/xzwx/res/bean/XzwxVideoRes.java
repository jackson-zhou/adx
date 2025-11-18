package com.dezhong.adx.rtb.manager.xzwx.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/10/16 16:18.
 */
@Data
public class XzwxVideoRes {
    /**
     * 广告视频物料地址
     */
    private String video_url;
    /**
     * 视频封面图
     */
    private String video_img;
    /**
     * 视频封面图宽度
     */
    private Integer video_img_width;
    /**
     * 视频封面图高度
     */
    private Integer video_img_height;
    /**
     * 广告视频物料时
     *
     * 长
     */
    private Integer video_duration;
    /**
     * 最小播放时长
     */
    private Integer video_skip_time;
    /**
     * 激励视频类型
     */
    private Integer video_type;
}
