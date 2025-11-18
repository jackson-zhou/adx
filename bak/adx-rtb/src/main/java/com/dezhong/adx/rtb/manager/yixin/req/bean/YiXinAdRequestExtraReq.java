package com.dezhong.adx.rtb.manager.yixin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/20 18:16
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YiXinAdRequestExtraReq {
    /**
     * ⻚⾯token
     */
    private String token;
    /**
     * ⻚⾯类型 ans art qus vip_c vip_v vip_pay
     */
    private String type;
    /**
     * 当前⻚⾯来源
     */
    private String source;
}
