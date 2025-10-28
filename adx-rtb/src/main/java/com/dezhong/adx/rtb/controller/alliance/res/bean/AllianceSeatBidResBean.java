package com.dezhong.adx.rtb.controller.alliance.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllianceSeatBidResBean {
    /** 响应信息 */
    private List<AllianceBidResBean> bid;
}
