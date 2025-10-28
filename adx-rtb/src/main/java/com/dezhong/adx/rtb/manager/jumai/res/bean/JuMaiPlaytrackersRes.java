package com.dezhong.adx.rtb.manager.jumai.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 16:08
 */
@Data
public class JuMaiPlaytrackersRes {
    /**
     * 静音事件上报地址
     */
    private List<String> mute;
    /**
     * 关闭静音事件上报地址
     */
    private List<String> unmute;
    /**
     * 播放事件上报地址
     */
    private List<String> play;
    /**
     * 暂停事件上报地址
     */
    private List<String> pause;
    /**
     * 重新播放事件上报地址
     */
    private List<String> replay;
    /**
     * 全屏事件上报地址
     */
    private List<String> fullscreen;
    /**
     * 退出全屏事件上报地址
     */
    private List<String> unfullscreen;
    /**
     * 上滑事件上报地址
     */
    private List<String> upscroll;
    /**
     * 下滑事件上报地址
     */
    private List<String> downscroll;
}
