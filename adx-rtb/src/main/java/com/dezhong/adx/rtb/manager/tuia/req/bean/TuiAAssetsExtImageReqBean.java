package com.dezhong.adx.rtb.manager.tuia.req.bean;
import lombok.Data;

import java.util.List;

@Data
public class TuiAAssetsExtImageReqBean {
    /*N	支持的素材文件格式,通常包括（jpg,jpeg,png,gif）*/
    private List<String> mimes;
    /*N	素材图片宽限制*/
    private Integer w;
    /*N	素材图片高限制*/
    private Integer h;
}
