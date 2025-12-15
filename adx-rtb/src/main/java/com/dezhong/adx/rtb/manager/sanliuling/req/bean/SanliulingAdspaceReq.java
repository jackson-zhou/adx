package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import com.google.common.collect.Lists;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;

/**
 * Adspace Object - 广告位对象详述
 * ▼ 2.9 Adspace Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingAdspaceReq {
    /**
     * 广告位id
     * 类型：string
     * 必填：Y
     * 描述：广告位id，唯一标识一个广告位，由多赢提供
     * 示例：5kLFGJ5S3J
     */
    private String adspace_id;

    /**
     * 广告位类型
     * BANNER=1; //横幅广告
     * OPENING=2;//开屏广告
     * INTERSTITIAL =3://半插屏广告
     * NATIVE =4://信息流广告(应用商店的搜索、推荐、洗包场景统一使用此类型)
     * TEXT=5;//文字链广告
     * LOCKSCREEN =6://锁屏广告
     * INCENTIVEVIDEO =8 //激励视频
     * INTERSTITIAL=9//全插屏
     * 类型：int
     * 必填：Y
     * 描述：广告位类型
     */
    private Integer adspace_type;

    /**
     * 广告位宽度
     * 类型：int32
     * 必填：N
     * 描述：广告位宽度，像素单位
     * 示例：320
     */
    private Integer width;

    /**
     * 广告位高度
     * 类型：int32
     * 必填：N
     * 描述：广告位高度，像素单位
     * 示例：50
     */
    private Integer height;

    /**
     * 广告位请求的创意个数
     * 类型：int32
     * 必填：Y
     * 描述：广告位请求的创意个数
     * 示例：1
     */
    private Integer impression_num = 1;

    /**
     * 广告位允许的落地页打开类型
     * 类型：int
     * 必填：Y
     * 描述：广告位允许的落地页打开类型。取值范围：
     * 0(ALL-内开、外开都支持)、1(INNER-内开，由媒体WebView打开)、2(OUTER-外开，由浏览器打开)
     * 默认值：0
     */
    private Integer open_type = 0;

    /**
     * 交互行为类型
     * 类型：list of string
     * 必填：Y
     * 描述：定义广告的交互行为类型。取值范围：
     * 0(ANY-接受任何交互)、1(NO_INTERACTION-不交互)、2(BROWSE-浏览)、3(DOWNLOAD-应用下载)、7(VIDEO-视频广告)、8(DEEPLINK-直达链接)、9(MINI_APP-微信小程序)
     */
    private List<Integer> interaction_type;

    /**
     * 物料字段
     * 类型：list of int
     * 必填：N
     * 描述：对当前广告位所需物料有明确要求时，可以通过该字段指定物料必备字段。可选值：
     * 1(TITLE-推广标题)、2(TEXT-推广摘要)、3(ICON_IMAGE-广告ICON图标)、4(MAIN_IMAGE-广告图片)
     */
    private List<Integer> asset;

    /**
     * 已安装包名列表
     * 类型：list of string
     * 必填：N
     * 描述：流量方可获得的已安装包名列表
     */
    private List<String> installed_pkgs;

    /**
     * 流量方底价
     * 类型：int
     * 必填：N
     * 描述：流量方上传底价，单位为分
     */
    private Integer bid_floor;

    /**
     * 视频相关
     * 类型：VideoObject
     * 必填：N
     * 描述：视频相关
     */
    private SanliulingVideoObjectReq video_object;
}