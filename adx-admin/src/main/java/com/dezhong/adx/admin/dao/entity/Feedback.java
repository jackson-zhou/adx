package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 数据宽表(Feedback)表实体类
 *
 * @author cjf
 * @since 2024-05-08 20:39:50
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_feedback")
@EqualsAndHashCode(callSuper = true)
public class Feedback extends Model<Feedback> {
    /** 数据对应的竞价请求时间(分钟) */
    private String timeKeyReq;
    /** 数据对应的上报请求时间(分钟) */
    private String timeKeyRes;
    /** 数据对应的上报请求时间(小时) */
    private Integer timeHourRes;
    /** 数据对应的上报请求时间(天) */
    private String dateRes;
    /** Channel编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** 渠道 投放链接编号 */
    private Integer monitorId;
    /** DSP 投放链接编号 */
    private Integer linkId;
    /** 账户ID */
    private Long advId;
    /** 广告系列ID */
    private Long groupId;
    /** 广告ID */
    private Long planId;
    /** 创意ID */
    private Long creativeId;
    /** 广告曝光ID */
    private String impId;
    /** 广告点击ID */
    private String clkId;
    /** 请求id */
    private String reqId;
    /** ua */
    private String ua;
    /** IP地址 */
    private String ip;
    /** 设备类型：0-未知，1-手机，2-平板 */
    private Integer deviceType;
    /** 设备制造商，例如 "Apple" */
    private String deviceMake;
    /** 设备型号，例如 "iphone" */
    private String deviceModel;
    /** 设备操作系统(Android/IOS) */
    private String deviceOs;
    /** 硬件设备ID(例如 IMEI) */
    private String deviceDid;
    /** imei md5 值，安卓设备 */
    private String deviceDidmd5;
    /** oaid */
    private String deviceOaid;
    /** oaid md5 值，安卓设备 */
    private String deviceOaidmd5;
    /** 设备平台ID(例如 Android ID) */
    private String deviceDpid;
    /** Android ID MD5 */
    private String deviceDpidmd5;
    /** MAC地址 */
    private String deviceMac;
    /** MAC地址 MD5 */
    private String deviceMacmd5;
    /** idfa */
    private String deviceIdfa;
    /** idfa MD5 */
    private String deviceIdfamd5;
    /** openudid，iOS 设备 */
    private String deviceOpenudid;
    /** idfv，iOS 设备 */
    private String deviceIdfv;
    /** imsi，安卓设备 */
    private String deviceImsi;
    /** caid，iOS 设备 */
    private String deviceCaid;
    /** caid1，iOS 设备 */
    private String deviceCaid1;
    /** 平台回调地址 */
    private String callbackUrl;
    /** 扩展字段1 */
    private String extra1;
    /** 扩展字段2 */
    private String extra2;
    /** 扩展字段3 */
    private String extra3;

    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("admin000!"));
    }

    public String getTimeKeyReq() {
        return timeKeyReq;
    }

    public String getTimeKeyRes() {
        return timeKeyRes;
    }

    public Integer getTimeHourRes() {
        return timeHourRes;
    }

    public String getDateRes() {
        return dateRes;
    }

    public Integer getChannelId() {
        return channelId;
    }

    public Integer getDspId() {
        return dspId;
    }

    public Integer getSlotId() {
        return slotId;
    }

    public Integer getDspSlotId() {
        return dspSlotId;
    }

    public Integer getMonitorId() {
        return monitorId;
    }

    public Integer getLinkId() {
        return linkId;
    }

    public Long getAdvId() {
        return advId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public Long getPlanId() {
        return planId;
    }

    public Long getCreativeId() {
        return creativeId;
    }

    public String getImpId() {
        return impId;
    }

    public String getClkId() {
        return clkId;
    }

    public String getReqId() {
        return reqId;
    }

    public String getUa() {
        return ua;
    }

    public String getIp() {
        return ip;
    }

    public Integer getDeviceType() {
        return deviceType;
    }

    public String getDeviceMake() {
        return deviceMake;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public String getDeviceOs() {
        return deviceOs;
    }

    public String getDeviceDid() {
        return deviceDid;
    }

    public String getDeviceDidmd5() {
        return deviceDidmd5;
    }

    public String getDeviceOaid() {
        return deviceOaid;
    }

    public String getDeviceOaidmd5() {
        return deviceOaidmd5;
    }

    public String getDeviceDpid() {
        return deviceDpid;
    }

    public String getDeviceDpidmd5() {
        return deviceDpidmd5;
    }

    public String getDeviceMac() {
        return deviceMac;
    }

    public String getDeviceMacmd5() {
        return deviceMacmd5;
    }

    public String getDeviceIdfa() {
        return deviceIdfa;
    }

    public String getDeviceIdfamd5() {
        return deviceIdfamd5;
    }

    public String getDeviceOpenudid() {
        return deviceOpenudid;
    }

    public String getDeviceIdfv() {
        return deviceIdfv;
    }

    public String getDeviceImsi() {
        return deviceImsi;
    }

    public String getDeviceCaid() {
        return deviceCaid;
    }

    public String getDeviceCaid1() {
        return deviceCaid1;
    }

    public String getCallbackUrl() {
        return callbackUrl;
    }

    public String getExtra1() {
        return extra1;
    }

    public String getExtra2() {
        return extra2;
    }

    public String getExtra3() {
        return extra3;
    }
}

