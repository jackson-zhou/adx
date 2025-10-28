package com.dezhong.adx.rtb.manager.dayima.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 20:33
 */
@Getter
public enum DaYiMaConnectionTypeReqEnum {
    //定义 枚举 CONNECTION_UNKNOWN 为 未知
    CONNECTION_UNKNOWN(0, "未知"),
    //定义 枚举 ETHERNET 为 以太网
    ETHERNET(1, "以太网"),
    //定义 枚举 WIFI 为 WIFI
    WIFI(2, "WIFI"),
    //定义 枚举 CELL_2G 为 2G
    CELL_2G(3, "2G"),
    //定义 枚举 CELL_3G 为 3G
    CELL_3G(4, "3G"),
    //定义 枚举 CELL_4G 为 4G
    CELL_4G(5, "4G"),
    //定义 枚举 CELL_5G 为 5G
    CELL_5G(6, "5G"),
    ;

    /** 定义编号 */
    private final Integer id;
    /** 定义描述 */
    private final String desc;

    /** 重写枚举方法 */
    DaYiMaConnectionTypeReqEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    /** 调用 match 传参 全局  ConnectionTypeEnum*/
    public static Integer match(ConnectionTypeEnum connectiontype) {
        //循环
        switch (connectiontype) {
            //如果是 ETHERNET 就返回 以太网
            case ETHERNET:
                return ETHERNET.getId();
            //如果是 WIFI 就返回 WIFI
            case WIFI:
                return WIFI.getId();
            //如果是 CELL_2G 就返回 2G
            case CELL_2G:
                return CELL_2G.getId();
            //如果是 CELL_3G 就返回 3G
            case CELL_3G:
                return CELL_3G.getId();
            //如果是 CELL_4G 就返回 4G
            case CELL_4G:
                return CELL_4G.getId();
            //如果是 CELL_5G 就返回 5G
            case CELL_5G:
                return CELL_5G.getId();
            //默认返回 未知
            default:
                return CONNECTION_UNKNOWN.getId();
        }
    }
}
