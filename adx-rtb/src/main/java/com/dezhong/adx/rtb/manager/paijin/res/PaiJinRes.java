package com.dezhong.adx.rtb.manager.paijin.res;

import com.dezhong.adx.rtb.manager.paijin.res.bean.PaiJinAdsRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/13 16:32.
 */
@Data
public class PaiJinRes {
    /**
     * 请求ID
     */
    private String requestId;
    /**
     * 请求应答码
     *
     * 0-请求成功，有广告填充
     *
     * 1-请求成功，无广告填充
     */
    private String errorCode;
    /**
     * 请求应答消息
     */
    private String msg;
    /**
     * 广告对象信息
     */
    private List<PaiJinAdsRes> ads;
}
