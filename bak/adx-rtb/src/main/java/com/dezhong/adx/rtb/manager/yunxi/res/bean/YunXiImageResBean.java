package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiImageResBean {
    /*  配图地址  http://yunxi.cn/media/v1/0f0.jpg*/
    private String url;
    /*     宽        640*/
    private Integer w;
    /*     高        100*/
    private Integer h;
}
