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
public class XianTuiBannerReq {
    /**
     * 广告位宽若该值被设置，广告物料宽度必须等
     * 于该值
     */
    private Integer w;
    /**
     *广告位高若该值被设置，广告物料高度必须等
     * 于该值
     */
    private Integer h;
    /**
     * 允许的最大宽度
     */
    private Integer wmax;
    /**
     * 允许的最大高度
     */
    private Integer hmax;
    /**
     * 允许的最小宽度
     */
    private Integer hmin;
    /**
     * 允许的最小高度
     */
    private Integer wmin;
    /**
     * 广告位类型参考 X.5 Slot Type
     */
    private Integer slottype;
    /**
     * 支持的内容类型。主流的 mime 包括： image/jpg image/gif image/png image/bmp
     * application/x-shockwave-flash
     * 若为空，表示接受所有类型
     */
    private List<String> mimes;
}
