package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 17:38.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiAssetVideoReq {
    /**
     * 支持的最小宽度，填写广告位宽度即可
     */
    private Integer wmin;
    /**
     * 支持的最小高度，填写广告位高度即可
     */
    private Integer hmin;
    /**
     * 支持的视频类型，如 video/mp4
     */
    private List<String> mimes;
}
