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
public class RuiDiFuErApiVersionReqBean {
    /*	必填	主版本号	2*/
    private Integer major;
    /*	选填	副版本号	0*/
    private Integer minor;
    /*	选填	小版本号	0*/
    private Integer micro;
}
