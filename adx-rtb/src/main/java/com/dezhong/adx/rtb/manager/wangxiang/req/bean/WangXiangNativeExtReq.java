package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/12/28 15:20.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangNativeExtReq {
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度
     */
    private Integer h;
    /**
     * 广告位所在位置，0-未知，1- Header，2- Footer，3- Sidebar，4- Full Screen
     */
    private Integer pos;
    /**
     * 如：
     * image/jpeg
     * image/png
     * image/gif
     * application/x-shockwave-flash
     * video/mp4
     * video/3gpp
     * video/x-msvideo
     * video/x-flv
     */
    private List<String> mimes;
    /**
     * 如果大于0支持标题，并为标题的长度
     */
    private Integer title_len;
    /**
     * 如果大于0支持描述，并为描述的长度
     */
    private Integer description_len;
    /**
     * 支持图片数据量
     */
    private Integer img;
    /**
     * 图标宽度，0表示不需要icon
     */
    private Integer icon_w;
    /**
     * 图标高度，0表示不需要icon
     */
    private Integer icon_h;
}
