package com.dezhong.adx.rtb.controller.dongqiudi.req;

import com.dezhong.adx.rtb.controller.dongqiudi.enums.DongQiuDiSlotTypeEnum;
import com.dezhong.adx.rtb.controller.dongqiudi.req.bean.*;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiReq {

    /** 竞价编号，用于流程追踪，生成方式:随机字符串的 MD5 加密小写 */
    private String id;
    /** 当前广告协议版本: 针对本文档开发，默认填写 " 1.0.6 " */
    private String version;
    /** 本次竞价请求的售卖位置描述信息数组，至少要存在一个描述对象 */
    private List<DongQiuDiImpReqBean> imps;
    /** 站点信息，当流量类型为 " 移动网页流量 " 时，该字段信息务必必填 */
    private DongQiuDiSiteReqBean site;
    /** 应用信息，当流量类型为 " 移动应用流量 " 时，该字段信息务必填写 */
    private DongQiuDiAppReqBean app;
    /** 设备信息，当流量类型为 " 移动应用流量 " 时，该字段信息务必填写 */
    private DongQiuDiDeviceReqBean device;
    /** 用户信息，该用户会看到本次 Impression 曝光，请求时完善该部分信息有利于增加广告填充率 */
    private DongQiuDiUserReqBean user;
    /** 拍卖类型，1:GFP (第一价格)   2：GSP (第二价格) */
    private Integer at;
    /** 流量类型，本次请求是否是此时流量，0 代表测试流量，1 代表正式流量 */
    private Integer test;
    /** 超时时间，本次广告竞价请求，允许的最大超时时间，单位: 毫秒 */
    private Integer tMax;
    /** 扩展描述，针对 "一键调起"，"一键下载" 及 "上报协议" 等信息的采集 */
    private DongQiuDiExtReqBean ext;
    /** 系统默认语言，默认值: zh-CN */
    private String language;

    private DongQiuDiSlotTypeEnum slotType;
}












