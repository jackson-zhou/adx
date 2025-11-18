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
public class RuiDiFuErAdslotReqBean {
    /*	必填	广告位 id*/
    private String adslot_id;
    /*	必填	广告位尺寸信息*/
    private RuiDiFuErAdslotSizeReqBean adslot_size;
}
