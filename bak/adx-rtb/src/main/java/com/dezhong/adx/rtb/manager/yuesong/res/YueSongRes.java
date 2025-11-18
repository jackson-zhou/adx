package com.dezhong.adx.rtb.manager.yuesong.res;

import com.dezhong.adx.rtb.manager.yuesong.res.bean.YueSongAdResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongRes {
    /* 	是 	返回状态,0正常下发*/
    private Integer code;
    /* 	是 	错误描述*/
    private String msg;
    /* 	否 	返回的广告集合*/
    private List<YueSongAdResBean> ads;

}
