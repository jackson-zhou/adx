package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeTitleResBean {
    /*  N    标题文字长度*/
    private Integer len  ;
    /*  Y    标题内容信息*/
    private String text ;
}
