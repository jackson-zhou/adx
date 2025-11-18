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
public class XianTuiNativeReq {
    /**
     * 原生广告所需要的物料
     */
    private List<XianTuiAssetReq> assets;
    /**
     * 广告位类型参考 X.5 Slot Type
     */
    private Integer slottype;
    /**
     * 广告模板 ID
     */
    private String templateid;
}
