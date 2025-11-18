package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.bean.ChannelReportUploadData;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetChannelReportTimePeriodReq;
import com.dezhong.adx.admin.controller.bean.req.report.ImportChannelReportDataReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import com.dezhong.adx.admin.dao.entity.SlotInfo;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.ChannelReportService;
import com.dezhong.adx.admin.service.wrapper.report.DauCheckService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.ChannelReportUploadDataListener;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.DateUtil;
import com.dezhong.adx.admin.util.QueryFilterUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author by cjf on 2021/04/19.
 */
@Slf4j
@Service
public class ChannelReportServiceImpl implements ChannelReportService {

    @Resource
    private ReportMatMapper reportMatMapper;

    @Resource
    private TokenService tokenService;

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private SlotInfoService slotInfoService;

    @Resource
    private DauCheckService dauCheckService;
    @Override
    public Page<GetChannelReportRes> getChannelReportList(GetChannelReportReq reportReq) {
        try {

            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())){
                throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST);
            }
            LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
            Page<GetChannelReportRes> page = reportReq.getPage(new Page<>(), "uniShowSmt");
            if (StringUtils.hasText(reportReq.getBudget())) {
                page.setRecords(reportMatMapper.getChannelReportBudgetList(page, reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime())));
            } else {
                page.setRecords(reportMatMapper.getChannelReportList(page, reportReq, loginUser.getUser().getAccountId(), QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime())));
            }
            return page;
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST, e);
        }
    }


    @Override
    public String downChannelReportList(GetChannelReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_CHANNEL_REPORT_LIST);
            }
            List<DownChannelReportRes> data;
            if (StringUtils.hasText(reportReq.getBudget())) {
                data = reportMatMapper.getDownChannelReportBudgetList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getDownChannelReportList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }


            if (CollectionUtils.isEmpty(data)) {
                return "";
            }
            return CSVUtil.generateCsvContent(data, DownChannelReportRes.class);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST, e);
        }
    }

    @Override
    public List<GetChannelDetailReportRes> getChannelDetailReportList(GetChannelReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_CHANNEL_REPORT_LIST);
            }

            if (StringUtils.hasText(reportReq.getBudget())) {
                return reportMatMapper.getChannelDetailReportBudgetList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                return reportMatMapper.getChannelDetailReportList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST, e);
        }
    }

    @Override
    public String downChannelDetailReportList(GetChannelReportReq req) {
        try {
            if (QueryFilterUtil.queryCrossYear(req.getStartTime(), req.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_CHANNEL_REPORT_LIST);
            }
            List<DownChannelDetailReportRes> data;
            if (StringUtils.hasText(req.getBudget())) {
                data = reportMatMapper.getDownChannelDetailReportBudgetList(req, QueryFilterUtil.queryThenYear(req.getStartTime(), req.getEndTime()));
            } else {
                data = reportMatMapper.getDownChannelDetailReportList(req, QueryFilterUtil.queryThenYear(req.getStartTime(), req.getEndTime()));
            }
            if (CollectionUtils.isEmpty(data)) {
                return "";
            }
            return CSVUtil.generateCsvContent(data, DownChannelDetailReportRes.class);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_CHANNEL_REPORT_LIST, e);
        }
    }

    @Override
    public DauInspectionRes dauInspect(DauInspectionReq req) {
        if (CollectionUtils.isEmpty(req.getSlotIdList())) {
            throw new ServiceException("广告位ID集合不能为空");
        }

        // 保存广告位集合。
        DauInspectionRes res = new DauInspectionRes();
        try {

            List<String> keys = new ArrayList<>();
            List<SlotDauNum> slotDauNumList = new ArrayList<>();

            List<Integer> slotList = req.getSlotIdList();
            LinkedList<String> dateTimeList = dauCheckService.dateTimeRange(req.getStartTime(), req.getEndTime());
            for (String date : dateTimeList) {
                for (Integer slotId : slotList) {
                    String k = RedisConstants.DAU_SLOT_TOTAL + slotId + "_" + date;
                    Long size = redis.opsForHyperLogLog().size(k);
                    if (size > 0L) {
                        keys.add(k);
                        slotDauNumList.add(new SlotDauNum().setSlotId(slotId).setDauNum(size));
                    }
                }
            }

            // 获取广告位信息集合。
            Map<Integer, String> slotNameMap = slotInfoService.list(new QueryWrapper<SlotInfo>()
                            .lambda().in(SlotInfo::getSlotId, req.getSlotIdList())).stream()
                    .collect(Collectors.toMap(SlotInfo::getSlotId, SlotInfo::getSlotName));

            List<SlotDauNum> slotDauNumResultList = new ArrayList<>();
            // 将同一个广告位的信息合并到一起。
            if (!CollectionUtils.isEmpty(slotDauNumList)) {
                Map<Integer, List<SlotDauNum>> slotDauNumMap = slotDauNumList.stream().collect(Collectors.groupingBy(SlotDauNum::getSlotId));
                slotDauNumMap.forEach((k, v) -> {
                    long sum = v.stream().mapToLong(SlotDauNum::getDauNum).sum();
                    SlotDauNum slotDauNum = v.get(0);
                    slotDauNum.setDauNum(sum);
                    slotDauNum.setSlotName(slotNameMap.get(k));
                    slotDauNumResultList.add(slotDauNum);
                });
            }

            Long unionNum = 0L;
            if (!CollectionUtils.isEmpty(keys)) {
                String[] keyArr = new String[keys.size()];
                unionNum = redis.opsForHyperLogLog().union(RedisConstants.DAU_SLOT_MEGER, keys.toArray(keyArr));
                redis.opsForHyperLogLog().delete(RedisConstants.DAU_SLOT_MEGER);
            }

            res.setSumDauNum(unionNum);
            res.setSlotDauNumList(slotDauNumResultList);

        } catch (Exception e) {
            log.error("dauInspect error:{}", e.getMessage(), e);
        }
        return res;
    }


    @Override
    public GetChannelDashboardRes getChannelDashboard() {
        Map<String, BigDecimal> dateMap = new HashMap<>();
        BigDecimal totalIncome;
        BigDecimal yesterIncome = new BigDecimal("0");
        BigDecimal weeklyIncome = new BigDecimal("0");
        BigDecimal monthlyIncome = new BigDecimal("0");
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        String endTime = DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
        String startTime = DateUtil.offsetDay(new Date(), -30).toString(DatePattern.PURE_DATE_PATTERN);
        List<GetChannelDashboardDetailRes> data = reportMatMapper.getChannelDashboard(loginRes.getAccountTypeId(), startTime, endTime);

        if (CollectionUtil.isNotEmpty(data)) {
            data.forEach(item -> dateMap.put(item.getTime(), item.getCopy()));
        }
        for (int day = 0; day < 30; day++) {
            String time = DateUtil.offsetDay(new Date(), -day).toString(DatePattern.PURE_DATE_PATTERN);
            if (day == 1) {
                yesterIncome = dateMap.getOrDefault(time, new BigDecimal("0"));
            }
            if (day <= 6) {
                weeklyIncome = weeklyIncome.add(dateMap.getOrDefault(time, new BigDecimal("0")));
            }
            if (!dateMap.containsKey(time)) {
                data.add(GetChannelDashboardDetailRes.builder().time(time).income(new BigDecimal("0")).build());
            }
            monthlyIncome = monthlyIncome.add(dateMap.getOrDefault(time, new BigDecimal("0")));
        }
        totalIncome = reportMatMapper.getChannelTotalIncome(loginRes.getAccountTypeId());
        return GetChannelDashboardRes.builder()
                .yesterIncome(yesterIncome)
                .weeklyIncome(weeklyIncome)
                .monthlyIncome(monthlyIncome)
                .totalIncome(totalIncome)
                .detail(data)
                .build();
    }

    @Override
    public GetAdminMatDashboardRes getAdminMatDashboard() {
        Map<String, BigDecimal> dateMap = new HashMap<>();
        BigDecimal totalIncome;
        BigDecimal yesterIncome = new BigDecimal("0");
        BigDecimal weeklyIncome = new BigDecimal("0");
        BigDecimal monthlyIncome = new BigDecimal("0");

        List<GetAdminMatDashboardDetailRes> data = JSON.parseArray(redis.opsForValue().get("home:data:AdminMatDashboard"), GetAdminMatDashboardDetailRes.class);

        if (CollectionUtil.isNotEmpty(data)) {
            data.forEach(item -> dateMap.put(item.getTime(), item.getCopy()));
        }
        for (int day = 0; day < 30; day++) {
            String time = DateUtil.offsetDay(new Date(), -day).toString(DatePattern.PURE_DATE_PATTERN);
            if (day == 1) {
                yesterIncome = dateMap.getOrDefault(time, new BigDecimal("0"));
            }
            if (day <= 6) {
                weeklyIncome = weeklyIncome.add(dateMap.getOrDefault(time, new BigDecimal("0")));
            }
            if (!dateMap.containsKey(time)) {
                data.add(GetAdminMatDashboardDetailRes.builder().time(time).income(new BigDecimal("0")).build());
            }
            monthlyIncome = monthlyIncome.add(dateMap.getOrDefault(time, new BigDecimal("0")));
        }
        totalIncome = new BigDecimal(Objects.requireNonNull(redis.opsForValue().get("home:data:AdminMatTotalIncome")));
        return GetAdminMatDashboardRes.builder()
                .yesterIncome(yesterIncome)
                .weeklyIncome(weeklyIncome)
                .monthlyIncome(monthlyIncome)
                .totalIncome(totalIncome)
                .detail(data)
                .build();
    }

    @Override
    public Page<BaseChannelReportRes> getChannelReportTimePeriod(GetChannelReportTimePeriodReq req) {
        Page<BaseChannelReportRes> page = req.getPage(new Page<>(), "reportTime");
        page.setRecords(reportMatMapper.getChannelReportTimePeriod(page, req, tokenService.getAccountTypeId()));
        return page;
    }

    @Override
    public String downChannelReportTimePeriod(GetChannelReportTimePeriodReq req) {
        List<BaseChannelReportRes> data = reportMatMapper.getChannelReportTimePeriod(null, req, tokenService.getAccountTypeId());
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, BaseChannelReportRes.class);
    }

    @Override
    public List<String> importChannelReportData(ImportChannelReportDataReq req) {
        ChannelReportUploadDataListener channelReportUploadDataListener = new ChannelReportUploadDataListener();
        ExcelReader excelReader = null;
        try {
            excelReader = EasyExcel.read(req.getFile().getInputStream(), ChannelReportUploadData.class, channelReportUploadDataListener).build();
            // 构建一个sheet 这里可以指定名字或者no
            ReadSheet readSheet = EasyExcel.readSheet(0).build();
            // 读取一个sheet
            excelReader.read(readSheet);
            return channelReportUploadDataListener.message;
        } catch (Exception e) {
            channelReportUploadDataListener.message.add(e.getMessage());
            throw new ServiceException(channelReportUploadDataListener.message.toString(), e);
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
    }
}
