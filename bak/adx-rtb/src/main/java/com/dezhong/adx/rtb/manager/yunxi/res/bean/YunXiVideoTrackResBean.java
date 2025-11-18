package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiVideoTrackResBean {
    /*视频开始播放上报    ["url1", "url2"]]*/
    private List<String> play;
    /*播放到25%上报       ["url1", "url2"]]*/
    private List<String> play25;
    /*播放到50%上报       ["url1", "url2"]]*/
    private List<String> play50;
    /*播放到75%上报       ["url1", "url2"]]*/
    private List<String> play75;
    /*视频播放结束上报    ["url1", "url2"]]*/
    private List<String> finish;
    /*暂停播放上报        ["url1", "url2"]]*/
    private List<String> pause;
    /*恢复播放上报        ["url1", "url2"]]*/
    private List<String> replay;
    /*全屏播放上报        ["url1", "url2"]]*/
    private List<String> full;
    /*退出全屏播放上报    ["url1", "url2"]]*/
    private List<String> unfull;
    /*静音播放上报        ["url1", "url2"]]*/
    private List<String> mute;
    /*取消静音播放上报    ["url1", "url2"]]*/
    private List<String> unmute;
    /*服务器激励回调上报  ["url1", "url2"]]*/
    private List<String> callback;
    /*上滑事件上报        ["url1", "url2"]]*/
    private List<String> upscroll;
    /*下滑事件上报        ["url1", "url2"]]*/
    private List<String> downscroll;
    /*跳过视频上报        ["url1", "url2"]]*/
    private List<String> skip;
    /*关闭视频上报        ["url1", "url2"]]*/
    private List<String> close;
    /*播放视频出错上报    ["url1", "url2"]]*/
    private List<String> error;
}
