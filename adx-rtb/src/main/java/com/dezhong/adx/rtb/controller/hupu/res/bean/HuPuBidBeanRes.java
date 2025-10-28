package com.dezhong.adx.rtb.controller.hupu.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuBidBeanRes {

    /** DSP对该次出价分配的ID */
    private String id;
    /** 关联的竞价请求中的Imp对象的ID */
    private String impid;
    /** 参与竞价的原生广告创意信息 */
    @JSONField(name = "native")
    private HuPuBidNativeBeanRes nativex;
    /** DSP出价，单位是分/千次曝光，即CPM */
    private Integer price;
    /** 胜出通知地址 */
    private String nurl;
    /** DSP系统中的创意ID，对于后审核的创意(即动态创意)，这个字段可以留作历史查证。保证在DSP侧的ID唯一性，作为竞价时的唯一创意ID */
    private String crid;
    /** DSP参加的deal id */
    private String dealid;
    /** 扩展字段 */
    private HuPuBidExtBeanRes ext;
}
