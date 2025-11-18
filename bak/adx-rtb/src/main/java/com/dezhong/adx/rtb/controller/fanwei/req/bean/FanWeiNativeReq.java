package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/7 11:28.
 */
@Data
public class FanWeiNativeReq {
    /**
     * 允许使用的模版信息
     */
    private List<FanWeiTemplateReq> templates;
}
