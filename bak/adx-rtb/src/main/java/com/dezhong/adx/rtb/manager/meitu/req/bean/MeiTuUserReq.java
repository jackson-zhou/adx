package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/1/9 11:15.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuUserReq {
    /**
     * 用户性别，0-未知，1-男性，2-女性
     */
    private Integer gender;
    /**
     * 用户年龄，0-未知，1-17 岁以下，2-18 岁至 24 岁，3-25 岁至 34 岁，4-35 岁至 44 岁，5-45 岁及以上
     */
    private Integer age;
}
