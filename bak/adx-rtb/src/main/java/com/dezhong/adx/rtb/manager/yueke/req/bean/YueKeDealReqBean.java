package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeDealReqBean {
    /* Y    交易编号，生成方式:随机字符串的 MD5 加密小写*/
    private Integer id       ;
    /* Y    结算方式，1:第一价格 2:第二价格 3:bidfloor的值为交易价格*/
    private Integer at       ;
    /* N    订单价格，单位:分*/
    private Float bidfloor ;
}
