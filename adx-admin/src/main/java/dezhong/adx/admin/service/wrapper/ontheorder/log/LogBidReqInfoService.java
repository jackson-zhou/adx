package com.dezhong.adx.admin.service.wrapper.ontheorder.log;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogBidRes;
import com.dezhong.adx.admin.dao.entity.LogBidReqInfo;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * (LogBidReqInfo)表服务接口
 *
 * @author Szl
 * @since 2022-02-22 16:06:45
 */
public interface LogBidReqInfoService extends IService<LogBidReqInfo> {
    /**
     * 查询缺少参数信息
     *
     * @param req GetLogBidReqReq
     * @return Page<GetLogBidRes>
     */
    Page<GetLogBidRes> getLogBidReqList(GetLogBidReqReq req);

    /**
     * 添加日志数据
     *
     * @param datas datas
     */
    void addLogBidReqInfo(List<LogBidReqInfo> datas);

    /**
     * 下载请求日记表
     */
    void downLogBidReqList(HttpServletResponse response, DownLogBidReqReq req);

    /**
     * 删除七天前得数据
     */
    void deleteLogBidReqInfo();
}

