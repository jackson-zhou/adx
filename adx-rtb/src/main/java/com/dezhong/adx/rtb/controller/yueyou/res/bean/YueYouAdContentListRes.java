package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/10/25 17:30.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouAdContentListRes {
    /**
     * 媒体生成的本次请求唯一 id
     */
    private String request_id;
    /**
     * 响应唯一标识
     */
    private String bid_id;
    /**
     * 响应信息
     */
    private String info;
    /**
     * 广告位id
     */
    private String place_id;
    /**
     * 信息流广告标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;
    /**
     * 信息流广告描述
     */
    private String desc;
    /**
     * 自定义UA
     */
    private String ua;
    /**
     * 出价，单位分
     */
    private Integer price;
    /**
     * 加密价格
     * 用于价格宏替换，二价
     * 可不填
     */
    private String encrypt_price;
    /**
     * 价格宏是否加密，0 不加密 1 加密
     */
    private Integer is_encrypt;
    /**
     * 加密key	加密且二价等特殊处理
     * 时填写
     */
    private String encrypt_key;
    /**
     * 加	密	规	则	0:	无	, 1:AES/ECB/PKCS5Padding
     * 2:AES/CBC/PKCS5Padding
     * 3:AES/ECB/PKCS5Padding+
     * base64-url-safe 编 码	4:rc4 算 法
     * +base64-url-safe 编码
     *
     * 加密且二价等特殊处理时填写
     */
    private Integer encrypt_rule;
    /**
     * 素材类型 1 图片 2 视频
     */
    private Integer ad_type;
    /**
     * 广告交互类型 1:普通⽹址类 2:应⽤下
     * 载类 3:deeplink 跳转类 4 小程序跳转
     * 5:拨打电话 6 广点通下载
     */
    private Integer action_type;
    /**
     * 落地页url
     */
    private String land_paging_url;
    /**
     * deeplink url
     */
    private String deeplink_url;
    /**
     * 小程序id
     */
    private String applet_id;
    /**
     * 小程序path
     */
    private String applet_path;
    /**
     * 图片素材列表
     */
    private List<YueYouImageRes> image_list;
    /**
     * 视频素材列表
     */
    private List<YueYouVideoRes> video_list;
    /**
     * app 素材列表
     */
    private List<YueYouAppRes> app_list;
    /**
     * 检测上报
     */
    private YueYouMonitorRes monitor;
    /**
     * 宏定义	将宏值填入该结构体对
     * 应字段中
     */
    private YueYouMacroRes macro;
}
