package com.dezhong.adx.rtb.manager.yueke.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeBidResBean {
    /*Y    竞价编号，智友针对每个 IMP 自动生成一个唯一编号*/
    private String id;
    /*Y    曝光编号，该字段与 BidRequest 中的 Imp 编号一一对应*/
    private String impid;
    /*N    私有交易编号，则该编号对应着 "私有交易" 模式下的订单编号信息*/
    private String dealid;
    /*N    广告创意编号*/
    private String crid;
    /*N    广告投递计划编号*/
    private String cid;
    /*N    广告编号*/
    private String adid;
    /*N    广告主域名集合*/
    private List<String> adomain;
    /*N    广告创意类别信息*/
    private List<String> cat;
    /*Y    `竞价出价，单位:分 竞价请求时必填 `*/
    private Float price;
    /*N    “公开交易”赢价通知链接，该链接可能需要进行宏替换*/
    private String nurl;
    /*N    "私有交易”赢价通知链接，该链接可能需要进行宏替换*/
    private String burl;
    /*N    "公开交易"时，竞价失败通知链接，该链接可能需要进行宏替换*/
    private String lurl;
    /*Y    点击目标地址，该链接地址存在宏替换，广告点击逻辑处理*/
    private String target;
    /*N    `深度链接地址，详见:广告点击逻辑处理 `*/
    private String deepLink ;
    /*Y    点击广告后的交互类型，1 :跳转类，2 :下载类*/
    private String actionType;
    /*N    如果 actionType=2 并且 demand=GDT 时，需要执行二次请求下载*/
    private String demand;
    /*N    应用包名*/
    private String bundle;
    /*N    当返回物料为 javax.swing.text.html.HTML 代码时存在，媒体需要加载该 HTML 代码进行广告渲染*/
    private String adm;
    /*N    `广告位下载类时，点击链接下载时的应用信息 `*/
    private YueKeAppResBean app;
    /*N    如果不为空优先处理小程序吊起，点击查看微信小程序官方文档*/
    private YueKeWechatResBean wechat;
    /*Y    图片物料，广告位为 "开屏" , "插屏" , "横幅" 或 "焦点图" 样式时必填*/
    private YueKeBannerResBean banner;
    /*Y    视频物料，广告位为 "激励视频" 时必填*/
    private YueKeVideoResBean video;
    /*Y    原生物料，广告位为 "原生广告" 和 "视频信息流"时必传*/
    @JSONField(name = "native")
    private YueKeNativeResBean nativeObj;
    /*Y    上报监控地址，全部为 GET 请求，宏替换相关*/
    private YueKeEventsResBean events;
}
