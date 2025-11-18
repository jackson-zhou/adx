package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErWifiReqBean {
    /*	必填	无线热点 MAC 地址，如获取不到可不传*/
    private String ap_mac;
    /*	必填	无线网 ssid 名称，如获取不到可不传	hddd*/
    private String ap_name;
    /*	选填 是否是当前连接热点*/
    private Boolean is_connected;
    /*	选填	热点信号强度*/
    private String rssi;
}
