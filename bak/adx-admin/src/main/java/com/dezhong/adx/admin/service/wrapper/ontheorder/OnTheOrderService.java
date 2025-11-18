package com.dezhong.adx.admin.service.wrapper.ontheorder;

import com.dezhong.adx.admin.controller.bean.req.ontheorder.OnTheOrderReq;

/**
 * @author Szl
 * @date 2022/2/25 19:17
 */
public interface OnTheOrderService {
    /**
     * 热度自增
     * @param req OnTheOrderReq
     */
    void onTheOrder(OnTheOrderReq req);
}
