package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 15:29
 */
@Data
public class YouXuanSeatbidRes {
    /**
     * 针对 imp 的 bid 信息
     */
    private List<YouXuanBidRes> bid;
}
