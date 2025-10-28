package com.dezhong.adx.rtb.manager.tuia.res;

import com.dezhong.adx.rtb.manager.tuia.res.bean.TuiASeatbidResBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
@Accessors(chain = true)
@AllArgsConstructor
public class TuiARes {
    /*Y		对应 Bid Request 的请求 ID*/
    private String id;
    /*Y		广告请求的应答信息(block_device_id 为 true 时非必)*/
    private List<TuiASeatbidResBean> seatbid;
    /*N		拓展字段*/
    private String ext;

}
