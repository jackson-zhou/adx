package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/03/01.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuangDianTongMultiBeanReq {

    private String qaid;
    private String version;
}
