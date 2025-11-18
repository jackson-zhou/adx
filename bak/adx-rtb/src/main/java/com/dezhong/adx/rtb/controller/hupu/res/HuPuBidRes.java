package com.dezhong.adx.rtb.controller.hupu.res;

import com.dezhong.adx.rtb.controller.hupu.res.bean.HuPuSeatbidBeanRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuBidRes {

    /** 请求ID */
    private String id;
    /** DSP给出的该次竞价的ID */
    private String bidid;
    /** DSP出价，一组SeatBid对象 */
    private List<HuPuSeatbidBeanRes> seatbid;


}
