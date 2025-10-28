package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/7 11:53.
 */
@Data
public class FanWeiImpReq {
    /**
     * 曝光id
     */
    private Integer id;
    /**
     * 广告位id, 为避免媒体间重复使用source_slot形式
     */
    private String slot_id;
    /**
     * 广告位类型，见2.1.1.4定义
     */
    private Integer slot_type;
    /**
     * 底价，单位分
     */
    private Double bid_floor;
    /**
     * 主素材允许的类型列表，见2.1.1.4定义
     */
    private List<Integer> mr_type;
    /**
     * 此展现机会支持的尺寸列表,原生素材具体的尺寸定义见native对象
     */
    private List<String> mr_size;
    /**
     * mr_type为原生的时候描述原生素材的要求.
     */
    @JSONField(name = "native")
    private FanWeiNativeReq nativex;
    /**
     * deal交易信息，见Deal对象
     */
    private List<FanWeiDealReq> deal;
    /**
     * 支持video素材时，最小时长
     */
    private Integer video_min;
    /**
     * 支持video素材时，最大时长
     */
    private Integer video_max;
    /**
     * 点击动作，见2.1.1.4定义, 此字段待废弃, 使用support_action字段代替
     */
    private Integer click_action;
    /**
     * 点击动作，见2.1.1.4定义
     */
    private List<Integer> support_action;
}
