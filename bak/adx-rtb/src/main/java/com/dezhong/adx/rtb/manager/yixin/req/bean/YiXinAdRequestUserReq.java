package com.dezhong.adx.rtb.manager.yixin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YiXinAdRequestUserReq {
    /**
     * ⽤户ID
     */
    private String uid;
    /**
     * 性别 1-男 2-⼥
     */
    private Integer sex;
    /**
     * 年龄
     */
    private Integer age;
    /**
     * ⽤户标签
     */
    private List<String> tags;
    /**
     * ⽤户Cookie ID
     */
    private String cid;
}
