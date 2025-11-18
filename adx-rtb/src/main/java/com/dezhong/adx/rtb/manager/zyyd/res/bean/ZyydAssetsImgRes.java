package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydAssetsImgRes {

    /** 图片url */
    private String url;
    /** 图片宽度， 单位象素 */
    private Integer w;
    /** 图片最小宽度， 单位象素 */
    private Integer wmin;
    /** 图片高度， 单位象素 */
    private Integer h;
    /** 图片最小高度， 单位象素 */
    private Integer hmin;
    /** 图片类型 1. ICON 表示logo等小图标 3. MAIN 素材的图片 (如信息流广告中的广告主LOGO,三图, 则1代表LOGO,3代表其他三图) */
    private Integer type;
}
