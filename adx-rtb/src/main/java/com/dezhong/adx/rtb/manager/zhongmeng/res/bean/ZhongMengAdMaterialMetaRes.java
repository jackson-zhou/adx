package com.dezhong.adx.rtb.manager.zhongmeng.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/11/27 16:56.
 */
@Data
public class ZhongMengAdMaterialMetaRes {
    /**
     * 创意类型:
     * 0:无创意类型
     * 1:纯文字广告
     * 2:纯图片广告
     * 3:图文广告
     * 4:视频广告
     */
    private Integer creativeType;
    /**
     * 交互类型:
     * 0:无动作,纯展示
     * 1:使用浏览器打开网页
     * 2:下载应用
     * 6:根据deeplink打开应用
     * 100:未知
     */
    private Integer interactionType;
    /**
     * 广告落地页
     */
    private String landingUrl;
    /**
     * deeplink地址,用户点击广告时候,如果用户设备安装有支持deeplink的app,则
     * 通过此链接跳转到广告主app指定页面
     */
    private String dpUrl;
    /**
     * 图片数组
     */
    private List<String> imageSrcs;
    /**
     * 图标数组
     */
    private List<String> iconSrcs;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告摘要
     */
    private String summary;
    /**
     * 广告文本内容
     */
    private String desc;
    /**
     * html文本网页内容,视频播放完成后显
     * 示的endCardHtml页面
     */
    private String endHtml;
    /**
     * 视频创意的资源地址
     */
    private String videoUrl;
    /**
     * 视频创意的时长(单位秒)
     */
    private Integer videoDuration;
    /**
     * 图片素材的宽度/视频素材截图的宽度
     */
    private Integer materialWidth;
    /**
     * 图片素材的宽度/视频素材截图的高度
     */
    private Integer materialHeight;
    /**
     * 创意/视频 大小
     */
    private Integer materialSize;
    /**
     * 下载应用的名称
     */
    private String appName;
    /**
     * 下载应用的主包名
     */
    private String packageName;
    /**
     * 下载类广告获取下载地址的模式 0:直接返回 1:特定获取模式,详见点击跳转
     * 下载说明
     */
    private Integer targetUrlMode;
    /**
     * 元数据数量
     */
    private Integer totalNum;
    /**
     * 当前元数据对象所处索引值
     */
    private Integer index;
}
