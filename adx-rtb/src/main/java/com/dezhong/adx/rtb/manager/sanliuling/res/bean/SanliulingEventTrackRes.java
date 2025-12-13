package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

/**
 * EventTrack Object - 事件追踪对象详述
 * ▼ 3.9 EventTrack Object详述
 */
@Data
public class SanliulingEventTrackRes {
    
    /**
     * 事件类型
     * 类型：string
     * 必填：Y
     * 描述：事件类型代码，取值范围：
     * 1:曝光监测
     * 2:点击监测
     * 3:开始下载
     * 4:下载完成
     * 5:安装完成
     * 6:安装激活
     * 7:请求第三方广告打点
     * 8:安装开始
     * 9:deeplink拉活
     * 10:包名拉活
     * 11:用户跳过
     * 12:落地页打开
     * 13:加载完成（激励视频）
     * 14:开始播放（激励视频）
     * 15:暂停
     * 16:继续播放
     * 17:广告播放完成
     * 18:播放失败
     * 19:跳过
     * 20:静音
     * 21:取消静音
     * 22:竞价成功
     * 23:竞价失败
     */
    private String event_type;
    
    /**
     * 事件通知URL
     * 类型：string
     * 必填：Y
     * 描述：事件url，HTTP url，终端应对其做宏替换,参考 EvtTrackMacro
     */
    private String notify_url;
    
    /**
     * 监控平台
     * 类型：int
     * 必填：Y
     * 描述：监控平台。取值范围：0(UNKNOWN-未知)、3(DUOYING-多赢)。该enum字段是以字符串的形式返回给流量方的
     */
    private Integer plat;
}