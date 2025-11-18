package com.dezhong.adx.rtb.manager.senle.res;

import com.dezhong.adx.rtb.manager.senle.res.bean.SenLeAdResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Data
@Builder
@Accessors(chain = true)
@AllArgsConstructor
public class SenLeRes{
    /*必填 	响应状态码*/
    private String code;
    /*选填 	响应说明*/
    private String msg;
    /*必填 	广告位唯一标识*/
    private String id;
    /*必填 	返回广告数量，默认一条*/
    private String num;
    /*选填	有广告返回AD 对象数组，无广告返回空数组 */
    private List<SenLeAdResBean> ads;

}
