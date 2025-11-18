package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunDescReq {
    /**
     * 是否必须
     */
    private Integer rexquired;
    /**
     * 文字个数上限，0 表示未知
     */
    private Integer len;
}
