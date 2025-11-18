package com.dezhong.adx.rtb.manager.tianzao.req.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
public class TianZaoUserReqBean {
    /*	Optional	用户性别 Unknown=0 Male=1 Female=2 */
    private Integer gender;
    /*	Optional	用户年龄 */
    private Integer age;
    /*	Optional	用户画像的关键词列表，以逗号分隔 */
    private String keywords;
}
