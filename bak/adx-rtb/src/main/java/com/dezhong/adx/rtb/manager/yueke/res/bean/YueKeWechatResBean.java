package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeWechatResBean {
    /*  N    移动应用(App)的 ID*/
    private Integer appId       ;
    /*  Y    小程序原始 ID，微信官方文档*/
    private String programId   ;
    /*  Y    小程路页面路径*/
    private String programPath ;
    /*  N    小程序发布类型，0: 正式版 1: 测试版 2: 预览版*/
    private Integer releaseType ;
}
