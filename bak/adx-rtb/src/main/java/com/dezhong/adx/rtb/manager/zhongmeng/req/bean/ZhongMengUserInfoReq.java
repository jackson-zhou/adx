package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 15:18.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengUserInfoReq {
    /**
     * 用户年龄
     * 部分预算必填
     */
    private Integer age;
    /**
     * 用户性别：【0:男；1:女】
     * 部分预算必填
     */
    private Integer gender;
    /**
     * 用户学历：【0:学历；1:小学；2:初
     * 中；3:大学本科；4:硕士及以上】
     */
    private Integer education;
    /**
     * 用户职业
     */
    private String profession;
    /**
     * 用户婚姻状态：【0:未；1:已】
     */
    private Integer marriage;
    /**
     * 用户爱好
     */
    private String hobby;
    /**
     * 用户收入情况：【0:低；1:中；2:高】
     */
    private Integer income;
    /**
     * 用户消费水平：【0:低；1:中；2:高】
     */
    private Integer consume;
}
