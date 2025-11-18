package com.dezhong.adx.rtb.manager.yangyang.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangAppReqBean;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangDeviceReqBean;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangImpReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
@AllArgsConstructor
public class YangYangReq extends BasicBidRequest {
    /*	是	本次请求ID，便于流程追踪，建议生成方式：随机字符串的md5加密小写*/
    private String request_id;
    /*	是	当前API版本号，请填写本文档中的最新接口版本号，如：1.0.2*/
    private String version;
    /*	是	媒体应用ID，由洋扬广告提供*/
    private String app_id;
    /*	是	媒体广告位ID，由洋扬广告提供*/
    private String pid;
    /*	是	广告位描述信息*/
    private YangYangImpReqBean imp;
    /*	是	应用信息描述*/
    private YangYangAppReqBean app;
    /*	是	设备信息描述*/
    private YangYangDeviceReqBean device;
}
