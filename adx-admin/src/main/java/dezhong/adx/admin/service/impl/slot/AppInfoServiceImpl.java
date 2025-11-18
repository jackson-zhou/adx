package com.dezhong.adx.admin.service.impl.slot;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetAppReportRes;
import com.dezhong.adx.admin.dao.entity.AppInfo;
import com.dezhong.adx.admin.dao.mapper.AppInfoMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.slot.AppInfoService;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 应用信息(WebAppInfo)表服务实现类
 *
 * @author cjf
 * @since 2021-08-04 15:13:15
 */
@Slf4j
@Service
public class AppInfoServiceImpl extends ServiceImpl<AppInfoMapper, AppInfo> implements AppInfoService {

    @Resource
    private AppInfoMapper mapper;
    @Resource
    private TokenService tokenService;

    @Override
    public void addAppInfo(AddAppInfoReq req) {
        log.info("添加应用信息 req:{}", JSON.toJSONString(req));
        Integer channelId;
        if (req.getChannelId() != null) {
            channelId = req.getChannelId();
        } else {
            channelId = tokenService.getAccountTypeId();
        }
        AppInfo appInfo = BeanUtil.copyProperties(req, AppInfo.class);
        appInfo.setChannelId(channelId);
        //2未审核 默认设置为2未审核状态
        appInfo.setIsEnable(2);

        AppInfo maxapp = this.getOne(new QueryWrapper<AppInfo>().lambda().orderByDesc(AppInfo::getAppId).last("limit 1"));
        appInfo.setAppId(maxapp.getAppId() + 1);
        this.save(appInfo);
    }

    @Override
    public GetAppInfoRes getAppInfo(Integer appId) {
        AppInfo appInfo = getById(appId);
        return BeanUtil.copyProperties(appInfo, GetAppInfoRes.class);
    }

    @Override
    public Page<GetAppInfoRes> getAppInfoList(GetAppInfoReq req) {
        Page<GetAppInfoRes> page = req.getPage(new Page<>(), "app_id");
        page.setRecords(mapper.getAppInfoList(page, req, tokenService.getAccountTypeId()));

//        Page<GetAppInfoRes> page = req.getPage(new Page<>(), "app_id");
//        page.setRecords(mapper.getAppInfoList(page, req));
        return page;
    }

    @Override
    public void updateAppInfo(UpdateAppInfoReq req) {
        log.info("更新应用信息 req:{}", JSON.toJSONString(req));
        Integer channelId;
        if (req.getChannelId() != null) {
            channelId = req.getChannelId();
        } else {
//            channelId = tokenService.getAuthUser(ServletUtil.getRequest()).getAccountTypeId();
            channelId = tokenService.getAccountTypeId();
        }
        AppInfo appInfo = BeanUtil.copyProperties(req, AppInfo.class);
        appInfo.setChannelId(channelId);
        mapper.updateById(appInfo);
    }

    @Override
    public Page<GetAppReportRes> getAppReportRes(GetAppReportReq req) {
        Page<GetAppReportRes> page = req.getPage(new Page<>(), "showSmt");
        page.setRecords(mapper.getAppReportRes(page, req, tokenService.getAccountTypeId()));
        return page;
    }

    @Override
    public String downAppReportRes(GetAppReportReq req) {
        List<GetAppReportRes> data = mapper.getAppReportRes(null, req, tokenService.getAccountTypeId());
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetAppReportRes.class);
    }

    @Override
    public List<GetAppNameRes> getAppName(Integer channelId) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (1 == loginRes.getUser().getAccountType()) {
            channelId = tokenService.getAccountTypeId();
        }
        List<AppInfo> data = mapper.selectList(new LambdaQueryWrapper<AppInfo>().eq(AppInfo::getChannelId, channelId));
        return BeanUtil.copyList(data, GetAppNameRes.class);
    }

    /**
     * 修改应用审核状态
     *
     * @param req ReviseAppStateReq
     */
    @Override
    public void reviseAppState(ReviseAppStateReq req) {

        String[] appIds = req.getAppId().split("[,，]");
        for (String appId : appIds) {
            AppInfo appInfo = AppInfo.builder()
                    .appId(Integer.parseInt(appId))
                    .isEnable(req.getIsEnable())
                    .auditDesc(req.getAuditDesc())
                    .build();
            mapper.updateById(appInfo);
        }

        //遍历 req 集合  多个或者单个修改审核状态
//        for (ReviseAppStateReq rar : req){
//            //映射相对应字段的 数据
//            AppInfo appInfo = BeanUtil.copyProperties(rar , AppInfo.class);
//            //根据编号执行修改数据
//            mapper.updateById(appInfo);
//        }
    }
}
