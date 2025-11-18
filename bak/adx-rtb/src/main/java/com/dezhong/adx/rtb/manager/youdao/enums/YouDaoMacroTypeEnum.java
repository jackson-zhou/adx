package com.dezhong.adx.rtb.manager.youdao.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum YouDaoMacroTypeEnum {
    DOWN_X("__down_x__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__down_y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__up_x__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__up_y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("__width__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    DPWIDTH("__width_logic__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__height__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    DPHEIGHT("__height_logic__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    PNT_DOWN_X("__down_logic_x__",MacroEnum.DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__down_logic_y__",MacroEnum.DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__up_logic_y__",MacroEnum.UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__up_logic_x__",MacroEnum.UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    SLD("__sld__",MacroEnum.SLD, "点击行为"),
    X_MAX_ACC("__x_max_acc__",MacroEnum.X_MAX_ACC, "用户摇动点击时x轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    Y_MAX_ACC("__y_max_acc__",MacroEnum.Y_MAX_ACC, "用户摇动点击时y轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    Z_MAX_ACC("__z_max_acc__",MacroEnum.Z_MAX_ACC, "用户摇动点击时z轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。"),
    TURN_X("__turn_x__", MacroEnum.TURN_X,"对比扭动前初始位置，扭动触发点击时的x轴扭动角度，为-180到180的整数。"),
    TURN_Y("__turn_y__", MacroEnum.TURN_Y,"对比扭动前初始位置，扭动触发点击时的y轴扭动角度，为-180到180的整数。"),
    TURN_Z("__turn_z__", MacroEnum.TURN_Z,"对比扭动前初始位置，扭动触发点击时的z轴扭动角度，为-180到180的整数。"),
    TURN_TIME("__turn_time__", MacroEnum.TURN_TIME,"扭动触发点击时扭动的总时间（单位毫秒，保留整数）。 即最后一次监听到3个方向扭动角度均小于±5度，到点击触发的时间。");
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YouDaoMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (YouDaoMacroTypeEnum value : YouDaoMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
