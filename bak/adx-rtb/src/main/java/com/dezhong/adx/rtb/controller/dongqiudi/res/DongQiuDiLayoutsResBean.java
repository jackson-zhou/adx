package com.dezhong.adx.rtb.controller.dongqiudi.res;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiLayoutsResBean {

    /** 模板样式	模板渲染 CSS 样式信息 */
    private String cs;
    /** 渲染参数	模板渲染执行参数信息 */
    private String sy;
    /** 布局样式	广告渲染布局样式信息 */
    private String ms;
    /** 渲染布局	广告渲染布局信息信息 */
    private String lo;
    /** 样式设计	广告渲染样式设计信息 */
    private DongQiuDiDesignResBean des;

}
