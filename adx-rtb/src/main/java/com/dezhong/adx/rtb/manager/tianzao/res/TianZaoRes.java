package com.dezhong.adx.rtb.manager.tianzao.res;

import com.dezhong.adx.rtb.manager.tianzao.res.bean.TianZaoDataResBean;
import lombok.*;


import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TianZaoRes {
    /* Required	状态码 */
    private Integer code;
    /* Required	返回消息 */
    private String msg;
    /* Data 对象	Required	返回数据对象 */
    private List<TianZaoDataResBean> data;
}
