package com.dezhong.adx.rtb.manager.leyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: szl
 * @date: 2023/02/13 10:38
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiUserReq {
    /**
     * 条件必填，当前请求发起方
     * 持有的用户ID
     */
    private String id;
    /**
     * 推荐，当前用户的出生年份
     * 信息，四位数字表示
     */
    private Integer yob;
    /**
     * 推荐，当前用户的性别信息
     * M-男 F-女缺省-未知
     */
    private String gender;
    /**
     * 推荐，当前用户的关键词、兴趣点信息，通过逗号分割表
     * 述多个关键词信息
     */
    private String keywords;
    /**
     * 推荐，当前设备的应用安装
     * 包名列表
     */
    private List<String> applist;
}
