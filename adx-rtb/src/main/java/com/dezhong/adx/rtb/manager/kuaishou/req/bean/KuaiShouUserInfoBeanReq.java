package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 11:35
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouUserInfoBeanReq {
    /**
     * 用户年龄
     */
    private Long age;
    /**
     * 用户性别，F: 女性 M: 男性
     */
    private String gender;
    /**
     * 用户兴趣
     */
    private List<String> interest;
}
