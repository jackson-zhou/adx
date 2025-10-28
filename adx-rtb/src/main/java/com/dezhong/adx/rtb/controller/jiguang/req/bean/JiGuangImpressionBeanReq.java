package com.dezhong.adx.rtb.controller.jiguang.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/6 14:57
 */
@Data
public class JiGuangImpressionBeanReq {
    /**
     * impression同一个request内唯一
     */
    private String id;
    /**
     * 广告位id
     */
    private String ad_slot_id;
    /**
     * 单位(分/cpm)，币种人民币
     */
    private Integer bid_floor;
    /**
     * 支持的广告推广类型，参见附录2推广目的
     */
    private List<Integer> support_ad_type;
    /**
     * 支持的广告样式，参见附录2广告样式
     */
    private List<Integer> support_ad_style;
    /**
     * 允许可投放广告主白名单
     */
    private List<String> white_advertiser;
    /**
     * 禁止投放的广告主黑名单
     */
    private List<String> black_advertiser;
    /**
     * 限制的竞品应用包名列表
     */
    private List<String> block_app_pkg;
    /**
     * 禁止投放的广告行业列表
     */
    private List<String> block_sub_category;
    /**
     * 屏蔽的广告敏感词汇列表
     */
    private List<String> block_key_word;
    /**
     * 广告数量最大值，一个广告位可以返回多个创意
     */
    private Integer ad_num;
}
