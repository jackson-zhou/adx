package com.dezhong.adx.rtb.manager.tuia.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiABidResBean {
    /*Y		广告主 ID：(流量平台广告主送审返回的 ID),白名单广告主创意无须推送审核即可投放，要享有白单权限时此字段必须填写*/
    private String ader_id;
    /*Y		创意 ID：(流量平台创意送审返回的 ID)非白名单广告主必填，白名单广告主非必填，只要填写了平台就会进行审核验证。*/
    private String cid;
    /*Y		分/CPM 计，低于底价的将竞价失败*/
    private Integer price;
    /*Y		必填 ， JSON String（详细请参考附录 6 模板定义）。*/
    private String adm;
    /*Y		到达页地址。*/
    private String durl;
    /*Y		落页类型：1:网页类型（默认）2:应用下载类型*/
    private Integer adck;
    /*Y		创意类型(1:图片、2:视频)*/
    private Integer ad_type;
    /*	N		应用唤起地址：(当媒体支持应用唤起时此字段才有效，唤起失败时调用 durl)*/
    private String deep_link;
    /*	N		微信小程序原始 id，(支持微信小程序唤起时此字段才有效，该字段有值时同跳转至小程序，跳失败时调用 durl)。*/
    private String wx_username;
    /*	N		拉起小程序页面的可带参路径，不填默认拉起小程序首页，对于小游戏，可以只传入 query 部分来实现传参效果，如：传入"?foo=bar"*/
    private String wx_path;
    /*Y		曝光监测地址，支持价格宏替换*/
    private List<String> nurl;
    /*	N		点击监测异步上报地址*/
    private List<String> curl;
    /*	N		尝试唤起上报*/
    private List<String> dpstart;
    /*N	唤起成功上报*/
    private List<String> dpsucc;
    /*N	唤起失败上报*/
    private List<String> dpfail;
    /*N	开始下载上报*/
    private List<String> dn_start;
    /*N	下载成功上报*/
    private List<String> dn_succ;
    /*N	安装开始上报*/
    private List<String> dn_inst_start;
    /*N	安装成功上报*/
    private List<String> dn_inst_succ;
    /*N	下载激活上报*/
    private List<String> dn_active;
    /*N	PMP 售卖方式必须带上,并且必须跟广告请求所带相等*/
    private String dealid;
    /*N	原生广告必填（Request 请求中对应的模板 ID 之一）*/
    private String templateid;
    /*N	AppStore 应用市的应用 ID*/
    private String appstore_id;
    /*N	安卓:应用包名、ios 设备:使用 bundle id (下载类广告填写)*/
    private String package_name;
    /*N	应用名如：“锤子便签”； (下载类广告填写)*/
    private String app_name;
    /*N	应用版本号：(下载类广告填写)*/
    private String app_version;
    /*N	应用 ICON：(下载类广告填写)*/
    private String app_icon;
    /*N	应用介绍(下载类广告填写)*/
    private String app_intro;
    /*N	当前版本特征(下载类广告填写)*/
    private String app_feature;
    /*N	包体大小，单位:KB(下载类广告填写)*/
    private String app_size;
    /*N	隐私权限（获取定位 允许应用通过网络或卫星对设备进行定位；获取手机信息允许应用获取手机号、IMEI、IMSI …）格式:大标题:介绍;大标题:介绍示例: 获取定位:允许应用通过网络或卫星对设备进行定位;获取手机信息:允许应用获取手机号、IMEI、IMSI;…(下载类广告填写)*/
    private String app_privacy;
    /*N	隐私协议，外网可访问链接(下载类广告填写)*/
    private String privacy_agreement;
    /*N	开发者(下载类广告填写)*/
    private String developer;
    /*N	付费类型（1：该应用是免费版，不包含任何付费内容；2：该应用是试用版，付费后才能使用完整功能；3：该应用包含付费内容，如表情、道具、电子书等虚拟物品；4：该应用是试用版，付费后才能使用完整功能；同事包含付费内容，如表情、道具、电子书等虚拟物品）(下载类广告填写)*/
    private String payment_types;
    /*N	拓展字段*/
    private String ext;
}
