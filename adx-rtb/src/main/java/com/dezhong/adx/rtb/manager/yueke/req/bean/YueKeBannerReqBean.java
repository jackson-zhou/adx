package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeBannerReqBean {
    /*Y     广告位图片所要求的宽度: 单位:像素 px*/
    private Integer w;
    /*Y     广告位图片所要求的高度: 单位:像素 px*/
    private Integer h;
    /*N     流量售卖位在设备屏幕上显示的位置编号，默认: 0*/
    private Integer pos;
    /*N     图片类型编号，主图默认:"3"*/
    private Integer type;
    /*N     默认填写: image/gif，image/jpeg，image/jpg，image/png*/
    private List<String> mimes;
}
