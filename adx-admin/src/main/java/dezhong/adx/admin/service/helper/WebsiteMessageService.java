package com.dezhong.adx.admin.service.helper;

import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.properties.MailboxProFile;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Date;
import java.util.Properties;

/**
 * @author Szl
 * @date 2021/12/21 10:37
 */
@Slf4j
@Service
public class WebsiteMessageService {

    @Resource
    private MailboxProFile mailboxProFile;

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private JavaMailSender mailSender;

    /**
     * onlineText 为发送文本内容， fnSendType 为发送类型 1：官网留言，2：流量消耗高达95%以上做提醒，3：统计每天mat表中填充率低于0.04或者0.00提醒
     * @param onlineText sendEmail
     * @param sendType sendEmail
     * @throws Exception e
     */
    public void sendEmail(String onlineText, Integer sendType) throws Exception {

        //1、连接邮件服务器的参数配置
        Properties props = new Properties();
        //设置用户的认证方式
        props.setProperty("mail.smtp.auth", mailboxProFile.getVerificationMethod());
        //设置传输协议
        props.setProperty("mail.transport.protocol", mailboxProFile.getTransferProtocol());
        props.setProperty("mail.smtp.ssl.protocols","TLSv1.2");
        //设置发件人的SMTP服务器地址
        props.setProperty("mail.smtp.host", mailboxProFile.getServiceAddress());
        //设置发送的端口
        props.setProperty("mail.smtp.port", mailboxProFile.getServicePort());
        props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.setProperty("mail.smtp.socketFactory.fallback", "false");
        props.setProperty("mail.smtp.socketFactory.port", mailboxProFile.getServicePort());
        props.setProperty("mail.smtp.ssl.enable", "true"); // 启用 SSL 加密
        //2、创建定义整个应用程序所需的环境信息的 Session 对象
        Session session = Session.getInstance(props);
        //设置调试信息在控制台打印出来
        session.setDebug(true);
        //3、创建邮件的实例对象
        Message msg = getMimeMessage(session, onlineText, sendType);
        //4、根据session对象获取邮件传输对象Transport
        Transport transport = session.getTransport();
        //设置发件人的账户名和密码
        transport.connect(mailboxProFile.getSenderAccount(), mailboxProFile.getSenderPassword());
        //发送邮件，并发送到所有收件人地址，message.getAllRecipients() 获取到的是在创建邮件对象时添加的所有收件人, 抄送人, 密送人
        transport.sendMessage(msg,msg.getAllRecipients());

        //如果只想发送给指定的人，可以如下写法
        //transport.sendMessage(msg, new Address[]{new InternetAddress("xxx@qq.com")});

        //5、关闭邮件连接
        transport.close();
    }

    /**
     * 获得创建一封邮件的实例对象
     * @param session getMimeMessage
     * @return MimeMessage
     * @throws MessagingException e
     * @throws AddressException e
     */
    public MimeMessage getMimeMessage(Session session, String onlineText, Integer sendType) throws Exception{
        //获取实时可改变的发送者邮箱账号
        String account;
        if (sendType == 5){
            account = redis.opsForValue().get(RedisConstants.DEV_MAILBOX);
        } else {
            account = redis.opsForValue().get(RedisConstants.CPM_MAILBOX);
        }
        String headline = "";

        //创建一封邮件的实例对象
        MimeMessage msg = new MimeMessage(session);
        //设置发件人地址
        msg.setFrom(new InternetAddress(mailboxProFile.getSenderAddress()));
        /**
         * 设置收件人地址（可以增加多个收件人、抄送、密送），即下面这一行代码书写多行
         * MimeMessage.RecipientType.TO:发送
         * MimeMessage.RecipientType.CC：抄送
         * MimeMessage.RecipientType.BCC：密送
         */
        if (StringUtils.hasText(account)){
            if (sendType == 1){
                //这是官网流量所发送的账号
                headline = mailboxProFile.getSenderTitle()+" - 官网留言";
            }else if (sendType == 2){
                //这是流量消耗高达95%以上做提醒
                headline = mailboxProFile.getSenderTitle()+" - 预警通知";
            }else if (sendType == 3){
                headline = mailboxProFile.getSenderTitle()+" - CPM低填充预警";
            }else if (sendType == 4){
                headline = mailboxProFile.getSenderTitle()+" - 携带header广告位预警";
            }else if (sendType == 5){
                headline = mailboxProFile.getSenderTitle()+" - 时段数据下滑50%预警";
            }else if (sendType == 6){
                headline = mailboxProFile.getSenderTitle()+" - 秒针过滤比例预警";
            }else if (sendType == 7){
                headline = mailboxProFile.getSenderTitle()+" - 合同即将到期预警";
            }else if (sendType == 8){
                headline = mailboxProFile.getSenderTitle()+" - 应用审核状态提醒";
            }else if (sendType == 9){
                headline = mailboxProFile.getSenderTitle()+" - 广告位坐标替换预警";
            }
            msg.setRecipients(Message.RecipientType.CC, InternetAddress.parse(account.replaceAll(" ", "")));
        }else {
            headline = "管理员（专享）";
            onlineText = "你好！redis的键值位null或者”“请注意！";
        }


        //设置邮件主题
        msg.setSubject(headline,"UTF-8");
        //设置邮件正文
        msg.setContent(onlineText, "text/html;charset=UTF-8");
        //设置邮件的发送时间,默认立即发送
        msg.setSentDate(new Date());

        return msg;
    }
}
