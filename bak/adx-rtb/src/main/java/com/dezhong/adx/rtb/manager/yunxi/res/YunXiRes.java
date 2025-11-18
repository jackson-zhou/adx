package com.dezhong.adx.rtb.manager.yunxi.res;

import com.dezhong.adx.rtb.manager.yunxi.res.bean.YunXiAdResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiRes {

    //200	成功
    //204	成功，无广告
    //403	接口请求地址错误
    //400
    //401
    //402	缺少参数或参数值异常
    //500	服务内部错误
    /* 广告响应情况标识*/
    private Integer code;

    /* 返回的广告条数，轮 插广告位返回多条  1*/
    private Integer co;

    /* 广告信息, 参考3.2.1.1                []*/
    private List<YunXiAdResBean> ads;
}
