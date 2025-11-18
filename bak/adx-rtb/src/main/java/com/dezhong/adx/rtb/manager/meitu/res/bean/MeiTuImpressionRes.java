package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/1/9 11:28.
 */
@Data
public class MeiTuImpressionRes {
    /**
     * 广告 id
     */
    private String ad_id;
    /**
     * 广告素材类型，43-单图，44-大图，39-组图，70-视频
     */
    private String ad_type;
    /**
     * 广告推广目的， 1-落地页；2-下载；3-deeplink 备选落地页；4-deeplink 备选下载；0-未知
     */
    private Integer ad_target;
    private MeiTuCreativeRes creative;
    /**
     * 广告价格，单位：分
     */
    private Integer ecpm;

}
