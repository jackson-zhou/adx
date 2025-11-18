package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAAssetsReqBean {
    /*Y	原生广告模板 ID（参照附录 6）*/
    private String id;
    /*N	原生广告位宽限制*/
    private Integer w;
    /*N	原生广告位高限制*/
    private Integer h;
    /*N	标题最小长度*/
    private Integer titlemin;
    /*N	标题最大长度*/
    private Integer titlemax;
    /*N	描述最小长度*/
    private Integer descmin;
    /*N	描述最大长度*/
    private Integer descmax;
    /*N	拓展字段*/
    private TuiAAssetsExtReqBean ext;
}
