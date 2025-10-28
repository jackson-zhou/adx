package com.dezhong.adx.rtb.controller.alliance.req;

import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceAppReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceDeviceReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceImpReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceUserReqBean;
import lombok.Data;

import java.util.List;

/**
 * 联盟请求实体
 *
 * @author by cjf on 2021/04/04.
 */
@Data
public class AllianceBidReq {

    // @formatter:off
    /** 竞价请求的唯一标识，竞价系统提供. */
    private String id;
    /** 接口版本号，填 1.0.0 */
    private String version;
    /** Imp 数组对象，至少含一个对象 */
    private List<AllianceImpReqBean> imp;
    /** 应用详情对象 */
    private AllianceAppReqBean app;
    /** 承载曝光的用户设备信息对象. */
    private AllianceDeviceReqBean device;
    /** 设备用户（广告受众）对象 */
    private AllianceUserReqBean user;
    private Integer test;
    /** 超时时间，单位毫秒，默认300ms */
    private Integer tmax;
    // @formatter:on
}
