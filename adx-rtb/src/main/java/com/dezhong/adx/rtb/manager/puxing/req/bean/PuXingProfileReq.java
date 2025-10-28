package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/27 18:47.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingProfileReq {
    /**
     * 推荐，年龄数值
     */
    private Integer age;
    /**
     * 推荐，消费能⼒，1:⾼，2：中，3：低
     */
    private Integer consumptionLevel;
    /**
     * 推荐，学历，0：本科以下，1：本科，2：研究⽣，3：博⼠
     */
    private Integer education;
    /**
     * 推荐，性别，M：男，F：⼥, 缺省-未知
     */
    private String gender;
    /**
     * 推荐，用户id
     */
    private String id;
    /**
     * 推荐，用户已安装的应用列表
     */
    private List<String> installed;
    /**
     * 推荐，当前用户的关键词、兴趣点信息，通过逗号分割表述多个关键词信息:如：⼩说,影视
     */
    private String interest;
    /**
     * 推荐，婚姻状态，1：已婚，2：未婚，0：未知
     */
    private Integer marriageType;
    /**
     * 推荐，生日年份, 四位数字表示，例如:1987
     */
    private Integer yob;
}
