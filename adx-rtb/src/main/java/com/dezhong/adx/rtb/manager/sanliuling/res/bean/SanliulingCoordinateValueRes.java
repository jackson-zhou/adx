package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;
/**
 * CoordinateValue Object - 坐标值对象详述
 * ▼ 3.11 CoordinateValue详述
 */
@Data
public class SanliulingCoordinateValueRes {
    
    /**
     * 点击类型
     * 类型：int
     * 必填：Y
     * 描述：点击类型
     * 取值范围：0(Default-常规)、1(Slide-滑动)、2(Click-点击)、3(Input-输入)、4(Confirm-确认)、5(Other-其他)
     */
    private Integer coordinateType;
    
    /**
     * 横坐标默认值
     * 类型：String
     * 必填：Y
     * 描述：横坐标默认值
     */
    private String coordinateX;
    
    /**
     * 纵坐标默认值
     * 类型：String
     * 必填：Y
     * 描述：纵坐标默认值
     */
    private String coordinateY;
    
    /**
     * 峰值倍数
     * 类型：int
     * 必填：Y
     * 描述：峰值倍数，默认为1
     */
    private Integer maxAcc = 1;
}