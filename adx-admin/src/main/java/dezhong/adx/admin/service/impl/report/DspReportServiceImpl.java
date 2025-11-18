package com.dezhong.adx.admin.service.impl.report;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.DauInspectionReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetDspReportReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.report.*;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.report.DauCheckService;
import com.dezhong.adx.admin.service.wrapper.report.DspReportService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotDspService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.QueryFilterUtil;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author by cjf on 2021/09/01.
 */
@Slf4j
@Service
public class DspReportServiceImpl implements DspReportService {

    @Resource
    private ReportMatMapper reportMatMapper;
    @Resource
    private TokenService tokenService;

    @Resource
    private StringRedisTemplate redis;


    @Resource
    private SlotDspService slotDspService;

    @Resource
    private DauCheckService dauCheckService;

    @Override
    public Page<GetDspReportRes> getDspReportList(GetDspReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.GET_DSP_REPORT_LIST);
            }
            LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
            Page<GetDspReportRes> page = reportReq.getPage(new Page<>(), "uniShowSmt");
            if (StringUtils.hasText(reportReq.getBudget()) && (reportReq.getIsDay() != null && reportReq.getIsDay() == 1 || reportReq.getIsHour() != null && reportReq.getIsHour() == 1)) {
                page.setRecords(reportMatMapper.getDspReportBudgetList(page, reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime())));
            } else {
                page.setRecords(reportMatMapper.getDspReportList(page, reportReq,loginUser.getUser().getAccountId(), QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime())));
            }
            return page;
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_DSP_REPORT_LIST, e);
        }
    }

    @Override
    public String downDspReportList(GetDspReportReq reportReq) {
        try {
            if (QueryFilterUtil.queryCrossYear(reportReq.getStartTime(), reportReq.getEndTime())) {
                throw new ServiceException(SystemErrorEnum.DOWN_DSP_REPORT_LIST);
            }
            //        if (StringUtils.hasText(reportReq.getDspSlotIdList())){
//            String [] dspSlotIdArray = reportReq.getDspSlotIdList().split("[,，]");
//            List<Integer> dspSlotIds = new ArrayList<>();
//            for (String dspSlotId : dspSlotIdArray){
//                dspSlotIds.add(Integer.parseInt(dspSlotId));
//            }
//            reportReq.setDspSlotIds(dspSlotIds);
//        }

            List<DownDspReportRes> data;
            if (StringUtils.hasText(reportReq.getBudget()) && (reportReq.getIsDay() != null || reportReq.getIsHour() != null)) {
                data = reportMatMapper.getDownDspReportBudgetList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getDownDspReportList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
            if (CollectionUtils.isEmpty(data)) {
                return "";
            }
            return CSVUtil.generateCsvContent(data, DownDspReportRes.class);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_DSP_REPORT_LIST, e);
        }
    }

    @Override
    public void downDspReportListInfo(HttpServletResponse response, GetDspReportReq reportReq) {
        try {

            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownDspReportRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<DownDspReportRes> data;
            if (StringUtils.hasText(reportReq.getBudget()) && (reportReq.getIsDay() != null || reportReq.getIsHour() != null)) {
                data = reportMatMapper.getDownDspReportBudgetList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getDownDspReportList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
            //写入数据
            writer.write(data, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_DSP_REPORT, e);
        }
    }

    @Override
    public void downDspReportListInfo2(HttpServletResponse response, GetDspReportReq reportReq) {
        try {
//            if (StringUtils.hasText(reportReq.getDspSlotIdList())){
//                String [] dspSlotIdArray = reportReq.getDspSlotIdList().split("[,，]");
//                List<Integer> dspSlotIds = new ArrayList<>();
//                for (String dspSlotId : dspSlotIdArray){
//                    dspSlotIds.add(Integer.parseInt(dspSlotId));
//                }
//                reportReq.setDspSlotIds(dspSlotIds);
//            }

            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownDspReportRes2.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<DownDspReportRes> data;
            List<DownDspReportRes2> data2 = new ArrayList<>();
            if (StringUtils.hasText(reportReq.getBudget()) && (reportReq.getIsDay() != null || reportReq.getIsHour() != null)) {
                data = reportMatMapper.getDownDspReportBudgetList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            } else {
                data = reportMatMapper.getDownDspReportList(reportReq, QueryFilterUtil.queryThenYear(reportReq.getStartTime(), reportReq.getEndTime()));
            }
            if(!CollectionUtils.isEmpty(data)){
                data2 = JSON.parseArray(JSON.toJSONString(data),DownDspReportRes2.class);
            }
            //写入数据
            writer.write(data2, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_DSP_REPORT, e);
        }
    }

    @Override
    public DauInspectionRes dauInspect(DauInspectionReq req) {
        if (CollectionUtils.isEmpty(req.getSlotIdList())) {
            throw new ServiceException("广告位ID集合不能为空");
        }

        // 计算开始时间到结束时间范围列表
        LinkedList<String> dateTimeList = dauCheckService.dateTimeRange(req.getStartTime(), req.getEndTime());

        // 保存广告位集合。
        List<SlotDauNum> slotDauNumList = new ArrayList<>();
        List<String> keys = new ArrayList<>();

        for(String date:dateTimeList){
            for (Integer slotId : req.getSlotIdList()) {
                String k = RedisConstants.DAU_DSP_SLOT_TOTAL + slotId + "_" + date;
                Long size = redis.opsForHyperLogLog().size(k);
                if(size > 0L){
                    keys.add(k);
                    slotDauNumList.add(new SlotDauNum().setSlotId(slotId).setDauNum(size));
                }
            }
        }

        // 获取广告位信息集合。
        Map<Integer, String> slotNameMap = slotDspService.list(new QueryWrapper<SlotDsp>()
                .lambda().in(SlotDsp::getDspSlotId,req.getSlotIdList())).stream()
                .collect(Collectors.toMap(SlotDsp::getDspSlotId,SlotDsp::getDspSlotName));

        // 将同一个广告位的信息合并到一起。
        List<SlotDauNum> slotDauNumResultList = new ArrayList<>();
        if(!CollectionUtils.isEmpty(slotDauNumList)){
            Map<Integer, List<SlotDauNum>>  slotDauNumMap = slotDauNumList.stream().collect(Collectors.groupingBy(SlotDauNum::getSlotId));
            slotDauNumMap.forEach((k,v)->{
                long sum = v.stream().mapToLong(SlotDauNum::getDauNum).sum();
                SlotDauNum slotDauNum = v.get(0);
                slotDauNum.setDauNum(sum);
                slotDauNum.setSlotName(slotNameMap.get(k));
                slotDauNumResultList.add(slotDauNum);
            });
        }

        Long unionNum = 0L;
        if(!CollectionUtils.isEmpty(keys)){
            String[] keyArr = new String[keys.size()];
            unionNum = redis.opsForHyperLogLog().union(RedisConstants.DAU_DSP_SLOT_MEGER,keys.toArray(keyArr));
            redis.opsForHyperLogLog().delete(RedisConstants.DAU_DSP_SLOT_MEGER);

        }

        DauInspectionRes res = new DauInspectionRes();
        res.setSumDauNum(unionNum);
        res.setSlotDauNumList(slotDauNumResultList);
        return res;
    }
}
