package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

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
public class RuiDiFuErOsVersionReqBean {
    /*	必填	操作系统主版本号	14*/
    private Integer major;
    /*	必填	操作系统副版本号	0*/
    private Integer minor;
    /*	必填	操作系统小版本号	0*/
    private Integer micro;
}
