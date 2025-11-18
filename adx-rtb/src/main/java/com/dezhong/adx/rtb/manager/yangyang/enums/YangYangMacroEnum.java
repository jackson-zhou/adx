package com.dezhong.adx.rtb.manager.yangyang.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *  see MacroEnum
 */
@Getter
public enum YangYangMacroEnum {

    TS("__TS__",MacroEnum.TS,"发起或者执行上报事件动作时，手机客户端的当前时间戳，单位：毫秒"),
    TS_S("__TS_S__",MacroEnum.TS_S,"当前时间戳秒数"),
    PROGRESS("__PROGRESS__",MacroEnum.PROGRESS,"视频广告播放的进度，单位秒"),
    PROGRESS_MS("__PROGRESS_MS__",MacroEnum.PROGRESS_MS,"视频广告播放的进度，单位毫秒"),
    VIDEO_TIME("__VIDEO_TIME__",null,"视频总时长，单位：秒"),
    VIDEO_BEGIN_TIME("__VIDEO_BEGIN_TIME__",null,"视频播放开始时间，单位：秒。如果视频从头开始播放，则为0"),
    VIDEO_END_TIME ("__VIDEO_END_TIME__",null,"视频播放结束时间，单位：秒。如果视频播放到结尾，则等于视频总时长"),
    VIDEO_PLAY_FIRST_FRAME("__VIDEO_PLAY_FIRST_FRAME__",null,"视频是否从第一帧开始播放。从第一帧开始播放，则为1，否则为0"),
    VIDEO_PLAY_LAST_FRAME("__VIDEO_PLAY_LAST_FRAME__",null,"视频是否播放到最后一帧。播放到最后一帧为1，否则为0"),
    WIDTH("__WIDTH__",MacroEnum.WIDTH,"实际广告位的宽，单位为像素，广点通必须替换"),
    HEIGHT("__HEIGHT__",null,"实际广告位的宽，单位为像素，广点通必须替换"),
    RESPONSE_TIME("__RESPONSE_TIME__",null,"广告返回时的当前时间戳，精确到毫秒(13位)"),
    READY_TIME("__READY_TIME__",null,"所有广告素材下载完成时的当前时间戳，精确到毫秒(13 位)"),
    SHOW_TIME("__SHOW_TIME__",null,"广告展现行为发生时的当前时间戳，精确到毫秒(13 位)"),
    CLICK_TIME("__CLICK_TIME__",null,"广告点击行为发生时的当前时间戳，精确到毫秒(13 位)"),
    DOWN_X("__DOWN_X__",MacroEnum.DOWN_X,"用户手指按下时 x 相对坐标(以广告位左上角作为原点的相对值)"),
    DOWN_Y("__DOWN_Y__",MacroEnum.DOWN_Y,"用户手指按下时 y 相对坐标(以广告位左上角作为原点的相对值)"),
    UP_X("__UP_X__",MacroEnum.UP_X,"用户手指抬起时 x 相对坐标(以广告位左上角作为原点的相对值)"),
    UP_Y("__UP_Y__",MacroEnum.UP_Y,"用户手指抬起时 y 相对坐标(以广告位左上角作为原点的相对值)"),
    PNT_DOWN_X("__PNT_DOWN_X__",MacroEnum.PNT_DOWN_X,"用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值)"),
    PNT_DOWN_Y("__PNT_DOWN_Y__",MacroEnum.PNT_DOWN_Y,"用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值)"),
    PNT_UP_X("__PNT_UP_X__",MacroEnum.PNT_UP_X,"用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值)"),
    PNT_UP_Y("__PNT_UP_Y__",MacroEnum.PNT_UP_Y,"用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值)"),
    LATITUDE("__LATITUDE__",MacroEnum.LATITUDE,"地理位置信息，纬度"),
    LONGITUDE("__LONGITUDE__",MacroEnum.LONGITUDE,"地理位置信息，经度"),
    CLICK_ID("__CLICK_ID__",null,"广点通CLICKID替换"),
    UUID("__UUID__",null,"设备唯一标识，IOS使用IDFA（IOS14.5以后传caid），Android使用IMEI"),
    IP("__IP__",null,"客户端IP"),
    CLICK_TIME_START("__CLICK_TIME_START__",null,"点击按下时的时间戳，毫秒"),
    CLICK_TIME_END("__CLICK_TIME_END__",null,"点击松开时的时间戳，毫秒"),
    DP_REASON("__DP_REASON__",null,"dp 调起失败原因,1-被拦截 2-应用未安装 3-调起异常"),
    DPLINK("__DPLINK__",null,"是否用 deeplink 唤醒，1:打开 deeplink， 2 :打开落地页"),
    CLICKAREA("__CLICKAREA__",null,"点击区域:1-广告素材;2-按钮 vivo 必须替换"),
    DLD_PHASE("__DLD_PHASE__",null,"下载阶段:1-开始下载，2-下载完成，3-开始安装， 4-安装完成 vivo 必须替换"),
    BROADCAST_SCENE("__BROADCAST_SCENE__",null,"视频播放场景。推荐场景如下:1 - 在广告曝光区域播放；2 - 全屏竖屏、只展示视频；3 - 全屏竖屏、屏幕上方展示视频、下方展示广告推 广目标网页(仅适用于交互类型是打开网页的广告， 目标网页由点击上报返回数据中取得；4 - 全屏横屏、只展示视频； 0 - 其它开发者自定义场景"),
    BROADCAST_TYPE("__BROADCAST_TYPE__",null,"播放类型。 1 - 第一次播放； 2 - 暂停后继续播放；3 - 重新开始播放"),
    BROADCAST_BEHAVIOR("__BROADCAST_BEHAVIOR__",null,"播放行为。 1 - 自动播放(推荐联网方式 为 wifi 或 4G 时，设置视频 自动播放)；2 - 点击播放"),
    BROADCAST_STATUS("__BROADCAST_STATUS__",null,"播放状态。0- 正常播放；1- 视频加载中；2- 播 放错误"),
    ERRORCODE("__ERRORCODE__",null,"0：广告响应在媒体侧被优先级策略过滤； 1：广告下发 给媒体端； 2000：广告响应在媒体侧超时过滤； 2001： 广告响应素材格式错误； 1001:下载类广告用户已安装； 1002:deeplink 类广告用户未安装 ；"),
    SLD("__SLD__",null,"广点通点击宏，广告点击交互方式 0-正常触屏点击 1-引导华东点击 2-摇动点击（摇一摇）3-自定义手势 4-正常触屏点击 或 华东点击 5-扭动点击 6 - 擦除"),
            ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YangYangMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (YangYangMacroEnum value : YangYangMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

    }
