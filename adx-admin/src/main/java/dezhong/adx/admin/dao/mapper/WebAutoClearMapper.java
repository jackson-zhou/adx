package com.dezhong.adx.admin.dao.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.report.GetAutoClearListReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetAutoClearListRes;
import com.dezhong.adx.admin.dao.entity.WebAutoClear;

import java.util.List;

/**
 * 收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。
注意： income 为真实金额乘以1000万。(WebAutoClear)
 *
 * @author makejava
 * @since 2022-06-23 16:47:43
 */
public interface WebAutoClearMapper extends BaseMapper<WebAutoClear> {

    /**
     * 分页条件查询列表
     * @param page
     * @param req
     * @return
     */
    List<GetAutoClearListRes> listPage(Page<GetAutoClearListRes> page, GetAutoClearListReq req);
}

