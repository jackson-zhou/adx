package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 18:08.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouMacroRes {
    /**
     * 当前时间戳
     */
    private String timestamp;
    /**
     * 当前播放进度
     */
    private String progress;
    /**
     * 用户点击时手指按下时相对于屏幕的横坐
     * 标
     */
    private String c_down_x;
    /**
     * 用户点击时手指按下时相对于屏幕的纵坐
     * 标
     */
    private String c_down_y;
    /**
     * 用户点击时手指离开手机屏幕时的横坐标
     */
    private String c_up_x;
    /**
     * 用户点击时手指离开手机屏幕时的纵坐标
     */
    private String c_up_y;
    /**
     * 用户点击时手指离开手机屏幕时的时间
     * 戳, 单位: 毫秒
     */
    private String c_down_offset_x;
    /**
     * 用户点击时手指按下时相对于广告展示区
     * 域的纵坐标
     */
    private String c_down_offset_y;
    /**
     * 用户点击时手指离开时相对于广告展示区
     * 域的横坐标
     */
    private String c_up_offset_x;
    /**
     * 用户点击时手指离开时相对于广告展示区
     * 域的纵坐标
     */
    private String c_up_offset_y;
    /**
     * 实际广告展示区域(广告位)宽
     */
    private String width;
    /**
     * 实际广告展示区域(广告位)高
     */
    private String height;
    /**
     * 广告请求中的(广告位)宽
     */
    private String req_width;
    /**
     * 广告请求中的(广告位)高
     */
    private String req_height;
    /**
     * 点击 ID
     */
    private String click_id;
    /**
     * 点击区域
     */
    private String click_area;
    /**
     * 开始事件触发的时间戳，单位毫秒
     */
    private String event_time_start;
    /**
     * 开始事件触发的时间戳，单位秒
     */
    private String event_time_second;
    /**
     * 结束事件触发的时间戳，单位毫秒
     */
    private String event_time_end;
    /**
     * 仅在视频广告应答出现， 点击视频时的播
     * 放时长，单位秒
     */
    private String video_duration;
    /**
     * 鼠标或手指触碰或点击屏幕时，触点相对
     * 于屏幕左上角的绝对 X 坐标
     */
    private String down_x_abs;
    /**
     * 鼠标或手指触碰或点击屏幕时，触点相对
     * 于屏幕左上角的绝对 Y 坐标
     */
    private String down_y_abs;
    /**
     * 完成点击动作后，鼠标或手指离开手机屏
     * 幕时，触点相对于屏幕左上角的绝对 X 坐标
     */
    private String up_x_abs;
    /**
     * 完成点击动作后，鼠标或手指离开手机屏
     * 幕时，触点相对于屏幕左上角的绝对 Y 坐标
     */
    private String up_y_abs;
    /**
     * 经度
     */
    private String gps_lon;
    /**
     * 维度
     */
    private String gps_lat;
    /**
     * 发起或者执行上报事件动作时，手机客户
     * 端的当前时间戳，精确到秒
     */
    private String tss;
    /**
     * 当视频上报事件发生时，此时视频已经播
     * 放完成的时间长度
     */
    private String vd;
    /**
     * 视频总时长，单位：秒
     */
    private String video_time;
    /**
     * 客户端 ip
     */
    private String ip;
    /**
     * 设备 idfa
     */
    private String idfa;
    /**
     * 设备 idfa md5
     */
    private String idfa_md5;
    /**
     * 设备 imei
     */
    private String imei;
    /**
     * 设备 imei MD5
     */
    private String imei_md5;
    /**
     * 数据上报终端设备 User Agent
     */
    private String ua;
    /**
     * 设备的 oaid
     */
    private String oaid;
    /**
     * 客户端 mac
     */
    private String mac;
    /**
     * 安卓客户端 AndroidID
     */
    private String android_id;
    /**
     * 安卓客户端 AndroidID md5
     */
    private String android_id_md5;
    /**
     * 阿里阿里巴巴匿名设备标识，需集成阿里
     * SDK 获取
     */
    private String all_aa_id;
    /**
     * 中广协 CAID
     */
    private String caid;
    /**
     * 竞得价，价格宏
     */
    private String price;
    /**
     * 竞价胜出结果 1-成功 2 失败
     */
    private String bid_result;
    /**
     * 广告按钮区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）左上角横坐标
     */
    private String button_lux;
    /**
     * 广告按钮区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）左上角纵坐标
     */
    private String button_luy;
    /**
     * 广告按钮区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）右下角横坐标
     */
    private String button_rdx;
    /**
     * 广告按钮区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）右下角纵坐标
     */
    private String button_rdy;
    /**
     * 广告展示区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）左上角横坐标
     */
    private String display_lux;
    /**
     * 广告展示区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）左上角纵坐标
     */
    private String display_luy;
    /**
     * 广告展示区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）右上角横坐标
     */
    private String display_rdx;
    /**
     * 广告展示区域坐标（坐标定义：以屏幕左
     * 上角坐标为原点）右上角纵坐标
     */
    private String display_rdy;

    /**
     * 设备摇动时，x 轴加速度
     */
    private String x_max_acc;
    /**
     *设备摇动时，y 轴加速度
     */
    private String y_max_acc;
    /**
     * 设备摇动时，z 轴加速度
     */
    private String z_max_acc;
    /**
     *竞价失败宏
     */
    private String auction_loss;
}
