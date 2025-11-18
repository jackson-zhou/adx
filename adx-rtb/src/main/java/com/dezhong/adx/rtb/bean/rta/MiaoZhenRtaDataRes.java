package com.dezhong.adx.rtb.bean.rta;

import lombok.Data;

/**
 * @author by cjf on 2022/08/01.
 */
@Data
public class MiaoZhenRtaDataRes {

    /**
     * score 为置信度，所查 id 不在黑名单时，返回值为 0 ；其他取值 1~10
     * 十个区间，10 为黑名单最高置信度
     */
    private Integer score;
    /**
     * 1000 黑名单
     * 1001 数据权限验证
     * 1002 输入格式验证
     * 1004 非黑名单
     * 1007 deaid 不存在
     */
    private String code;
    private String desc;
}
