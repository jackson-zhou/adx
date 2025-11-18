package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:32
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanTitleReq {
    /**
     * title最大支持长度
     */
    private Integer len;
}
