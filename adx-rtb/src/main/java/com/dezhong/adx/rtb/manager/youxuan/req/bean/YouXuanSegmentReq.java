package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 13:59
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanSegmentReq {
    /**
     * 用户标签 id，id 和 name 一一对应
     */
    private String id;
    /**
     * 用户标签名称，如：汽车爱好者
     */
    private String name;
    /**
     * 用户标签枚举值。如果该标签没有枚举值，此 时 Value 中的 id 和 name 需与 Segment 的 id 和name 保持一致。
     */
    private List<YouXuanValueReq> value;
}
