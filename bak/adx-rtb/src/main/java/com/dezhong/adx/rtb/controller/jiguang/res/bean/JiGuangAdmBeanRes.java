package com.dezhong.adx.rtb.controller.jiguang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/6 15:05
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JiGuangAdmBeanRes {
    /**
     * 此前已在联盟创建的广告主ID，小于128字节
     */
    private String advertiser_id;
    /**
     * 创意ID，小于128字节
     * 免审广告的创意ID可填写Dsp侧的创意ID，Dsp需保证其唯一性
     */
    private String creative_id;
    /**
     * 推广目的，枚举值参见附录2推广目的
     */
    private Integer promotion_type;
    /**
     * 广告样式，枚举值参见附录2广告样式
     */
    private Integer creative_style;
    /**
     * 小图，小于1024字节
     */
    private String small_icon;
    /**
     * 大图，小于1024字节
     */
    private String large_icon;
    /**
     * 创意标题，小于40字节
     */
    private String title;
    /**
     * 创意内容，小于90字节
     */
    private String desc;
    /**
     * 应用名称，小于30字节
     */
    private String app_name;
    /**
     * 产品包名，小于512字节
     * 推广目的为1、7时不填，其他必填
     * 示例：com.jiguang.union.app.demo
     */
    private String app_pkg_name;
    /**
     * 微信小程序id，小于128字节
     * 推广目的为2时必填
     */
    private String weixin_miniprogram_origin_id;
    /**
     * 微信小程序类型，推广目的为2时必填，枚举值参见附录2微信小程序类型
     */
    private Integer weixin_miniprogram_type;
    /**
     * 小程序链接地址，小于512字节
     * 推广目的为2时必填，微信小程序推广时指小程序path
     */
    private String weixin_miniprogram_path;
    /**
     * 链接地址(Android)，小于1024字节
     * 推广目的为3、4、6、9时必填
     */
    private String android_link_url;
    /**
     * 备用链接地址(Android)，小于1024字节
     * 推广目的为3、4、6、9时必填
     */
    private String android_backup_link_url;
    /**
     * 链接地址(iOS)，小于1024字节
     * 推广目的为2、3、6时必填
     */
    private String ios_link_url;
    /**
     * IOS链接跳转失败备用，小于1024字节
     * 推广目的为2、3、6时必填
     */
    private String ios_backup_link_url;
    /**
     * H5链接，小于1024字节
     * 推广目的为1时必填
     */
    private String h5_link_url;
    /**
     * 下载地址，小于1024字节
     * 推广目的为8时必填，不支持302，且不支持是h5中间页下载，应是一个直接下载安装包的链接
     */
    private String download_link_url;
    /**
     * IOS下载的app_id，小于128字节，推广目的为7时必填
     */
    private String app_id;
    /**
     * 广告曝光监测链接，最多支持2个
     */
    private List<String> exposure_monitor_url;
    /**
     * 广告点击监测链接，最多支持2个
     */
    private List<String> click_monitor_url;

}
