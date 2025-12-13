package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingCaidReq {
    /**
     * CAID版本
     * 类型：string
     * 必填：Y
     * 描述：CAID版本号
     */
    private String ver;

    /**
     * CAID值
     * 类型：string
     * 必填：Y
     * 描述：CAID值
     */
    private String caid;
}