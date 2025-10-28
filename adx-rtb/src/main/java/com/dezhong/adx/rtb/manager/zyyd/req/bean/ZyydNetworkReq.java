package com.dezhong.adx.rtb.manager.zyyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZyydNetworkReq {
    /** 联网方式 0: 其它 1: WIFI， 2: 2G， 3: 3G， 4: 4G */
    private Integer type;
    /** 运营商 0: 其它，1: 移动，2:联通，3: 电信 */
    private Integer operator;
}
