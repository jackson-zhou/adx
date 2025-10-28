package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiScriptResBean {
    /** 跨域状态	默认情况下为非跨域状态 */
    private Integer cross;
    /** 脚本编码	需要在 JS-SDK 中执行的脚本代码片段 */
    private String scripts;
    /** 脚本引用	执行 Scripts 脚本代码片段时，所需要的外部引用地址 */
    private List<String> refs;
    /** 品牌名称	品牌名称 */
    private String brandName;
    /** 品牌图标	 */
    private Object logo;
}
