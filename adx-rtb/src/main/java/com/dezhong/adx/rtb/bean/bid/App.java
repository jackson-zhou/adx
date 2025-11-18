package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotEmpty;

/**
 * @author by cjf on 2020/03/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class App {

    // @formatter:off
    /** 竞价系统中定义的应用ID.  */
//    @NotEmpty(message = "app#id不能为空")
    private String id;
    /** 应用名称  */
    @NotEmpty(message = "app#name不能为空")
    private String name;
    /** 平台定义的应用唯一标示（包名）  */
    @NotEmpty(message = "app#bundle不能为空")
    private String bundle;
    /** 应用商店中该应用的安装地址  */
    private String storeurl;
    /** 应用版本  */
    @NotEmpty(message = "app#ver不能为空")
    private String ver;
    /** 标识是否为付费应用，0 = 免费, 1 =付费版本  */
    private Integer paid;
    /** 应用的关键词集合（逗号分隔) */
    private String keywords;
    // @formatter:on

}
