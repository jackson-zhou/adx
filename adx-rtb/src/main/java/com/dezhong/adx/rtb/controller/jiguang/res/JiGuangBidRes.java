package com.dezhong.adx.rtb.controller.jiguang.res;

import com.dezhong.adx.rtb.controller.jiguang.res.bean.JiGuangBidBeanRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/6 15:02
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JiGuangBidRes {
    /**
     * 对应请求中的id
     */
    private String req_id;
    /**
     * 竞价详情
     */
    private List<JiGuangBidBeanRes> bid;
    /**
     * 未竞价原因，枚举值如下：
     * 1-无有效广告；2-底价过高；3-非正常流量；4-不支持流量；5-其他
     */
    private Integer nbr;

}
