package com.dezhong.adx.rtb.controller.dongqiudi.res;

import com.dezhong.adx.rtb.controller.dongqiudi.res.bean.DongQiuDiSeatBidResBean;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiRes {

    /** 本次广告竞价响应编号	该字段值与广告本次竞价请求编号信息保持一致 */
    private String id;
    /** 本次广告竞价用户编号	该字段代表该用户在我方平台上的唯一识别码，即：用户指纹 */
    private String ci;
    /** 本次广告返回样式信息	返回的广告样式信息，例如: 开屏，横幅，插屏，原生 及 激励视频 */
    private String ms;
    /** 本次广告竞价执行编号	该字段编号由 "懂球帝联盟" 广告交易平台自动生成，用于广告整个生命周期的追踪 */
    private String bidId;
    /** 本次广告参与竞价信息	参与本次广告实时竞价的参竞信息，其中包含物料描述信息及广告主相关信息 */
    private List<DongQiuDiSeatBidResBean> seats;
    /** 本次广告渲染模板引擎	执行本次广告物料渲染的模板引擎信息，该字段目前仅针对 JS-SDK 有效 */
    private String template;
    /** 广告渲染样式布局信息	执行本次广告物料渲染的样式布局信息，该地段目前仅针对 JS-SDK 和 移动端 SDK 有效 */
    private DongQiuDiLayoutsResBean layouts;


}
