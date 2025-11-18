package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2022/04/26.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImpExt {
    /** 检索词，用户输入的关键词 */
    private String queryWord;
    private String cat1;
    private String cat;
    /** 网易创意id */
    private List<Integer> allowstyle;
    /** 极光 推广目的，请求样式 */
    private Integer supportAdType;
    private Integer supportAdStyle;
    /** 优优 模板id */
    private String templateId;
}
