package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueUserReq {
    /**
     * 用户 id
     */
    private String id;
    /**
     * M:男, F:女, O:未知
     */
    private String gender;
    /**
     * 关键词列表，逗号分割
     */
    private String keywords;
}
