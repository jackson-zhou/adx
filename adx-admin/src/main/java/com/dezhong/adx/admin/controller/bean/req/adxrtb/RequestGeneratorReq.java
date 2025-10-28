package com.dezhong.adx.admin.controller.bean.req.adxrtb;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/05/09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestGeneratorReq {
    // 请求DSP的参数必须传且格式不能错误。
    private String json;
    private Integer dspId;
}

