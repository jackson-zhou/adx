package com.dezhong.adx.rtb.manager.yueke.req.bean;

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
public class YueKeVideoReqBean {
    /*Y    广告位视频所要求的宽度: 单位:像素 px*/
    private Integer w;
    /*Y    广告位视频所要求的高度: 单位:像素 px*/
    private Integer h;
    /*N    视频类型，选项:(1:原生视频，2:激励视频) 默认:1*/
    private Integer type;
    /*Y    视频播放的最小时长: 单位:秒         */
    private Integer minduration;
    /*N    视频播放的最大时长: 单位:秒         */
    private Integer maxduration;
    /*N    视频在流量售卖位中的位置，选项:(0:前贴，1:中贴，2:后贴)      */
    private Integer startdelay;
    /*N    视频在广告位中的展示方式，选项:(1:视频流中展示，2:视频内容上悬浮展示) */
    private Integer linearity;
    /*N    流量售卖位在设备屏幕上显示的位置编号，默认: 0 */
    private Integer pos;
    /*N    默认: video/mp4      */
    private List<String> mimes;
}
