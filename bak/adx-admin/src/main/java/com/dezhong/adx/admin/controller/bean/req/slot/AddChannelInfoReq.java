package com.dezhong.adx.admin.controller.bean.req.slot;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/9/27 14:33
 */
@Data
public class AddChannelInfoReq {

    @ApiModelProperty("公司名称")
    private String companyName;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("账号名称")
    private String accountName;

    @ApiModelProperty("账户")
    private String account;

    @ApiModelProperty("登录密码")
    private String password;

    @ApiModelProperty("联系人")
    private String contactName;

    @ApiModelProperty("联系邮箱")
    private String mailBox;

    @ApiModelProperty("联系电话")
    private String contactPhone;

    @ApiModelProperty("渠道状态 0正常/1异常")
    private Integer isEnable;

    @ApiModelProperty("图片地址")
    private String imageUrl;

    @ApiModelProperty("渠道密钥")
    private String eKey;

    @ApiModelProperty("uri")
    private String uri;

    @ApiModelProperty("宏参数")
    private String macroParams;

    @ApiModelProperty("渠道类型")
    private Integer channelType;

    @ApiModelProperty("收益分成")
    private String taxPoint;

    @ApiModelProperty("开户名")
    private String bankName;

    @ApiModelProperty("开户行")
    private String bank;

    @ApiModelProperty("银行账号")
    private String bankAccount;

    @ApiModelProperty("主体名称：提供编号")
    private Integer subjectId;

    @ApiModelProperty("渠道主体")
    private Integer channelSubject;
}
