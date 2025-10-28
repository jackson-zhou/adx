package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuUserBeanReq {
    /** 用户ID */
    private String id;
    /** 生日年份，使用4位数字表示 */
    private Integer yob;
    /** 性别， M表示男性， F表示女性， O表示未知 */
    private String gender;
    /** 逗号分隔的关键字， 兴趣或者意向列表 */
    private String keywords;
}



