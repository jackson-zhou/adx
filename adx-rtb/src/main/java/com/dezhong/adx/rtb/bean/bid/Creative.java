package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by cjf on 2021/04/05.
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Creative {
    //Deeplink
    private String deeplink;
    //落地页url Or 下载Url
    private String clickUrl;
    /**
     * 点击跳转url地址，is_tracking_header = 1 时使用。跟 clickurl 区别在于需要客户端上报时候，设置我方返回请求头格式
     */
    private HeaderUrl clickurlHeader;
    //微信⼩程序路径
    private String mini_program_path;
    //微信⼩程序id
    private String mini_program_id;
    //图片地址
    private List<String> imgUrl;
    //视频url
    private String videoUrl;
    //视频大小
    private Long videoSize;
    //视频时长
    private Integer duration;
    //视频宽度
    private Integer videoWidth;
    //视频高度
    private Integer videoHeight;
    //视频类型
    private String videoType;
    //图片宽度
    private Integer width;
    //图片高度
    private Integer height;
    //标题
    private String title;
    //文本描述
    private String textDesc;
    //logo url
    private String logoUrl;
    //logo 来源描述
    private String logoSource;

    // ========== 应用信息 ==========
    //应用包名
    private String appPkg;
    //应用名
    private String appName;
    //应用下载地址
    private String appDownUrl;
    //应用图标
    private String appIconUrl;
    //应用版本号
    private String appVersionCode;
    //应用版本名
    private String appVersionName;
    //应用开发者名称
    private String appPublisher;
    //应用用户权限
    private String appUserRights;
    //应用隐私协议
    private String appPrivacyAgreement;
    private String appId;
    // ========== 六要素 ==========
    // 开发者名称
    private String developerName;
    // 应用版本号
    private String ver;
    // 隐私政策地址
    private String privacyUrl;
    // 权限说明地址
    private String permission_url;
    // 产品介绍地址
    private String introUrl;

    // 应用MD5
    private String md5;

    // oppo 渠道编号
    private String oppoChannel;
}
