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
public class MaiHanVideoResBean {
    /*	视频地址*/
    private String v_url;
    /*	视频时长，单位为秒*/
    private Integer v_duration;
    /*	视频观看回调，视频播放完成展示上报*/
    private List<String> v_callback;
    /*	视频后贴内容，一般为图片的url，也有可能为html代码*/
    private String end_img_url;
    /*	视频播放完成，展示图标*/
    private String end_icon_url;
    /*	视频播放完成，展示描述*/
    private String end_description;
    /*	视频播放完成，展示标题*/
    private String end_title;
    /*	视频播放完成，展示评论数*/
    private Integer end_comments;
    /*	视频播放完成，展示评分*/
    private Integer end_rating;
    /*	视频播放完成，点击按钮之后的落地页*/
    private String end_button_url;
    /*	激励视频广告监测*/
    private MaiHanVideoTrackingResBean video_tracking;
}
