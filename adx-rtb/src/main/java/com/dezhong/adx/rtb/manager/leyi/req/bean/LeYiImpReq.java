package com.dezhong.adx.rtb.manager.leyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 10:59
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiImpReq {
    /**
     * 必填，标识一个 imp 对象的
     * 唯一 ID
     */
    private String id;
    /**
     * 必填，当前 Imp 所对应的广
     * 告位 ID（乐奕提供）
     */
    private String slot_id;
    /**
     * 必填，描述当前广告位的类
     * 型信息（乐奕提供）
     */
    private Integer slot_type;
}
