package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiPmpReq {
    /**
     * 标识在 Deal 对象中指明的席位的竞拍合格标准， false 标识接受所有竞拍，true 标识竞拍受 deals 属性中描述的规则的限制
     */
    private Boolean private_auction;
    /**
     * 一组 Deal 对象，用于传输适用于本次展示的交易信息
     */
    private List<XianTuiDealReq> deals;
}
