package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.GetDspLinkInfoReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkRes;
import com.dezhong.adx.admin.dao.entity.DspLink;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface DspLinkMapper extends BaseMapper<DspLink> {
    List<GetDspLinkRes> getLinkList(Page<GetDspLinkRes> page, @Param("req") GetDspLinkInfoReq req);
}
