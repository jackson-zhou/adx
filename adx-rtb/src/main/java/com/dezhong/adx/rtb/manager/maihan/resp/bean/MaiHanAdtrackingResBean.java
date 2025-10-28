package com.dezhong.adx.rtb.manager.maihan.resp.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanAdtrackingResBean {
    /*广告监测事件
    2 : 广告关闭
    101000 : 音频 / 视频广告开始播放
    101001 : 视频广告全屏播放
    101002 : 音频 / 视频广告结束
    101003 : 点击预览图播放视频
    101014 : 音频 / 视频广告播放1/4进度上报
    101012 : 音频 / 视频广告播放1/2进度上报
    101034 : 音频 / 视频广告播放3/4进度上报
    102000 : APP下载完成
    102001 : APP安装完成
    102002 : APP激活
    102003 : APP下载开始
    102004 : APP安装开始
    104001 : DP成功唤起*/
    private Integer tracking_event;
    /*	事件监测地址*/
    private List<String> tracking_url;
}
