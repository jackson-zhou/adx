package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeButtonReqBean {
    /* Y    点击按钮之后的目标地址*/
    private String url  ;
    /* N    按钮文字信息 如无返回的话，下载类广告默认“免费下载”，跳转类默认“查看详情”*/
    private String text ;
}
