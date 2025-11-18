package com.dezhong.adx.rtb.controller.yueyou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 16:54.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouImpReq {
    /**
     * 广告位素材宽度
     */
    private Integer w;
    /**
     * 广告位素材高度
     */
    private Integer h;
}
