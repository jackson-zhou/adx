package com.dezhong.adx.rtb.manager.ruidifuer.res;

import com.dezhong.adx.rtb.manager.ruidifuer.res.bean.RuiDiFuErAdResBean;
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
public class RuiDiFuErRes {
    //0	请求成功
    //1	请求失败
    //101000	请求 ID 信息缺失
    //101001	请求 ID 不符合约定格式
    //102000	使用 API 版本信息缺失
    //103000	应用信息缺失
    //104000	设备信息缺失
    //105000	网络环境信息缺失
    //106000	坐标类型信息缺失
    //107000	广告位 ID 缺失
    //107040	广告位信息缺失
    //200000	无广告返回
    /*	必填	响应状态码*/
    private Integer error_code;
    /*	必填	请求id*/
    private String request_id;
    /*广告内容*/
    private List<RuiDiFuErAdResBean> ads;
}
