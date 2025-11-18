package com.dezhong.adx.rtb.controller.alliance.res;

import com.dezhong.adx.rtb.controller.alliance.res.bean.AllianceSeatBidResBean;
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
public class AllianceBidRes {

    /** 回填 Request 中的请求id */
    private String id;
    /** DSP响应ID，可用于日志跟踪 */
    private String bidid;
    /** seatbid对象，支持一个 */
    private List<AllianceSeatBidResBean> seatbid;
    /**
     * 1 - 技术错误<br />2 - 非法请求<br />3 - 已知的网络爬虫<br />4 - 怀疑非人为请求<br />5 - IP来自云，数据中心或者代理的IP<br />6 - 不支持的设备类型<br />7 - 来自受限展示者或站点<br />8 - 用户不匹配
     */
    private Integer nbr;
    private Long timing;
}
