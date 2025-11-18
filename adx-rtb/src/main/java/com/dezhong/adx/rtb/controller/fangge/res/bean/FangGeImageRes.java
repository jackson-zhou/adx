package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeImageRes {
    /**
     * 图⽚类型: 1 主图；2 logo；3 icon
     */
    private Integer type;
    /**
     * 图⽚素材url
     */
    private String url;
    /**
     * 素材宽
     */
    private Integer w;
    /**
     * 素材⾼
     */
    private Integer h;
}
