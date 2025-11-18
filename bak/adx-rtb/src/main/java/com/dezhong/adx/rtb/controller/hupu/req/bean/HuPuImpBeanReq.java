package com.dezhong.adx.rtb.controller.hupu.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuImpBeanReq {
    /** 曝光ID，在当前竞价请求上下文中唯一标识本次展示的标识 */
    private String id;
    /** 广告位ID */
    private Integer tagid;
    /** 底价,单位是分/千次曝光,即CPM */
    private String bidfloor;
    /** native类型的广告位 */
    @JSONField(name = "native")
    private HuPuNativeBeanReq nativex;
    /** Preferred Deal相关参数 */
    private HuPuPmpBeanReq pmp;
    /** secure=1 https url, secure=0 http url,默认0 */
    private Integer secure;
    /** 扩展字段，参看imp.ext字段的说明 */
    private HuPuImpExtBeanReq ext;
    /** 广告位类型 */
    private String pt;

}













