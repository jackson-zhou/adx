package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.GetMonitorInfoReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetMonitorRes;
import com.dezhong.adx.admin.dao.entity.ChannelMonitor;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface ChannelMonitorMapper extends BaseMapper<ChannelMonitor> {
    List<GetMonitorRes> getMonitorList(Page<GetMonitorRes> page, @Param("req") GetMonitorInfoReq req);
}
