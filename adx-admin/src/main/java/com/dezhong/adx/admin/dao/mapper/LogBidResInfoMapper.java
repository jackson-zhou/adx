package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidResReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetDspDataProReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidResReq;
import com.dezhong.adx.admin.controller.bean.res.log.DownLogResBidRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetDataViewRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetDspDataProRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogResBidRes;
import com.dezhong.adx.admin.dao.entity.LogBidResInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (LogBidResInfo)表数据库访问层
 *
 * @author Szl
 * @since 2022-03-30 09:51:58
 */
public interface LogBidResInfoMapper extends BaseMapper<LogBidResInfo> {

    /**
     * 查询响应数据列表
     * @param req 自定义请求实体
     * @param accountId
     * @return 响应实体
     */
    List<GetLogResBidRes> getLogBidResList(@Param("page") Page<GetLogResBidRes> page, @Param("req") GetLogBidResReq req,@Param("accountId")  Integer accountId);

    /**
     * 下载响应日记
     * @param req 自定义请求实体
     * @return 自定义响应实体
     */
    List<DownLogResBidRes> downLogBidResList(@Param("page") Page<DownLogResBidRes> page ,@Param("req") DownLogBidResReq req);

    /**
     * 查询响应数据列表 数据显示页面
     * @param page
     * @param req
     * @return
     */
    List<GetDataViewRes> getDataViewList(@Param("page") Page<GetDataViewRes> page, @Param("req") GetLogBidResReq req);

    List<GetDspDataProRes> getDspDataTitlePro(@Param("req") GetDspDataProReq req);

    List<GetDspDataProRes> getDspDataDomainNamePro(@Param("req") GetDspDataProReq req);

    List<GetDspDataProRes> getDspDataPricePro(@Param("req") GetDspDataProReq req);
}

