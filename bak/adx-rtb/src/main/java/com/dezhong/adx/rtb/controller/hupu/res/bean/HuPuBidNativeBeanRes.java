package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuBidNativeBeanRes {

    private String crid;
    /** 信息流素材Title信息（仅适用于先投后审和免审的情况） */
    private String title;
    /** 信息流图片素材信息（仅适用于先投后审和免审的情况） */
    private HuPuImageBeanRes image;
    /** 视频流素材信息（仅适用于先投后审和免审的情况） */
    private HuPuVideoBeanRes video;
    /** 信息流素材品牌信息（仅适用于先投后审和免审的情况） */
    private String brand;
    /** lp,dp等落地页的跳转链接 */
    private HuPuLinkBeanRes link;

}
