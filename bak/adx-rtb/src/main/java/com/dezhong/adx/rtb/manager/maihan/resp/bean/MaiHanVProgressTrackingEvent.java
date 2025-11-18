package com.dezhong.adx.rtb.manager.maihan.resp.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 广告激励视频播放过程监测对象
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanVProgressTrackingEvent {
    /*	播放当前指定毫秒后上报*/
    private Integer millisec;
    /*	上报链接*/
    private List<String> url;
}
