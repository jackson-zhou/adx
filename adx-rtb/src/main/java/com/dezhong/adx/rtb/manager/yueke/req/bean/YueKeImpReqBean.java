package com.dezhong.adx.rtb.manager.yueke.req.bean;

import com.fasterxml.jackson.annotation.JsonAlias;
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
public class YueKeImpReqBean {
    /*  Y    售卖广告位置描述编号，从 1 递增，默认:1*/
    private String id;
    /*  Y    广告位置的真实宽度，单位:像素 px*/
    private Integer aw;
    /*  Y    广告位置的真实高度，单位:像素 px*/
    private Integer ah;
    /*  Y    广告位置 ID，该信息由智友广告交易系统提供*/
    private String tagid;
    /*  N    竞价底价信息，每千次曝光底价，单位:分，默认币种 CNY，默认:0*/
    private Float bidfloor;
    /*  N    纯图片类广告，当广告位为 "开屏"，"插屏" 和“横幅”样式时必填*/
    private YueKeBannerReqBean banner;
    /*  N    视频广告，当广告位为“激励视频”样式时必填*/
    private YueKeVideoReqBean video;
    /*  N    原生广告，当广告位为“图文信息流”或“视频信息流”样式时必填*/
    @JsonAlias(value = "native")
    private YueKeNativeReqBean nativeObj;
    /*  N    私有交易，PD(保价模式)，PDB(保价保量模式) 时，该字段为必填*/
    private YueKePmpReqBean pmp;
    /*  N    物料类型，(MVB:视频物料，MGT:图文物料，MGB:仅图物料 和 MTB:仅文物料)*/
    private List<String> mts;
}
