package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Banner {
    // @formatter:off
    /** 展示的宽度，以像素为单位，如果没有指定`wmin`以及`wmax`, 这个值指的就是需要的展示宽度，否则指的是一个期望宽度 */
    private Integer w;
    /** 展示的高度，以像素为党委，如果没有指定`hmin`以及`hmax`, 这个值指的就是需要的展示高度， 否则指的是一个期望高度 */
    private Integer h;
    /** 广告位最大宽度 */
    private Integer wmax;
    /** 广告位最大高度 */
    private Integer wmin;
    /** 广告位最小的宽度 */
    private Integer hmax;
    /** 广告位最小的高度 */
    private Integer hmin;
    /** 广告位图片数量 */
    private Integer iamount;
    /** 支持的内容mime-type. 常用的mime-type包括application/x-shockwave-flash, image/jpg以及 image/gif. */
    private List<String> mimes;
    // @formatter:on
}
