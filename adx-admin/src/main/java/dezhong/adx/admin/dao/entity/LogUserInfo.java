package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * @author by cjf on 2021/09/24.
 */
@Data
@Builder
@TableName("log_user_info")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class LogUserInfo extends Model<LogUserInfo> {
    //数据对应的上报请求时间(天)
    private Integer date;
    //应用编号
    private Integer appId;
    //1 安卓，2 IOS
    private Integer os;
    //设备制造商
    private String make;
    //设备型号
    private String model;
    //应用编号
    private String userid;
    private String imei;
    private String imeimd5;
    private String oaid;
    private String oaidmd5;
    private String idfa;
    private String idfamd5;
    //IP地址
    private String ip;

}
