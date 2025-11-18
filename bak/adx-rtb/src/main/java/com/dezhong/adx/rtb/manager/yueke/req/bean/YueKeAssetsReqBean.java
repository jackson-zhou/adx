package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeAssetsReqBean {
    /* Y    编号信息，从 1 开始递增，例如:1，2，3，4 ... ...*/
    private Integer id;
    /* N    `标题信息，对标题信息有要求时该字段必填 `*/
    private YueKeTitleReqBean title;
    /*  N    描述信息，品牌信息，当广告样式为 "原生图文" 或者 "激励视频" 时，必填项*/
    private YueKeDataReqBean data ;
    /*  N    图片内容信息要求，当广告样式为图文广告或者图片广告时必填*/
    private YueKeImgReqBean yueKeImgReqBean;
    /* N    视频广告采买标准描述信息，当广告样式为“视频信息流”时，该字段为必填选项*/
    private YueKeVideoReqBean video;
    /* N    强制状态，1:必须准守 0:选择遵守 默认:0*/
    private Integer required ;
}
