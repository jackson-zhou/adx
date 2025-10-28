package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/7 12:14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiNativeRes {
    /**
     * 模版id，根据填充的素材从请求中选择对应的模版ID
     */
    private Integer template_id;
    /**
     * 资源对象
     */
    private List<FanWeiAssetRes> assets;
}
