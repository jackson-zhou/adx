package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiNativeReqBean {

    /** OPEN-RTB 原生广告请求协议版本编号, 默认：1.2 */
    private String version;
    /** 流量售卖位，广告曝光原生广告的采买要求及标准信息，该集合不能为空，至少存在一项 */
    private List<DongQiuDiAssetsReqBean> assets;
}
