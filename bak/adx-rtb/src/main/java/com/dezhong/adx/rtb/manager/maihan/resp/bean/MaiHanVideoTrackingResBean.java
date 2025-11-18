package com.dezhong.adx.rtb.manager.maihan.resp.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 广告激励视频监测对象
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanVideoTrackingResBean {
    /*	视频静音监控链接*/
    private List<String> v_mute_tracking_event;
    /*	视频取消静音监控链接*/
    private List<String> v_unmute_tracking_event;
    /*	视频播放阶段上报*/
    private List<MaiHanVProgressTrackingEvent> v_progress_tracking_event;
    /*	视频关闭监控链接*/
    private List<String> v_close_tracking_event;
}
