package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 16:02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieNetworkReq {
    /**
     * ip地址
     */
    private String ip;
    /**
     * 连接 wifi 名称
     */
    private String ssid;
    /**
     * ⽹络连接 类型 ⽤于判断⽹速。
     * CONNECTION_UNKNOWN = 0 ⽆法探测当前⽹络状态;
     * CELL_UNKNOWN = 1 蜂窝数据 接⼊;未知⽹络类型CELL_2G
     * = 2 蜂窝数据 2G ⽹ 络;
     * CELL_3G = 3 蜂窝数据 3G ⽹ 络;
     * CELL_4G = 4 蜂窝数据 4G ⽹;
     * CELL_5G =5 蜂窝数据 5G ⽹络; WIFI = 100 Wi-Fi ⽹络接⼊; E
     * THERNET = 101 以太⽹接⼊; NEW_TYPE = 255 未知新类型
     */
    private Integer connect_type;
    /**
     * 移动运营 商类型 ⽤于运营商定向⼴告
     * UNKNOWN_OPERATOR = 0 未 知的运营商，CHINA_MOBILE
     * = 1 中国移动， CHINA_TELECOM = 2 中国电 信，
     * CHINA_UNICOM = 3 中国联 通，OTHER_OPERATOR = 255
     * 其他 运营商
     */
    private Integer operator;
}
