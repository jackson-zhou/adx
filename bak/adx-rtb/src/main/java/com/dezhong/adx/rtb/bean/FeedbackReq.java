package com.dezhong.adx.rtb.bean;

import com.dezhong.adx.rtb.constant.enums.DeviceIdTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

/**
 * @author by cjf on 2024/05/06.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackReq {

    private Integer chid;
    private Integer mid;
    private Integer dspid;
    private Integer linkid;
    private EventTypeEnum event;
    /**
     * 数据对应的上报请求时间(分钟)
     */
    private String timeKeyRes;
    /**
     * 广告曝光
     */
    private int showSmt;
    /**
     * 广告曝光 (去重)
     */
    private int uniShowSmt;
    /**
     * 广告点击
     */
    private int clkSmt;
    /**
     * 广告点击 (去重)
     */
    private int uniClkSmt;

    /**
     * 平台回调地址
     */
    private String callbackUrl;
    /**
     * 版本号以及具体的CAID值
     */
    private String caid;

    private String caidVersion;
    /**
     * 针对上述参数CAID进行MD5
     */
    private String caid1;
    /**
     * 当前最新版本的CAID原值
     */
    private String lastCaid;
    /**
     * 上一版本的CAID原值
     */
    private String prevCaid;
    /**
     * iOS下的IDFA，原文带“-”，明文
     */
    private String idfa;
    /**
     * Android下的IMEI
     */
    private String imei;
    private String imeiMd5;
    /**
     * MSA提供的匿名设备标识符
     */
    private String oaid;
    /**
     *
     */
    private String oaidMd5;
    /**
     * Android下的ANDROIDID
     */
    private String androidid;
    /**
     * MAC地址
     */
    private String mac;
    /**
     * 点击广告的设备IP信息
     */
    private String ip;
    /**
     * 客户端操作系统的类型为1位数字
     */
    private OsTypeEnum os;
    /**
     * 客户端触发监测的时间。UTC时间戳，单位秒
     */
    private String ts;
    /**
     * 客户端触发监测的时间。UTC时间戳，单位毫秒
     */
    private String tsMs;
    /**
     * UA
     */
    private String ua;
    /**
     * 账户ID
     */
    private String advId;
    /**
     * 广告系列ID
     */
    private String groupId;
    /**
     * 广告ID
     */
    private String planId;
    /**
     * 创意ID
     */
    private String creativeId;
    /**
     * 广告曝光ID
     */
    private String impresssId;
    /**
     * 广告点击ID
     */
    private String clickId;
    /**
     * 请求id
     */
    private String reqId;
    private String marke;
    private String model;
    private String ext;
    private boolean flagLog;

    private String userId;
    private DeviceIdTypeEnum userType;

    public String getUserId() {
        if (StringUtils.hasText(oaid)) {
            userType = DeviceIdTypeEnum.OAID;
            return oaid;
        } else if (StringUtils.hasText((caid))) {
            userType = DeviceIdTypeEnum.CAID;
            return caid;
        } else if (StringUtils.hasText((idfa))) {
            userType = DeviceIdTypeEnum.IDFA;
            return idfa;
        } else if (StringUtils.hasText((imei))) {
            userType = DeviceIdTypeEnum.IMEI;
            return imei;
        }
        return "";
    }

}
