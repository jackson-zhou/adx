package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author by cjf on 2024/05/14.
 */
public enum ActionTypeEnum {
    ACTIVATE(1,"激活"),
    EVOKE(2, "唤起"),
    LOGIN(3, "登录"),
    REGISTER(4, "注册"),
    PAYMENT(5, "付费"),
    CUSTOMER_ACQUISITION(6, "获客"),
    NEXT_STAY(7, "次留"),
    VISITS(8, "访问"),
    AUTHENTICATION(9, "认证"),
    ORDER(10, "下单"),
    FINISH_THE_ORDER(11, "完单"),
    ;

    private final Integer index;
    private final String name;

    ActionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public Integer getIndex() {
        return index;
    }

    @JSONCreator
    public static ActionTypeEnum getActionTypeEnum(Integer index) {
        for (ActionTypeEnum value : ActionTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return null;
    }


}
