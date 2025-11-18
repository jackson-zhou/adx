package com.dezhong.adx.rtb.manager.yixin.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 19:04
 */
@Getter
public enum YiXinDeviceTypeEnum {
    //定义 枚举编号及描述 UNKNOWN 为 unknown
    UNKNOWN("0", "未知"),
    COMPUTER("1", "PC"),
    //定义 枚举编号及描述 PHONE 为 phone
    PHONE("2", "Phone"),
    //定义 枚举编号及描述 TABLET 为 pad
    TABLET("3", "Pad"),
    ;

    /**
     * 定义编号
     */
    private final String id;
    /**
     * 定义描述
     */
    private final String desc;

    /**
     * 重新枚举方法
     */
    YiXinDeviceTypeEnum(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    /**
     * 调用 match 传参 全局  deviceTypeEnum
     */
    public static String match(DeviceTypeEnum deviceTypeEnum) {
        //循环
        switch (deviceTypeEnum) {
            case PHONE:
                //如果是 PHONE 就返回 phone
                return PHONE.getId();
            case TABLET:
                //如果是 TABLET 就返回 pad
                return TABLET.getId();
            case COMPUTER:
                //如果是 TELEVISION 就返回 tv
                return COMPUTER.getId();
            default:
                //如果是 UNKNOWN 就返回 unknown
                return UNKNOWN.getId();
        }
    }
}
