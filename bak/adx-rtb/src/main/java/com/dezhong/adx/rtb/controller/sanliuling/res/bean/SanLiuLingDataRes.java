package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:58
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingDataRes {
    /**
     * 请求的 requestId
     */
    private String requestId;
    /**
     * 返回广告时间戳
     */
    private Long ts;
    /**
     * 广告组列表，所有规格广告列表
     */
    private List<SanLiuLingGroupRes> groups;
}
