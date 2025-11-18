package com.dezhong.adx.rtb.manager.maihan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class MaiHanMediaReqBean {
    /*	必填	媒体ID，由火眼广告平台提供*/
    private String app_id;
    /*	必填	应用包名，需要与火眼广告平台填写的保持一致*/
    private String app_bundle_id;
    /*	必填	媒体版本号（形如：1.0.0） 注意不要传数字和小数点以外的任何字符 错误示例：V1.3.0.0 正确示例：1.3.0.0*/
    private String app_version;
    /*	选填	是否支持调起小程序 0: 不支持调起微信小程序 1: 支持调起微信小程序 默认为 0*/
    private Integer is_wxminiprog;
    /*	选填	应用市场版本号(华为设备必填) 形如: 110002303*/
    private String am_ver_code;
}
