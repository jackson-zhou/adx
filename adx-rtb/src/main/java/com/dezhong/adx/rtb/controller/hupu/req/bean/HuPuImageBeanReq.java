package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuImageBeanReq {
    /** 广告素材宽度限制 */
    private Integer w;
    /** 广告素材高度限制 */
    private Integer h;
    /** 广告素材mime类型限制 */
    private List<String> mimes;
}
