package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddImpReq {
    /**
     * 该 imp 的曝光 id
     */
    private String id;
    /**
     * 广告位标识 id，由拼多多分配
     */
    private String tagid;
    /**
     * 底价，单位：分人民币/千次曝光
     */
    private Integer bidfloor;
    /**
     * template 对象列表；表示流量方可以支持的模板类型
     */
    private List<PddTemplateReq> templates;
    /**
     * 广告类型 附录 6.6
     */
    private List<Integer> content_type;
    /**
     * 关键词，搜索广告必选
     */
    private String keyword;
    /**
     * 预定的资源 id，预留 PMP 业务使用
     */
    private String dealid;
    /**
     * 是否支持 deeplink，默认 true
     */
    private Boolean support_deeplink;
    /**
     * 广告位高；像素
     */
    private Integer h;
    /**
     * 广告位宽；像素
     */
    private Integer w;
    /**
     * 广告行业黑名单 附录 6.1
     */
    private List<String> bcat;
    /**
     * 广告行业白名单 附录 6.1
     */
    private List<String> wcat;
    /**
     * 扩展信息.json 字符串，媒体广告平台和拼多多约定
     */
    private String ext;
}
