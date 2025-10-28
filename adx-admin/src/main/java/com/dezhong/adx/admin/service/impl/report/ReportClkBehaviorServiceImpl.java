package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListReq;
import com.dezhong.adx.admin.controller.bean.req.report.ClkBehaviorListRes;
import com.dezhong.adx.admin.dao.entity.ReportClkBehavior;
import com.dezhong.adx.admin.dao.mapper.ReportClkBehaviorMapper;
import com.dezhong.adx.admin.service.wrapper.report.ReportClkBehaviorService;
import com.dezhong.adx.admin.util.CSVUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * 点击行为报表(ReportClkBehavior)表服务实现类
 *
 * @author cjf
 * @since 2023-04-19 16:15:18
 */
@Service
public class ReportClkBehaviorServiceImpl extends ServiceImpl<ReportClkBehaviorMapper, ReportClkBehavior> implements ReportClkBehaviorService {

    @Override
    public Page<ClkBehaviorListRes> getClkBehaviorList(ClkBehaviorListReq req) {
        Page<ClkBehaviorListRes> page = req.getPage(new Page<>(), "clkSmt");
        List<ClkBehaviorListRes> data = getBaseMapper().getClkBehaviorList(page, req);
        return page.setRecords(data);
    }

    @Override
    public String getClkBehaviorCsv(ClkBehaviorListReq req) {
        List<ClkBehaviorListRes> data =  getBaseMapper().getClkBehaviorList(null,req);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, ClkBehaviorListRes.class);
    }
}

