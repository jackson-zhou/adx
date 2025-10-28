package com.dezhong.adx.rtb.manager.yien.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/04 13:21
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiEnUserReq {
    /**
     * 用户性别 Unknown=0 Male=1
     * Female=2
     */
    private Integer gender;
    /**
     * 用户年龄
     */
    private Integer age;
    /**
     * 用户画像的关键词列表，以逗号分隔
     */
    private String keywords;
}
