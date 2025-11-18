package com.dezhong.adx.rtb.manager.unite.res.bean;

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
public class UniteSeatBidResBean {
    /** 响应信息 */
    private List<UniteBidResBean> bid;
}
