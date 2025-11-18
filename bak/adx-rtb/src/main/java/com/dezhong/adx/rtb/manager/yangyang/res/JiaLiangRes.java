package com.dezhong.adx.rtb.manager.yangyang.res;

import com.dezhong.adx.rtb.manager.yangyang.res.bean.JiaLiangDataRes;
import com.dezhong.adx.rtb.manager.yangyang.res.bean.YangYangDataResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class JiaLiangRes {
    /*200	请求成功
    400001	正常无填充
    50000	全局异常：接口系统异常
    80001	广告预算异常：未创建广告预算，请联系我司商务
    80002	参数格式错误
    80003	找不到广告内容，未配置广告位，请联系我司商务
    80004	媒体广告位已关闭
    80005	媒体广告位已关闭
    80006	预算还没有正式投放*/
    private Integer code;
    /*	说明描述*/
    private String msg;
    /*	本次请求返回的广告物料信息，若为空，表示无填充*/
    private List<JiaLiangDataRes> data;
}
