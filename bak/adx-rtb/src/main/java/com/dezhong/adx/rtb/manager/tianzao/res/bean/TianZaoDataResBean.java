package com.dezhong.adx.rtb.manager.tianzao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
public class TianZaoDataResBean {
    /*	 Required 请求 id */
    private String requestId;
    /*	 Ad 对象	Required	ad 对象 */
    private List<TianZaoAdResBean> ads;
    /*	Required	状态码 */
    private Integer statusCode;
    /*	Optional 广告过期时间戳，单位为秒 */
    private Integer expirationTime;
}
