package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 17:39.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiAssetImgReq {
    /**
     * 所需图片物料类型； 1:icon;2:logo;3:main
     */
    private Integer type;
    /**
     * 支持的最小宽度，填写广告位宽度即可
     */
    private Integer wmin;
    /**
     * 支持的最小高度，填写广告位高度即可
     */
    private Integer hmin;
    /**
     * 图支持的类型； image/jpeg,image/jpg;image/gif.image/
     * png
     */
    private List<String> mimes;
}
