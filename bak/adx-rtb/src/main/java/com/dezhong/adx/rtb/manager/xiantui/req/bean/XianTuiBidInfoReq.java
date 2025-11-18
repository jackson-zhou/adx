package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiBidInfoReq {
    /**
     * 允许的竞价类型（暂时只支持 cpm）
     * 0–cpm
     * 1–cpc
     * –cpd
     */
    private Integer bidtype;
    /**
     * 可接受的底价，单位：分
     * 若 bidtype=cpm,该值表示 cpm 底价若 bidtype=cpc, 该值表示 cpc 底价若 bidtype=cpd, 该值表示 cpd
     * 底价
     */
    private Integer bidfloor;
    /**
     * 竞价币种
     */
    private String bidfloorcur;
}
