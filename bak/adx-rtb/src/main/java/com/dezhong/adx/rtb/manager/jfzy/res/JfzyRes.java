package com.dezhong.adx.rtb.manager.jfzy.res;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/4/19 15:23.
 */
@Data
public class JfzyRes {
    /**
     * 应答对应的请求标识
     */
    private String req_id;
    /**
     * ssp平台广告位ID
     */
    private String pid;
    /**
     * ssp平台创意ID（保留字段）
     */
    private String cid;
    /**
     * ssp平台广告主ID（保留字段）
     */
    private String ader_id;
    /**
     * 广告位高
     */
    private Integer height;
    /**
     * 广告位宽
     */
    private Integer width;
    /**
     * html代码，如果该字段存在则标识是html广告
     */
    private String html;
    /**
     * 创意类型（1:图片、2:视频、3:音频、4:纯文字、11:图标广告）
     * 当值为4时，srcUrls可能会不存在或为空
     */
    private Integer creative_type;
    /**
     * 广告交互类型(0:网页跳转、1:下载) 默认值:0
     */
    private Integer target_type;
    /**
     *激励视频广告可点击范围：
     * 1：按钮可点击
     * 2：全屏可点击
     */
    private Integer clickable_range;
    /**
     * 点击落地页
     */
    private List<String> dUrl;
    /**
     * deep_link落地页地址（媒体支持deeplink 落地页,应优先处理deep_link,当无法处理 deep_link时(如用户未安装相应app)再转而处理dUrl,如果deep_link可以落地则无须处理dUrl,如果媒体不支持deeplink可以直接处理dUrl）
     */
    private String deep_link;
    /**
     * 微信小程序原始id，(支持微信小程序唤起时此字段才有效，该字段有值时需跳转至小程序，跳失败时调用durl)。
     */
    private String wx_username;
    /**
     * 拉起小程序页面的可带参路径，不填默认拉起小程序首页，对于小游戏，可以只传入query部分，来实现传参效果，如：传入 "?foo=bar"
     */
    private String wx_path;
    /**
     * 物料URL
     */
    private List<String> srcUrls;
    /**
     * 音视频时长(单位/秒)
     */
    private Integer video_duration;
    /**
     * 音视频封面图地址
     */
    private String video_cover;
    /**
     * 视频播放完成后，需要展示的封面图
     */
    private String video_endcover;
    /**
     * 强制观看时长(单位/秒)，此字段不存在或等于0表示观看全部视频
     */
    private Integer video_keep_time;
    /**
     * 视频预加载后的有效时间（在该时间间隔内播放为有效，单位/秒）, 此字段不存在或等于0表示不允许预加载
     */
    private Integer video_preload_time;
    /**
     * 视频播放完成后，需要用webview渲染的HTML
     */
    private String video_endpage_html;
    /**
     * 标题
     */
    private String title;
    /**
     * 摘要、描述
     */
    private String content;
    /**
     * 引导行动语：查看详情、立即下载…
     */
    private String action_text;
    /**
     * 角标(品牌Logo、广告主头像等)
     */
    private String icon;
    /**
     * 角标标题（品牌名、广告主名）
     */
    private String icon_title;
    /**
     * 广告来源logo icon(一般放于广告位右下角)
     */
    private String from_logo;
    /**
     * 来源
     */
    private String from;
    /**
     * GDT--广点通(详见章节5)
     */
    private String app_name;
    /**
     * 应用名称
     */
    private String app_intro;
    /**
     * 应用介绍
     */
    private String app_feature;
    /**
     * 当前版本特征
     */
    private String app_ver;
    /**
     * 应用版本
     */
    private String app_size;
    /**
     * 隐私权限（
     * ● 获取定位
     * 允许应用通过网络或卫星对设备进行定位
     * ● 获取手机信息
     * 允许应用获取手机号、IMEI、IMSI
     * …）
     * 格式:大标题:介绍;大标题:介绍
     * 示例: 获取定位:允许应用通过网络或卫星对设备进行定位;获取手机信息:允许应用获取手机号、IMEI、IMSI;…
     */
    private String app_privacy;
    /**
     * 隐私权限链接
     */
    private String permission_url;
    /**
     * 隐私协议，外网可访问链接
     */
    private String privacy_agreement;
    /**
     * 开发者
     */
    private String developer;
    /**
     * 付费类型（
     * 1：该应用是免费版，不包含任何付费内容；
     * 2：该应用是试用版，付费后才能使用完整功能；
     * 3：该应用包含付费内容，如表情、道具、电子书等虚拟物品；
     * 4：该应用是试用版，付费后才能使用完整功能；同事包含付费内容，如表情、道具、电子书等虚拟物品
     * ）
     */
    private String payment_types;
    /**
     * 应用包名
     */
    private String package_name;
    /**
     * AppStore应用市的应用ID
     */
    private String appstore_id;
    /**
     * 下载量(大于0)
     */
    private Integer down_num;
    /**
     * 应用评分(大于0)
     */
    private Float score;
    /**
     * 应用评论数(大于0)
     */
    private Integer comments;
    /**
     * 广告曝光时必须触发上报
     */
    private List<String> monitorUrl;
    /**
     * 广告被点击时必须触发上报
     */
    private List<String> clickUrl;
    /**
     * 出价(单位分/千次曝光)
     */
    private Integer ecpm;
    /**
     * 下载类广告（下载开始时上报，广点通广告需替换相应宏，参考5.2）
     */
    private List<String> dn_start;
    /**
     * 下载类广告（下载成功时上报，广点通广告需替换相应宏，参考5.2）
     */
    private List<String> dn_succ;
    /**
     * 下载类广告（安装开始时上报）
     */
    private List<String> dn_inst_start;
    /**
     * 下载类广告（安装成功时上报，广点通广告需替换相应宏，参考5.2）
     */
    private List<String> dn_inst_succ;
    /**
     * 下载类广告（安装完成并打开应用时上报）
     */
    private List<String> dn_active;
    /**
     * deep_link字段非空时，直接唤起类（尝试唤起时上报）
     */
    private List<String> dp_start;
    /**
     * deep_link字段非空时，直接唤起类（唤起成功时上报）
     */
    private List<String> dp_succ;
    /**
     * deep_link字段非空时，直接唤起类（唤起失败时上报）
     */
    private List<String> dp_fail;
    /**
     * 音/视频广告（播放开始时上报）
     */
    private List<String> video_start;
    /**
     * 音/视频广告（播放了25%时上报）
     */
    private List<String> video_one_quarter;
    /**
     * 音/视频广告（播放了50%时上报）
     */
    private List<String> video_one_half;
    /**
     * 音/视频广告（播放了75%时上报）
     */
    private List<String> video_three_quarter;
    /**
     * 音/视频广告（播放完成时上报）
     */
    private List<String> video_complete;
    /**
     * 音/视频广告（用户点击暂停按钮时上报）
     */
    private List<String> video_pause;
    /**
     * 音/视频广告（被暂停或被停止之后，主动继续播放时上报）
     */
    private List<String> video_resume;
    /**
     * 音/视频广告（用户点击跳过按钮时上报）
     */
    private List<String> video_skip;
    /**
     * 音/视频广告（用户主动关闭声音时上报）
     */
    private List<String> video_mute;
    /**
     * 音/视频广告（用户主动开启声音时上报）
     */
    private List<String> video_unmute;
    /**
     * 音/视频广告（重播时上报）
     */
    private List<String> video_replay;
    /**
     * 音/视频广告（关闭时上报）
     */
    private List<String> video_close;
    /**
     * 视频广告（全屏时上报）
     */
    private List<String> video_full;
    /**
     * 视频广告（退出全屏时上报）
     */
    private List<String> video_exit_full;
}
