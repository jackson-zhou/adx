package com.dezhong.adx.rtb.manager.tianzao.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
public class TianZaoTrackVoResBean {
    /*	Required	监测类型 */
    private Integer type;
    /*		Required	上报 url 列表 */
    private List<String> urls;
    /*	Optional	GET/POST，[POST 上报注意事项]（默认为 GET 上报方式） */
    private String method;
    /*	Optional	例如: application/json */
    private String contentType;
    /*	Optional	若为 post 方式，则此为上报内容，注意宏替换 */
    private String content;
}
