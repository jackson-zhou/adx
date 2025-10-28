package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

@Data
public class XianTuiDataRes {
    /**
     * 原生元素内容
     */
    private String value;
    /**
     * 参考请求中的 data type，data 元素的类型，无此字段时会判断为信息流描述
     */
    private Integer type;
}
