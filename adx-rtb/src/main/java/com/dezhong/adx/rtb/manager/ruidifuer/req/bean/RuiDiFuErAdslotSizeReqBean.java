package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErAdslotSizeReqBean {
    /*	必填	广告位宽度*/
    private Integer width;
    /*	必填	广告位高度*/
    private Integer height;

}
