package com.dezhong.adx.rtb.manager.woke.res;

import com.dezhong.adx.rtb.manager.woke.res.bean.WoKeResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class WoKeRes {
    /*            状态码*/
    private Integer code;
    /*         消息内容*/
    private String msg;
    /*         广告信息*/
    private WoKeResBean res;
}
