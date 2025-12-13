package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DeviceId Object - 设备ID对象详述
 * ▼ 2.5 DeviceId Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingDeviceIdReq {
    
    /**
     * 设备id值
     * 类型：string
     * 必填：Y
     * 描述：设备id值，原始的或者加密的，加密前请转换成小写，加密的需指定加密类型
     * 示例：860312092695042
     */
    private String device_id;
    
    /**
     * 设备ID类型
     * 类型：int
     * 必填：Y
     * 描述：设备ID类型。取值范围：
     * 0(UNKNOWN-未知)、1(IMEI-MD5哈希)、2(IDFA-广告标识符)、3(AAID-Android ID)、4(MAC-MAC地址)、5(IDFV-供应商标识符)、6(M2ID)、7(SERIALID-序列号)、8(IMSI-国际移动用户识别码)、9(IMEI_SHA1-IMEI SHA1哈希)、10(OAID-移动安全联盟匿名设备标识符)
     */
    private Integer device_id_type;
    
    /**
     * 设备ID加密类型
     * 类型：int
     * 必填：Y
     * 描述：设备ID加密类型。取值范围：
     * 0(NONE-未加密)、1(MD5-MD5加密)
     */
    private Integer hash_type;
}