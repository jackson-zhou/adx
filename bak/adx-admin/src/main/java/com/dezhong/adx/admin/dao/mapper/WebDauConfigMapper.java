package com.dezhong.adx.admin.dao.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.GetDauDetailListReq;
import com.dezhong.adx.admin.controller.bean.req.slot.GetDauListReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDauListRes;
import org.apache.ibatis.annotations.Param;
import com.dezhong.adx.admin.dao.entity.WebDauConfig;

/**
 * (WebDauConfig)
 *
 * @author makejava
 * @since 2022-12-01 18:51:12
 */
public interface WebDauConfigMapper extends BaseMapper<WebDauConfig> {
    List<GetDauListRes> selectDauList(Page<GetDauListRes> page, @Param("req") GetDauListReq req);

    List<GetDauDetailListRes> selectDauDetailList(@Param("req") GetDauDetailListReq req);
}

