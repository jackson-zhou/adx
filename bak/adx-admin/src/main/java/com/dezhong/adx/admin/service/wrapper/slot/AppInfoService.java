package com.dezhong.adx.admin.service.wrapper.slot;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppReportRes;
import com.dezhong.adx.admin.dao.entity.AppInfo;

import java.util.List;

/**
 * 应用信息(AppInfo)表服务接口
 *
 * @author cjf
 * @since 2021-08-04 15:13:15
 */
public interface AppInfoService extends IService<AppInfo> {

    /**
     * 添加应用
     *
     * @param req AddAppInfoReq
     */
    void addAppInfo(AddAppInfoReq req);

    /**
     * 获取应用信息
     *
     * @param appId 应用编号
     * @return GetAppInfoRes
     */
    GetAppInfoRes getAppInfo(Integer appId);

    /**
     * 获取媒体应用列表
     * @param req GetAppInfoReq
     * @return GetAppInfoRes
     */
    Page<GetAppInfoRes> getAppInfoList(GetAppInfoReq req);

    /**
     * 更新应用信息
     * @param req UpdateAppInfoReq
     */
    void updateAppInfo(UpdateAppInfoReq req);

    /**
     * 获取渠道应用报表信息
     * @param req GetAppReportReq
     * @return GetAppReportRes
     */
    Page<GetAppReportRes> getAppReportRes(GetAppReportReq req);

    /**
     * 下载渠道应用报表
     * @param req GetAppReportReq
     * @return csv
     */
    String downAppReportRes(GetAppReportReq req);

    /**
     * 获取应用名称
     * @param channelId 渠道编号
     * @return GetAppNameRes
     */
    List<GetAppNameRes> getAppName(Integer channelId);

    /**
     * 修改应用审核状态
     * @param req ReviseAppStateReq
     */
    void reviseAppState(ReviseAppStateReq req);
}
