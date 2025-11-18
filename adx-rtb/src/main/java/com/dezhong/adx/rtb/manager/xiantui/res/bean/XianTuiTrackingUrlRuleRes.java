package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

@Data
public class XianTuiTrackingUrlRuleRes {
    /**
     * 1,dsp
     * 2,第三方检测（秒针、Ad）
     */
    private Integer provider;
    /**
     * 监测 url
     */
    private String url;
}
