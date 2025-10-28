package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiANativeadReqBean {
    /*Y		原生广告模板 ID 数组 返回任一符合模板条件的创意即可（参照附录 6）*/
    private List<String> template_ids;
    /*Y		原生广告规则要求*/
    private List<TuiAAssetsReqBean> assets;

}
