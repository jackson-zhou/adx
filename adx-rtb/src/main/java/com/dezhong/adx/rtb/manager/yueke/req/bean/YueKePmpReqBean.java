package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKePmpReqBean {
    /*Y    私有拍卖: 1:是 0:否*/
    private Integer private_auction;
    /*Y    `私有交易，流量采买标准描述信息 `*/
    private List<YueKeDealReqBean> deals;
}
