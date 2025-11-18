package com.dezhong.adx.rtb.controller.hupu.res.bean;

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
public class HuPuSeatbidBeanRes {
    /** 针对单次曝光的出价，一个Bid对象的数组 */
    private List<HuPuBidBeanRes> bid;
}
