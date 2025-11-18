package com.dezhong.adx.rtb.manager.yueke.req.bean;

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
public class YueKeDataReqBean {
    /* N 文字数据类型 ( 2:描述 )，默认:2*/
    private Integer type ;
    /* Y 文本长度要求，默认: 25*/
    private Integer len ;
}
