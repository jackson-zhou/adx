package com.dezhong.adx.rtb.manager.microengine.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.experimental.UtilityClass;

import java.util.HashMap;
import java.util.Map;

/**
 * MicroEngine 宏映射
 *
 * @author jackson
 */
@UtilityClass
public class MicroEngineMacroTypeEnum {

    private static final Map<String, MacroEnum> MAPPING = new HashMap<>();

    static {
        MAPPING.put("__PRICE__", MacroEnum.AUCTION_PRICE);
        MAPPING.put("__DOWN_X__", MacroEnum.DOWN_X);
        MAPPING.put("__DOWN_Y__", MacroEnum.DOWN_Y);
        MAPPING.put("__UP_X__", MacroEnum.UP_X);
        MAPPING.put("__UP_Y__", MacroEnum.UP_Y);
        MAPPING.put("__SLD__", MacroEnum.SLD);
        MAPPING.put("__WIDTH__", MacroEnum.WIDTH);
        MAPPING.put("__HEIGHT__", MacroEnum.HEIGHT);
    }

    public static Map<String, MacroEnum> mappingResult() {
        return MAPPING;
    }
}

