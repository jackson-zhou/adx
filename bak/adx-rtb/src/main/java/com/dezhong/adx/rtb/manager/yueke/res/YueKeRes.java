package com.dezhong.adx.rtb.manager.yueke.res;

import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeSeatBidResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeRes {
    /*        Y    响应编号该字段值与广告本次竞价请求编号信息保持一致*/
    private String id      ;
    /*        Y    智友竞价执行唯一编号，该字段编号由智友广告交易平台自动生成*/
    private String bidid   ;
    /*        Y    参竞信息，其中包含物料描述信息及广告主相关信息*/
    private List<YueKeSeatBidResBean> seatbid ;
    /*        Y    详见 接口返回状态码*/
    private String code    ;
    /*        N*/
    private String info    ;
}
