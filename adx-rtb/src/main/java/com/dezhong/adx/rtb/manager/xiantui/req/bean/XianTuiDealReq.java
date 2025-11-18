package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiDealReq {
    /**
     * 直接交易的唯一 ID
     */
    private String id;
    /**
     * 本次展示的最低竞价，以 CPM 为单位
     */
    private Integer bidfloor;
    /**
     * 使用 ISO-4217 码表指定的货币。如果交易平台允许，这可能与竞价者返回的竞价货币类型不一致
     */
    private String bidfloorcur;
}
