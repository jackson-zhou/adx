package com.dezhong.adx.rtb.manager.yuesong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongNetworkReqBean {
    /*必填; 	网络类型1:2g 2:3g 3:wifi 4:unknown 5:4G*/
    private Integer connect_type;
    /*必填 	移动设备 ip*/
    private String ip;

}
