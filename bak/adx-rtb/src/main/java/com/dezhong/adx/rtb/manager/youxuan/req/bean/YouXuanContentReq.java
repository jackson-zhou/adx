package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 13:56
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanContentReq {
    /**
     * 广告位所在内容页或者信息流上下文的标题
     */
    private String title;
    /**
     * 广告位所在内容页或者信息流上下文的标签、
     * 类别
     */
    private List<String> cat;
    /**
     * 广告位所在内容页或者信息流上下文的关键词
     */
    private String keywords;
    /**
     * 内容类型，取值 1：Video， 2：Game，3： Music， 4：Application，5：Text， 6：
     * Other， 7：Unknown
     */
    private Integer context;
}
