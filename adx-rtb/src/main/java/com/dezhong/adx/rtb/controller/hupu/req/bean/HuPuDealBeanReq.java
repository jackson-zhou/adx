package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuDealBeanReq {
    /** 直接交易的唯一ID */
    private String id;
    /** 本次展示的最低竞价，以CPM为单位 */
    private String bidfloor;
    /** 可选的覆盖竞价请求中的竞拍类型， 1表示第一价格竞拍，2标识第二价格竞拍 */
    private Integer at;
}
