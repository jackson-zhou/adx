package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2022/11/22 18:36.
 */
@Data
public class HongTuDongLiSeatbidRes {
    /**
     * 针对 imp 的 bid 信息
     */
    private List<HongTuDongLiBidRes> bid;
}
