package com.dezhong.adx.rtb.manager.maihan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanNetworkReqBean {
    /*	必填	联网方式 0：未知 1：wifi 2：2G 3：3G 4：4G 5：5G*/
    private Integer connect_type;
    /*	必填	运营商 0：未知 1：移动 2：联通 3：电信*/
    private Integer carrier;
}
