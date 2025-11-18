package com.dezhong.adx.rtb.manager.yuesong.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongAdResBean {
    /*非 	1：图片 2：图片+文字5：h5,surl为H5片段 7: 视频, imgs为封面*/
    private Integer at ;
    /*是 	图片地址*/
    private List<String> imgs ;
    /*是 	点击地址或者下载地址,需要处理宏替换*/
    private String url ;
    /*是 	图片宽度*/
    private String w ;
    /*是 	图片高度*/
    private String h ;
    /*非 	Deeplink地址,需要替换宏*/
    private String dplink ;
    /*是 	2：打开落地页或者调起deeplink 3： 直接下载 4:广点通下载*/
    private Integer act ;
    /*非 	信息流标题*/
    private String title ;
    /*非 	信息流描述*/
    private String text ;
    /*非 	下载包名*/
    private String pack ;
    /*非 	下载app名称*/
    private String appname ;
    /*非 	竞价价格,单位(元)*/
    private Float price ;
    /*非 	竞价成功上报*/
    private String wurl ;
    /*是 	展示上报,需要替换宏*/
    private List<String> imptks ;
    /*是 	点击上报,需要替换宏*/
    private List<String> clktks ;
    /*非 	Deeplink调起成功上报,需要替换宏*/
    private List<String> dptks ;
    /*非 	开始下载上报 ,需要替换宏*/
    private List<String> sdwntks ;
    /*非 	下载完成上报,需要替换宏*/
    private List<String> edwntks ;
    /*非 	开始安装上报,需要替换宏*/
    private List<String> sistks ;
    /*非 	安装完成上报,需要替换宏*/
    private List<String> eistks ;
    /*非 	app启动上报,需要替换宏*/
    private List<String> sapptks ;
    /*非 	视频对象*/
    private YueSongVideoResBean video ;

}
