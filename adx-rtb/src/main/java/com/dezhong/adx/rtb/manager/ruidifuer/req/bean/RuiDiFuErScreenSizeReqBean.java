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
public class RuiDiFuErScreenSizeReqBean {
    /*	必填	设备屏幕宽度，单位:像素	720*/
    private Integer width;
    /*	必填	设备屏幕高度，单位:像素	1280*/
    private Integer height;

}
