package com.dezhong.adx.rtb.manager.leyi.res;

import com.dezhong.adx.rtb.manager.leyi.res.bean.LeYiSeatBidRes;
import lombok.Data;

import java.util.List;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 10:32
 */
@Data
public class LeYiRes {
    /**
     * 与 BidRequest 保持-致，用于 上 游 将 Response 和
     * Request 进行匹配
     */
    private String id;
    /**
     * SSP 生成的响应ID，用于日
     * 志和行为跟踪
     */
    private String bidid;
    /**
     * SeatBid 对象列表， 如果
     * SSP 有填充，则列表中至少会包含一个SeatBid 对象
     */
    private List<LeYiSeatBidRes> seatbid;
    /**
     * 0 表示成功，仅非 0 状态下
     * 在返回结果中输出该数据
     */
    private Integer errorcode;
}
