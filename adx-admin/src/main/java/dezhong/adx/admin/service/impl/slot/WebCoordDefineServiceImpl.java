package com.dezhong.adx.admin.service.impl.slot;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.LogErrAdWidthHighSlotTotal;
import com.dezhong.adx.admin.bean.MacroReplacementWarning;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCoordDefineListRes;
import com.dezhong.adx.admin.dao.entity.WebCoordDefine;
import com.dezhong.adx.admin.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.admin.dao.mapper.WebCoordDefineMapper;
import com.dezhong.adx.admin.service.helper.MailHelper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogErrAdWidthHighService;
import com.dezhong.adx.admin.service.wrapper.slot.WebCoordDefineService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.CSVUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author makejava
 * @since 2022-06-01 16:37:27
 */
@Service
public class WebCoordDefineServiceImpl extends ServiceImpl<WebCoordDefineMapper, WebCoordDefine> implements WebCoordDefineService {


    @Resource
    private MailHelper mailHelper;
    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotFlowMapper slotFlowMapper;
    @Resource
    private WebCoordDefineMapper webCoordDefineMapper;
    @Resource
    private LogErrAdWidthHighService logErrAdWidthHighService;

    @Override
    public Page<GetCoordDefineListRes> listPage(GetCoordDefineListReq req) {
        Page<GetCoordDefineListRes> page = req.getPage(new Page<>(), "uniClkSmt");
        List<GetCoordDefineListRes> getCoordDefineListRes = webCoordDefineMapper.listPage(page, req);
        return page.setRecords(getCoordDefineListRes);
    }

    @Override
    public void macroReplacementWarning() {

        String startTime = DateUtil.beginOfDay(new Date()).toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
        String endTime = DateUtil.date().toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
        List<MacroReplacementWarning> macroReplacementWarnings = webCoordDefineMapper.macroReplacementWarning(startTime, endTime);
        if (CollectionUtils.isEmpty(macroReplacementWarnings)) {
            return;
        }
        // 锁发送
        List<MacroReplacementWarning> warningData = macroReplacementWarnings.stream()
                .filter(item -> Boolean.FALSE.equals(redis.hasKey(RedisConstants.WARNING_MACRO + item.getSlotId())))
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(warningData)) {
            return;
        }
        warningData.forEach(item -> redis.opsForValue().set(RedisConstants.WARNING_MACRO + item.getSlotId(), "true", 1, TimeUnit.DAYS));
        // 邮件通知
        Map<String, Object> httpParam = new HashMap<>();
        httpParam.put("escalation", warningData);
        mailHelper.sendMailTemplate(httpParam, "macroWarning", "宏替换异常");
        // 暂停配置
        macroReplacementWarnings.forEach(item -> {
            slotFlowMapper.updateStopStatus("系统关闭（宏异常）", item.getDspSlotId(), item.getSlotId());
        });
        // 刷新投放数据
        redis.convertAndSend(RedisConstants.DATA_UPDATE, "宏替换异常");
    }


    @Override
    public GetClkCoordRes getClkCoord(GetClkCoordReq req) {
        GetClkCoordRes res = new GetClkCoordRes();
        List<GetClkCoordRes.ClkData> clkCoord = webCoordDefineMapper.getClkCoord(req);
        if (CollectionUtils.isEmpty(clkCoord)) {
            return res;
        }
        List<LogErrAdWidthHighSlotTotal> errAdWhById = logErrAdWidthHighService.getErrAdWhById(req);
        if (!CollectionUtils.isEmpty(errAdWhById)) {
            errAdWhById.forEach(item -> {
                if (item.getErrType() == 1) {
                    res.setErrorNotReplaced(item.getSlotTotal());
                } else if (item.getErrType() == 2) {
                    res.setErrorOutOfRange(item.getSlotTotal());
                } else if (item.getErrType() == 3) {
                    res.setErrorNonNumeric(item.getSlotTotal());
                } else if (item.getErrType() == 4) {
                    res.setErrorNonPlastic(item.getSlotTotal());
                }
            });
        }
        res.setData(clkCoord);
        return res;
    }

    @Override
    public String getClkCoordCsv(GetClkCoordReq req) {
        List<GetClkCoordCSVRes> data = webCoordDefineMapper.getClkCoordCsv(req);
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetClkCoordCSVRes.class);
    }

    @Override
    public void groupByHour(String groupTime, int mark) {
        List<WebCoordDefine> webCoordDefines = getBaseMapper().groupByHour(groupTime, mark);
        if (CollectionUtil.isNotEmpty(webCoordDefines)) {
            LambdaQueryWrapper<WebCoordDefine> lq = Wrappers.lambdaQuery();
            remove(lq.eq(WebCoordDefine::getMark, mark).le(WebCoordDefine::getTimeHour, groupTime));
            saveBatch(webCoordDefines);
        }
    }

    @Override
    public void downList(HttpServletResponse response, DownCoordDefineListReq req) {
        try {
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(GetCoordDefineListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();

            List<GetCoordDefineListRes> listRes = webCoordDefineMapper.downList(null, req);


//            Workbook workbook = writer.writeContext().writeWorkbookHolder().getWorkbook();
//            workbook.setForceFormulaRecalculation(true);
            writer.write(listRes, sheet);
            writer.finish();
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_LEDGER_LIST, e);
        }
    }


}

