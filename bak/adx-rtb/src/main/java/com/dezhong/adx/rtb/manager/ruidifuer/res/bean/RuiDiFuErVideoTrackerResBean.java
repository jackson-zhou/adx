package com.dezhong.adx.rtb.manager.ruidifuer.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErVideoTrackerResBean {
    /*	视频开始播放上报列表*/
    private List<String>  video_start_url;
    /*	视频播放结束上报列表*/
    private List<String> video_end_url;
    /*	视频播放进度上报列表*/
    private List<RuiDiFuErVideoProgressUrlResBean> video_progress_url;
    /*	视频广告加载成功上报列表*/
    private List<String> loaded_url;
    /*	播放视频错误上报列表*/
    private List<String> play_error_url;
    /*	全屏播放上报列表*/
    private List<String> fullscreen_url;
    /*	退🎧全屏播放上报列表*/
    private List<String> unfullscren_url;
    /*	静音事件上报列表*/
    private List<String> mute_url;
    /*	关闭静音事件上报列表*/
    private List<String> unmute_url;
    /*	点击预览图播放视频*/
    private List<String> start_card_click_url;
    /*	服务器激励回调上报*/
    private List<String> callback_trackers;
    /*	视频暂停播放上报列表*/
    private List<String> video_pause_url;
    /*	视频取消暂停上报列表*/
    private List<String> video_resume_url;
    /*	视频继续播放上报列表*/
    private List<String> video_continue_url;
    /*	上滑事件上报列表*/
    private List<String> upscroll_url;
    /*	下滑事件上报列表*/
    private List<String> downscroll_url;
}
