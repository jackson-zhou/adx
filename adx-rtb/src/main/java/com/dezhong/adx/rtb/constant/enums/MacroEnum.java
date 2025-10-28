package com.dezhong.adx.rtb.constant.enums;


import lombok.Getter;

/**
 * 宏 枚举
 */
@Getter
public enum MacroEnum {

    TS("__TS__", "当前的时间戳,单位毫秒（Unix时间戳13位）"),
    TS_S("__TS_S__", "当前的时间戳，单位秒（Unix时间戳）"),
    PROGRESS("__PROGRESS__", "视频⼴告播放的进度，单位秒"),
    PROGRESS_MS("__PROGRESS_MS__", "视频⼴告播放的进度，单位毫秒"),
    WIDTH("__WIDTH__", "实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__", "实际⼴告位的高，单位为像素"),
    DOWN_X("__DOWN_X__", "用户手指按下时的X坐标，广告位左上角为坐标原点"),
    DOWN_Y("__DOWN_Y__", "用户手指按下时的Y坐标，广告位左上角为坐标原点"),
    UP_X("__UP_X__", "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    UP_Y("__UP_Y__", "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    PNT_DOWN_X("__PNT_DOWN_X__", "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__PNT_DOWN_Y__", "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__PNT_UP_X__", "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__PNT_UP_Y__", "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    DP_WIDTH("__DP_WIDTH__", "实际广告位的宽（完整广告位区域，不只是素材展示区域）"),
    DP_HEIGHT("__DP_HEIGHT__", "实际广告位的高（完整广告位区域，不只是素材展示区域）"),
    DP_DOWN_X("__DP_DOWN_X__", "用户手指按下时的X坐标，广告位左上角为坐标原点"),
    DP_DOWN_Y("__DP_DOWN_Y__", "用户手指按下时的Y坐标，广告位左上角为坐标原点"),
    DP_UP_X("__DP_UP_X__", "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    DP_UP_Y("__DP_UP_Y__", "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    LATITUDE("__LATITUDE__", "地理位置信息，纬度"),
    LONGITUDE("__LONGITUDE__", "地理位置信息，经度"),
    AUCTION_PRICE("__AUCTION_PRICE__", "广告胜出后的结算价格，单位：分"),
    AUCTION_ID("__AUCTION_ID__", "Bid Request ID，即BidRequest.id"),
    AUCTION_BID_ID("__AUCTION_BID_ID__", "Bid Response ID per request，即BidResponse.bidid"),
    AUCTION_IMP_ID("__AUCTION_IMP_ID__", "__AUCTION_IMP_ID__	Impression ID，即BidRequest.imp.id"),
    SLD("__SLD__", "0 - 常规触屏点击 1 - 滑动点击 2 - 摇一摇 3 - 自定义手势 5\n" +
            "- 扭一扭 6 - 擦除广告交互方式其中常规触屏点击、滑动点\n" +
            "击、自定义手势、擦除需上报点击坐标摇一摇、扭一扭可以"),
    X_MAX_ACC("__X_MAX_ACC__", "用户摇动点击时x轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    Y_MAX_ACC("__Y_MAX_ACC__", "用户摇动点击时y轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    Z_MAX_ACC("__Z_MAX_ACC__", "用户摇动点击时z轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    TURN_X("__TURN_X__", "对比扭动前初始位置，扭动触发点击时的x轴扭动角度，为-180到180的整数。"),
    TURN_Y("__TURN_Y__", "对比扭动前初始位置，扭动触发点击时的y轴扭动角度，为-180到180的整数。"),
    TURN_Z("__TURN_Z__", "对比扭动前初始位置，扭动触发点击时的z轴扭动角度，为-180到180的整数。"),
    TURN_TIME("__TURN_TIME__", "扭动触发点击时扭动的总时间（单位毫秒，保留整数）。 即最后一次监听到3个方向扭动角度均小于±5度，到点击触发的时间。");


    //宏
    private final String marco;
    //描述
    private final String desc;


    MacroEnum(String marco, String desc) {
        this.marco = marco;
        this.desc = desc;
    }


}
