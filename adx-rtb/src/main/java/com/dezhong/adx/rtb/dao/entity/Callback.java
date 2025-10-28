package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * 数据宽表(Callback)表实体类
 *
 * @author cjf
 * @since 2024-05-16 15:46:14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("log_callback")
@EqualsAndHashCode(callSuper = true)
public class Callback extends Model<Callback> {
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
  /** 客户端触发监测的时间。UTC时间戳，单位秒 */
    private String ts;
  /** 客户端触发监测的时间。UTC时间戳，单位毫秒 */
    private String tsMs;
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
  /** 激活行为 */
    private Integer actionType;
  /** 激活时间 */
    private Long actionTime;
  /** 扩展字段1 */
    private String extra1;
  /** 扩展字段2 */
    private String extra2;
  /** 扩展字段3 */
    private String extra3;

}

