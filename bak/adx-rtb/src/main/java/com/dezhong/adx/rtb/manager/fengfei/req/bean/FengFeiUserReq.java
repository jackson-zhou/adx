package com.dezhong.adx.rtb.manager.fengfei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl Created on 2022/11/21 10:39.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FengFeiUserReq {
    /**
     * 应用用户 ID
     */
    private String id;
}
