package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.res.log.DownLogBidRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogBidRes;
import com.dezhong.adx.admin.dao.entity.LogBidReqInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (LogBidReqInfo)表数据库访问层
 *
 * @author Szl
 * @since 2022-02-22 16:06:45
 */
public interface LogBidReqInfoMapper extends BaseMapper<LogBidReqInfo> {
    /**
     *
     * @param page Page<GetLogBidRes>
     * @param req GetLogBidReqReq
     * @param accountId
     * @return List<GetLogBidRes>
     */
    List<GetLogBidRes> getLogBidReqList(@Param("page") Page<GetLogBidRes> page, @Param("req") GetLogBidReqReq req, @Param("accountId") Integer accountId);

    /**
     *
     * @param req GetLogBidReqReq
     * @return List<GetLogBidRes>
     */
    List<DownLogBidRes> downLogBidReqList(@Param("page")Page<DownLogBidRes> page ,@Param("req") DownLogBidReqReq req);
}

