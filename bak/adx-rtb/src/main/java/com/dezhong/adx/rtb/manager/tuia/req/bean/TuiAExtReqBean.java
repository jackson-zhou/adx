package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAExtReqBean {
    //	N	广告位支持的交互类型：1=网页打开；（默认）2=网页打开+点击下载；3=网页打开+deeplink；4=(网页打开+点击下载+deeplink)
    private Integer atype;
}
