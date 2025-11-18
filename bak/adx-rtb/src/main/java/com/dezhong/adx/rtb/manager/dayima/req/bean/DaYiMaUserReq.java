package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/24 14:48
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaUserReq {
    /**
     * 性别：
     * M：male
     * F：female
     * O：other
     * U：unknow
     */
    private String gender;
    /**
     * 用户出生年份
     */
    private String birthday;
    /**
     * 用户所具有的标签
     */
    private List<String> tags;
}
