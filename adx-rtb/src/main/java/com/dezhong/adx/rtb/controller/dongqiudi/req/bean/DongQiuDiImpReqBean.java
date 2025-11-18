package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiImpReqBean {
    /** 本次竞价售卖位置描述编号，从 1 开始，例如：1，2 ...，但不仅限于数字，可用随机字符串保证唯一性即可 */
    private String id;
    /** 本次竞价流量售卖位置的真实宽度数值信息，单位：像素 */
    private Integer aw;
    /** 本次竞价流量售卖位置的真实高度数值信息，单位：像素 */
    private Integer ah;
    /** 本次竞价流量售卖位置编号信息 */
    private Integer tagId;
    /** 本次竞价底价信息，每千次曝光底价，单位:分，默认币种人民币，默认：0，例如: 400 代表 4 元，850 代表 8.5 元 */
    private Integer bidFloor;
    /** 图片广告，当流量售卖位为 "开屏"，"插屏" 和“横幅”广告样式时，请采用该字段进行设置传输 */
    private DongQiuDiBannerReqBean banner;
    /** 视频广告，当流量售卖位为“激励视频”广告样式时，请采用该字段进行设置传输 */
    private DongQiuDiVideoReqBean video;
    /** 原生广告，当流量售卖位为“图文信息流”或“视频信息流”广告样式时，请采用该字段进行设置传输 */
    @JSONField(name = "native")
    private DongQiuDiNativeReqBean nativex;
    /** 物料类型，流量售卖位置所支持的物料类型，(MVB:视频物料，MGT:图文物料，MGB:仅图物料 和 MTB:仅文物料) */
    private List<String> mts;

}
