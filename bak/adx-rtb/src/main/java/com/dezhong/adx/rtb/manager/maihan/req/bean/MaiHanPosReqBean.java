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
public class MaiHanPosReqBean {
    /*	必填	广告位ID，由火眼广告平台提供*/
    private String id;
    /**
     * 竞价类型
     * 1: CPM
     * 2: CPC
     * 当前仅支持 CPM
     */
    private Integer bid_type;
    /**
     *
     */
    private Integer bid_floor;
}
