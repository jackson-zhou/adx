package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiButtonResBean {

    /** 点击按钮之后的目标地址	 */
    private String url;
    /** 按钮上显示的文字信息	如无返回的话，下载类广告默认“免费下载”，跳转类默认“查看详情” */
    private String text;


}
