package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:30
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanImgReq {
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
