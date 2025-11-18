package com.dezhong.adx.rtb.manager.jumai.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 19:04
 */
@Getter
public enum JuMaiDeviceTypeEnum {
    //定义 枚举编号及描述 UNKNOWN 为 unknown
    UNKNOWN(0 , "unknown"),
    //定义 枚举编号及描述 PHONE 为 phone
    PHONE(1 , "phone"),
    //定义 枚举编号及描述 TABLET 为 pad
    TABLET(2 , "pad"),
    //定义 枚举编号及描述 TELEVISION 为 tv
    TELEVISION(3 , "tv"),
    //定义 枚举编号及描述 TELEVISION 为 cp
    COMPUTER(4, "pc"),
    ;

    /** 定义编号 */
    private final Integer id;
    /** 定义描述 */
    private final String desc;

    /** 重新枚举方法 */
    JuMaiDeviceTypeEnum(Integer id , String desc){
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
            case TELEVISION:
                //如果是 TELEVISION 就返回 tv
                return TELEVISION.getId();
            case COMPUTER:
                //如果是 TELEVISION 就返回 tv
                return COMPUTER.getId();
            default:
                //如果是 UNKNOWN 就返回 unknown
                return UNKNOWN.getId();
        }
    }
}
