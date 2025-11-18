package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2020/03/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    // @formatter:off
    /** 用户id */
    private String id;
    /** 生日年份，使用4位数字表示 */
    private Integer yob;
    /** 性别， M表示男性， F表示女性， O标识其他类型，不填充表示未知 */
    private String gender;
    /** 逗号分隔的关键字， 兴趣或者意向列表 */
    private String keywords;
    /** 应用安装列表 */
    private List<String> installedAppPkgList;
    // @formatter:on
}
