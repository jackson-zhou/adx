package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiAAssetsExtReqBean {
    /*N	图片素材属性要求*/
    private TuiAAssetsExtImageReqBean image;
    /*N	音视频素材属性要求*/
    private TuiAAssetsExtVideo video;
    /*N	icon 属性要求*/
    private TuiAAssetsExtIconReqBean icon;

}
