package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Accessors(chain = true)
@Builder
public class TuiAImpReqBean {
    /*Y		曝光标识 ID，通常只在多次曝光有意义，建议随机生成并保证唯一，10 个字符内*/
    private String id;
    /*Y		广告类型（0:横幅,1:开屏,3:插屏,4:视频贴片,5:原生,7:激励视频,8:文字链,9:浮标,10:全屏视频）目前可简单理解为纯图 1，信息流 5，视频 10*/
    private Integer type;
    /*Y		广告位 ID（媒体后台的广告位 ID）*/
    private String pid;
    /*N		图片广告该字段必须存在*/
    private TuiABannerReqBean banner;
    /*N		原生信息流广告该字段必须存在*/
    private TuiANativeadReqBean nativead;
    /*N		视频贴片广告该字段必须存在*/
    private TuiAVideoReqBean video;
    /*N		售卖方式，0=cpm，1=cpc，默认值 0（暂时只支持 cpm）*/
    private Integer bidtype;
    /*Y		defualt 0 底价，当 bidtype＝0 时，单位: 分/CPM；当 bidtype＝1 时，单位:分/点击*/
    private Integer bidfloor;
    /*N		当该字段存在且不为‘’空时，标识是 PD 或者 PDB 流量。*/
    private TuiAPmpReqBean pmp;
    /*N		是否支持应用唤起(0:未知1:支持，2:不支持)*/
    private Integer support_dp;
    /*N		是否支持应用下载(0:未知1:支持，2:不支持)*/
    private Integer support_down;
    /*N		是否支持微信小程序(0:未知，1:支持，2:不支持)*/
    private Integer support_wx;

}
