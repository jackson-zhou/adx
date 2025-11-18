package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAVideoReqBean {
    /*Y		支持的广告播放格式,通常包括 mp4,flv*/
    private List<String> mimes;
    /*N		视频广告最小时长*/
    private Integer minduration;
    /*N		视频广告最大时长*/
    private Integer maxduration;
    /*N		广告位宽*/
    private Integer w;
    /*N		广告位高*/
    private Integer h;

}
