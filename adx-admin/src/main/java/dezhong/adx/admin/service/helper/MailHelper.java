package com.dezhong.adx.admin.service.helper;

import com.dezhong.adx.admin.constant.RedisConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.annotation.Resource;
import jakarta.mail.internet.MimeMessage;
import java.util.Map;

/**
 * @author by cjf on 2024/01/09.
 */
@Slf4j
@Component
public class MailHelper {

    @Resource
    private JavaMailSender mailSender;
    @Resource
    private TemplateEngine templateEngine;
    @Resource
    private StringRedisTemplate redis;

    @Value("${spring.mail.username}")
    private String sender;


    /**
     * 发送邮件模板模式
     *
     * @param httpParam 模板参数
     * @param template  模板名称
     * @param subject   邮件标题
     */
    public void sendMailTemplate(Map<String, Object> httpParam, String template, String subject) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            String mailbox = redis.opsForValue().get(RedisConstants.CPM_MAILBOX);
            MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true);
            message.setFrom(sender);
            message.setTo(mailbox.split(","));
            message.setSubject(subject);
            Context context = new Context();
            context.setVariables(httpParam);
            String text = templateEngine.process(template, context);
            message.setText(text, true);
            mailSender.send(mimeMessage);
        } catch (Exception e) {
            log.error("sendMailTemplate error:{}", e.getMessage(), e);
        }
    }
}
