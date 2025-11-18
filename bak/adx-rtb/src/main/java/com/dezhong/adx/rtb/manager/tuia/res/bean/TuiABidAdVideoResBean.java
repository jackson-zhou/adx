package com.dezhong.adx.rtb.manager.tuia.res.bean;

import io.netty.util.internal.StringUtil;
import lombok.Data;

import java.util.Collections;
import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/13
 * 推啊接口返回的是一个JSON
 * TemplateID:2-2 (原生信息流 视频)、2-4(激励视频)
 */
@Data
public class TuiABidAdVideoResBean {
    //标题(必须)
    private String title;
    //视频 URL(必须)
    private String videourl;
    //音视频播放时长单位:秒(必须)
    private String videoduration;
    //图标 url(非必填字段，以媒体列表要求为 准)
    private String icon;
    //图标 slogan(非必填字段，以媒体列表 要求为准)
    private String icon_title;

    /*TemplateID:2-2 原生视频特有字段*/
    //封面 URL(必须)
    private String imgurl;

    /*TemplateID:2-4 激励视频特有字段*/
    //封面 URL(必须)
    private String cover;
    //结尾封面 URL
    private String end_cover;
    //行动语(点击下载、查看详情...)
    private String action_text;

    public List<String> imgUrl(){
        if (!StringUtil.isNullOrEmpty(imgurl)){
            return Collections.singletonList(imgurl);
        }
        if (!StringUtil.isNullOrEmpty(cover)){
            return Collections.singletonList(cover);
        }
        return null;
    }
}
