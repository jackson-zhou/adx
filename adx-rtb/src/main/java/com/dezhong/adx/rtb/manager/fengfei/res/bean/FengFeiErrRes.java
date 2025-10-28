package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

/**
 * @author by szl Created on 2022/11/21 12:03.
 */
@Data
public class FengFeiErrRes {
    /**
     * 错误状态码，详见附属说明 - 4.3 错误信息
     */
    private Integer code;
    /**
     * 错误说明
     */
    private String msg;
}
