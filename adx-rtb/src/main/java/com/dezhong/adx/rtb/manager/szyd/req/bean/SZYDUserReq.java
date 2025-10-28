package com.dezhong.adx.rtb.manager.szyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/1/2 19:10.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDUserReq {
    /**
     * ⽤⼾ID
     */
    private String id;
    /**
     * ⽤⼾性别，F ⼥性 M 男性
     */
    private String gender;
    /**
     * ⽤⼾关键字
     */
    private String keywords;

}
