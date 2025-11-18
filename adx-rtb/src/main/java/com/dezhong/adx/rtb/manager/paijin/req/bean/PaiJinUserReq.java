package com.dezhong.adx.rtb.manager.paijin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/13 16:42.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinUserReq {
    /**
     * 性别，建议填写， 有助于提升广告
     * 收益
     */
    private Integer gender;
    /**
     * 年龄
     */
    private Integer age;
    /**
     * 兴趣爱好，我们会大数据检索相关广告定向下发。建议填写，有助于提
     * 升广告收益
     */
    private Integer hobby;
}
