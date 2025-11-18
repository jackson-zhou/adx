package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

@Data
public class XianTuiVideoRes {
    /**
     * 视频 url
     */
    private String url;
    /**
     * 视频宽
     */
    private Integer w;
    /**
     * 视频高
     */
    private Integer h;
    /**
     * 时长
     */
    private Integer duration;
    /**
     * 比特率 Kbps
     */
    private Integer bitrate;
    /**
     * 0: vídeo/mp4 1: vídeo/3gp 2: vídeo/avi
     * 3: vídeo/flv
     */
    private Integer format;
}
