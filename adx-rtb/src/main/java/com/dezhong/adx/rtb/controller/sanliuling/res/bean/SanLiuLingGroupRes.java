package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:56
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingGroupRes {
    /**
     * impId，对应请求中 imps 结构中的 id
     */
    private Integer impId;
    /**
     * 对应某种规格下的广告列表
     */
    private List<SanLiuLingAdRes> ads;
}
