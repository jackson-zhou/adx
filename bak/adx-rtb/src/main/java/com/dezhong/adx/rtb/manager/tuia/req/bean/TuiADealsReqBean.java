package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiADealsReqBean {
    /*Y		Dealid*/
    private String id;
    /*Y		竞价方式，目前只能是 1，竞价最高的 deal 获得成功，取最高出价作为胜出价*/
    private Integer at;
    /*Y		Deal 出价 单位 分/CPM*/
    private Integer price;

}
