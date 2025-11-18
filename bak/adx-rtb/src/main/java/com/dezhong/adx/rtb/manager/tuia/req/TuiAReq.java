package com.dezhong.adx.rtb.manager.tuia.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAAppReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiADeviceReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAExtReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAImpReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiASiteReqBean;
import com.dezhong.adx.rtb.manager.tuia.req.bean.TuiAUserReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TuiAReq extends BasicBidRequest {
    /*Y		Bid Request 唯一 ID，一次请求一个 ID，30 个字符内*/
    private String id;
    /*Y		标识广告位曝光的 IMP 对象列表*/
    private List<TuiAImpReqBean> imp;
    /*N		Site 流量方对象，只针对 website 流量时存在*/
    private TuiASiteReqBean site;
    /*N		APP 流量方对象，只针对 app 流量时存在*/
    private TuiAAppReqBean app;
    /*Y		描述用户的设备信息*/
    private TuiADeviceReqBean device;
    /*N		投放受众的用户信息描述*/
    private TuiAUserReqBean user;
    /*N		标记返回链接是否必须 https(0 = 否,1 =是)，默认 0*/
    private Integer secure;
    /*N		广告行业黑名单*/
    private List<String> bcat;
    /*N		扩展对象*/
    private TuiAExtReqBean ext;
}
