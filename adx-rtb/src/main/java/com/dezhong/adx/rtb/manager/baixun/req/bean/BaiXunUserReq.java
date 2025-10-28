package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunUserReq {
    /**
     * 用户 id
     */
    private String userid;
    /**
     * 映射的消耗方用户 id
     */
    private String buyerid;
    /**
     * 用户标签
     */
    private String tags;
    /**
     * male/female
     */
    private String gender;
    /**
     * 年龄
     */
    private Integer age;
}
