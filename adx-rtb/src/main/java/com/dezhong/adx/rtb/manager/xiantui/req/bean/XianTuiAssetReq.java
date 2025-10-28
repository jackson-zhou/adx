package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiAssetReq {
    /**
     * 标识 asset 的唯一 id 通常从 0 开始编号
     */
    private Integer id;
    /**
     * default=0。
     * 若该值被设置为 1，表示该物料元素是必需的。缺失该元素的广告将不予接受
     */
    private Integer required;
    /**
     * 标题元素
     */
    private XianTuiTitleReq title;
    /**
     * 图片元素
     */
    private XianTuiImageReq img;
    /**
     * 其他原生元素
     */
    private XianTuiDataReq data;
    /**
     * 视频元素
     */
    private XianTuiExtVideoReq video;
}
