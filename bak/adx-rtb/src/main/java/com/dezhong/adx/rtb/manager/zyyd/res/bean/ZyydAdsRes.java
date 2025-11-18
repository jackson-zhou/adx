package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydAdsRes {


    private String id;
    @JSONField(name = "native")
    private ZyydNativeRes nativex;
    //1 落地页 2 APP下载
    private Integer ad_type;
    /**
     * 价格（单位分）
     */
    private Integer price;
    /**
     * 广告主id
     */
    private String adid;
}
