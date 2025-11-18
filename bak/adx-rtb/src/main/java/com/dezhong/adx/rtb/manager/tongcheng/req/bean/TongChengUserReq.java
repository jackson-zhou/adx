package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/2/6 19:47.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengUserReq {
    /**
     * 用户年龄
     */
    private Integer age;
    /**
     * 所在城市
     */
    private String cityName;
    /**
     * 性别：男/女
     */
    private String sex;
}
