package com.dezhong.adx.rtb.manager.wangxiang.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/12/28 18:29.
 */
@Data
public class WangXiangSeatBidRes {
    /**
     * 出价对象数组
     */
    private List<WangXiangBidRes> bid;
    /**
     * 席位
     */
    private String seat;
    /**
     * 扩展字段
     */
    private Object ext;
}
