package com.dezhong.adx.rtb.manager.senle.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Data
public class SenLeAdResBean {
    /*选填 	html 样式广告，需要使用 webview 进行渲染， admt=4 时返回*/
    private String adm;
    /*选填 	广告图标地址*/
    private String icon;
    /*选填 	广告图片素材地址*/
    private String imgurl;
    /*选填 	广告图片素材地址(三图信息流素材地址, 若存在, 优先展示)*/
    private List<String>  imgs;
    /*选填 	广告点击着陆页地址*/
    private String curl;
    /*选填 	deeplink 地址，当请求支持 universal link 时，则可能会返回相应的universal link。媒体端须有机制识别 universal link 和dp，不支持则使用clickurl 正常跳转。*/
    private String dplink;
    /*选填 	广告标题，原生信息流广告返回*/
    private String title;
    /*选填 	广告描述，原生信息流广告返回*/
    private String text;
    /*选填 	曝光上报数组，不为空则遍历逐一上报*/
    private List<String> imps;
    /*选填 	点击上报数组，不为空则遍历逐一上报*/
    private List<String> clicks;
    /*选填 	下载应用名称，仅下载类广告可能存在*/
    private String aname;
    /*选填 	下载应用的包名，仅下载类广告可能存在*/
    private String adpkg;
    /*选填 	开始下载上报数组，不为空则应用开始下载时遍历逐一上报，仅下载类广告可 能存在*/
    private List<String> durls;
    /*选填 	下载完成上报数组，不为空则应用下载完成时遍历逐一上报，仅下载类广告可 能存在*/
    private List<String> ddurls;
    /*选填 	开始安装上报数组，不为空则应用开始安装时遍历逐一上报，仅下载类广告可 能存在*/
    private List<String> iurls;
    /*选填 	安装完成上报数组，不为空则应用安装完成时遍历逐一上报，仅下载类广告可能存在*/
    private List<String> idurls;
    /*选填 	应用启动(激活)上报数组，不为空则下载应用启动(激活)时遍历逐一上报，仅下载类广告可能存在*/
    private List<String> surls;
    /*选填 	deeplink 成功打开上报，不为空则 deeplink 吊起成功时遍历逐一上报*/
    private List<String> dpurls;
    /*选填 	点击交互类型，0:未知 1:跳转 2:应用下载 3:deeplink 4: 广点通下载*/
    private Integer adct;
    /*选填 	广告素材类型，1:视频 2:图片(横幅、插/开屏) 3:信息流 4:HTML*/
    private Integer admt;
    /*选填	有视频广告填充时候返回视频广告 VIDEO 对象(admt=1)*/
    private SenLeVideoResBean video;
    /*选填 	广告竞标价格，单位为分/千次展现(RMB)*/
    private Integer price;

}
