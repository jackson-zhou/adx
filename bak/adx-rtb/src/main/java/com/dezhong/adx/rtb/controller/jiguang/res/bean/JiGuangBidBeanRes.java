package com.dezhong.adx.rtb.controller.jiguang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/6/6 15:09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JiGuangBidBeanRes {
    /**
     * 对应请求中impression的id
     */
    private String impression_id;
    /**
     * dsp侧上传创意时的创意id
     */
    private String creative_id;
    /**
     * 出价，单位分/CPM，币种人民币
     */
    private Integer price;
    /**
     * dsp生成的动态数据，用于__JG_TRACK_ID__宏替换
     */
    private String ext_param;
    /**
     * dsp此次竞价的唯一标识id，用于记录跟踪
     */
    private String bid_id;
    /**
     * 物料信息，免审情况下必填
     */
    private JiGuangAdmBeanRes adm;
}
