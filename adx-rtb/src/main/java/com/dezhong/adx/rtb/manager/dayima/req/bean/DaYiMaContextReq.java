package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/24 14:58
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaContextReq {
    /**
     * 广告位所在内容页或信息流上下文的标题
     */
    private String title;
    /**
     * 广告位所在内容页或信息流上下文的标签、分类
     */
    private List<String> cat;
    /**
     * 广告位所在内容页或信息流上下文的关键词
     */
    private List<String> keywords;
    /**
     * 内容类型
     * 0：Unknown
     * 1：Application
     * 2：Game
     */
    private Integer context;
}
