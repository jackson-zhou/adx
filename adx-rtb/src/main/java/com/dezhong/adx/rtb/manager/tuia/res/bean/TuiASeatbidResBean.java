package com.dezhong.adx.rtb.manager.tuia.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiASeatbidResBean {
    /*Y		广告请求的应答结果*/
    private List<TuiABidResBean> bid;
    /*N		保留字段*/
    private String ext;
}
