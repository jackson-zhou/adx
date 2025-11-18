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
public class RuiDiFuErAppVersionReqBean {
    /*	必填	应用主版本号	3*/
    private Integer major;
    /*	选填	应用副版本号	1*/
    private Integer minor;
    /*	选填	应用小版本号	0*/
    private Integer micro;
}
