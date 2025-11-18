package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiAdResBean {
    /*   请求标识                                                      ds4w903g429*/
    private String reqid;
    /*   广告(位)类型                                                  301，参考附录4.5
    100:wap横幅 101:wap插屏 102:wap信息流 103:wap视频
    200:PC横幅 203:PC弹屏 204:PC右下角 206:PC视频
    301:APP横幅 302:APP插屏 303:APP开屏 304:APP信息流 305:APP视频*/
    private Integer ast;
    /*   广告投放效果类型(app 无作用) PC、Wap端都用到                  0*/
    private Integer ad_show_type;
    /*   定位方式(app 无作用) PC、Wap端都用到                          0*/
    private Integer pos;
    /*   广告来源类型                                                  1，参考附录4.6
    1:直客 2:第三方(PC、Wap 用到)*/
    private Integer ad_s;
    /*   是否为轮播广告                                                false*/
    private Boolean is_carousel;
    /*  图片广告时，图片的URL地址                                     ["http://yunxi.cn/media/v1/0f0.jpg"]*/
    private List<String> imgs;
    /*  广告落地页,跳转落地页，通常是网页或者APP下载链接。            ["http://yunxi.cn/ra.html"]*/
    private List<String> lp;
    /*   Html片段                                                      `<div class='testad'></div>`*/
    private String html;
    /*  点击监播地址                                                  [“url1”, “url2”]*/
    private List<String> hit;
    /*  曝光监播地址                                                  [“url1”, “url2”]*/
    private List<String> imp;
    /*   广告宽度，单位为像                                            640*/
    private Integer w;
    /*   广告高度，单位为像                                            270*/
    private Integer h;
    /*   点击广告的交互行为；1：跳转 2：直接下载 3：广点通下载 (act=1时需要判断deeplink以及wx_username是否为空，空则用lp落地页地址跳转。该次请求除了200状态码以外，还有可能返回302状态码，所以必须支持处理302跳转)  1*/
    private Integer act;
    /*  追踪下载效果，当应用开始下载时访问该数组的全部url，空则不处理  [“url1”, “url2”]*/
    private List<String> surl;
    /*  追踪下载效果，当应用下载完成时访问该数组的全部url，空则不处理  [“url1”, “url2”]*/
    private List<String> furl;
    /*  追踪下载效果，当应用开始安装时访问该数组的全部url，空则不处理  [“url1”, “url2”]*/
    private List<String> burl;
    /*  追踪下载效果，当应用安装完成时访问该数组的全部url，空则不处理  [“url1”, “url2”]*/
    private List<String> iurl;
    /*  追踪下载效果，当应用打开时访问该数组的全部url，空则不处理     [“url1”, “url2”]*/
    private List<String> ourl;
    /*  信息流广告内容，当信息流广告是使用这里边的字段，参考3.2.1.2 Native定义  -*/
    @JSONField(name = "native")
    private YunXiNativeResBean nativeObj;
    /*  点击广告时，如果本字段存在，则先行打开本深度链接地址，如果打开失败，则执行跳转目标地址  ["http://yunxi.cn/ra.html"]*/
    private List<String> deeplink;
    /*  deeplink成功监测地址，空则不处理                              [“url1”, “url2”]*/
    private List<String> dpsurl;
    /*  deeplink失败监测地址，空则不处理                              [“url1”, “url2”]*/
    private List<String> dpfurl;
    /*   视频，参考3.2.1.5 video定义                                   -*/
    private List<YunXiVideoReqBean> video;
    /*   微信小程序原始id，(支持微信小程序唤起时此字段才有效，该字段有值时需跳转至小程序，跳失败时调用lp)。  -*/
    private String wx_appid;
    /*   微信小程序名字                                                -*/
    private String wx_name;
    /*   拉起小程序页面的可带参路径，不填默认拉起小程序首页，对于小游戏，可以只传入query部分，来实现传参效果，如：传入 "?foo=bar"  -*/
    private String wx_path;
    /*   广告价格 单位：分                                             -*/
    private Integer price;
}
