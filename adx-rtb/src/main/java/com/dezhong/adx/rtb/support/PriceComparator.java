package com.dezhong.adx.rtb.support;

import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.util.ObjectUtil;

import java.util.Comparator;

/**
 * 价格排序
 *
 * @author by cjf on 2021/08/22.
 */
public class PriceComparator implements Comparator<BidResponse> {

    @Override
    public int compare(BidResponse o1, BidResponse o2) {
        Integer v1 = ObjectUtil.isNotNullNotZero(o1.getBasePrice()) ? o1.getBasePrice() : 0;
        Integer v2 = ObjectUtil.isNotNullNotZero(o2.getBasePrice()) ? o2.getBasePrice() : 0;
        return v1.compareTo(v2);
    }

}
