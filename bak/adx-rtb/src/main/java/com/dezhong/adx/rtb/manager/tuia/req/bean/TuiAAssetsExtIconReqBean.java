package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiAAssetsExtIconReqBean {
    /*N	icon 支持的文件格式,通常包括（jpg,jpeg,png,gif）*/
    private List<String> mimes;
    /*N	icon 图片宽限制*/
    private Integer w;
    /*N	icon 图片高限制*/
    private Integer h;

}
