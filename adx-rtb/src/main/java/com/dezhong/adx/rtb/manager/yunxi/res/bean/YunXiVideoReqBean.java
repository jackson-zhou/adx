package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiVideoReqBean {
    /* 宽                                         640*/
    private Integer w;
    /* 高                                         600*/
    private Integer h;
    /* 视频长度，秒                               30*/
    private Integer duration;
    /* 物料类型，1原生、2激励                     2*/
    private Integer type;
    /* 视频地址                                   http://yunxi.cn/media/v1/0f0.mp4*/
    private String url;
    /* 视频类型                                   video/mp4*/
    private String mimes;
    /* 视频大小，kb                               52400*/
    private Integer length;
    /* 强制观看时长                               20*/
    private Integer force_duration;
    /* 是否可以跳过，1可以，2不可以               1*/
    private Integer skip;
    /* 最长缓存时间，秒                           10*/
    private Integer cache_time;
    /* 播放方式：0：不限；1：横屏；2：竖屏        1*/
    private Integer orientation;
    /* 加载方式：0：不限；1：实时；2：预加载      2*/
    private Integer delivery;
    /* 贴片信息，参考3.2.1.6 video card定义       -*/
    private YunXiVideoCardResBean card;
    /* 视频跟踪信息，参考3.2.1.7 video track定义  -*/
    private YunXiVideoTrackResBean track;
}
