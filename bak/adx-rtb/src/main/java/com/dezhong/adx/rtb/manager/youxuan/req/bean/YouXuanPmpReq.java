package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:18
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanPmpReq {
    /**
     * 交易信息
     */
    private List<YouXuanDealReq> deals;
}
