package com.dezhong.adx.rtb.manager.youdao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/11/13.
 */
@Data
public class YouDaoPlaytrackersResBean {
    /** 静音事件上报 URLs。 */
    private List<String> mute;
    /** 关闭静音事件上报 URLs。 */
    private List<String> unmute;
    /** 关闭视频事件上报 URLs。 */
    private List<String> videoclose;
    /** 播放进度追踪 URLs，客户端在视频播放进度为 checkpoint 时上报对应的所有 URLs。 */
    private List<YouDaoPlaypercentageResBean> playpercentage;
}



