package com.dezhong.adx.admin.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectCollectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectFormerNameReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpdateDspSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.subject.DownSubjectCollectRes;
import com.dezhong.adx.admin.controller.bean.res.subject.GetSubjectCollectRes;
import com.dezhong.adx.admin.dao.entity.SubjectCollect;
import com.dezhong.adx.admin.dao.mapper.SubjectCollectMapper;
import com.dezhong.adx.admin.service.wrapper.SubjectCollectService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * 主体汇总报表(SubjectCollect)表服务实现类
 *
 * @author szl
 * @since 2023-07-24 14:03:38
 */
@Service
public class SubjectCollectServiceImpl extends ServiceImpl<SubjectCollectMapper, SubjectCollect> implements SubjectCollectService {
    @Resource
    private SubjectCollectMapper subjectCollectMapper;

    @Override
    public void subjectCollectMerge() {
//        String data = "202301,202302,202303,202304,202305,202306,202307";
//        for (String da : data.split("[,]")){
//            saveBatch(subjectCollectMapper.subjectCollectMerge(da));
//        }
        saveBatch(subjectCollectMapper.subjectCollectMerge(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MONTHS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR))));
    }

    @Override
    public Page<GetSubjectCollectRes> getSubjectCollect(GetSubjectCollectReq req) {
        Page<GetSubjectCollectRes> page = req.getPage(new Page<>(), "await_income");
        return page.setRecords(subjectCollectMapper.getSubjectCollect(page, req));
    }

    @Override
    public void updateDspSubject(UpdateDspSubjectReq req) {
        req.setAlreadyIncome(req.getAlreadyIncome().multiply(new BigDecimal("10000000")));
        req.setInvoicingIncome(req.getInvoicingIncome().multiply(new BigDecimal("10000000")));
        updateById(BeanUtil.copyProperties(req, SubjectCollect.class));
        if (req.getCollectStatus().equals(1)){
            SubjectCollect subjectCollect = getById(req.getReportId());
            save(SubjectCollect.builder()
                    .timeHour(subjectCollect.getTimeHour())
                    .dspId(subjectCollect.getDspId())
                    .subjectId(subjectCollect.getSubjectId())
                    .formerName(subjectCollect.getFormerName())
                    .uniShowSmt(subjectCollect.getUniShowSmt())
                    .uniClkSmt(subjectCollect.getUniClkSmt())
                    .invoicingSubject(subjectCollect.getInvoicingSubject())
                    .awaitIncome(subjectCollect.getAwaitIncome() - req.getInvoicingIncome().longValue())
                    .remark("继部分结算子数据 --系统备注")
                    .build());

        }
    }

    @Override
    public void downSubjectCollectXlsx(GetSubjectCollectReq req, HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownSubjectCollectRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            Page<DownSubjectCollectRes> page = req.getPage(new Page<>(), "await_income");
            List<DownSubjectCollectRes> resList = subjectCollectMapper.downSubjectCollectRes(page, req);
            for (DownSubjectCollectRes res : resList){
                if ("0".equals(res.getIsConfirm())){
                    res.setIsConfirm("是");
                }else {
                    res.setIsConfirm("否");
                }
                if ("0".equals(res.getIsInvoicing())){
                    res.setIsInvoicing("是");
                }else {
                    res.setIsInvoicing("否");
                }
                if ("0".equals(res.getCollectStatus())){
                    res.setCollectStatus("已结算");
                }else if ("1".equals(res.getCollectStatus())){
                    res.setCollectStatus("部分结算");
                }else {
                    res.setCollectStatus("未结算");
                }
                if ("0".equals(res.getInvoiceType())){
                    res.setCollectStatus("信息服务费");
                }else if ("1".equals(res.getInvoiceType())){
                    res.setInvoiceType("广告发布费");
                }else if ("2".equals(res.getInvoiceType())){
                    res.setInvoiceType("技术服务费");
                }else {
                    res.setInvoiceType("其他");
                }

            }
            //写入数据
            writer.write(resList, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_SUBJECT_COLLECT_XLSX, e);
        }
    }

    @Override
    public void getDspSubjectFormerNameReq(UpdateDspSubjectFormerNameReq req) {
        updateById(BeanUtil.copyProperties(req, SubjectCollect.class));
    }

}

