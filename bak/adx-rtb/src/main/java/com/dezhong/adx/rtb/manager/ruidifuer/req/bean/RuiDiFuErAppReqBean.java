package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErAppReqBean {
    /*	必填	应用 ID*/
    private String app_id;
    /*	必填	应用包名，需要跟提交的应用一致	com.yx.hlmj*/
    private String app_package;
    /*	必填	应用版本*/
    private RuiDiFuErAppVersionReqBean app_version;
}
