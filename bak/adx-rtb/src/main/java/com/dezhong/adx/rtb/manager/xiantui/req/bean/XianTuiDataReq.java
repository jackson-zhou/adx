package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiDataReq {
    /**
     * 元素类型
     * 1–sponsored
     * 2–desc
     * 3–rating
     * 4– likes
     * 5–downloads
     * 6–price
     * 7–saleprice
     * 8–phone
     * 9–address
     * 10-desc2
     * 11–displayurl
     * 12– ctatext
     */
    private Integer type;
    /**
     * 可接受的最大长度
     */
    private Integer len;
}
