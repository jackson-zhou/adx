package com.dezhong.adx.rtb.manager.yueke.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeAppReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeDeviceReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeExtReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeImpReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeSiteReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeUserReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeReq extends BasicBidRequest {
    /*Y    请求唯一编号，生成方式:随机字符串的 MD5 加密小写*/
    private String id;
    /*Y    当前广告协议版本: 针对本文档开发，默认:" 2.0.0"*/
    private String version;
    /*Y    竞价售卖广告位置信息，至少要存在一个描述对象*/
    private List<YueKeImpReqBean> imp;
    /*N    站点信息，当流量类型为 " 移动网页流量 " 时必填*/
    private YueKeSiteReqBean site;
    /*Y    应用信息，当流量类型为 " 移动应用流量 " 时必填*/
    private YueKeAppReqBean app;
    /*Y    设备信息，当流量类型为 " 移动应用流量 " 时必填*/
    private YueKeDeviceReqBean device;
    /*N    用户信息，完善该部分信息有利于增加广告填充率*/
    private YueKeUserReqBean user;
    /*N    拍卖类型，1:GFP(第一价格) 2:GSP(第二价格) 默认:2*/
    private Integer at;
    /*N    流量类型，请求是否是测试流量，0代表测试流量，1代表正式流量 默认:1*/
    private Integer test;
    /*N    超时时间，本次广告竞价请求，允许的最大超时时间，单位: 毫秒*/
    private Integer tmax;
    /*Y    扩展描述，针对 "一键调起"，"一键下载" 及 "上报协议" 等信息的采集*/
    private YueKeExtReqBean ext;
}
