package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanDataReq {
    /**
     * 1：desc描述文字。11: 广告来源。
     * 12：cta_text，行动号召文本，比如下载
     * 按钮等。
     */
    private Integer type;
    /**
     * 支持的最大文本长度
     */
    private Integer len;
}
