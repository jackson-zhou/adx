package com.dezhong.adx.rtb.manager.maihan.resp;

import com.dezhong.adx.rtb.manager.maihan.resp.bean.MaiHanPosResBean;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Data
@AllArgsConstructor
@Accessors(chain = true)
public class MaiHanRes {
    /*	返回码。非0表示请求失败*/
    private Integer ret;
    /*	解释ret返回码含义*/
    private String msg;
    /*	结果对象*/
    private Map<String, List<MaiHanPosResBean>> data;
}
