package com.dezhong.adx.admin.service.impl.report;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportRuleReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportRuleListRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.entity.ReportMatTemp;
import com.dezhong.adx.admin.dao.entity.ReportRule;
import com.dezhong.adx.admin.dao.mapper.ReportRuleMapper;
import com.dezhong.adx.admin.service.wrapper.report.ReportRuleService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * (ReportRule)表服务实现类
 *
 * @author szl
 * @since 2023-05-30 17:06:29
 */
@Service
public class ReportRuleServiceImpl extends ServiceImpl<ReportRuleMapper, ReportRule> implements ReportRuleService {
    @Resource
    private ReportRuleMapper reportRuleMapper;

    @Override
    public Page<GetReportRuleListRes> getRuleList(GetReportRuleReq req) {
        if (ObjectUtils.isEmpty(req.getShowType()) || ObjectUtils.isEmpty(req.getStartTime()) || ObjectUtils.isEmpty(req.getEndTime())){
            return null;
        }
        Page<GetReportRuleListRes> page = req.getPage(new Page<>(), "temp.timeHour");
        return page.setRecords(reportRuleMapper.getRuleList(page, req));
    }

    @Override
    public void downRuleList(GetReportRuleReq req, HttpServletResponse response) {
        try{
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(GetReportRuleListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            Page<GetReportRuleListRes> page = req.getPage(new Page<>(), "temp.timeHour");
            //写入数据
            writer.write(reportRuleMapper.getRuleList(page, req),sheet);
            writer.finish();       //关闭流
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_CF_LIST, e);
        }
    }

    @Override
    @Transactional
    public void groupReportRule(String groupTime, Integer mark) {   // i = 0
        // 查询指定时间前零散数据合并结果。
        List<ReportRule> reportMats = reportRuleMapper.groupReportRule(groupTime, mark);
        if (CollectionUtils.isEmpty(reportMats)) {
            return;
        }
        // 删除最新一个小时的零散数据数据。(time_minute)
        QueryWrapper<ReportRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("mark", 0);
        queryWrapper.le("time_hour", groupTime);
        remove(queryWrapper);
        // 保存合并结果。
        saveBatch(reportMats);
    }

    @Override
    @Transactional
    public void groupReportRuleAll(String groupTime, Integer mark) {   // i = 0
        // 查询指定时间前零散数据合并结果。
        List<ReportRule> reportMats = reportRuleMapper.groupReportRuleAll(groupTime, mark);
        if (CollectionUtils.isEmpty(reportMats)) {
            return;
        }
        // 删除最新一个小时的零散数据数据。(time_minute)
        QueryWrapper<ReportRule> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("mark", 1);
        queryWrapper.le("time_hour", groupTime);
        remove(queryWrapper);
        // 保存合并结果。
        saveBatch(reportMats);
    }
}

