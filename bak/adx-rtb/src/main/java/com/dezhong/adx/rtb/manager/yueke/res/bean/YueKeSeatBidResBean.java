package com.dezhong.adx.rtb.manager.yueke.res.bean;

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
public class YueKeSeatBidResBean {
    /*    必须 由系统自动生成*/
    private String id    ;
    /*    Y    广告对象，每一个 bid 均对应这个请求描述信息中 IMP*/
    private List<YueKeBidResBean> bid   ;
    /*     N    赢价分组状态，0:单独 Bid 赢价， 1:全部 Bid 均赢价*/
    private Integer group ;
    /*    N    广告主 ID，本次广告请求参与出价的广告主编号*/
    private String seat  ;
}
