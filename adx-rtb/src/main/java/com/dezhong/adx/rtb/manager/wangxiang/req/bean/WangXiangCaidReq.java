package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/12/28 11:23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangCaidReq {
    /**
     * 算法版本
     */
    private String version;
    /**
     * caid值
     */
    private String id;
}
