package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 11:25.
 */
@Data
public class FanWeiTemplateReq {
    /**
     * 原生内容模版ID，定义见2.1.1.4
     */
    private Integer id;
    /**
     * 尺寸宽，均指主元素尺寸，当模版只需要指定样式，不限制尺寸时， 此字段不提供， 尺寸参考mr_size.
     */
    private Integer width;
    /**
     * 尺寸高，均指主元素尺寸，当模版只需要指定样式，不限制尺寸时， 此字段不提供， 尺寸参考mr_size.
     */
    private Integer height;
    /**
     * 副元素尺寸宽
     */
    private Integer sub_w;
    /**
     * 副元素尺寸高
     */
    private Integer sub_h;
}
