package com.dezhong.adx.rtb.manager.tongcheng.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 19:04
 */
@Getter
public enum TongChengDeviceTypeEnum {
    //定义 枚举编号及描述 UNKNOWN 为 unknown
    COMPUTER(2, "PC"),
    //定义 枚举编号及描述 PHONE 为 phone
    PHONE(0, "Phone"),
    //定义 枚举编号及描述 TABLET 为 pad
    TABLET(1, "Pad"),
    ;

    /**
     * 定义编号
     */
    private final Integer id;
    /**
     * 定义描述
     */
    private final String desc;

    /**
     * 重新枚举方法
     */
    TongChengDeviceTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    /**
     * 调用 match 传参 全局  deviceTypeEnum
     */
    public static Integer match(DeviceTypeEnum deviceTypeEnum) {
        //循环
        switch (deviceTypeEnum) {
            case TABLET:
                //如果是 TABLET 就返回 pad
                return TABLET.getId();
            case COMPUTER:
                //如果是 TELEVISION 就返回 tv
                return COMPUTER.getId();
            default:
                return PHONE.getId();
        }
    }
}
