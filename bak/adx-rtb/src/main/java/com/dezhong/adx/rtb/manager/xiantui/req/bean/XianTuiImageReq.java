package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiImageReq {
    /**
     * 图片元素的类型
     * 1–Icon
     * 2–Logo
     * –Main
     */
    private Integer type;
    /**
     * 图片宽
     */
    private Integer w;
    /**
     * 可接受的最小图片宽度
     */
    private Integer wmin;
    /**
     * 图片高
     */
    private Integer h;
    /**
     * 可接受的最小图片高度
     */
    private Integer hmin;
    /**
     * 可接受的内容类型。image/jpg image/gif image/png image/bmp
     * application/x-shockwave-flash
     * 若为空，表示可接受所有类型
     */
    private List<String> mimes;
}
