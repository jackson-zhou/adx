package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiBidResBean {

    /** 竞价编号	每一 IMP 在广告平台内执行广告实时竞价的编号信息，该字段由 "懂球帝联盟" 广告平台自动生成 */
    private String id;
    /** 曝光编号	本次广告竞价执行“流量采买编号规范编号”，该字段与 BidRequest 中的Imp 编号一一对应 */
    private String impId;
    /** 订单编号	如果此次竞价为“私有交易”，则该编号对应着  "私有交易"模式下的订单编号信息 */
    private String dealId;
    /** 创意编号	广告创意编号，“ADX”交易系统，可根据该自动做物料的审核流程认证 */
    private String crId;
    /** 计划编号	参与本次广告实时竞价的广告投递计划编号 */
    private String cid;
    /** 广告编号	参与本次广告实时竞价并取得赢价的广告主在 "懂球帝联盟" 广告交易平台中的编号标识 */
    private String adId;
    /** 域名信息	参与本次广告实时竞价并取得赢价的广告点击目标地址的主域名信息 */
    private List<String> domains;
    /** 创意类别	参与本次广告实时竞价并赢得的广告创意编号信息 */
    private List<String> cat;
    /** 竞价价格	参与本次广告实时竞价请求的参价底价信息，单位：分 */
    private Integer price;
    /** 常规赢价通知	当本次竞价为 "公开交易"时，赢价通知链接，该链接可能需要进行宏替换，请媒体留意 */
    private String nUrl;
    /** 特定赢价通知	当本次竞价为 "私有交易"时，赢价通知链接，该链接可能需要进行宏替换，请媒体留意 */
    private String bUrl;
    /** 常规败价通知	当本次竞价为 "公开交易"时，败价通知链接，该链接可能需要进行宏替换，请媒体留意 */
    private String lUrl;
    /** 点击目标地址	点击广告时所要跳转到的指定目标链接地址，该链接地址存在宏替换，务必先行替换在做跳转操作 */
    private String target;
    /** 点击深度链接	点击广告时，如果本字段存在，则先行打开本深度链接地址，如果打开失败，则执行跳转目标地址 */
    private String deepLink;
    /** 广告交互类型	点击广告后的交互行为，1 :跳转类，2 :下载类 */
    private Integer actionType;
    /** 广告来源编号	如果 actionType=2 并且 demand=GDT 时，需要执行二次请求 详见帮助 */
    private String demand;
    /** 应用下载标识	应用包名，根据包名可以进行“安装组播监测”及“代码打开指定应用” */
    private String bundle;
    /** 广告渲染代码	当返回物料为 HTML 代码时，该字段会存在，媒体需要加载该 HTML 代码进行广告渲染 */
    private String adm;
    /** 下载应用信息	广告位下载类时，点击链接下载时的应用信息，其中包括“应用名称”，“应用包名”及“图标信息”等 */
    private DongQiuDiAppResBean app;
    /** 图片广告信息	图片物料，当流量售卖位为 "开屏" , "插屏" , "横幅" 或 "焦点图" 样式时，从该字段读取物料并渲染 */
    private DongQiuDiBannerResBean banner;
    /** 视频广告信息	视频物料，当流量售卖位为 "激励视频" 时，从该字段读取物料并执行广告渲染 */
    private DongQiuDiVideResBean video;
    /** 原生广告信息	原生物料，当流量售卖位为 "原生广告" 和 "视频信息流"时，从该字段读取物料并执行广告渲染 */
    @JSONField(name = "native")
    private DongQiuDiNativeResBean nativex;
    /** 插件广告信息	插件物料，当内嵌第三方 SDK 业务场景时，从该字段获取调度三方 SDK 所需的配置参数，仅供移动 SDK 使用 */
    private DongQiuDiPluginResBean plugin;
    /** 脚本代码片段	脚本物料，当内嵌第三方 SDK 业务场景时，从该字段获取调度三方 SDK 所需的配置参数，仅供 JSSDK 使用 */
    private DongQiuDiScriptResBean scripts;
    /** 上报事件监控	上报监控，根据广告生命周期事件类型，针对响应的上报地址执行上报操作，全部为 GET 请求 */
    private DongQiuDiEventResBean events;

}
