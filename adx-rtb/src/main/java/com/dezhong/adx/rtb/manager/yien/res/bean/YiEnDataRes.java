package com.dezhong.adx.rtb.manager.yien.res.bean;

import lombok.Data;

/**
 * @author Szl Create on 2022/10/04 14:01
 */
@Data
public class YiEnDataRes {
    /**
     * 请求 id
     */
    private String requestId;
    /**
     * ad 对象
     */
    private YiEnAdRes ads;
    /**
     * 状态码
     */
    private Integer statusCode;
    /**
     * 广告过期时间戳，单位为秒
     */
    private Integer expirationTime;
}
