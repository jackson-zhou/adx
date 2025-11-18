package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:42.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbUserReq {
    /**
     * 用户 id
     */
    private String id;
    /**
     * 生日年份，使用 4 位数字表示
     */
    private Integer yob;
    /**
     * 性别， M 表示男性， F 表示女性， O 标识其他类型，不填充表示未知
     */
    private String gender;
    /**
     * 逗号分隔的关键字， 兴趣或者意向列表
     */
    private String keywords;
}
