package com.dezhong.adx.admin.service.helper;

import com.dezhong.adx.admin.properties.MailboxProFile;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
 * @date 2021/12/3 10:15
 */
@Slf4j
@Service
public class SendMail {
    @Resource
    private MailboxProFile mailboxProFile;

    public void sendEmail(String key , String account , String password , String theme , String recipientAddress) throws Exception {
        String text = "<div style=\"text-align: center;\"><span style=\"font-family: 宋体;\"><b style=\"\"><font size=\"4\">各位好：</font></b></span></div><div style=\"text-align: center;\"><font size=\"2\">这是官方邮件，</font></div><div style=\"text-align: center;\"><font size=\"2\"><div>正式请求地址：https://adx.timewit.cn/ads/bid</div><div>密钥："+key+"</div><div><br></div><div>后台地址：https://ssp.timewit.cn/</div><div>账号："+account+"</div><div>密码："+password+"</div></font></div>";

        //1、连接邮件服务器的参数配置
        Properties props = new Properties();
        //设置用户的认证方式
        props.setProperty("mail.smtp.auth", mailboxProFile.getVerificationMethod());
        //设置传输协议
        props.setProperty("mail.transport.protocol", mailboxProFile.getTransferProtocol());
        //设置发件人的SMTP服务器地址
        props.setProperty("mail.smtp.host", mailboxProFile.getServiceAddress());
        //2、创建定义整个应用程序所需的环境信息的 Session 对象
        Session session = Session.getInstance(props);
        //设置调试信息在控制台打印出来
        session.setDebug(true);
        //3、创建邮件的实例对象
        Message msg = getMimeMessage(session , text , theme , recipientAddress);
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
     * @param session
     * @return
     * @throws MessagingException
     * @throws AddressException
     */
    public MimeMessage getMimeMessage(Session session , String text , String theme , String recipientAddress) throws Exception{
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

        msg.setRecipient(MimeMessage.RecipientType.BCC,new InternetAddress(recipientAddress.replaceAll(" ", "")));
        //设置邮件主题
        msg.setSubject(theme+" - 正式地址环境","UTF-8");
        //设置邮件正文
        msg.setContent(text, "text/html;charset=UTF-8");
        //设置邮件的发送时间,默认立即发送
        msg.setSentDate(new Date());

        return msg;
    }
}
