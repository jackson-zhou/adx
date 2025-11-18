package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:10.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeDataRes {
    /**
     * 数据类型: 1 标题；2 描述
     */
    private Integer type;
    /**
     * 标题
     */
    private String value;
}
