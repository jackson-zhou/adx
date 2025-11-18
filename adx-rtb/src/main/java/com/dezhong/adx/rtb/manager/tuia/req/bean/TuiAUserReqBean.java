package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAUserReqBean {
    /*N	用戶 ID*/
    private String id;
    /*N	4 位数字出生年*/
    private Integer yob;
    /*N	性别“M” = male, “F”=female, “U”=unknown*/
    private String gender;
    /*N	用户兴趣，爱好*/
    private List<String> keywords;
    /*N	拓展字段*/
    private String ext;

}
