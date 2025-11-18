package com.dezhong.adx.rtb.manager.yixin.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/4/20 18:37
 */
@Data
public class YiXinAdResponseImageRes {
    /**
     * 图⽚地址
     */
    private String url;
    /**
     * HTML物料，如果有值优先使⽤html渲染
     */
    private String html;
    /**
     * 宽
     */
    private Integer w;
    /**
     * ⾼
     */
    private Integer h;
    /**
     * 扩展类型
     */
    private String mime;
    /**
     * 图⽚md5
     */
    private String md5;
    /**
     * 图⽚⼤⼩(bytes)
     */
    private Integer size;
}
