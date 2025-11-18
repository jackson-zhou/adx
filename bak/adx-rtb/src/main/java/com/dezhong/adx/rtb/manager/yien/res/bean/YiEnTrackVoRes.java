package com.dezhong.adx.rtb.manager.yien.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/10/04 13:33
 */
@Data
public class YiEnTrackVoRes {
    /**
     * 监测类型
     */
    private Integer type;
    /**
     * 上报 url 列表
     */
    private List<String> urls;
    /**
     * GET/POST，[POST 上报注意事项]（默认为 GET 上报方式）
     */
    private String method;
    /**
     * 例如: application/json
     */
    private String contentType;
    /**
     * 若为 post 方式，则此为上报内容，注意宏替换
     */
    private String content;
}
