package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiPublisherReq {
    /**
     * 发布商 id
     */
    private String id;
    /**
     * 发布商名称
     */
    private String name;
    /**
     * 发布商分类
     */
    private List<String> cat;
    /**
     * 根域名
     */
    private String domain;
}
