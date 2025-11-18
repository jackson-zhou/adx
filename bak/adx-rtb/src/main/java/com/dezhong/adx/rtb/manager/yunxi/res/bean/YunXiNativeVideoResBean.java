package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiNativeVideoResBean {
    /*  视频地址      http://yunxi.cn/media/v1/0f0.mp4*/
    private String url;
    /*     宽            640*/
    private Integer w;
    /*     高            600*/
    private Integer h;
    /*     视频长度，秒  30*/
    private Integer duration;
}
