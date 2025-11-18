package com.dezhong.adx.admin.service.impl;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.AddFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetFinanceReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateFinanceReq;
import com.dezhong.adx.admin.controller.bean.res.report.DownFinanceRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetFinanceRes;
import com.dezhong.adx.admin.dao.entity.ReportFinance;
import com.dezhong.adx.admin.dao.mapper.ReportFinanceMapper;
import com.dezhong.adx.admin.service.wrapper.ReportFinanceService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

/**
 * (ReportFinance)表服务实现类
 *
 * @author szl
 * @since 2023-08-10 10:37:22
 */
@Service
public class ReportFinanceServiceImpl extends ServiceImpl<ReportFinanceMapper, ReportFinance> implements ReportFinanceService {
    @Resource
    private ReportFinanceMapper reportFinanceMapper;

    public static void main(String[] args) {
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MONTHS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));
    }

    @Override
    public void addFinance(AddFinanceReq req) {
        save(ReportFinance.builder()
                .timeHour(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                        .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR))))
                .corporateName(req.getCorporateName())
                .billAmount(Objects.nonNull(req.getBillAmount()) ? req.getBillAmount().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .outstandingAmount(Objects.nonNull(req.getOutstandingAmount()) ? req.getOutstandingAmount().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .isTicket(req.getIsTicket())
                .isPayment(req.getIsPayment())
                .paymentDate(req.getPaymentDate())
                .subjectId(req.getSubjectId())
                .invoiceDate(req.getInvoiceDate())
                .invoiceNumber(req.getInvoiceNumber())
                .invoiceContent(req.getInvoiceContent())
                .payment(Objects.nonNull(req.getPayment()) ? req.getPayment().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .invoiceValue(Objects.nonNull(req.getInvoiceValue()) ? req.getInvoiceValue().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .businessMonth(req.getBusinessMonth())
                .remark(req.getRemark())
                .build());
    }

    @Override
    public void updateFinance(UpdateFinanceReq req) {
        updateById(ReportFinance.builder()
                .reportId(req.getReportId())
                .corporateName(req.getCorporateName())
                .billAmount(Objects.nonNull(req.getBillAmount()) ? req.getBillAmount().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .outstandingAmount(Objects.nonNull(req.getOutstandingAmount()) ? req.getOutstandingAmount().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .isTicket(req.getIsTicket())
                .isPayment(req.getIsPayment())
                .paymentDate(req.getPaymentDate())
                .subjectId(req.getSubjectId())
                .invoiceDate(req.getInvoiceDate())
                .invoiceNumber(req.getInvoiceNumber())
                .invoiceContent(req.getInvoiceContent())
                .payment(Objects.nonNull(req.getPayment()) ? req.getPayment().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .invoiceValue(Objects.nonNull(req.getInvoiceValue()) ? req.getInvoiceValue().multiply(new BigDecimal("10000000")).toBigInteger() : null)
                .businessMonth(req.getBusinessMonth())
                .remark(req.getRemark())
                .build());
    }

    @Override
    public Page<GetFinanceRes> getFinance(GetFinanceReq req) {
        Page<GetFinanceRes> page = req.getPage(new Page<>(), "report_id");

//        List<GetFinanceRes> getFinanceRes = reportFinanceMapper.getFinance(page, req);
//        for (GetFinanceRes fi : getFinanceRes){
//            fi.setBillAmount(fi.getBillAmount().divide(new BigDecimal("10000000")));
//        }

        return page.setRecords(reportFinanceMapper.getFinance(page, req));
    }

    @Override
    public void deleteFinance(Integer reportId) {
        removeById(reportId);
    }

    @Override
    public void downFinanceXlsx(GetFinanceReq req, HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownFinanceRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            Page<DownFinanceRes> page = req.getPage(new Page<>(), "report_id");
            List<DownFinanceRes> resList = reportFinanceMapper.downFinance(page, req);
            for (DownFinanceRes res : resList){
                if ("0".equals(res.getInvoiceContent())){
                    res.setInvoiceContent("信息服务费");
                }else if ("1".equals(res.getInvoiceContent())){
                    res.setInvoiceContent("广告发布费");
                }else if ("2".equals(res.getInvoiceContent())){
                    res.setInvoiceContent("技术服务费");
                }else {
                    res.setInvoiceContent("其他费用");
                }

                if ("0".equals(res.getIsPayment())){
                    res.setIsPayment("是");
                }else {
                    res.setIsPayment("否");
                }

                if ("0".equals(res.getIsTicket())){
                    res.setIsTicket("是");
                }else {
                    res.setIsTicket("否");
                }
            }
            //写入数据
            writer.write(resList, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_SUBJECT_COLLECT_XLSX, e);
        }
    }


}

