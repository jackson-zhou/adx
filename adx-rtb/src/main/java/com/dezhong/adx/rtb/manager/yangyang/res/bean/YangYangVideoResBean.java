package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangVideoResBean {
    /*	是	宽度，视频物料的宽度*/
    private Integer w;
    /*	是	高度，视频物料的高度*/
    private Integer h;
    /*	否	视频类型；1：原生视频；2：激励视频*/
    private Integer type;
    /*	否	文件大小，单位KB*/
    private Integer size;
    /*	否	视频格式，video/mp4*/
    private String mimes;
    /*	否	视频地址*/
    private String url;
    /*	否	视频时长，单位：秒*/
    private String duration;
    /*	否	视频封面图片，数据结构与img一致*/
    private List<YangYangImgResBean> picture;
    /*	是	是否允许跳过，0：不允许；1：允许；默认不允许*/
    private Integer skip;
    /*	否	强制播放时间，在播放或者展示超过指定的时间后，在skip = 1的前提下允许跳过*/
    private Integer skip_min_time;
    /*	否	是否预先加载，默认：false*/
    private Boolean pre_load;
    /*	否	播放中是否可点击跳转，true：可以，false：不可以*/
    private Boolean can_click;
    /*	否	播放中按钮文字，如无返回，下载类广告默认"免费下载"，跳转类默认"查看详情"*/
    private String button_text;
    /*	否	视频播放完毕后展示的内容*/
    private YangYangEndResBean end;
}
