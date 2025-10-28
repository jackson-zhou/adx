package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/3/13 17:39.
 */
@Data
public class FangGeUserReq {
    /**
     * 性别 M 男；F ⼥
     */
    private String gender;
    /**
     * 年龄
     */
    private String age;
    /**
     * ⽤户安装列表
     */
    private List<String> install_app;
}
