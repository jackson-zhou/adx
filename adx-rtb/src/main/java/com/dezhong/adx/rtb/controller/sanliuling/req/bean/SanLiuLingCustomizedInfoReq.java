package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/22 20:50
 */
@Data
public class SanLiuLingCustomizedInfoReq {
    /**
     * 定向策略集合
     */
    private List<String> hitstrategys;
    /**
     * 定向已安装集合
     */
    private List<String> installPkgs;
    /**
     * 定向未安装集合
     */
    private List<String> unstallPkgs;
}
