package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.GetReportSecondhandReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetReportSecondhandRes;
import com.dezhong.adx.admin.dao.entity.*;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.report.ReportSecondhandService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.MorningTimerUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * 秒针过滤统计表(ReportSecondhand)表服务实现类
 *
 * @author Szl
 * @since 2022-08-11 16:42:52
 */
@Slf4j
@Service
public class ReportSecondhandServiceImpl extends ServiceImpl<ReportSecondhandMapper, ReportSecondhand> implements ReportSecondhandService {
    @Resource
    private StringRedisTemplate redis;
    @Resource
    private ReportSecondhandMapper reportSecondhandMapper;
    @Resource
    private UserChannelMapper userChannelMapper;
    @Resource
    private SlotDspMapper slotDspMapper;
    @Resource
    private ReportSecondhandService reportSecondhandService;
    @Resource
    private SlotInfoMapper slotInfoMapper;
    @Resource
    private UserDspMapper userDspMapper;
    @Resource
    private WebsiteMessageService websiteMessageService;


    @Override
    public Page<GetReportSecondhandRes> getReportSecondhand(GetReportSecondhandReq req) {
        try {
            if (ObjectUtil.isEmpty(req.getStartTime()) || ObjectUtil.isEmpty(req.getEndTime()) || ObjectUtil.isEmpty(req.getShowType())) {
                return null;
            }
            Page<GetReportSecondhandRes> page = req.getPage(new Page<>(), "number_filters");

            return page.setRecords(reportSecondhandMapper.getReportSecondhand(page, req));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_REPORT_SECONDHAND, e);
        }
    }

    @Override
    public void groupSecondhand(Integer time, Integer mark) {
        try {
            List<ReportSecondhand> reportSecondhandList = getBaseMapper().groupSecondhand(time, mark);
            LambdaUpdateWrapper<ReportSecondhand> lq = Wrappers.lambdaUpdate();
            remove(lq.eq(ReportSecondhand::getMark, mark).le(ReportSecondhand::getTimeHour, time));
//            for (ReportSecondhand reportSecondhand : reportSecondhandList){
//                reportSecondhand.setFilterPercentage(new DecimalFormat("##.0000%").format(reportSecondhand.getNumberFilters().doubleValue() / reportSecondhand.getReqTotal().doubleValue()).split("[%]")[0]);
//            }
            saveBatch(reportSecondhandList);

        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GROUP_SECONDHAND, e);
        }
    }


    public static void main(String[] args) {
        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD)));

//        System.out.println(new DecimalFormat("##.0000%").format(2234D / 4594D));

//        System.out.println(System.currentTimeMillis() / 1000);
//        System.out.println(System.currentTimeMillis());
//        System.out.println(String.valueOf(System.currentTimeMillis() / 1000));
//        System.out.println(LocalDateTimeUtil.offset(LocalDateTime.now(), -1, ChronoUnit.HOURS)
//                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN)));
    }

    @Override
    public void secondHandEntry() {
        try {
            Integer time = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN)));
            Map<Object, Object> shNoMap = redis.opsForHash().entries(RedisConstants.SECOND_HAND_RATIO_NO);
            Cursor<Map.Entry<Object, Object>> cursor = redis.opsForHash().scan(RedisConstants.SECOND_HAND_RATIO, ScanOptions.NONE);
            List<ReportSecondhand> secondhandList = new ArrayList<>();
            if (!CollectionUtil.isNotEmpty(cursor)){
                return;
            }
            while (cursor.hasNext()) {
                Map.Entry<Object, Object> entry = cursor.next();
                double d1 = Double.parseDouble(entry.getValue().toString());
                double d2 = Double.parseDouble(ObjectUtil.isNotNull(shNoMap.get(entry.getKey())) ? shNoMap.get(entry.getKey()).toString() : "0")
                        + Double.parseDouble(ObjectUtil.isNotNull(entry.getValue()) ? entry.getValue().toString() : "0");
                // 设置保留几位小数， “.”后面几个零就保留几位小数，这里设置保留四位小数
                DecimalFormat decimalFormat = new DecimalFormat("##.0000%");

                int interfaceTotal = 0;
                if (redis.opsForHash().get(RedisConstants.SECOND_HAND_INTERFACE_CALL_NUMBER, entry.getKey()) != null) {
                    interfaceTotal = Integer.parseInt(Objects.requireNonNull(redis.opsForHash().get(RedisConstants.SECOND_HAND_INTERFACE_CALL_NUMBER, entry.getKey())).toString());
                }

                secondhandList.add(ReportSecondhand.builder()
                        .timeHour(time)
                        .channelId(Integer.parseInt(entry.getKey().toString().split("[_]")[0]))
                        .slotId(Integer.parseInt(entry.getKey().toString().split("[_]")[1]))
                        .dspId(Integer.parseInt(entry.getKey().toString().split("[_]")[2]))
                        .dspSlotId(Integer.parseInt(entry.getKey().toString().split("[_]")[3]))
                        .numberFilters((int) d1)
                        .reqTotal((int) d2)
                        .interfaceTotal(interfaceTotal)
                        .filterPercentage(decimalFormat.format(d1 / d2).split("[%]")[0])
                        .mark(0)
                        .build());

                redis.opsForHash().delete(RedisConstants.SECOND_HAND_RATIO_NO, entry.getKey());
                redis.opsForHash().delete(RedisConstants.SECOND_HAND_RATIO, entry.getKey());
                redis.opsForHash().delete(RedisConstants.SECOND_HAND_INTERFACE_CALL_NUMBER, entry.getKey());
            }
            reportSecondhandService.saveBatch(secondhandList);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.SECOND_HANDENTRY, e);
        }
    }


    @Override
    public void secondHandWarning() {
        try {
            String text = "";
            for (ReportSecondhand reportSecondhand : reportSecondhandMapper.getAllSecondhandInfo(Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD))))) {
                String key = reportSecondhand.getChannelId() + "_" + reportSecondhand.getSlotId() + "_" + reportSecondhand.getDspId() + "_" + reportSecondhand.getDspSlotId();
                Object nub = redis.opsForHash().get(RedisConstants.SECOND_HAND_WARNING_REPEAT, key);
                if (ObjectUtil.isNotNull(nub) && nub != null) {
                    if (reportSecondhand.getFilterPercentage().equals(nub.toString())) {
                        continue;
                    }
                }
                redis.opsForHash().put(RedisConstants.SECOND_HAND_WARNING_REPEAT, key, reportSecondhand.getFilterPercentage());
                redis.expire(RedisConstants.SECOND_HAND_WARNING_REPEAT, MorningTimerUtil.getZeroPointS(), TimeUnit.SECONDS);
                if (Double.parseDouble(reportSecondhand.getFilterPercentage()) > 1.5D) {
                    text += "            <tr>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getChannelId() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            userChannelMapper.selectOne(new QueryWrapper<UserChannel>().eq("channel_id", reportSecondhand.getChannelId())).getChannelName() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getSlotId() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            slotInfoMapper.selectOne(new QueryWrapper<SlotInfo>().eq("slot_id", reportSecondhand.getSlotId())).getSlotName() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getDspId() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            userDspMapper.selectOne(new QueryWrapper<UserDsp>().eq("dsp_id", reportSecondhand.getDspId())).getDspName() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getDspSlotId() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            slotDspMapper.selectOne(new QueryWrapper<SlotDsp>().eq("dsp_slot_id", reportSecondhand.getDspSlotId())).getDspSlotName() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getReqTotal() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getNumberFilters() +
                            "                </td>\n" +
                            "                <td style=\"font-size: 12px; -webkit-font-smoothing: subpixel-antialiased;\">\n" +
                            reportSecondhand.getFilterPercentage() +
                            "%                </td>\n" +
                            "            </tr>";
                }
            }
            if (StringUtils.hasText(text)) {
                String sumText = "<div>\n" +
                        "    <div style=\"font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;; text-align: center;\"><font color=\"#ff0000\" size=\"6\"><b><i>秒针过滤比例预警</i></b></font></div>\n" +
                        "    <div style=\"font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;; text-align: center;\">\n" +
                        "        <font face=\"lucida Grande, Verdana\" style=\"line-height: 23.8px;\">\n" +
                        "            <br>\n" +
                        "        </font>\n" +
                        "    </div>" +
                        "    <table border=\"1\" cellpadding=\"10\" cellspacing=\"0\" align=\"center\" style=\"color: rgb(0, 0, 0); font-family: &quot;lucida Grande&quot;, Verdana, &quot;Microsoft YaHei&quot;; font-size: 14px; text-align: center;\">\n" +
                        "        <tbody>\n" +
                        "            <tr>\n" +
                        "                <th>\n" +
                        "                    渠道编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    渠道名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    渠道广告位编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    渠道广告位名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    预算编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    预算名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    预算广告位编号\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    预算广告位名称\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    总请求数\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    总过滤数\n" +
                        "                </th>\n" +
                        "                <th>\n" +
                        "                    过滤比例\n" +
                        "                </th>\n" +
                        "            </tr>" + text + "</tbody>\n" +
                        "    </table>\n" +
                        "</div>";
                websiteMessageService.sendEmail(sumText, 6);
            }
        } catch (Exception e) {
            log.info("过期邮件通知发送失败！");
            throw new ServiceException(SystemErrorEnum.SECOND_HAND_REMINDER, e);
        }
    }
}

