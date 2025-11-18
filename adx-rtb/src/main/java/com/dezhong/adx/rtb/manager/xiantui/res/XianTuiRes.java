package com.dezhong.adx.rtb.manager.xiantui.res;

import com.dezhong.adx.rtb.manager.xiantui.res.bean.XianTuiSeatBidRes;
import lombok.Data;

import java.util.List;

@Data
public class XianTuiRes {
    /**
     * responseid，必须和 requestid 保持一致
     */
    private String id;
    /**
     * seatbid 列表,如果参与竞价,必须包含一个
     * seatbid
     */
    private List<XianTuiSeatBidRes> seatbid;
    /**
     * 由 SSP 生成的 response id,用于
     */
    private String bidid;
    /**
     * 无广告返回的原因
     */
    private String msg;
    /**
     * 无广告时返回 false
     */
    private Boolean returnx;
}
