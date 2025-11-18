package com.dezhong.adx.rtb.bean;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/04/06.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CpaLogData {

    // @formatter:off
    private Integer chid;
    private Integer mid;
    private Integer dspid;
    private Integer linkid;
    private String event;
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
    private String userId;
    private String userType;

    /**
     * 激活
     */
    private int activate;
    /**
     * 唤起
     */
    private int evoke;
    /**
     * 登录
     */
    private int login;
    /**
     * 注册
     */
    private int register;
    /**
     * 付费
     */
    private int payment;
    /**
     * 获客
     */
    private int customerAcquisition;
    /**
     * 次留
     */
    private int nextStay;
    /**
     * 访问
     */
    private int visits;
    /**
     * 认证
     */
    private int authentication;
    /**
     * 下单
     */
    private int placeOrder;
    /**
     * 完单
     */
    private int finishTheOrder;
    private long actionTime;
    /**
     * 消耗
     */
    private BigInteger basePrice;


    public String getEvent() {
        return event;
    }

    public String getTimeKeyRes() {
        return StringUtil.checkStrLength(timeKeyRes, 50);
    }

    public String getCallbackUrl() {
        return StringUtil.checkStrLength(callbackUrl, 3000);
    }

    public String getCaid() {
        return StringUtil.checkStrLength(caid, 50);
    }

    public String getCaid1() {
        return StringUtil.checkStrLength(caid1, 50);
    }

    public String getLastCaid() {
        return StringUtil.checkStrLength(lastCaid, 50);
    }

    public String getPrevCaid() {
        return StringUtil.checkStrLength(prevCaid, 50);
    }

    public String getIdfa() {
        return StringUtil.checkStrLength(idfa, 50);
    }

    public String getImei() {
        return StringUtil.checkStrLength(imei, 50);
    }

    public String getOaid() {
        return StringUtil.checkStrLength(oaid, 100);
    }

    public String getOaidMd5() {
        return StringUtil.checkStrLength(oaidMd5, 40);
    }

    public String getAndroidid() {
        return StringUtil.checkStrLength(androidid, 50);
    }

    public String getMac() {
        return StringUtil.checkStrLength(mac, 50);
    }

    public String getIp() {
        return StringUtil.checkStrLength(ip, 32);
    }

    public String getTs() {
        return StringUtil.checkStrLength(ts, 50);
    }

    public String getTsMs() {
        return StringUtil.checkStrLength(tsMs, 50);
    }

    public String getUa() {
        return StringUtil.checkStrLength(ua, 2000);
    }

    public String getAdvId() {
        return StringUtil.checkStrLength(advId, 50);
    }

    public String getGroupId() {
        return StringUtil.checkStrLength(groupId, 50);
    }

    public String getPlanId() {
        return StringUtil.checkStrLength(planId, 50);
    }

    public String getCreativeId() {
        return StringUtil.checkStrLength(creativeId, 50);
    }

    public String getImpresssId() {
        return StringUtil.checkStrLength(impresssId, 50);
    }

    public String getClickId() {
        return StringUtil.checkStrLength(clickId, 50);
    }

    public String getReqId() {
        return StringUtil.checkStrLength(reqId, 50);
    }

    public String getMarke() {
        return StringUtil.checkStrLength(marke, 32);
    }

    public String getModel() {
        return StringUtil.checkStrLength(model, 32);
    }

    public String getUserId() {
        return StringUtil.checkStrLength(userId, 100);
    }

    public String getUserType() {
        return StringUtil.checkStrLength(userType, 15);
    }
}
