package com.dezhong.adx.rtb.manager.senle.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Data
@Builder
@Accessors(chain = true)
@AllArgsConstructor
public class SenLeTrackResBean {
    /*选填	视频跟踪事件类型，1: 开始播放; 2:播放至 25%时; 3:播放至 50% 时; 4:播放至 75%时; 5:播放完成 6:视频静音; 7:视频全屏; 8:视频跳过;9:视频关闭*/
    private Integer ttype;
    /*选填	上报链接，不为空则遍历逐一上报*/
    private List<String> urls;
}
