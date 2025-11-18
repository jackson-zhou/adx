package com.dezhong.adx.rtb.manager.maihan.resp.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanPosResBean {
    /*	广告创意ID*/
    private String ad_id;
    /*	曝光上报链接*/
    private List<String> impression_link;
    /*	点击链接*/
    private String click_link;
    /*	点击上报链接*/
    private List<String> click_link2;
    /*	todo POST提交的展示上报链接*/
    private List<MaiHanPosttrackingResBean> post_impression_link;
    /*	todo POST提交的点击上报链接*/
    private List<MaiHanPosttrackingResBean> post_click_link2;
    /*	交互方式 0: Link跳转 1: APP下载 2: Deeplink 3: 微信小程序*/
    private Integer interact_type;
    /*	后续转化事件上报*/
    private List<MaiHanAdtrackingResBean> ad_tracking;
    /*	下载类广告点击类型 2：广点通 * 当值为2的时候需要特别处理*/
    private Integer platform_type;
    /*	该字段为“广告”小图标地址，媒体需要在渲染的时候添加*/
    private String mob_adtext;
    /*	该字段为“广告”logo地址，媒体需要在渲染的时候添加*/
    private String mob_adlog;
    /*	广告规格 1：左文右图（图片尺寸480*320） 2：左图右文（图片尺寸480*320） 3：上文下三图（图片尺寸480*320） 4：上文下图（图片尺寸1280*720） 5：上文下视频（视频尺寸1280*720） 有疑问?*/
    private Integer ad_spec;
    /*	广告图片URL*/
    private List<String> img_url;
    /*	广告Icon图片URL*/
    private List<String> img2_url;
    /*	广告图片宽，单位pixel*/
    private Integer img_w;
    /*	广告图片高，单位pixel*/
    private Integer img_h;
    /*	广告标题*/
    private String title;
    /*	广告描述*/
    private List<String> description;
    /*	视频url*/
    private String video_url;
    /*	视频时长*/
    private Integer video_duration;
    /*	视频广告播放类型 1：自动播放 2：点击播放 默认为1*/
    private Integer video_play_type;
    /*	下载类/Deeplink类广告的APP包名*/
    private String app_package;
    /*	APP文件大小*/
    private Integer app_size;
    /*	Deeplink唤醒广告打开页面 如果唤起失败则直接浏览器打开click_link*/
    private String deeplink_url;
    /*	激励视频*/
    private MaiHanVideoResBean video;
    /*	微信小程序 当 interact_type = 3 时，必须优先处理 wxminiprog*/
    private MaiHanWxminiprogResBean wxminiprog;
    /*	音频链接*/
    private String audio_url;
    /*	音频播放时长(单位: 秒)*/
    private Integer audio_duration;
    /* 出价(单位分) */
    private Integer bid_price;
}
