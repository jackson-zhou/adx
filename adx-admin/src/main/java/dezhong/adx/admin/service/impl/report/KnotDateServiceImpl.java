package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.metadata.data.FormulaData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.LedgerReportUploadData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.DeductionLedgerReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetKnotDataReq;
import com.dezhong.adx.admin.controller.bean.req.report.IsShowLedgerReq;
import com.dezhong.adx.admin.controller.bean.req.report.LedgerBatchImportReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownLedgerListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetKnotDataRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspBudget;
import com.dezhong.adx.admin.controller.bean.res.slot.PercentageInformationRes;
import com.dezhong.adx.admin.dao.entity.*;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.helper.IsShow;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.KnotDateService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.LedgerReportUploadDataListener;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StringUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Created by Szl on 2021/10/15 15:32
 */
@Slf4j
@Service
public class KnotDateServiceImpl extends ServiceImpl<ReportLedgerMapper, ReportLedger> implements KnotDateService {

    @Resource
    private ReportLedgerMapper reportLedgerMapper;

    @Resource
    private ReportChannelMapper reportChannelMapper;

    @Resource
    private ReportDistMapper reportDistMapper;

    @Resource
    private ReportMatMapper reportMatMapper;

    @Resource
    private BudgetTypeMapper budgetTypeMapper;

    @Resource
    private IsShow isShow;

    @Resource
    private TokenService tokenService;

    //定义了一个全局变量查看展示进度
    private String percentageSum;

    //操作者姓名
    private String operator;

    //操作时间
    private String operatorDate;

    //token
    private String token;

    public static void main(String[] args) {
        System.out.println(new BigDecimal("100.00").multiply(new BigDecimal("1000")).divide(new BigDecimal(10000), 4, RoundingMode.DOWN));
    }

    /**
     * 查询结算数据管理列表
     *
     * @param getKnotDataReq getLedgerList
     * @return GetKnotDataRes
     */
    @Override
    public Page<GetKnotDataRes> getLedgerList(GetKnotDataReq getKnotDataReq) {
        try {
            LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
            Page<GetKnotDataRes> page = getKnotDataReq.getPage(new Page<>(), "reportId");

            List<GetKnotDataRes> getKnotDataRes = reportLedgerMapper.getLedgerList(page, getKnotDataReq, loginUser.getUser().getAccountId());

            Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
            for (BudgetType bt : budgetTypeMapper.selectList(null)) {
                budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
            }

            for (GetKnotDataRes gkdr : getKnotDataRes) {

                // 预期利润以及预期利润率计算
                if (gkdr.getIncomeExpected() != null && gkdr.getIncomeExpected().compareTo(BigDecimal.ZERO) > 0) {
                    if (gkdr.getExpensesExpected().compareTo(BigDecimal.ZERO) > 0 && gkdr.getExpensesExpected() != null) {
                        gkdr.setProfitExpected(gkdr.getIncomeExpected().subtract(gkdr.getExpensesExpected()));
                    } else {
                        gkdr.setProfitExpected(gkdr.getIncomeExpected());
                    }
                    gkdr.setProfitRateExpected(gkdr.getProfitExpected().divide(gkdr.getIncomeExpected(), 4, RoundingMode.DOWN).multiply(new BigDecimal("100")));
                } else {
                    gkdr.setProfitExpected(new BigDecimal("0.0000"));
                    gkdr.setProfitRateExpected(new BigDecimal("0.00"));
                }

                // 原始利润以及利润率计算
                if (gkdr.getIncome() != null && gkdr.getIncome().compareTo(BigDecimal.ZERO) > 0) {
                    if (gkdr.getExpenses().compareTo(BigDecimal.ZERO) > 0 && gkdr.getExpenses() != null) {
                        gkdr.setProfit(gkdr.getIncome().subtract(gkdr.getExpenses()));
                    } else {
                        gkdr.setProfit(gkdr.getIncome());
                    }
                    gkdr.setProfitRate(gkdr.getProfit().divide(gkdr.getIncome(), 4, RoundingMode.DOWN).multiply(new BigDecimal("100")));
                } else {
                    gkdr.setProfit(new BigDecimal("0.0000"));
                    gkdr.setProfitRate(new BigDecimal("0.00"));
                }


                if (!"".equals(gkdr.getBudget()) && gkdr.getBudget() != null) {
                    List<GetDspBudget> budgetNameIdList = new ArrayList<>();
                    String[] budgetIds = gkdr.getBudget().split("[,，]");
                    for (String budgetId : budgetIds) {
                        if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                            budgetNameIdList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId), GetDspBudget.class));
                        }
                    }
                    gkdr.setBudgetNameIdList(budgetNameIdList);
                }

                if (gkdr.getExpenses().compareTo(BigDecimal.ZERO) > 0 && gkdr.getShowSmt() > 0) {
                    //支出 ECPM
                    gkdr.setExpensesEcpm(gkdr.getExpenses().multiply(new BigDecimal("1000")).divide(new BigDecimal(gkdr.getShowSmt()), 4, RoundingMode.DOWN));
                } else {
                    gkdr.setExpensesEcpm(new BigDecimal("0.0000"));
                }

                if (gkdr.getExpensesExpected().compareTo(BigDecimal.ZERO) > 0 && gkdr.getShowSmtExpected() > 0) {
                    //预期支出 ECPM
                    gkdr.setExpensesExpectedEcpm(gkdr.getExpensesExpected().multiply(new BigDecimal("1000")).divide(new BigDecimal(gkdr.getShowSmtExpected()), 4, RoundingMode.DOWN));
                } else {
                    gkdr.setExpensesExpectedEcpm(new BigDecimal("0.0000"));
                }

                if (gkdr.getIncome().compareTo(BigDecimal.ZERO) > 0 && gkdr.getShowSmt() > 0) {
                    //收入 ECPM
                    gkdr.setIncomeEcpm(gkdr.getIncome().multiply(new BigDecimal("1000")).divide(new BigDecimal(gkdr.getShowSmt()), 4, RoundingMode.DOWN));
                } else {
                    gkdr.setIncomeEcpm(new BigDecimal("0.0000"));
                }

                if (gkdr.getIncomeExpected().compareTo(BigDecimal.ZERO) > 0 && gkdr.getShowSmtExpected() > 0) {
                    //预期收入 ECPM
                    gkdr.setIncomeExpectedEcpm(gkdr.getIncomeExpected().multiply(new BigDecimal("1000")).divide(new BigDecimal(gkdr.getShowSmtExpected()), 4, RoundingMode.DOWN));
                } else {
                    gkdr.setIncomeExpectedEcpm(new BigDecimal("0.0000"));
                }

//                System.out.println(gkdr.getExpenses() +" * 1000 / "+gkdr.getShowSmt() +"计算支出ECPM");
//                System.out.println(gkdr.getExpensesExpected() +" * 1000 / "+gkdr.getShowSmtExpected() +"计算预期支出ECPM");


//                System.out.println(gkdr.getIncome() +" * 1000 / "+gkdr.getShowSmt() +"计算收入ECPM");
//                System.out.println(gkdr.getIncomeExpected() +" * 1000 / "+gkdr.getShowSmtExpected() +"计算预期收入ECPM");
            }
            return page.setRecords(getKnotDataRes);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_LEDGER_LIST, e);
        }

    }

    /**
     * 执行扣量比例
     *
     * @param deductionLedgerReq deductionLedger
     */
    @Override
    public void deductionLedger(DeductionLedgerReq deductionLedgerReq) {
        try {
            // 格式化时间
            SimpleDateFormat sdf = new SimpleDateFormat();
            // a为am/pm的标记
            sdf.applyPattern("yyyy-MM-dd HH:mm:ss");
            // 获取当前时间
            Date date = new Date();

            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());

            deductionLedgerReq.setSetShowName(loginRes.getUser().getAccountName());
            deductionLedgerReq.setSetShowTime(sdf.format(date));
            log.info("扣量比例req:{}", JSON.toJSONString(deductionLedgerReq));
            reportLedgerMapper.deductionLedger(deductionLedgerReq);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DEDUCTION_LEDGER, e);
        }
    }


    /**
     * 是否展示数据
     * 如一表添加失败则回滚
     *
     * @param isShowLedgerReq isShowLedger
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void isShowLedger(List<IsShowLedgerReq> isShowLedgerReq) {
        List<String> warningMessage = new ArrayList<>();
        long startTime = System.currentTimeMillis();
        int percentage = 0;
        try {
            log.info("我叫线程锁--进行开始--：" + Thread.currentThread().getName() + "  =============================================");
            log.info("isShowLedger req:{}", JSON.toJSONString(isShowLedgerReq));
            log.info("----------------------------------------------------------------以上入参----------------------------------------------------------");
            log.info("----------------------------------------------------------------入参总数：{}----------------------------------------------------------", isShowLedgerReq.size());

            // 创建一个数值格式化对象
            NumberFormat numberFormat = NumberFormat.getInstance();
            // 设置精确到小数点后2位
            numberFormat.setMaximumFractionDigits(2);


            String time = LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS));

            LoginRes loginRes = null;

            if (StringUtils.hasText(isShowLedgerReq.get(0).getToken())) {
                loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
                operator = loginRes.getUser().getAccountName();
                operatorDate = time;
                token = isShowLedgerReq.get(0).getToken();
            }


            for (IsShowLedgerReq isShowList : isShowLedgerReq) {

                //每次进入都会计算百分比
                percentage++;

                ReportLedger reportLedger = new ReportLedger();
                ReportLedger reportLedgers;
                ReportLedger reportLedgersDsp;

                if (isShowLedgerReq.get(0).getIsShow() == 1) {
                    log.info("用户操作展示！");
                } else {
                    log.info("用户操作取消展示！");
                }

//                try {
//                    isShow.queryEligible(isShowList.getReportId(), isShowList.getSlotId(), isShowList.getChannelId(), isShowList.getReportDate());
//                } catch (ServiceException e) {
//                    warningMessage.add(e.getMessage());
//                    continue;
//                }


                reportLedger.setReportId(isShowList.getReportId());
                reportLedger.setSetShowName(loginRes != null ? loginRes.getUser() != null ? loginRes.getUser().getAccountName() != null ? loginRes.getUser().getAccountName() : "系统展示" : "系统展示" : "系统展示");
                reportLedger.setSetShowTime(time);
                reportLedger.setIsShow(isShowList.getIsShow());


                if (reportLedgerMapper.updateById(reportLedger) > 0) {


                    reportLedgers = reportLedgerMapper.isShow(isShowList.getSlotId(), isShowList.getReportDate(), null);
                    reportLedgersDsp = reportLedgerMapper.isShow(isShowList.getSlotId(), isShowList.getReportDate(), isShowList.getDspSlotId());

                    QueryWrapper<ReportChannel> reportChannelQueryWrapper = new QueryWrapper<>();

                    reportChannelQueryWrapper.eq("report_date", isShowList.getReportDate());
                    reportChannelQueryWrapper.eq("slot_id", isShowList.getSlotId());
                    reportChannelQueryWrapper.eq("app_id", isShowList.getAppId());
                    reportChannelQueryWrapper.eq("channel_id", isShowList.getChannelId());

                    ReportChannel reportChannelLog = reportChannelMapper.selectOne(reportChannelQueryWrapper);
                    log.info("开始在 reportChannel 表中查询条件为：report_date：" + isShowList.getReportDate() + "   slot_id：" + isShowList.getSlotId() + "   app_id：" + isShowList.getAppId() + "   channel_id：" + isShowList.getChannelId());
                    if (isShowList.getIsShow() == 1) {
                        ReportChannel reportChannel = ReportChannel.builder()
                                .slotId(reportLedgers.getSlotId())
                                .channelId(reportLedgers.getChannelId())
                                .reportDate(reportLedgers.getReportDate())
                                .appId(reportLedgers.getAppId())
                                .showSmt(reportLedgers.getShowSmtExpected())
                                .clkSmt(reportLedgers.getClkSmtExpected())
//                                .downSmt(reportLedgers.getClkSmtExpected())
                                .income(reportLedgers.getExpensesExpected())
                                .build();

                        if (Objects.nonNull(reportChannelLog)) {
                            log.info("数据 ‘存’ 在！执行以下操作！");
                            log.info("添加/取消展示后，修改了渠道报表数据 “之前”：{}", reportChannelLog);
                            log.info("添加/取消展示后，|||||修改|||||了渠道报表数据 “之后”：{}", reportChannel);
                            reportChannelMapper.update(reportChannel, reportChannelQueryWrapper);
                        } else {
                            log.info("数据 ’不‘ 存在！执行以下操作！");
                            log.info("添加/取消展示后，+++++添加+++++了渠道报表数据 “之后”：{}", reportChannel);
                            reportChannelMapper.insert(reportChannel);
                        }

                        isShow.updateMatAndDistData(isShowList, reportLedgersDsp);

                    } else {
                        log.info("添加/取消展示后，-----删除-----了渠道报表数据 “之前”：{}", reportChannelLog);
                        log.info("添加/取消展示后，-----删除-----了渠道报表数据 “之后”：{}", reportChannelMapper.selectOne(reportChannelQueryWrapper));
                        reportChannelMapper.delete(reportChannelQueryWrapper);

                        ReportLedger reportLedgerOn = reportLedgerMapper.isShow(isShowList.getSlotId(), isShowList.getReportDate(), null);

                        if (Objects.nonNull(reportLedgerOn)) {
                            ReportChannel reportChannel = ReportChannel.builder()
                                    .slotId(reportLedgerOn.getSlotId())
                                    .channelId(reportLedgerOn.getChannelId())
                                    .reportDate(reportLedgerOn.getReportDate())
                                    .appId(reportLedgerOn.getAppId())
                                    .showSmt(reportLedgerOn.getShowSmtExpected())
                                    .clkSmt(reportLedgerOn.getClkSmtExpected())
//                                .downSmt(reportLedgers.getClkSmtExpected())
                                    .income(reportLedgerOn.getExpensesExpected())
                                    .build();
                            reportChannelMapper.insert(reportChannel);
                        }

                        QueryWrapper<ReportDist> distQw = new QueryWrapper<>();
                        distQw.eq("slot_id", isShowList.getSlotId());
                        distQw.eq("dsp_slot_id", isShowList.getDspSlotId());
                        distQw.ge("time_hour", isShowList.getReportDate() + "00");
                        distQw.le("time_hour", isShowList.getReportDate() + "23");


                        QueryWrapper<ReportMat> matQw = new QueryWrapper<>();
                        matQw.eq("slot_id", isShowList.getSlotId());
                        matQw.eq("dsp_slot_id", isShowList.getDspSlotId());
                        matQw.ge("time_hour", isShowList.getReportDate() + "00");
                        matQw.le("time_hour", isShowList.getReportDate() + "23");

                        if (CollectionUtils.isNotEmpty(reportDistMapper.selectList(distQw))) {
                            ReportDist reportDist = ReportDist.builder()
                                    .basePrice(new BigInteger("0"))
                                    .realBidPrice(new BigInteger("0"))
                                    .build();

                            reportDistMapper.update(reportDist, distQw);
                        } else if (CollectionUtils.isNotEmpty(reportMatMapper.selectList(matQw))) {
                            ReportMat reportMat = ReportMat.builder()
                                    .auctionPrice(new BigInteger("0"))
                                    .winPrice(new BigInteger("0"))
                                    .build();

                            reportMatMapper.update(reportMat, matQw);
                        }

                    }
                }

                //实时显示百分比
                percentageSum = numberFormat.format((float) percentage / (float) isShowLedgerReq.size() * 100);
                long endTime = System.currentTimeMillis() - startTime;
                log.info("{}，执行了：{}秒", operator, endTime / 1000);
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.IS_SHOW_LEDGER, e);
        } finally {
            percentageSum = null;
            operator = null;
            operatorDate = null;
            token = null;
        }
        if (CollectionUtils.isNotEmpty(warningMessage)) {
            percentageSum = null;
            operator = null;
            operatorDate = null;
            token = null;
            throw new ServiceException(warningMessage.toString());
        }

        percentageSum = null;
        operator = null;
        operatorDate = null;
        token = null;
        log.info("----------------------------------------------------------------全部执行结束----------------------------------------------------------");
    }

    @Override
    public PercentageInformationRes showSchedule() {
        return PercentageInformationRes.builder()
                .percentageSum(percentageSum)
                .operator(operator)
                .operatorDate(operatorDate)
                .token(token)
                .build();
    }

    /**
     * 下载Ledger报表
     *
     * @param response       void
     * @param getKnotDataReq downLedgerList
     */
    @Override
    public void downLedgerList(HttpServletResponse response, GetKnotDataReq getKnotDataReq) {
        try {
            int i = 2;
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownLedgerListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();
            Page<DownLedgerListRes> page = getKnotDataReq.getPage(new Page<>(), "reportId");
            List<DownLedgerListRes> downLedgerListRes = reportLedgerMapper.downLedgerList(page, getKnotDataReq);


            Map<String, String> budgetTypeMap = new HashMap<>();
            for (BudgetType bt : budgetTypeMapper.selectList(null)) {
                budgetTypeMap.put(bt.getBudgetId().toString(), bt.getBudgetName());
            }
            for (DownLedgerListRes dllr : downLedgerListRes) {


                if (StringUtil.hasText(dllr.getBudget())) {
                    String budget = dllr.getBudget();
                    String[] budgetIds = budget.split("[,，]");
                    budget = "";
                    for (String budgetId : budgetIds) {
                        if (StringUtil.hasText(budgetId) && budgetTypeMap.get(budgetId) != null) {
                            budget = budget + budgetTypeMap.get(budgetId) + ",";
                        }
                    }
                    if (budget.length() > 1) {
                        dllr.setBudget(budget.substring(0, budget.length() - 1));
                    }
                }

//                //支出 添加 公式
//                WriteCellData<String> expenses = new WriteCellData<>();
//                dllr.setExpenses(expenses);
//                FormulaData expensesData = new FormulaData();
//                expenses.setFormulaData(expensesData);
//                expensesData.setFormulaValue("=L" + i + "*N" + i);
//
//                //预期 点击 添加 公式
//                WriteCellData<String> clkSmtExpected = new WriteCellData<>();
//                dllr.setClkSmtExpected(clkSmtExpected);
//                FormulaData clkSmtExpectedData = new FormulaData();
//                clkSmtExpected.setFormulaData(clkSmtExpectedData);
//                clkSmtExpectedData.setFormulaValue("=H" + i + "*O" + i);
//
//                //预期 展示 添加 公式
//                WriteCellData<String> showSmtExpected = new WriteCellData<>();
//                dllr.setShowSmtExpected(showSmtExpected);
//                FormulaData showSmtExpectedData = new FormulaData();
//                showSmtExpected.setFormulaData(showSmtExpectedData);
//                showSmtExpectedData.setFormulaValue("=G" + i + "*O" + i);

                //又数字变成字符
                if ("0".equals(dllr.getSettlementType())) {
                    dllr.setSettlementTypeAndLowPrice("固价/单价：" + dllr.getLowPrice() + " 分");
                } else if ("1".equals(dllr.getSettlementType())) {
                    dllr.setSettlementTypeAndLowPrice("分成");
                } else if ("2".equals(dllr.getSettlementType())) {
                    dllr.setSettlementTypeAndLowPrice("RTB竞价");
                } else {
                    dllr.setSettlementTypeAndLowPrice("-");
                }

                //利润 添加 公式
                WriteCellData<String> profit = new WriteCellData<>();
                dllr.setProfit(profit);
                FormulaData profitData = new FormulaData();
                profit.setFormulaData(profitData);
                profitData.setFormulaValue("=M" + i + "-L" + i);

                //支出 Ecpm 添加公式
                WriteCellData<String> expensesEcpm = new WriteCellData<>();
                dllr.setExpensesEcpm(expensesEcpm);
                FormulaData expensesEcpmData = new FormulaData();
                expensesEcpm.setFormulaData(expensesEcpmData);
                expensesEcpmData.setFormulaValue("=ROUND(L" + i + "/J" + i + "*1000,4)");

                //收入 Ecpm 添加公式
                WriteCellData<String> incomeEcpm = new WriteCellData<>();
                dllr.setIncomeEcpm(incomeEcpm);
                FormulaData incomeEcpmData = new FormulaData();
                incomeEcpm.setFormulaData(incomeEcpmData);
                incomeEcpmData.setFormulaValue("=ROUND(M" + i + "/J" + i + "*1000,4)");
                //每有一行数据 则自增一次
                i++;
            }

            Workbook workbook = writer.writeContext().writeWorkbookHolder().getWorkbook();
            workbook.setForceFormulaRecalculation(true);

            writer.write(downLedgerListRes, sheet);
            writer.finish();
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_LEDGER_LIST, e);
        }
    }

    /**
     * 手动批量导入修改信息
     *
     * @param req importLedgerReportData
     */
    @Override
    public synchronized void importLedgerReportData(LedgerBatchImportReq req) {
        LedgerReportUploadDataListener ledgerReportUploadDataListener = new LedgerReportUploadDataListener();
        ExcelReader excelReader = null;
        try {
            excelReader = EasyExcel.read(req.getFile().getInputStream(), LedgerReportUploadData.class, ledgerReportUploadDataListener).build();
            // 构建一个sheet 这里可以指定名字或者no
            ReadSheet readSheet = EasyExcel.readSheet(0).build();
            // 读取一个sheet
            excelReader.read(readSheet);
            if (CollectionUtils.isNotEmpty(ledgerReportUploadDataListener.message)) {
                throw new ServiceException(SystemErrorEnum.IMPORT_DATE_ERROR, String.join("__", ledgerReportUploadDataListener.message));
            }
            if (CollectionUtils.isNotEmpty(ledgerReportUploadDataListener.testMessage)) {
                throw new ServiceException(SystemErrorEnum.DATA_VERIFICATION_FAILED, String.join("__", ledgerReportUploadDataListener.testMessage));
            }
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("importLedgerReportData error:{}", e.getMessage(), e);
            throw new ServiceException(SystemErrorEnum.IMPORT_BILLING_DATA_EXCEPTION, ledgerReportUploadDataListener.toString(), e);
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
    }
}
