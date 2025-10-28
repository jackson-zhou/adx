package com.dezhong.adx.rtb.controller.alliance.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2022/04/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AllianceImpExtReqBean {
    /** 检索词，用户输入的关键词 */
    private String queryWord;
}
