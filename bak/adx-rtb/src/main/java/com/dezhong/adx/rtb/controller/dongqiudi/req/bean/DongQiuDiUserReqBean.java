package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiUserReqBean {

    /** 用户标识	用户编号 */
    private String id;
    /** 常住地址	用户常驻地理位置信息 */
    private DongQiuDiGeoReqBean geo;
    /** 用户数据	暂未使用 */
    private Object data;
    /** 关键字列	逗号分隔 */
    private String keywords;
    /** 性别信息	eg：-1：未知，0：女性，1：男性， */
    private Integer gender;
    /** 出生年份	eg： 1986 */
    private String yob;

}
