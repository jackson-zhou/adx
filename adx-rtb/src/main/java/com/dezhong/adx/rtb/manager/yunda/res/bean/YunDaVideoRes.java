package com.dezhong.adx.rtb.manager.yunda.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/5/8 11:51.
 */
@Data
public class YunDaVideoRes {
    /**
     * 视频素材地址
     */
    private String video_url;
    private Integer width;
    private Integer height;
    /**
     * 时长，单位秒
     */
    private Integer duration;
    /**
     * 大小，单位kb
     */
    private Long size;
    /**
     * 封面图
     */
    private YunDaImageRes cover;
    /**
     * 视频播放完成后自动跳转H5地址
     */
    private Integer end_url;
}
