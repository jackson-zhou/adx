package com.dezhong.adx.rtb.manager.xiguawuxiannew.neums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;
import org.omg.CORBA.UNKNOWN;

/**
 * @author by zby 2022-09-13 17:08:54
 */
@Getter
public enum XiGuaWuXianCarrierTypeEnum {

    //运营商，例如：中国移动、中国联通、中国电信、unknow等

    UNKNOWN(CarrierTypeEnum.UNKNOWN,"unknow"),
    MOBILE(CarrierTypeEnum.MOBILE,"中国移动"),
    UNICOM(CarrierTypeEnum.UNICOM,"中国联通"),
    TELECOM(CarrierTypeEnum.TELECOM,"中国电信"),
    ;

    private final CarrierTypeEnum key;
    private final String v;


    XiGuaWuXianCarrierTypeEnum(CarrierTypeEnum key, String v) {
        this.key = key;
        this.v = v;
    }


    @JSONCreator
    public static XiGuaWuXianCarrierTypeEnum getCarrierType(CarrierTypeEnum key) {
        for (XiGuaWuXianCarrierTypeEnum value : XiGuaWuXianCarrierTypeEnum.values()) {
            if (value.key.equals(key)) {
                return value;
            }
        }
        return XiGuaWuXianCarrierTypeEnum.UNKNOWN;
    }
}
