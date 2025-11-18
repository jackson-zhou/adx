package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/30 11:23
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuangDianTongPosBeanReq {
    /**
     * 广告位ID。
     */
    private Long id;
    /**
     * 广告位宽。该参数在联盟后台用来选取合适尺寸的广告，不要求与用户设备上真实的广告位宽严格一致。
     */
    private Integer width;
    /**
     * 广告位高。该参数在联盟后台用来选取合适尺寸的广告，不要求与用户设备上真实的广告位高严格一致。
     */
    private Integer height;
    /**
     * 请求广告数量。
     */
    private Integer ad_count;
    /**
     * 最近曝光过的广告。联盟后台会过滤掉这些广告，不填写或填写错误可能导致短时间内多次请求返回的广告重复。
     */
    private String last_ad_ids;
    /**
     * 是否请求应用直达广告。当该字段填1且该媒体已开通应用直达权限时，联盟后台可能返回应用直达广告，回包字段见customized_invoke_url；
     * 其它情况下（该字段未填或填其他值或未开通应用直达权限），联盟后台只返回非应用直达广告。
     */
    private Integer deep_link_version;
    /**
     * 视频广告最大播放时长,单位为秒。
     */
    private Integer max_duration;
}
