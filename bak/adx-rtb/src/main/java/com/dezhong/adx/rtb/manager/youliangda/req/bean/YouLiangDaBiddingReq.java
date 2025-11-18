package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaBiddingReq {
    /**
     * 计价⽅式,默认类型为1，cpm
     */
    private Integer biddingType;
    /**
     * 实时竞价价格，按计价⽅式出价，单位：元/cpm
     */
    private Double price;
}
