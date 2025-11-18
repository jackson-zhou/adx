package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiAAssetsExtVideo {
    /*N	支持的素材文件格式,通常包括（mp4、mp3、flv…）*/
    private List<String> mimes;
    /*N	音视频素材宽限制(音频一般为0)*/
    private Integer w;
    /*N	音视频素材高限制(音频一般为0)*/
    private Integer h;
    /*N	音视频广告最小时长*/
    private Integer minduration;
    /*N	音视频广告最大时长*/
    private Integer maxduration;

}
