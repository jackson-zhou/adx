package com.dezhong.adx.rtb.manager.leyi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 12:05
 */
@Data
public class LeYiSeatBidRes {
    /**
     * 响应信息
     */
    private List<LeYiBidRes> bid;
    /**
     * 一般填充参与此次竞价的广告主 ID,用于日志和行为跟
     * 踪
     */
    private String seat;
}
