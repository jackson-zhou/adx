package com.dezhong.adx.rtb.controller.jiguang.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/6/6 14:51
 */
@Data
public class JiGuangUserBeanReq {
    /**
     * 性别
     */
    private String gender;
    /**
     * 兴趣
     */
    private List<String> interests;
    /**
     * 年龄
     */
    private String age;
}
