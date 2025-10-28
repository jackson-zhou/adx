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
public class RuiDiFuErUdidReqBean {

    /*	必填	Android 设备唯一标识码，安卓必填	867305034030507*/
    private String imei;
    /*	必填	安卓 10 及以上版本必填	ff7f2f56-e87b-5278-b6fa-7fb7fbc7528b*/
    private String oaid;
    /*	选填	国际移动客户识别码，建议填写 460023192787105*/
    private String imsi;
    /*	必填	Android 设备 ID，安卓必填	6a0c6253e86fa4c8*/
    private String android_id;
    /*	必填	Mac 地址	6c:5c:14:2b:f4:b9*/
    private String mac;
    /*	必填 iOS 设备唯一标识码，IOS  系统必填	19917394-DA82-493 B-BA3D-FAE1B29BC 650*/
    private String idfa;
    /*	必填 Ios 设备的应用开发商标识符，IOS 系统必填	336F2BC0-245B-4242-8029-83762AB47B15*/
    private String idfv;
    /*	必填	IOS 备的 openudid 值*/
    private String openudid;
    /*	选填	设备sn 码*/
    private String serial_number;
    /*	选填	设备广告id*/
    private String aaid;
    /*	选填	idfa 经过 MD5 方式加密*/
    private String idfa_md5;
    /*	选填	imei 经过 MD5 方式加密，*/
    private String imei_md5;
    /*	选填	imei 经过 SHA1 方式加密*/
    private String imei_sha1;
    /*	选填	androidud 经过MD5 方式加密*/
    private String androidid_md5;
    /*	选填	androidid 经过SHA1 方式加密*/
    private String androidid_sha1;
    /*	选填	mac 转大写后 MD5 方式加密*/
    private String mac_md5;
    /*	选填	中国广告协会互联网广告标识(CAID)，有了尽量传*/
    private String caid;

}
