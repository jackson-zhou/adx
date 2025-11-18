package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.DownCoordDefineListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetClkCoordRes;
import com.dezhong.adx.admin.controller.bean.req.slot.GetCoordDefineListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCoordDefineListRes;
import com.dezhong.adx.admin.dao.entity.WebCoordDefine;

import jakarta.servlet.http.HttpServletResponse;

/**
 * 记录点击请求链接坐标信息宏替换的次数(WebCoordDefine)�����ӿ�
 *
 * @author makejava
 * @since 2022-06-01 16:37:27
 */
public interface WebCoordDefineService extends IService<WebCoordDefine> {
    /**
     * 查询坐标宏列表
     * @param req
     * @return
     */
    Page<GetCoordDefineListRes> listPage(GetCoordDefineListReq req);

    void macroReplacementWarning();

    GetClkCoordRes getClkCoord(GetClkCoordReq req);

    /**
     * 按照小时合并数据
     * @param groupTime
     * @param mark
     */
    void groupByHour(String groupTime, int mark);

    /**
     * 下载坐标宏数据
     * @param response
     * @param req
     */
    void downList(HttpServletResponse response, DownCoordDefineListReq req);

    String getClkCoordCsv(GetClkCoordReq req);
}

