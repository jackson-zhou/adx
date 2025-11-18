package com.dezhong.adx.rtb.manager.xzwx.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.xzwx.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/10/16 12:23.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxReq extends BasicBidRequest {
    /**
     * 媒体请求 id
     */
    private String request_id;
    /**
     * API 版本信息，当
     *
     * 前版本 1.0
     */
    private String version;
    /**
     * 1:Android 2:iOS 3:其它
     */
    private Integer os;
    /**
     * 广告位 ID
     */
    private String ad_space_id;
    /**
     * 广告位类型1 横幅广告
     * 2开屏广告
     *
     * 3插屏广告
     *
     * 4信息流广告
     *
     * 5文字链广告
     *
     * 6激励视频
     *
     * 全屏视频
     */
    private Integer ad_space_type;
    /**
     * 广告位位置0 未知
     * 1首屏
     *
     * 2非首屏
     */
    private Integer ad_space_position;
    /**
     * 广告位宽度
     */
    private Integer width;
    /**
     * 广告位高度
     */
    private Integer height;
    /**
     * 广告位请求的创
     *
     * 意个数
     */
    private Integer impression_num;
    /**
     * 广告位允许的落地页打开的类型
     * 0 内开、外开都支持
     * 1内开 由媒体默认的webview打开
     * 2外开 由浏览器打开
     */
    private Integer open_type;
    /**
     * 用户已安装 APP
     *
     * 列表
     */
    private List<String> installed_client_apps;
    /**
     * 广告位交互类型0 任何类型
     * 1不交互
     *
     * 2跳链接
     *
     * 3下载
     *
     * 4电话
     *
     * 5短信
     *
     * 6邮件
     *
     * 7视频
     *
     * 微信小程序
     */
    private Integer interaction_type;
    /**
     * imp 对象
     */
    private List<XzwxImpReq> imp;
    /**
     * 语言
     */
    private String language;
    /**
     * 请求的 unix 时间戳,精确到毫秒
     * (13 位)
     */
    private String request_time;
    /**
     * 应用 ID
     */
    private String app_id;
    /**
     * 应用版本
     */
    private String app_version;
    /**
     * app 名称
     */
    private String app_name;
    /**
     * 应用包名
     */
    private String app_package;
    /**
     * 设备信息
     */
    private XzwxAdDeviceReq adDevice;
    /**
     * 设备唯一识别码
     */
    private XzwxAdDeviceUdidReq adDeviceUdid;
    /**
     * 移动网络参数
     */
    private XzwxAdNetworkReq adNetwork;
    /**
     * web 页面信息
     */
    private XzwxAdWebReq adWeb;
    /**
     * 地理位置信息
     */
    private XzwxGeoReq geo;
}
