package com.dezhong.adx.rtb.manager.guangdiantong.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum GuangDianTongMacroTypeEnum {
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT,"实际⼴告位的高，单位为像素"),
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__ ", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    GuangDianTongMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (GuangDianTongMacroTypeEnum value : GuangDianTongMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
