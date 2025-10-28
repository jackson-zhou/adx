package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:33.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueImpReq {
    /**
     * 从 1 开始编号，应答中 bid 的 id 对应
     */
    private String id;
    /**
     * 广告位 ID，需要从平台申请
     */
    private String tagid;
    /**
     * 对于 splash , interstitial , banner 广告
     */
    private MeiYueBannerReq banner;
    /**
     * 对于原生广告时必填
     */
    @JSONField(name = "native")
private MeiYueNativeReq nativex;
    /**
     * 对于激励视频广告必填
     */
    private MeiYueVideoReq video;
    /**
     * 竞价广告，底价，单位：分
     */
    private Float bidfloor;
}
