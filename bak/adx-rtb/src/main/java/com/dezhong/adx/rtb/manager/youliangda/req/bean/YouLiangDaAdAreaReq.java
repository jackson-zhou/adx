package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaAdAreaReq {
    /**
     * ⼴告位   id，请联系商务提供。
     */
    private String slotId;
    /**
     * ⼴告位宽度
     */
    private Integer width;
    /**
     * ⼴告位⾼度
     */
    private Integer height;
}
