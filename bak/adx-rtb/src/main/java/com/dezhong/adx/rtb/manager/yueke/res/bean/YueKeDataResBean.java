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
public class YueKeDataResBean {
    /*   Y     2:描述*/
    private Integer type;
    /*   N     描述文字长度信息*/
    private Integer len ;
    /*   Y     描述内容详情文字*/
    private String value  ;
}
