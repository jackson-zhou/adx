package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/24 11:02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueBannerReq {
    /**
     * image/jpg, image/gif
     */
    private List<String> mimes;
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度
     */
    private Integer h;
}
