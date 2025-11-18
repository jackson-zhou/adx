package com.dezhong.adx.rtb.manager.hongtudongli.res;

import com.dezhong.adx.rtb.manager.hongtudongli.res.bean.HongTuDongLiSeatbidRes;
import lombok.Data;

/**
 * @author by szl on 2022/11/22 16:17.
 */
@Data
public class HongTuDongLiRes {
    /**
     * 请求 id，对应媒体请求的id
     */
    private String id;
    /**
     * 我方生成的 bid id
     */
    private String bidid;
private HongTuDongLiSeatbidRes seatbid;
}
