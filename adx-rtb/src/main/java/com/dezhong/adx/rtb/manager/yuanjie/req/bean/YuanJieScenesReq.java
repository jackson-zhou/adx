package com.dezhong.adx.rtb.manager.yuanjie.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/2 16:13.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YuanJieScenesReq {
    /**
     * 站点
     */
    private String station;
    /**
     * in 或者out
     */
    private String direction;
    /**
     * ⽤户id
     */
    private String userid;
}
