package com.dezhong.adx.rtb.controller.fangge.res;

import com.dezhong.adx.rtb.controller.fangge.res.bean.FangGeBidRes;
import com.dezhong.adx.rtb.controller.fangge.res.bean.FangGeSeatBidRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/3/13 18:07.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeRes {
    private String id;
    /**
     * code=0表示成功
     */
    private Integer code;
    private String msg;
    private List<FangGeSeatBidRes> seat_bid;
    private String bidid;
}
