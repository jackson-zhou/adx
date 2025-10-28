package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/23 12:22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouImpInfoBeanReq {
    /**
     * 广告位 id，由快手平台分配
     */
    private Long posId;
    /**
     * 该广告位请求的广告数，选填，默认为 1，信息流场景最大支持一次请求5 条广告。
     */
    private Integer adNum;
    /**
     * 广告位触发行为，1 上滑 2 下滑 3 左滑 4 右滑
     */
    private Integer action;
    /**
     * 广告位宽度
     */
    private Integer width;
    /**
     * 广告位高度
     */
    private Integer height;
    /**
     * 1.0.11 版本起必填，需要与平台创建广告位时选择的类型一致。    1：信息流、2：激励视频、3：全屏视频、6：draw 视频
     */
    private Integer adStyle;
    /**
     * cpm 底价, 单位:分/千次展现, 0 为不
     * 限制
     */
    private Integer cpmBidFloor;
}
