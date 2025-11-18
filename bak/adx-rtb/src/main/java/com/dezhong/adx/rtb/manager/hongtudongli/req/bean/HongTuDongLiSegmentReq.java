package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 16:19.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiSegmentReq {
    /**
     * 用户标签 id，id 和 name 一一对应
     */
    private String id;
    /**
     * 用户标签名称，如：汽车爱好者
     */
    private String name;
    /**
     * 用户标签枚举值。如果该标签没有枚举值，此 时 Value 中的 id 和 name 需与 Segment 的id 和name 保持一致。
     */
    private List<HongTuDongLiValueReq> value;
}
