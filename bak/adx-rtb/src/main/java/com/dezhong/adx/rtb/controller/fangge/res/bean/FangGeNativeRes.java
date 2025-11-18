package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/3/13 18:13.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeNativeRes {
    /**
     * 模版id，根据填充的素材从请求中选择对应的模版ID
     */
    private Integer template_id;
    /**
     * 资源对象
     */
    private List<FangGeAssetRes> assets;
}
