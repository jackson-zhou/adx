package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

import java.util.List;
@Data
public class SanliulingNativeRes {
    
    /**
     * Title对象
     * 类型：object
     * 必填：一般情况下：Y
     * 描述：Title对象，多赢返回的标题的详细信息
     */
    private SanliulingTitleRes title;
    
    /**
     * 描述
     * 类型：string
     * 必填：一般情况下：Y
     * 描述：描述
     */
    private String desc;
    
    /**
     * 文字按钮
     * 类型：string
     * 必填：N
     * 描述：文字按钮
     * 示例：立即购买
     */
    private String buttonTxt;
    
    /**
     * 图片列表
     * 类型：list of object<Img>
     * 必填：N
     * 描述：图片列表，用于多图广告
     */
    private List<SanliulingImgRes> imgList;
    
    /**
     * 视频对象
     * 类型：Vid object
     * 必填：N
     * 描述：视频广告时返回
     */
    private SanliulingVidRes vid;
}