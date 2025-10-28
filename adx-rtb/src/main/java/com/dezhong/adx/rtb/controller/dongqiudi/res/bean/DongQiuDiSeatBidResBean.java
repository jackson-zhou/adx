package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiSeatBidResBean {

    /** 响应编号	由系统自动生成 */
    private String id;
    /** 广告曝光编号	流量售卖位广告曝光请求编号，每一个 bid 均对应这个请求描述信息中 IMP */
    private List<DongQiuDiBidResBean> bids;
    /** 赢价分组模式	赢价分组编号，0:单独赢得，单独 Bid 赢价， 1:必须全部赢得，全部Bid 均赢价 */
    private Integer group;
    /** 广告来源编号	针对本次竞价请求，广告主参与竞价的广告主编号信息 */
    private String seat;

}
