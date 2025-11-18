package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.RearEndAppInfoReq;
import com.dezhong.adx.admin.controller.bean.req.slot.UpdatesAppInfoReq;
import com.dezhong.adx.admin.controller.bean.res.app.GetAppNameAndIdReq;
import com.dezhong.adx.admin.controller.bean.res.slot.RearEndAppInfoRes;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Created by Szl on 2021/10/9 10:15
 */
public interface RearEndAppInfoService {
    /**
     * 获取应用名称和编号
     */
    List<GetAppNameAndIdReq> getAppNameAndId(Integer channelId);
    /**
     * 后端获取应用信息
     * @param rearEndAppInfoReq
     * @return
     */
    Page<RearEndAppInfoRes> getEndAppInfo(RearEndAppInfoReq rearEndAppInfoReq);

    /**
     * 批量审核单个或多个
     * @param updatesAppInfoReq
     */
    void auditInfo(UpdatesAppInfoReq updatesAppInfoReq);
}
