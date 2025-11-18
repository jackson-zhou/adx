package com.dezhong.adx.admin.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author Szl
 * @date 2021/12/3 10:07
 */
@Data
@Component
@ConfigurationProperties(prefix = "mail.configuration")
public class MailboxProFile {
    /** 发件标题 */
    private String senderTitle;
    /** 发件人地址*/
    private String senderAddress;
    /** 发件人账户名*/
    private String senderAccount;
    /** 发件人账户密码*/
    private String senderPassword;
    /** 设置用户的认证方式*/
    private String verificationMethod;
    /** 设置传输协议*/
    private String transferProtocol;
    /** SMTP服务器地址*/
    private String serviceAddress;
    /** 发送的端口*/
    private String servicePort;
}
