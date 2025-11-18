package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeUserReqBean {
    /* Y    用户编号*/
    private String id;
    /* N    用户常驻地理位置信息*/
    private YueKeGeoReqBean geo;
    /* N    用户数据，暂未使用*/
    private YueKeDataReqBean data;
    /* N    关键字列逗号分隔*/
    private String keywords;
}
