package com.dezhong.adx.rtb.manager.yueke.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public enum YueKeMacroEnum {
    UP_X("__AZCX__",MacroEnum.UP_X,"用户弹起时相对于 素材 的 X 坐标"),
    UP_Y("__AZCY__",MacroEnum.UP_Y,"用户弹起时相对于 素材 的 Y 坐标"),
    DOWN_X("__AZMX__",MacroEnum.DOWN_X,"用户按下时相对于 素材 的 X 坐标"),
    DOWN_Y("__AZMY__",MacroEnum.DOWN_Y,"用户按下时相对于 素材 的 Y 坐标"),
    PNT_DOWN_X("__DSMX__",MacroEnum.PNT_DOWN_X,"用户按下时相对于 屏幕 的 X 坐标"),
    PNT_DOWN_Y("__DSMY__",MacroEnum.PNT_DOWN_Y,"用户按下时相对于 屏幕 的 Y 坐标"),
    PNT_UP_X("__DSCX__",MacroEnum.PNT_UP_X,"用户弹起时相对于 屏幕 的 X 坐标"),
    PNT_UP_Y("__DSCY__",MacroEnum.PNT_UP_Y,"用户弹起时相对于 屏幕 的 Y 坐标"),
    WIDTH("__AMVW__",MacroEnum.WIDTH," 广告位在设备应用中的实际宽度，单位:px"),
    HEIGHT("__AMVH__",MacroEnum.HEIGHT," 广告位在设备应用中的实际高度，单位:px"),
    TS("__TS__",MacroEnum.TS,"   `执行上报操作时的时间戳，毫秒 `"),
    AZMTS("__AZMTS__",null,"`用户按下时的时间戳，毫秒 `"),
    AZCTS("__AZCTS__",null,"`用户弹起时的时间戳，毫秒 `"),
    STS("__STS__",null,"  事件开始时的时间戳，毫秒，例如点击，视频加载"),
    ETS("__ETS__",null,"  事件结束时的时间戳，毫秒，例如点击，视频加载"),
    PROGRESS_MS("__VD__",MacroEnum.PROGRESS_MS,"   `事件发生时，当前视频播放的时长 `"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YueKeMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (YueKeMacroEnum value : YueKeMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
