package com.dezhong.adx.admin.support.listener;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.dezhong.adx.admin.bean.LedgerReportUploadData;
import com.dezhong.adx.admin.bean.WebAutoClearImportData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.WebAutoClear;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.service.wrapper.report.WebAutoClearService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ApplicationUtil;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zby 2022年6月24日17点04分
 */
@Slf4j
public class WebAutoClearImportDataListener extends AnalysisEventListener<WebAutoClearImportData> {

    private final List<WebAutoClear> list = new ArrayList<>();
    public List<String> message = new ArrayList<>();

    private final TokenService tokenService;
    private final WebAutoClearService webAutoClearService;

    public WebAutoClearImportDataListener() {
        tokenService = ApplicationUtil.getBean(TokenService.class);
        webAutoClearService = ApplicationUtil.getBean(WebAutoClearService.class);
    }

    @Override
    public void invoke(WebAutoClearImportData data, AnalysisContext context) {
        QueryWrapper<WebAutoClear> wrapper = new QueryWrapper<>();
        wrapper.eq("report_date",data.getReportDate());
        wrapper.eq("dsp_id",data.getDspId());
        wrapper.eq("dsp_slot_id",data.getDspSlotId());
        WebAutoClear one = webAutoClearService.getOne(wrapper);
        if (one != null){
            throw new ServiceException("第"+context.readRowHolder().getRowIndex()+"行数据异常,要结算的DSP信息已存在");
        }
        list.add(createEntity(data));
    }

    // 解析异常被调用。
    @Override
    public void onException(Exception exception, AnalysisContext context) throws Exception {
        log.error("解析失败:{}", exception.getMessage(), exception);
        if (exception instanceof ExcelDataConvertException) {
            ExcelDataConvertException excelDataConvertException = (ExcelDataConvertException) exception;
            log.error("第{}行，第{}列解析异常", excelDataConvertException.getRowIndex(), excelDataConvertException.getColumnIndex());
            message.add("第{"+excelDataConvertException.getRowIndex()+"}行，第{"+excelDataConvertException.getColumnIndex()+"}列解析异常，可能存在空格，或者数据格式不合法！");
        } else {
            message.add(context.readSheetHolder().getSheetName() + "导入失败，异常：" + exception.getMessage());
        }
        throw exception;
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        try {
            for (WebAutoClear webAutoClear : list) {
                webAutoClearService.autoClear(webAutoClear);
                webAutoClearService.save(webAutoClear);
            }
            log.info("存储数据库成功！");
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("结算报表数据导入失败:{}", e.getMessage(), e);
        } finally {
            list.clear();
        }
    }

    private WebAutoClear createEntity(WebAutoClearImportData data) {
        WebAutoClear webAutoClear = BeanUtil.copyProperties(data, WebAutoClear.class);
        webAutoClear.setIncome(new BigDecimal(data.getIncome()).multiply(new BigDecimal(10000000)).longValue());
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
        webAutoClear.setUpdateTime(time);
        webAutoClear.setCreateTime(time);
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        webAutoClear.setHandlers(loginRes.getUser().getAccountName());
        return webAutoClear;
    }
}
