package com.dezhong.adx.admin.service.helper;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.dezhong.adx.admin.bean.AbnormalData;
import com.dezhong.adx.admin.bean.UaWarningInfo;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.service.wrapper.ErrWarningInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.annotation.Resource;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author by cjf on 2021/12/10.
 */
@Slf4j
@Component
public class AbnormalDataHelper {
    @Value("${spring.mail.username}")
    private String sender;
    @Resource
    private ReportMatMapper reportMatMapper;
    @Resource
    private JavaMailSender mailSender;
    @Resource
    private TemplateEngine templateEngine;
    @Resource
    private StringRedisTemplate redis;
    @Resource
    private ErrWarningInfoService errWarningInfoService;


    public void statisticalAbnormalData() throws MessagingException {
        reportMatMapper.deleteBidLog();
        String yesterday = DateUtil.yesterday().toString(DatePattern.NORM_DATE_PATTERN);
        for (int i = 0; i < 24; i++) {
            String time = DateUtil.offsetHour(DateUtil.parseDate(yesterday), i).toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
            reportMatMapper.copyBidLog(time, 1);
            reportMatMapper.copyBidLog(time, 2);
        }
        Map<String, Object> httpParam = new HashMap<>();
        List<AbnormalData> escalationOrder = reportMatMapper.abnormalEscalationOrder(yesterday);
        if (CollectionUtil.isNotEmpty(escalationOrder)) {
            httpParam.put("escalation", escalationOrder);
        }
        List<AbnormalData> timeInterval = new ArrayList<>();
        List<AbnormalData> splashscreen = reportMatMapper.abnormalTimeInterval(2, 6);
        List<AbnormalData> other = reportMatMapper.abnormalTimeInterval(null, 15);
        if (CollectionUtil.isNotEmpty(splashscreen)) {
            timeInterval.addAll(splashscreen);
        }
        if (CollectionUtil.isNotEmpty(other)) {
            timeInterval.addAll(other);
        }
        if (CollectionUtil.isNotEmpty(timeInterval)) {
            httpParam.put("timeInterval", timeInterval);
        }

        // 发送邮件
        if (CollectionUtil.isEmpty(httpParam)) {
            return;
        }
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        String mailbox = redis.opsForValue().get(RedisConstants.CPM_MAILBOX);
        MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);
        message.setFrom(sender);
        message.setTo(mailbox.split(","));
        message.setSubject(" CPM 异常数据统计 " + yesterday);
        Context context = new Context();
        context.setVariables(httpParam);
        String text = templateEngine.process("cpmWarning", context);
        message.setText(text, true);
        mailSender.send(mimeMessage);
    }

    public void statisticalAbnormalUaData() throws MessagingException {
        String startTime = DateUtil.beginOfDay(new Date()).toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
        String endTime = DateUtil.date().toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
        List<UaWarningInfo> uaWarningInfos = errWarningInfoService.statisticalAbnormalUaData(startTime, endTime);
        if (CollectionUtils.isEmpty(uaWarningInfos)) {
            return;
        }
        List<UaWarningInfo> warningData = uaWarningInfos.stream().filter(item -> Boolean.FALSE.equals(redis.hasKey(RedisConstants.WARNING_UA + item.getSlotId()))).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(warningData)) {
            return;
        }
        warningData.forEach(item -> redis.opsForValue().set(RedisConstants.WARNING_UA + item.getSlotId(), "true", 1, TimeUnit.DAYS));
        Map<String, Object> httpParam = new HashMap<>();
        httpParam.put("escalation", warningData);
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        String mailbox = redis.opsForValue().get(RedisConstants.CPM_MAILBOX);
        MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);
        message.setFrom(sender);
        message.setTo(mailbox.split(","));
        message.setSubject(" UA 异常数据统计 " + endTime);
        Context context = new Context();
        context.setVariables(httpParam);
        String text = templateEngine.process("uaWarning", context);
        message.setText(text, true);
        mailSender.send(mimeMessage);
    }


}
