package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.*;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import com.dezhong.adx.admin.dao.entity.ReportCollect;
import com.dezhong.adx.admin.dao.entity.SubjectInfo;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.dao.mapper.ReportCollectMapper;
import com.dezhong.adx.admin.dao.mapper.ReportDetailMapper;
import com.dezhong.adx.admin.dao.mapper.SubjectInfoMapper;
import com.dezhong.adx.admin.dao.mapper.UserChannelMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ReportCollectService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.AmountToUppercaseUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

/**
 * (ReportCollect)表服务实现类
 *
 * @author Szl
 * @since 2022-03-17 11:53:04
 */
@Service
public class ReportCollectServiceImpl extends ServiceImpl<ReportCollectMapper, ReportCollect> implements ReportCollectService {
    @Resource
    private ReportCollectMapper reportCollectMapper;

    @Resource
    private TokenService tokenService;

    @Resource
    private UserChannelMapper userChannelMapper;

    @Resource
    private ReportDetailMapper reportDetailMapper;

    @Resource
    private SubjectInfoMapper subjectInfoMapper;

    //得到阿里的OSS文件流
    @Value("https://shidaiads.oss-cn-beijing.aliyuncs.com/templateFile/reconciliationTable.xlsx")
    private org.springframework.core.io.Resource reconciliationTableSd;

    @Override
    public void downDetailReport(HttpServletResponse response, Integer reportId) {
        try {
            ReportCollect reportCollect = reportCollectMapper.selectById(reportId);
            if (Objects.nonNull(reportCollect)) {

                //创建Excel表格样式  http://localhost:8099/reportCollect/detail/collect/list/xlsx?reportId=105
                ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
                WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownDetailListRes.class)
                        .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                        .build();    //设置一个拦截器给表格设置样式

                DownDetailDataReq downDetailDataReq = new DownDetailDataReq();
                downDetailDataReq.setReportId(reportCollect.getDetailId().substring(0, reportCollect.getDetailId().length() - 1));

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
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_REPORT, e);
        }
    }

    @Override
    public void addBillFile(AddBillUrlReq req) {
        try {
            reportCollectMapper.updateById(
                    ReportCollect.builder()
                            .reportId(req.getReportId())
                            .ticketUrl(req.getFileUrl())
                            .build()
            );
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.ADD_BILL_FILE, e);
        }
    }

    /**
     * 获取某月的最后一天
     */
    public static String getLastDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        //设置年份
        cal.set(Calendar.YEAR, year);
        //设置月份
        cal.set(Calendar.MONTH, month - 1);
        //获取某月最大天数
        int lastDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        //设置日历中月份的最大天数
        cal.set(Calendar.DAY_OF_MONTH, lastDay);
        //格式化日期
        SimpleDateFormat sdf = new SimpleDateFormat("dd");

        return sdf.format(cal.getTime());
    }

    @Override
    public void downMediaReportCollectList(HttpServletResponse response, DownMediaReportCollectListReq downDetailDataReq) {
        try {
            org.springframework.core.io.Resource reconciliationTable = reconciliationTableSd;
            Integer channelId;
            if (downDetailDataReq.getChannelId() != null && downDetailDataReq.getChannelId() != 0) {
                channelId = downDetailDataReq.getChannelId();
            } else {
                channelId = tokenService.getAccountTypeId();
            }

            //使用response.getOutputStream()下载,并使用项目下的模板填充  http://localhost:8077/reportCollect/media/collect/list/xlsx?endTime=202202&startTime=202202&pageNum=1&pageSize100
            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream()).withTemplate(reconciliationTable.getInputStream()).build();
            WriteSheet writeSheet = EasyExcel.writerSheet().build();
            if (!ObjectUtil.isNotNull(channelId)) {
                channelId = downDetailDataReq.getChannelId();
            }
            UserChannel userChannel = userChannelMapper.selectById(channelId);
            if (ObjectUtil.isNull(userChannel)) {
                return;
            }
            ReportCollect reportCollect = reportCollectMapper.selectById(downDetailDataReq.getReportId());

            String billingType = null;
            if (StringUtils.hasText(reportCollect.getSettleWay().toString())) {
                if (reportCollect.getSettleWay() == 1) {
                    billingType = "CPM";
                } else if (reportCollect.getSettleWay() == 2) {
                    billingType = "CPD";
                } else {
                    billingType = "CPA";
                }
            }

            String year = reportCollect.getReportDate().toString().substring(0, 4);

            String month = reportCollect.getReportDate().toString().substring(4, 6);

            SubjectInfo subjectInfo = subjectInfoMapper.selectById(userChannel.getSubjectId());
            SubjectInfo channelSubject = subjectInfoMapper.selectById(userChannel.getChannelSubject());
            excelWriter.fill(ReconciliationFillingRes.builder()
                    .title(subjectInfo.getSubjectName())
                    .date(year + "年" + month + "月 - " + billingType + " - ")
                    .companyName(channelSubject.getUnitName())
                    .year(year)
                    .month(month)
                    .startTime(year + "-" + month + "-01")
                    .endTime(year + "-" + month + "-" + getLastDayOfMonth(Integer.parseInt(year), Integer.parseInt(month)))
                    .type(billingType)
                    .amount(new BigDecimal(reportCollect.getAlreadyExpenses()).divide(new BigDecimal("10000000"), 2, RoundingMode.DOWN))
                    .remark(reportCollect.getRemark())
                    .sum(new BigDecimal(reportCollect.getAlreadyExpenses()).divide(new BigDecimal("10000000"), 2, RoundingMode.DOWN))
                    .amountCapital(AmountToUppercaseUtil.change(new BigDecimal(reportCollect.getAlreadyExpenses()).divide(new BigDecimal("10000000"), 2, RoundingMode.DOWN).doubleValue()))
                    .bankName(userChannel.getBankName() != null ? userChannel.getBankName() : "")
                    .bank(channelSubject.getUnitAccountName())
                    .bankAccount(channelSubject.getUnitBankAccount())
                    .recipient(subjectInfo.getRecipient())
                    .phoneNumber(subjectInfo.getPhoneNumber())
                    .shippingAddress(subjectInfo.getShippingAddress())
                    .billingItems(channelSubject.getBillingItems())
                    .unitName(subjectInfo.getUnitName())
                    .identifier(subjectInfo.getIdentifier())
                    .registeredAddressPhone(subjectInfo.getRegisteredAddressPhone())
                    .unitAccountName(subjectInfo.getUnitAccountName())
                    .unitBankAccount(subjectInfo.getUnitBankAccount())
                    .build(), writeSheet);
            //关闭流
            excelWriter.finish();
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_REPORT_COLLECT_LIST, e);
        }
    }

    @Override
    public GetMediaReportCollectRes getMediaReportCollectList(GetMediaReportCollectListReq req) {
        try {
            //开始时间与结束时间不能为空！
            if (!StringUtils.hasText(req.getStartTime()) && !StringUtils.hasText(req.getEndTime())) {
                return null;
            }

            Page<GetMediaReportCollectListRes> page = req.getPage(new Page<>(), "report_id");

            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            //根据对应账号查询对应账号的信息
            List<GetMediaReportCollectListRes> listRes;
            if (loginRes.getUser().getAccountType() == 0) {
                listRes = reportCollectMapper.getMediaReportCollectList(page, req, null);
            } else {
                listRes = reportCollectMapper.getMediaReportCollectList(page, req, tokenService.getAccountTypeId());
            }

            boolean isComplete = true;

            for (GetMediaReportCollectListRes grcl : listRes) {
                if (grcl.getAlreadyExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    grcl.setAlreadyExpenses(new BigDecimal(String.valueOf(grcl.getAlreadyExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAlreadyExpenses(new BigDecimal("0.00"));
                }

                if (grcl.getAwaitExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    isComplete = false;
                    grcl.setAwaitExpenses(new BigDecimal(String.valueOf(grcl.getAwaitExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAwaitExpenses(new BigDecimal("0.00"));
                }

                if ("1".equals(grcl.getSettleWay())) {
                    grcl.setSettleWay("CPM");
                } else if ("2".equals(grcl.getSettleWay())) {
                    grcl.setSettleWay("CPD");
                } else {
                    grcl.setSettleWay("CPA");
                }

                if (StringUtils.hasText(grcl.getTicketUrl())) {
                    List<String> urls = new ArrayList<>();
                    for (String url : grcl.getTicketUrl().split("[,，]")) {
                        if (StringUtils.hasText(url)) {
                            urls.add(url);
                        }
                    }
                    grcl.setTicketUrls(urls);
                }
            }

            GetMediaReportCollectRes getMediaReportCollectRes = new GetMediaReportCollectRes();
            getMediaReportCollectRes.setGetMediaReportCollectListRes(page.setRecords(listRes));
            long total = getMediaReportCollectRes.getGetMediaReportCollectListRes().getTotal();
            getMediaReportCollectRes.setTotal(total);

            // 是否结算完成。
            getMediaReportCollectRes.setIsComplete(isComplete);


            return getMediaReportCollectRes;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_MEDIA_REPORT_COLLECT_LIST, e);
        }
    }

    @Override
    public void downReportCollectList(HttpServletResponse response, DownReportCollectListReq downReportCollectListReq) {
        try {
            //创建Excel表格样式  http://localhost:8077/reportCollect/collect/list/xlsx?startTime=202202&endTime=202202&pageNum=1&pageSize=100
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownReportCollectListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式


            List<DownReportCollectListRes> listRes = reportCollectMapper.downReportCollectList(downReportCollectListReq);
            for (DownReportCollectListRes grcl : listRes) {
                if (grcl.getAlreadyExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    grcl.setAlreadyExpenses(new BigDecimal(String.valueOf(grcl.getAlreadyExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAlreadyExpenses(new BigDecimal("0.00"));
                }

                if (grcl.getAwaitExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    grcl.setAwaitExpenses(new BigDecimal(String.valueOf(grcl.getAwaitExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAwaitExpenses(new BigDecimal("0.00"));
                }

                if ("1".equals(grcl.getSettleWay())) {
                    grcl.setSettleWay("CPM");
                } else if ("2".equals(grcl.getSettleWay())) {
                    grcl.setSettleWay("CPD");
                } else {
                    grcl.setSettleWay("CPA");
                }

                if ("0".equals(grcl.getIsShow())) {
                    grcl.setIsShow("已展示");
                } else {
                    grcl.setIsShow("未展示");
                }

                if ("0".equals(grcl.getIsAccount())) {
                    grcl.setIsAccount("已付款");
                } else if ("1".equals(grcl.getIsAccount())) {
                    grcl.setIsAccount("不通过");
                } else if ("2".equals(grcl.getIsAccount())) {
                    grcl.setIsAccount("待审核");
                } else if ("3".equals(grcl.getIsAccount())) {
                    grcl.setIsAccount("待提现");
                }
            }

            //写入数据
            writer.write(listRes, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_REPORT_COLLECT_LIST, e);
        }
    }

    @Override
    public Page<GetReportCollectListRes> getReportCollectList(GetReportCollectListReq req) {
        try {
            Page<GetReportCollectListRes> page = req.getPage(new Page<>(), "date_created");
            List<GetReportCollectListRes> listRes = reportCollectMapper.getReportCollectList(page, req);
            for (GetReportCollectListRes grcl : listRes) {
                if (grcl.getAlreadyExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    grcl.setAlreadyExpenses(new BigDecimal(String.valueOf(grcl.getAlreadyExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAlreadyExpenses(new BigDecimal("0.00"));
                }

                if (grcl.getAwaitExpenses().compareTo(BigDecimal.ZERO) > 0) {
                    grcl.setAwaitExpenses(new BigDecimal(String.valueOf(grcl.getAwaitExpenses())).divide(new BigDecimal(10000000), 2, RoundingMode.DOWN));
                } else {
                    grcl.setAwaitExpenses(new BigDecimal("0.00"));
                }

                if (StringUtils.hasText(grcl.getTicketUrl())) {
                    List<String> urls = new ArrayList<>();
                    for (String url : grcl.getTicketUrl().split("[,，]")) {
                        if (StringUtils.hasText(url)) {
                            urls.add(url);
                        }
                    }
                    grcl.setTicketUrls(urls);
                }
            }

            return page.setRecords(listRes);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_CONFLUENCE_LIST, e);
        }
    }

    @Override
    public void updateModifyTheDisplay(UpdateModifyTheDisplayReq req) {
        try {
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            reportCollectMapper.updateById(
                    ReportCollect.builder()
                            .reportId(req.getReportId())
                            .isShow(req.getIsShow())
                            .setShowName(loginRes.getUser().getAccountName())
                            .setShowTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)))
                            .build()
            );

            ReportCollect reportCollect = reportCollectMapper.selectById(req.getReportId());
            if (StringUtils.hasText(reportCollect.getDetailId())) {
                if (req.getIsShow() == 0) {
                    reportDetailMapper.updateIsRight(0, reportCollect.getDetailId().substring(0, reportCollect.getDetailId().length() - 1));
                } else if (req.getIsShow() == 1) {
                    reportDetailMapper.updateIsRight(1, reportCollect.getDetailId().substring(0, reportCollect.getDetailId().length() - 1));
                }
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.UPDATE_MODIFY_THE_DISPLAY, e);
        }
    }

    @Override
    public void modifyTheReconciliation(ModifyTheReconciliationReq req) {
        try {
            LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
            ReportCollect reportCollect = ReportCollect.builder()
                    .reportId(req.getReportId())
                    .isAccount(req.getIsAccount())
                    .remark(req.getRemark())
                    .build();
            if (loginRes.getAccountTypeId() == 0) {
                reportCollect.setSetShowName(loginRes.getUser().getAccountName());
                reportCollect.setSetShowTime(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.MONTHS)
                        .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)));
            }
            reportCollectMapper.updateById(reportCollect);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.UPDATE_MODIFY_THE_DISPLAY, e);
        }
    }

    @Override
    public void modifyRemark(ModifyRemarkReq req) {
        try {
            reportCollectMapper.updateById(
                    ReportCollect.builder()
                            .reportId(req.getReportId())
                            .remark(req.getRemark())
                            .build()
            );
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.MODIFY_REMARK, e);
        }
    }

    @Override
    public void modifyUpdateImageUrl(UpdateModifyImageUrlReq req) {
        try {
            reportCollectMapper.updateById(
                    ReportCollect.builder()
                            .reportId(req.getReportId())
                            .ticketUrl(req.getImageUrls())
                            .build()
            );
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.MODIFY_UPDATE_IMAGE_URL, e);
        }
    }

    @Override
    public void modifyUpdateOdd(UpdateModifyOddReq req) {
        try {
            reportCollectMapper.updateById(
                    ReportCollect.builder()
                            .reportId(req.getReportId())
                            .odd(req.getOdd())
                            .build()
            );
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.MODIFY_UPDATE_ODD, e);
        }
    }
}

