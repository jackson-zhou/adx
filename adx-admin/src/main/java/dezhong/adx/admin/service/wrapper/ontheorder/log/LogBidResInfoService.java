package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidResReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetDspDataProReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidResReq;
import com.dezhong.adx.admin.controller.bean.res.log.GetDataViewRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetDspDataProRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogResBidRes;
import com.dezhong.adx.admin.dao.entity.LogBidResInfo;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * (LogBidResInfo)表服务接口
 *
 * @author Szl
 * @since 2022-03-30 09:51:58
 */
public interface LogBidResInfoService extends IService<LogBidResInfo> {

    /**
     * 获取响应日记表
     * @param req 自定义请求实体
     * @return 自定义响应实体
     */
    Page<GetLogResBidRes> getLogBidResList(GetLogBidResReq req);

    /**
     * 获取响应日记表
     * @param req 自定义请求实体
     * @return 自定义响应实体
     */
    Page<GetDataViewRes> getDataViewList(GetLogBidResReq req);

    /**
     * 下载响应日记
     * @param response 请求流
     * @param req 自定义请求实体
     */
    void downLogBidResList(HttpServletResponse response, DownLogBidResReq req);

    /**
     * 添加日志数据
     *
     * @param datas datas
     */
    void addLogBidResInfo(List<LogBidResInfo> datas);

    /**
     * 删除七天以上的日记
     */
    void deleteLogBidResInfo();

    /**
     * 数据展示列表
     * @param response
     * @param req
     */
    void downViewList(HttpServletResponse response, GetLogBidResReq req);

    List<GetDspDataProRes> getDspDataPro(GetDspDataProReq req);

    void downDspDataPro(HttpServletResponse response, GetDspDataProReq req);
}

