package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.report.FillTheStatisticalRes;
import com.dezhong.adx.admin.dao.entity.ReportMat;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.report.ReportMatService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import io.jsonwebtoken.lang.Strings;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * 后台报表信息(ReportMat)表服务实现类
 *
 * @author Szl
 * @since 2021-12-21 16:40:31
 */
@Service
@Slf4j
public class ReportMatServiceImpl extends ServiceImpl<ReportMatMapper, ReportMat> implements ReportMatService {
    @Resource
    private ReportMatMapper reportMatMapper;
    @Resource
    private WebsiteMessageService websiteMessageService;
    @Resource
    private SlotFlowMapper slotFlowMapper;
    @Resource
    private StringRedisTemplate redis;

    @Override
    public void countFillTheNotice() {
        try {
            String infoTextHTML = "    <meta charset=\"utf-8\">\n" +
                    "    <title>广告低填充率表</title>\n" +
                    "<div style=\"text-align: center;\"><b><i><font size=\"6\" color=\"#00ccff\">30天内无填充停放信息表</font></i></b></div><br />" +
                    "<table border=\"1\" cellpadding=\"10\" cellspacing=\"0\" align=\"center\" style=\"text-align: center;\">" +
                    "<tbody><tr>" +
                    "        <th>渠道编号</th>\n" +
                    "        <th>渠道名称</th>\n" +
                    "        <th>渠道广告编号</th>\n" +
                    "        <th>渠道广告名称</th>\n" +
                    "    </tr>";
            String testHTML = "";

            List<Integer> slotIdList = new ArrayList<>();

            for (FillTheStatisticalRes fillTheStatisticalRes : reportMatMapper.countFillTheNotice(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))), Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))), LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)))) {
                testHTML += "    <tr>\n" +
                        "        <td style=\"text-align: center;\">" + fillTheStatisticalRes.getChannelId() + "</td>\n" +
                        "        <td style=\"text-align: center;\">" + fillTheStatisticalRes.getChannelName() + "</td>\n" +
                        "        <td style=\"text-align: center;\">" + fillTheStatisticalRes.getSlotId() + "</td>\n" +
                        "        <td style=\"text-align: center;\">" + fillTheStatisticalRes.getSlotName() + "</td>\n" +
                        "    </tr>";
                slotIdList.add(fillTheStatisticalRes.getSlotId());
            }
            slotFlowMapper.updateFlowDeliveryStatus(slotIdList);
            log.info("无填充恢复Sql UPDATE UPDATE web_slot_flow SET delivery_status = 0 WHERE slot_id IN ({})", slotIdList);
            if (Strings.hasText(testHTML)) {
                infoTextHTML += testHTML + "</tbody></table>";
                websiteMessageService.sendEmail(infoTextHTML, 3);
//                System.out.println(infoTextHTML);
                redis.convertAndSend(RedisConstants.DATA_UPDATE, "监测无请求停放刷新！");
            }
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DURATION_OF_FLOW, e);
        }
    }


    public static void main(String[] args) {
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), -30, ChronoUnit.DAYS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), -30, ChronoUnit.DAYS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)));
//        System.out.println(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -30, ChronoUnit.DAYS)
//                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))));
//        System.out.println(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.DAYS)
//                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))));
//        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), -30, ChronoUnit.DAYS)
//                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN_SS)));
    }

//    @Override
//    public Integer getReportMatNumerical(Integer slotId, Integer dspSlotId) {
//        return reportMatMapper.sumMatShowNumber(slotId, dspSlotId);
//    }


    @Override
    public void downWarning(String today, String yesterday) {

        try {

            ReportMat reportMatToday = reportMatMapper.getReportOne(today);
            ReportMat reportMatYesterday = reportMatMapper.getReportOne(yesterday);

            if (reportMatToday == null || reportMatYesterday == null){
                return;
            }

            boolean flag = false;

            String message = "<h1 style=\"font-family:verdana\">时段数据下滑预警</h1>" + "<p style=\"font-family:arial;color:red;font-size:30px;text-align:center\">";

            double v = Double.parseDouble(reportMatYesterday.getUniShowSmt().toString());
            v = (reportMatYesterday.getUniShowSmt() - reportMatToday.getUniShowSmt()) / v;
            if (v > 0.5) {
                message += "有效展示量下降:"+ String.format("%.2f", v * 100) +"%<br/>";
                flag = true;
            }

            v = Double.parseDouble(reportMatYesterday.getUniClkSmt().toString());
            v = (reportMatYesterday.getUniClkSmt() - reportMatToday.getUniClkSmt()) / v;
            if (v > 0.5) {
                message += "有效点击量下降:"+ String.format("%.2f", v * 100) +"%<br/>";
                flag = true;
            }

            v = Double.parseDouble(reportMatYesterday.getReqSmt().toString());
            v = (reportMatYesterday.getReqSmt() - reportMatToday.getReqSmt()) / v;
            if (v > 0.5) {
                message += "请求量下降:"+ String.format("%.2f", v * 100) +"%<br/>";
                flag = true;
            }

            message += "</p>";
            if (flag){
                websiteMessageService.sendEmail(message, 5);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

