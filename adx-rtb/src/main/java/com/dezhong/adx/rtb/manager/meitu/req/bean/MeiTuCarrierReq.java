package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/1/9 11:13.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuCarrierReq {
    /**
     * 运营商类型 0未知，1中国移动，2中国联通，3中国电信，99其他
     */
    private Integer type;
    /**
     * 运营商名称
     */
    private String name;
}
