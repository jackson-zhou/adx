package com.dezhong.adx.rtb.manager.ruidifuer.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAdslotReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErApiVersionReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErAppReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErDeviceReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErGpsReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErNetworkReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErWebReqBean;
import com.dezhong.adx.rtb.manager.ruidifuer.req.bean.RuiDiFuErWifiReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErReq extends BasicBidRequest {
    /*	必填	请求 id，媒体侧生成，需确保全局唯一，最大长度为 36 位*/
    private String request_id;
    /*	必填	广告位信息*/
    private RuiDiFuErAdslotReqBean adslot;
    /*	必填	API 版本信息*/
    private RuiDiFuErApiVersionReqBean api_version;
    /*	必填	应用参数信息*/
    private RuiDiFuErAppReqBean app;
    /*	必填	设备参数信息*/
    private RuiDiFuErDeviceReqBean device;
    /*	必填	移动网络参数信息*/
    private RuiDiFuErNetworkReqBean network;
    /*	必填	GPS 参数信息*/
    private RuiDiFuErGpsReqBean gps;
    /*	必填	无线网络参数信息*/
    private RuiDiFuErWifiReqBean wifi;
    /*	选填	是否支持返回 https 物料。(1：http，2：https，默认 1)	1*/
    private Integer request_protocol_type;
    /*	必填	是否支持deeplink 唤醒，(true：支持，false：不支持，默认 false)	true*/
    private Boolean support_deeplink;
    /*	选填	Web 页面特征*/
    private RuiDiFuErWebReqBean web;

}
