package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiABannerReqBean {
    /*N		广告位顺序 ID，一般从 1 开始*/
    private Integer id;
    /*Y		支持的素材文件格式,通常包括（jpg,jpeg,png,gif）*/
    private List<String> mimes;
    /*Y		广告位宽*/
    private Integer w;
    /*Y		广告位高*/
    private Integer h;

}
