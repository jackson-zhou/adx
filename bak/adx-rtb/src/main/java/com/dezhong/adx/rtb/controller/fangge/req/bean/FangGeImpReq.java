package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/13 17:44.
 */
@Data
public class FangGeImpReq {
    /**
     * 曝光id
     */
    private String id;
    /**
     * 底价，单位分
     */
    private Integer bid_floor;
    /**
     * ⼴告位id
     */
    private String slot_id;
    /**
     * ⼴告位类型，0 未知; 1 视频贴⽚; 5 横幅;6 开屏; 7 插屏; 8 信息流;12 激励视频
     */
    private Integer slot_type;
    /**
     * 此展现机会⽀持的尺⼨列表,原⽣素材具体的尺⼨定义⻅native 对象
     */
    private List<FangGeSizeReq> size;
    /**
     * deal交易信息，⻅Deal对象
     */
    private List<FangGeDealReq> deal;
    /**
     * ⽀持video素材时，最⼩时⻓
     */
    private Integer minduration;
    /**
     * ⽀持video素材时，最⼤时⻓
     */
    private Integer maxduration;
    /**
     * ⽀持的模板列表
     */
    private List<Integer> template_id;
    /**
     * ⽀持的交互类型，0 h5;1 下载;2 deeplink ;3 ⼩程序
     */
    private List<Integer> support_action;
}
