package com.dezhong.adx.admin.dao.mapper;

import com.dezhong.adx.admin.controller.bean.req.ontheorder.OnTheOrderReq;
import org.apache.ibatis.annotations.Param;

/**
 * @author Szl
 * @date 2022/2/25 19:18
 */
public interface OnTheOrderMapper {
    /**
     * @param req OnTheOrderReq
     */
    void userDspOnTheOrder(@Param("req") OnTheOrderReq req);

    void userChannelOnTheOrder(@Param("req") OnTheOrderReq req);

    void slotInfoOnTheOrder(@Param("req") OnTheOrderReq req);

    void slotDspOnTheOrder(@Param("req") OnTheOrderReq req);

    void appInfoOnTheOrder(@Param("req") OnTheOrderReq req);

    void budgetTypeOnTheOrder(@Param("req") OnTheOrderReq req);

    void slotSizeOnTheOrder(@Param("req") OnTheOrderReq req);
}
