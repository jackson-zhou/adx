package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Cellular_id Object - 基站ID对象详述
 * ▼ 2.7 Cellular_id Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingCellularIdReq {
    
    /**
     * 移动国家代码
     * 类型：int32
     * 描述：移动国家代码（中国的为460）
     */
    private Integer MCC;
    
    /**
     * 移动网络号码
     * 类型：int32
     * 描述：移动网络号码（中国移动为00，中国联通为01）
     */
    private Integer MNC;
    
    /**
     * 位置区域码
     * 类型：int32
     * 描述：位置区域码
     */
    private Integer LAC;
    
    /**
     * 基站编号
     * 类型：int32
     * 描述：基站编号，是个16位的数据（范围是0到65535）
     */
    private Integer CID;
}