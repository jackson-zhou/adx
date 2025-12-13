package com.dezhong.adx.rtb.manager.sanliuling.res;

import com.dezhong.adx.rtb.manager.sanliuling.res.bean.SanliulingAdsRes;
import lombok.Data;

import java.util.List;

@Data
public class SanliulingRes {
    /**
     * 填充AdReq中的bid，32字节的字符串
     * 类型：string
     * 必填：Y
     */
    private String bid;

    /**
     * Ads对象列表，多赢返回的广告列表
     * 类型：list of object
     * 必填：有广告返回：Y
     * 描述：选择AdReq.adspaces中的一个或者多个广告位填充广告，若没有广告返回则本字段不会填充
     */
    private List<SanliulingAdsRes> ads;

    /**
     * 请求出错时的错误码，用于问题排查
     * 类型：int64
     * 描述：int OK = 0; //正常
     */
    private Long error_code;
}
