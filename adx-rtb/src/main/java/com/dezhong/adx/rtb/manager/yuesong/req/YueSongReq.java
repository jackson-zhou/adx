package com.dezhong.adx.rtb.manager.yuesong.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongDeviceReqBean;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongMediaReqBean;
import com.dezhong.adx.rtb.manager.yuesong.req.bean.YueSongNetworkReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongReq extends BasicBidRequest {
    /*必填 	每个请求 id，保证每次请求都唯一*/
    private String reqid;
    /*必填 	合作方式 0:cps 	 2:rtb 竞价*/
    private String cootype;
    /*选填 	竞价价格,单位元,竞价时必填*/
    private Float floor;
    /*必填 	媒体信息对象*/
    private YueSongMediaReqBean media;
    /*必填 	设备信息对象*/
    private YueSongDeviceReqBean device;
    /*必填 	网络信息对象*/
    private YueSongNetworkReqBean network;
}
