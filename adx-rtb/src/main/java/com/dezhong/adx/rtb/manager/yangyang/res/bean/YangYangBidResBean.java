package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangBidResBean {
    /*	是	广告类型，1：开屏；2：Banner；3：信息流；4：插屏；5：普通视频；6：激励视频*/
    private Integer ad_type;
    /*	是	广告素材类型；1：图文广告；2：纯文字广告；3：HTML广告；4：视频广告*/
    private Integer info_type;
    /*	是	点击跳转地址*/
    private String click_url;
    /*	是	点击深度链接，如果打不开则打开click_url*/
    private String deep_link;
    /*	否	应⽤商店地址，schema格式，例如：mimarket://*/
    private String market_link;
    /*	是	点击广告后的交互行为；1：无交互；2：跳转类；3：直接下载类；4：广点通下载类（需要执行二次请求）；5：广点通浏览类；6：deepLink打开类（如deepLink链接不为空则无论是否该类型都要优先打开deepLink链接）；7：小程序拉起；8：应用商店下载*/
    private Integer action_type;
    /*	否	当放回物料为HTML代码时，该字段存在，媒体需要加载该HTML代码进行广告渲染*/
    private String html;
    /*	否	广告基本信息*/
    private YangYangAdInfoResBean ad_info;
    /*	否	下载应用信息*/
    private YangYangAppResBean app;
    /*	否	图片广告信息*/
    private YangYangImgResBean img;
    /*	否，视频类广告必填	视频广告信息*/
    private YangYangVideoResBean video;
    /*	否，微信小程序广告必填	微信小程序广告信息*/
    private List<YangYangWxMiniResBean> wx_mini;
    /*	否，商务上有约定好才返回	上报要求带上的包信息*/
    private List<YangYangReportAppResBean> report_app;
    /*	是	上报事件链接列表*/
    private YangYangEventsResBean events;
}
