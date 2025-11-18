package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/3/7 11:21.
 */
@Data
public class FanWeiUserReq {
    /**
     * 用户ID
     */
    private String uid;
    /**
     * 类别标签
     */
    private List<String> user_category;
}
