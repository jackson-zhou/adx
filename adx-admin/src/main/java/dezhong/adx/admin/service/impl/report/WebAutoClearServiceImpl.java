package com.dezhong.adx.admin.service.impl.report;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.WebAutoClearImportData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.AddAutoClearReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetAutoClearListReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateAutoClearReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetAutoClearListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportLedgerListRes;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import com.dezhong.adx.admin.dao.entity.WebAutoClear;
import com.dezhong.adx.admin.dao.mapper.ReportLedgerMapper;
import com.dezhong.adx.admin.dao.mapper.SlotInfoMapper;
import com.dezhong.adx.admin.dao.mapper.WebAutoClearMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.service.wrapper.report.WebAutoClearService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.WebAutoClearImportDataListener;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。
 * 注意： income 为真实金额乘以1000万。(WebAutoClear)
 *
 * @author makejava
 * @since 2022-06-23 16:47:43
 */
@Service
@Slf4j
public class WebAutoClearServiceImpl extends ServiceImpl<WebAutoClearMapper, WebAutoClear> implements WebAutoClearService {

    @Resource
    private WebAutoClearMapper webAutoClearMapper;

    @Resource
    private TokenService tokenService;

    @Resource
    private ReportLedgerMapper reportLedgerMapper;

    @Resource
    private SlotInfoMapper slotInfoMapper;

    @Resource
    private KnotDateService knotDateService;


    @Override
    public Page<GetAutoClearListRes> listPage(GetAutoClearListReq req) {
        Page<GetAutoClearListRes> page = req.getPage(new Page<>(), "reportDate");
        page.setRecords(webAutoClearMapper.listPage(page, req));
        return page;
    }

    @Override
    public void add(AddAutoClearReq req) {
        QueryWrapper<WebAutoClear> wrapper = new QueryWrapper<>();
        wrapper.eq("report_date", req.getReportDate());
        wrapper.eq("dsp_id", req.getDspId());
        wrapper.eq("dsp_slot_id", req.getDspSlotId());
        WebAutoClear one = getOne(wrapper);
        if (one != null) {
            throw new ServiceException("要结算DSP信息已存在");
        }

        WebAutoClear webAutoClear = BeanUtil.copyProperties(req, WebAutoClear.class);
        webAutoClear.setIncome(req.getIncome().multiply(new BigDecimal(10000000)).longValue());
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
        webAutoClear.setUpdateTime(time);
        webAutoClear.setCreateTime(time);
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        webAutoClear.setHandlers(loginRes.getUser().getAccountName());


        autoClear(webAutoClear);
        save(webAutoClear);
    }


    @Override
    public void update(UpdateAutoClearReq req) {
        UpdateWrapper<WebAutoClear> wrapper = new UpdateWrapper<>();
        wrapper.eq("report_date", req.getReportDate());
        wrapper.eq("dsp_id", req.getDspId());
        wrapper.eq("dsp_slot_id", req.getDspSlotId());
        WebAutoClear webAutoClear = BeanUtil.copyProperties(req, WebAutoClear.class);
        webAutoClear.setIncome(req.getIncome().multiply(new BigDecimal(10000000)).longValue());
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN));
        webAutoClear.setUpdateTime(time);
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        webAutoClear.setHandlers(loginRes.getUser().getAccountName());
        autoClear(webAutoClear);
        update(webAutoClear, wrapper);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void autoClear(WebAutoClear webAutoClear) {
        // 获取总展示数
        Integer totalShowNum = webAutoClear.getShowSmt();
        // 计算cpm价格（千次展示价格： 总收入/总展示*1000) ）
        long cpm = webAutoClear.getIncome() / totalShowNum * 1000;
        // 查询到待结算数据
        List<GetReportLedgerListRes> resList = reportLedgerMapper.getAutoClearLedgerList(webAutoClear);

        // 计算收入和支出
        List<ReportLedger> updateListData = new ArrayList<>();
        for (GetReportLedgerListRes res : resList) {
            if (res.getIsShow() == 1) {
                String message = "结算广告名称为：{" + slotInfoMapper.selectOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId, res.getSlotId())).getSlotName() + "}，的数据已展示，请处理后重新结算<br />";
                throw new ServiceException(SystemErrorEnum.IMPORT_DATE_ERROR, message);
            }

            ReportLedger reportLedger = new ReportLedger();
            reportLedger.setReportId(res.getReportId());
            // 固价分成竞价都要算收入。
            long income = res.getShowSmt() / 1000 * cpm;
            reportLedger.setIncomeExpected(BigInteger.valueOf(income));
            if (res.getSettlementType() != null && res.getSettlementType() == 1) {
                // 分成算支出。
                Double divideInto = new Double(res.getDividedInto());
                long expenses = (long) (income * divideInto);
                reportLedger.setExpensesExpected(BigInteger.valueOf(expenses));
            }
            reportLedger.setImporterName(webAutoClear.getHandlers());
            reportLedger.setImporterTime(webAutoClear.getUpdateTime());

            // 添加要待保存的结算数据
            updateListData.add(reportLedger);
        }
        knotDateService.updateBatchById(updateListData);
    }

    @Override
    public void downBatchTemplate(HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(WebAutoClearImportData.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<WebAutoClearImportData> list = new ArrayList<>();
            // 示例数据
            WebAutoClearImportData data = new WebAutoClearImportData();
            data.setClkSmt(1000);
            data.setShowSmt(10000);
            data.setDspId(2001);
            data.setDspSlotId(5);
            data.setIncome("2000");
            data.setReportDate("20211230");
            list.add(data);
            //写入数据
            writer.write(list, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_BATCH_TEMPLATE, e);
        }
    }

    @Override
    public String importData(MultipartFile req) {
        WebAutoClearImportDataListener listener = new WebAutoClearImportDataListener();
        try {
            EasyExcel.read(req.getInputStream(), WebAutoClearImportData.class, listener).sheet().doRead();
        } catch (ServiceException | IOException e) {
            return e.getMessage();
        }
        return "0k";
    }


}

