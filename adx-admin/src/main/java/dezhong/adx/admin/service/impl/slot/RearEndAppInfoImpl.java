package com.dezhong.adx.admin.service.impl.slot;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.RearEndAppInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdatesAppInfoReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.app.GetAppNameAndIdReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RearEndAppInfoRes;
import com.dezhong.adx.admin.dao.entity.AppInfo;
import com.dezhong.adx.admin.dao.mapper.AppInfoMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.slot.RearEndAppInfoService;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * Created by Szl on 2021/10/9 10:14
 * @author Hasee
 */
@Service
public class RearEndAppInfoImpl implements RearEndAppInfoService {
    @Resource
    private AppInfoMapper appInfoMapper;

    @Resource
    private TokenService tokenService;

    @Override
    public List<GetAppNameAndIdReq> getAppNameAndId(Integer channelId) {

        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());

        if (channelId == null && 0 == loginRes.getUser().getAccountType()){
            return null;
        }

        QueryWrapper<AppInfo> qw = new QueryWrapper<>();
        qw.orderByDesc("on_the_order");

        if (1 == loginRes.getUser().getAccountType()) {
            qw.eq("channel_id" , tokenService.getAccountTypeId());
        }else if (channelId != null){
            qw.eq("channel_id" , channelId);
        }
//        else if (0 == loginRes.getUser().getAccountType()){
//
//        }

        return BeanUtil.copyList(appInfoMapper.selectList(qw) , GetAppNameAndIdReq.class);
    }

    /**这是一个变量
     * 后端获取应用信息
     * @return RearEndAppInfoRes
     */
    @Override
    public Page<RearEndAppInfoRes> getEndAppInfo(RearEndAppInfoReq rearEndAppInfoReq){
        Page<RearEndAppInfoRes> page = rearEndAppInfoReq.getPage(new Page<>(), "app_id");
        return page.setRecords(appInfoMapper.getEndAppInfo(page , rearEndAppInfoReq));
    }

    /**
     * 审核单个或多个数据
     */
    @Override
    public void auditInfo(UpdatesAppInfoReq updatesAppInfoReq){
        if (updatesAppInfoReq.getAppIds() != null){
            String[] sourceStrArray = updatesAppInfoReq.getAppIds().split("[,，]");
            for (String s : sourceStrArray) {
                if (s.length() > 0) {
                    AppInfo appInfo = BeanUtil.copyProperties(updatesAppInfoReq, AppInfo.class);
                    appInfo.setAppId(Integer.parseInt(s));
                    appInfoMapper.updateById(appInfo);
                }
            }
        }
    }
}
