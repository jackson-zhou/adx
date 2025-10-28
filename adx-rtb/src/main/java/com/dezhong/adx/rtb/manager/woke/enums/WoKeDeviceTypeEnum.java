package com.dezhong.adx.rtb.manager.woke.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Getter
public enum WoKeDeviceTypeEnum {
    // 设备类型  -1-未知0-phone 1–pad 2–pc 3–tv 4–wap 5–server
    UNKNOWN("-1", "未知"),
    PHONE("0", "手机"),
    TABLET("1", "平板"),
    COMPUTER("2", "电脑"),
    TELEVISION("3", "电视"),
    WAP("4", "wap"),
    SERVER("5", "server");

    private final String index;
    private final String name;

    WoKeDeviceTypeEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(DeviceTypeEnum deviceTypeEnum) {
        switch (deviceTypeEnum) {
            case UNKNOWN:
                return WoKeDeviceTypeEnum.UNKNOWN.getIndex();
            case TABLET:
                return WoKeDeviceTypeEnum.TABLET.getIndex();
            case TELEVISION:
                return WoKeDeviceTypeEnum.TELEVISION.getIndex();
            case COMPUTER:
                return WoKeDeviceTypeEnum.COMPUTER.getIndex();
            case PHONE:
            default:
                return WoKeDeviceTypeEnum.PHONE.getIndex();
        }
    }

}

