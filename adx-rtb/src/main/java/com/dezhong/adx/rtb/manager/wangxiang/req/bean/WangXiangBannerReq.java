package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/12/28 16:20.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangBannerReq {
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
     * 如：image/jpeg, image/png,image/gif,application/x-shockwave-flash.等
     */
    private List<String> mimes;
    /**
     * 见OpenRTB附录5.2
     */
    private Integer btype;
    /**
     * 见OpenRTB附录5.3
     */
    private Integer battr;
    /**
     * 扩展字段
     */
    private Object ext;
}
