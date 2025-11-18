package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.DetailReportUploadData;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.DownDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.GetDetailListRes;
import com.dezhong.adx.admin.controller.bean.res.report.SummaryDetailRes;
import com.dezhong.adx.admin.controller.bean.res.report.SynchronizeCollectRes;
import com.dezhong.adx.admin.dao.entity.ReportCollect;
import com.dezhong.adx.admin.dao.entity.ReportDetail;
import com.dezhong.adx.admin.dao.entity.ReportLedger;
import com.dezhong.adx.admin.dao.mapper.ReportCollectMapper;
import com.dezhong.adx.admin.dao.mapper.ReportDetailMapper;
import com.dezhong.adx.admin.service.helper.IsShow;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportCollectService;
import com.dezhong.adx.admin.service.wrapper.report.ReportDetailService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.DetailReportUploadDataListener;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Created by Szl on 2021/10/20 12:11
 */
@Service
public class ReportDetailServiceImpl extends ServiceImpl<ReportDetailMapper, ReportDetail> implements ReportDetailService {
    @Resource
    private ReportDetailMapper reportDetailMapper;

    @Resource
    private ReportDetailService reportDetailService;

    @Resource
    private ReportCollectService reportCollectService;

    @Resource
    private ReportCollectMapper reportCollectMapper;

    @Resource
    private IsShow isShow;

    @Resource
    private TokenService tokenService;


    /**
     * 下载 Detail 明细报表 http://localhost:8077/report/detail/list/xlsx?startTime=202202&endTime=202202&pageNum=1&pageSize=100
     *
     * @param response          downDetailList
     * @param downDetailDataReq void
     */
    @Override
    public void downDetailList(HttpServletResponse response, DownDetailDataReq downDetailDataReq) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownDetailListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式


            List<DownDetailListRes> downDetailListResList = new ArrayList<>();
            for (DownDetailListRes downDetailListRes : reportDetailMapper.downDetailList(downDetailDataReq)) {
                if ("2".equals(downDetailListRes.getIsRight())) {
                    downDetailListRes.setIsRight("未对账");
                } else if ("1".equals(downDetailListRes.getIsRight())) {
                    downDetailListRes.setIsRight("已对账");
                } else {
                    downDetailListRes.setIsRight("已展示");
                }

                if ("1".equals(downDetailListRes.getSettleWay())) {
                    downDetailListRes.setSettleWay("CPM");
                } else if ("2".equals(downDetailListRes.getSettleWay())) {
                    downDetailListRes.setSettleWay("CPD");
                } else {
                    downDetailListRes.setSettleWay("CPA");
                }

                downDetailListResList.add(downDetailListRes);
            }

            //写入数据
            writer.write(downDetailListResList, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_LIST, e);
        }
    }

    /**
     * 查询Detail 明细报表
     *
     * @param getDetailListReq getDetailList
     * @return GetDetailListRes
     */
    @Override
    public Page<GetDetailListRes> getDetailList(GetDetailListReq getDetailListReq) {
        try {
            Page<GetDetailListRes> page = getDetailListReq.getPage(new Page<>(), "report_id");
            return page.setRecords(reportDetailMapper.getDetailList(page, getDetailListReq));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_DETAIL_LIST, e);
        }
    }

    /**
     * 系统自动统计上个月的结算数据明细，或手动调用
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void listTheAggregationDetail(SynchronizationDetailsReq condition) {
        try {
            int reportDate = 0;
            if (Objects.nonNull(condition) && StringUtils.hasText(condition.getStartTime().toString()) && StringUtils.hasText(condition.getEndTime().toString())) {
                QueryWrapper<ReportDetail> qwDetail = new QueryWrapper<>();
                qwDetail.ge("report_date", condition.getStartTime());
                qwDetail.le("report_date", condition.getEndTime());

                QueryWrapper<ReportCollect> qwCollect = new QueryWrapper<>();
                qwCollect.ge("report_date", condition.getStartTime());
                qwCollect.le("report_date", condition.getEndTime());

                //4 代表全部。如果不等于4则设置删除结算模式条件否则不设置
                if (condition.getSynchronousType() < 4) {
                    qwDetail.eq("settle_way", condition.getSynchronousType());
                    qwCollect.eq("settle_way", condition.getSynchronousType());
                }
                //开始删除
                reportDetailMapper.delete(qwDetail);
                reportCollectMapper.delete(qwCollect);
            } else {
                reportDate = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.MONTHS)
                        .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR)));
            }

            //首先先同步 明细报表
            List<ReportDetail> reportDetails = new ArrayList<>();
            for (ReportLedger reportLedger : reportDetailMapper.listTheAggregationDetail(condition, reportDate)) {
                reportDetails.add(
                        ReportDetail.builder()
                                .reportDate(reportLedger.getReportDate())
                                .slotId(reportLedger.getSlotId())
                                .dspSlotId(reportLedger.getDspSlotId())
                                .channelId(reportLedger.getChannelId())
                                .dspId(reportLedger.getDspId())
                                .clkSmt(reportLedger.getClkSmtExpected())
                                .clkSmtExpected(reportLedger.getClkSmtExpected())
                                .showSmt(reportLedger.getShowSmtExpected())
                                .showSmtExpected(reportLedger.getShowSmtExpected())
                                .settleWay(reportLedger.getSettleWay())
                                .expenses(reportLedger.getExpensesExpected())
                                .expensesExpected(reportLedger.getExpensesExpected())
                                .channelId(reportLedger.getChannelId())
                                //默认未对账
                                .isRight(2)
                                //未对账的标识
                                .mark(2)
                                .build()
                );
            }
            //第二再同步汇总报表
            if (reportDetailService.saveBatch(reportDetails)) {
                List<ReportCollect> reportCollectList = new ArrayList<>();
                for (SummaryDetailRes summaryDetailRes : reportCollectMapper.listTheAggregation(condition, reportDate)) {
                    reportCollectList.add(
                            ReportCollect.builder()
                                    .dateCreated(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                                            .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))))
                                    .channelId(summaryDetailRes.getChannelId())
                                    .reportDate(summaryDetailRes.getReportDate())
                                    .alreadyShowSmt(summaryDetailRes.getAlreadyShowSmt())
                                    .alreadyClkSmt(summaryDetailRes.getAlreadyClkSmt())
                                    .alreadyExpenses(summaryDetailRes.getAlreadyExpenses())
                                    .awaitShowSmt(summaryDetailRes.getAwaitShowSmt())
                                    .awaitClkSmt(summaryDetailRes.getAwaitClkSmt())
                                    .awaitExpenses(summaryDetailRes.getAwaitExpenses())
                                    .settleWay(summaryDetailRes.getSettleWay())
                                    .isShow(1)
                                    .isAccount(3)
                                    .build()
                    );
                }
                reportCollectService.saveBatch(reportCollectList);
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.LIST_THE_AGGREGATION_DETAIL, e);
        }
    }

    /**
     * 导入 Detail 明细报表
     *
     * @param req importDetailReportData
     * @return void
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized List<String> importDetailReportData(DetailBatchImportReq req) {
        DetailReportUploadDataListener detailReportUploadDataListener = new DetailReportUploadDataListener();
        ExcelReader excelReader = null;
        try {
            excelReader = EasyExcel.read(req.getFile().getInputStream(), DetailReportUploadData.class, detailReportUploadDataListener).build();
            // 构建一个sheet 这里可以指定名字或者no
            ReadSheet readSheet = EasyExcel.readSheet(0).build();
            // 读取一个sheet
            excelReader.read(readSheet);
            return detailReportUploadDataListener.message;
        } catch (Exception e) {
            detailReportUploadDataListener.message.add(e.getMessage());
            throw new ServiceException(detailReportUploadDataListener.message.toString(), e);
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
    }

    /**
     * 对账状态
     *
     * @param isRightReq isRight
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized void isRight(List<IsRightReq> isRightReq) {
        try {
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            String setTime = LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS));

            for (IsRightReq ih : isRightReq) {
                if (reportDetailMapper.selectById(ih.getReportId()).getIsRight() != 0) {
                    ReportDetail reportDetail = ReportDetail.builder()
                            .reportId(ih.getReportId())
                            .isRight(ih.getState())
                            .setShowName(loginRes.getUser().getAccountName())
                            .setShowTime(setTime)
                            .mark(1)
                            .build();
                    if (reportDetailMapper.updateById(reportDetail) > 0) {

                        ReportCollect reportCollect = reportCollectMapper.selectOne(new QueryWrapper<ReportCollect>().eq("report_date", ih.getReportDate())
                                .eq("channel_id", ih.getChannelId()).eq("settle_way", ih.getSettleWay()).eq("is_show", 1));

                        SynchronizeCollectRes sc = reportCollectMapper.synchronizeCollectList(ih.getReportDate(), ih.getChannelId(), ih.getSettleWay());

                        if (Objects.nonNull(reportCollect)) {
                            String detailIds = null;
                            if (ih.getState() == 1) {
                                if (StringUtils.hasText(reportCollect.getDetailId())) {
                                    detailIds = reportCollect.getDetailId() + ih.getReportId() + ",";
                                } else {
                                    detailIds = ih.getReportId() + ",";
                                }
                            } else if (ih.getState() == 2) {
                                if (StringUtils.hasText(reportCollect.getDetailId())) {
                                    detailIds = reportCollect.getDetailId().replace(ih.getReportId() + ",", "");
                                }
                            }
                            reportCollectMapper.updateById(
                                    ReportCollect.builder()
                                            .reportId(reportCollect.getReportId())
                                            .detailId(detailIds != null ? detailIds : "")
                                            .alreadyShowSmt(sc.getAlreadyShowSmt())
                                            .alreadyClkSmt(sc.getAlreadyClkSmt())
                                            .alreadyExpenses(sc.getAlreadyExpenses())
                                            .awaitShowSmt(sc.getAwaitShowSmt())
                                            .awaitClkSmt(sc.getAwaitClkSmt())
                                            .awaitExpenses(sc.getAwaitExpenses())
                                            .setShowName(loginRes.getUser().getAccountName())
                                            .setShowTime(setTime)
                                            .build()
                            );
                        } else {
                            reportCollectMapper.insert(
                                    ReportCollect.builder()
                                            .dateCreated(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                                                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))))
                                            .detailId(ih.getReportId() + ",")
                                            .channelId(sc.getChannelId())
                                            .reportDate(sc.getReportDate())
                                            .alreadyShowSmt(sc.getAlreadyShowSmt())
                                            .alreadyClkSmt(sc.getAlreadyClkSmt())
                                            .alreadyExpenses(sc.getAlreadyExpenses())
                                            .awaitShowSmt(sc.getAwaitShowSmt())
                                            .awaitClkSmt(sc.getAwaitClkSmt())
                                            .awaitExpenses(sc.getAwaitExpenses())
                                            .settleWay(sc.getSettleWay())
                                            .isShow(1)
                                            .isAccount(3)
                                            .setShowName(loginRes.getUser().getAccountName())
                                            .setShowTime(setTime)
                                            .build()
                            );
                        }
                    }
                } else {
                    throw new ServiceException(SystemErrorEnum.IS_RIGHT);
                }
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.IS_RIGHT, e);
        }
    }

    /**
     * 给结算数据模块添加备注
     *
     * @param detailRemarkReq remark
     */
    @Override
    public void remark(DetailRemarkReq detailRemarkReq) {
        try {
            ReportDetail rd = ReportDetail.builder()
                    .reportId(detailRemarkReq.getReportId())
                    .remark(detailRemarkReq.getRemark())
                    .build();
            reportDetailMapper.updateById(rd);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.REMARK, e);
        }
    }

    /**
     * 扣量比例
     *
     * @param detailBuckleReq buckle
     */
    @Override
    public synchronized void buckle(DetailBuckleReq detailBuckleReq) {
        try {
            BigDecimal expensesExpected = new BigDecimal(detailBuckleReq.getExpensesSmt());
            expensesExpected = expensesExpected.multiply(new BigDecimal(10000000));

            ReportDetail rd = ReportDetail.builder()
                    .reportId(detailBuckleReq.getReportId())
                    .clkSmtExpected(detailBuckleReq.getClkSmt())
                    .showSmtExpected(detailBuckleReq.getShowSmt())
                    .expensesExpected(new BigInteger(expensesExpected.stripTrailingZeros().toPlainString()))
                    .remark(detailBuckleReq.getRemark())
                    .build();

            reportDetailMapper.updateById(rd);

//            isShow.coverData(detailBuckleReq.getReportDate()+"00" , detailBuckleReq.getChannelId());
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.BUCKLE, e);
        }
    }

    /**
     * 手动导入数据时 同时覆盖 Confluence表
     */
    @Override
    public synchronized void Synchronize(List<SynchronizeReq> synchronizeReqList) {
        try {
            for (SynchronizeReq sr : synchronizeReqList) {
                isShow.coverData(sr.getReportDate() + "00", sr.getChannelId());
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SYNCHRONIZE, e);
        }
    }
}
