package com.dezhong.adx.rtb.manager.guangdiantong.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 19:04
 */
@Getter
public enum GuangDianTongDeviceTypeEnum {
    PHONE(1 , "phone"),
    TABLET(2 , "pad"),
    UNKNOWN(0 , "unknown"),
    ;

    /** 定义编号 */
    private final Integer id;
    /** 定义描述 */
    private final String desc;

    /** 重新枚举方法 */
    GuangDianTongDeviceTypeEnum(Integer id , String desc){
        this.id = id;
        this.desc = desc;
    }

    /** 调用 match 传参 全局  deviceTypeEnum*/
    public static Integer match(DeviceTypeEnum deviceTypeEnum){
        //循环
        switch (deviceTypeEnum){
            case PHONE:
                //如果是 PHONE 就返回 phone
                return PHONE.getId();
            case TABLET:
                //如果是 TABLET 就返回 pad
                return TABLET.getId();
            default:
                //如果是 UNKNOWN 就返回 unknown
                return UNKNOWN.getId();
        }
    }
}
