package com.dezhong.adx.rtb.manager.maihan.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanDeviceReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanNetworkReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanPosReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanGeoReqBean;
import com.dezhong.adx.rtb.manager.maihan.req.bean.MaiHanMediaReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanReq extends BasicBidRequest {
    /*	必填	API版本号 当前版本 2.5.4*/
    private String api_version;
    /*	必填	广告位对象*/
    private MaiHanPosReqBean pos;
    /*	必填	媒体对象*/
    private MaiHanMediaReqBean media;
    /*	必填	设备对象*/
    private MaiHanDeviceReqBean device;
    /*	必填	网络环境对象*/
    private MaiHanNetworkReqBean network;
    /*	选填	地理位置对象*/
    private MaiHanGeoReqBean geo;
}
