package com.dezhong.adx.rtb.manager.unite.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.unite.req.bean.UniteAppReqBean;
import com.dezhong.adx.rtb.manager.unite.req.bean.UniteDeviceReqBean;
import com.dezhong.adx.rtb.manager.unite.req.bean.UniteImpReqBean;
import com.dezhong.adx.rtb.manager.unite.req.bean.UniteUserReqBean;
import lombok.*;

import java.util.List;

/**
 * @author by cjf on 2021/08/10.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UniteBidReq extends BasicBidRequest {
    // @formatter:off
    /** 竞价请求的唯一标识，竞价系统提供. */
    private String id;
    /** 接口版本号，填 1.0.0 */
    private String version;
    /** Imp 数组对象，至少含一个对象 */
    private List<UniteImpReqBean> imp;
    /** 应用详情对象 */
    private UniteAppReqBean app;
    /** 承载曝光的用户设备信息对象. */
    private UniteDeviceReqBean device;
    /** 设备用户（广告受众）对象 */
    private UniteUserReqBean user;
    /** 超时时间，单位毫秒，默认300ms */
    private Integer tmax;
    // @formatter:on
}
