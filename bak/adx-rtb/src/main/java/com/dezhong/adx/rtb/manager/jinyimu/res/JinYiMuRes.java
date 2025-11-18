package com.dezhong.adx.rtb.manager.jinyimu.res;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.manager.jinyimu.res.bean.JinYiMuAdRes;
import lombok.Data;

/**
 * @author Szl Create on 2022/08/22 12:08
 */
@Data
public class JinYiMuRes {
    /**
     * responseid，必须和requestid保持一致
     */
    private String id;
    /**
     * 请求中的广告位id
     */
    private String tagid;
    /**
     * 广告返回信息
     */
    private JinYiMuAdRes ad;
    /**
     * 无广告返回的原因
     */
    private String msg;
    /**
     * 无广告时返回false
     */
    @JSONField(name = "return")
    private Boolean returnx;
}
