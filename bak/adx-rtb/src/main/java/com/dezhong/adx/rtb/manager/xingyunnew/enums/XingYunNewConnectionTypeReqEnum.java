package com.dezhong.adx.rtb.manager.xingyunnew.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 20:33
 */
@Getter
public enum XingYunNewConnectionTypeReqEnum {
    //定义 枚举 CONNECTION_UNKNOWN 为 未知
    CONNECTION_UNKNOWN(0, "unknow"),
    //定义 枚举 WIFI 为 WIFI
    WIFI(1, "wifi"),
    //定义 枚举 CELL_2G 为 2G
    CELL_2G(2, "2g"),
    //定义 枚举 CELL_3G 为 3G
    CELL_3G(3, "3g"),
    //定义 枚举 CELL_4G 为 4G
    CELL_4G(4, "4g"),
    //定义 枚举 CELL_5G 为 5G
    CELL_5G(5, "5g"),
    ;

    /** 定义编号 */
    private final Integer id;
    /** 定义描述 */
    private final String desc;

    /** 重写枚举方法 */
    XingYunNewConnectionTypeReqEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    /** 调用 match 传参 全局  ConnectionTypeEnum*/
    public static String match(ConnectionTypeEnum connectiontype) {
        //循环
        switch (connectiontype) {
            //如果是 WIFI 就返回 WIFI
            case WIFI:
                return WIFI.getDesc();
            //如果是 CELL_2G 就返回 2G
            case CELL_2G:
                return CELL_2G.getDesc();
            //如果是 CELL_3G 就返回 3G
            case CELL_3G:
                return CELL_3G.getDesc();
            //如果是 CELL_4G 就返回 4G
            case CELL_4G:
                return CELL_4G.getDesc();
            //如果是 CELL_5G 就返回 5G
            case CELL_5G:
                return CELL_5G.getDesc();
            //默认返回 未知
            default:
                return CONNECTION_UNKNOWN.getDesc();
        }
    }
}
