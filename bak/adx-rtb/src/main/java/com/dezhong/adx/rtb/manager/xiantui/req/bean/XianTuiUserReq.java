package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiUserReq {
    /**
     * 用户 id
     */
    private String id;
    /**
     * 用户标签，详见 X.1 User Tags
     */
    private List<String> tags;
    /**
     * 出生年份，四位数字。e.g. 2002
     */
    private Integer yob;
    /**
     * 性别
     * M – 男F – 女
     * 缺省– 未知
     */
    private String gender;
    /**
     * 逗号分隔的用户关键词或兴趣点
     */
    private String keywords;
}
