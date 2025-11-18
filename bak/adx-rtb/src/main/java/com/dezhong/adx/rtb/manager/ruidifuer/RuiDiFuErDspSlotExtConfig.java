package com.dezhong.adx.rtb.manager.ruidifuer;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
public class RuiDiFuErDspSlotExtConfig {
    /*	必填	string	应用 ID*/
    private String appId;
    /*	必填	广告位宽度*/
    private Integer width;
    /*	必填	广告位高度*/
    private Integer height;
}
