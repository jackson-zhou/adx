package com.dezhong.adx.admin.service.wrapper.link;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.AddMonitorReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetMonitorInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateMonitorReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorRes;

import java.util.List;

/**
 * @author by cjf on 2024/04/22.
 */
public interface ChannelMonitorService {
    void addMonitor(AddMonitorReq addMonitorReq);

    void updateMonitor(UpdateMonitorReq updateMonitorReq);

    Page<GetMonitorRes> getMonitorList(GetMonitorInfoReq getMonitorInfoReq);

    List<GetMonitorNameRes> getMonitorName(Integer channelId);

    void deleteMonitor(Integer monitorId);
}
