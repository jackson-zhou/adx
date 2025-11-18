package com.dezhong.adx.admin.dao.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.GetAppInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetAppReportReq;
import com.dezhong.adx.admin.controller.bean.req.slot.RearEndAppInfoReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppReportRes;
import com.dezhong.adx.admin.controller.bean.res.slot.RearEndAppInfoRes;
import com.dezhong.adx.admin.dao.entity.AppInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 应用信息(WebAppInfo)表数据库访问层
 *
 * @author cjf
 * @since 2021-08-04 15:13:14
 */
public interface AppInfoMapper extends BaseMapper<AppInfo> {

    List<GetAppInfoRes> getAppInfoList(Page<GetAppInfoRes> page, @Param("req") GetAppInfoReq req, @Param("channelId") Integer channelId);

    List<GetAppReportRes> getAppReportRes(Page<GetAppReportRes> page, @Param("req") GetAppReportReq req, @Param("channelId") Integer accountTypeId);

    /**
     * 后端获取应用信息
     * @param page
     * @param rearEndAppInfoReq
     * @return
     */
    List<RearEndAppInfoRes> getEndAppInfo(Page<RearEndAppInfoRes> page, @Param("req") RearEndAppInfoReq rearEndAppInfoReq);

}
