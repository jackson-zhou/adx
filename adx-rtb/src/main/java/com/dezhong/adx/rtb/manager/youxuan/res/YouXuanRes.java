package com.dezhong.adx.rtb.manager.youxuan.res;

import com.dezhong.adx.rtb.manager.youxuan.res.bean.YouXuanSeatbidRes;
import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:02
 */
@Data
public class YouXuanRes {
    /**
     * 请求 id，对应媒体请求的id
     */
    private String id;
    /**
     * 优选智联生成的 bid id
     */
    private String bidid;
    private YouXuanSeatbidRes seatbid;
}
