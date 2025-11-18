package com.dezhong.adx.admin.controller.bean.req.report;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/6/9 14:41
 */
@Data
public class SynchronizationDetailsReq {
    /**
     * 必须提供开始日期如：202112
     */
    private Integer startTime;
    /**
     * 必须提供结束日期如：202112
     */
    private Integer endTime;
    /**
     * 必须提供类型如：1.CPM 2.CPD 3.CPA 4.ALL(全部)
     */
    private Integer synchronousType;
}
