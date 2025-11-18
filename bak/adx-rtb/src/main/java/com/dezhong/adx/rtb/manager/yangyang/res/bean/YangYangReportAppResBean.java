package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangReportAppResBean {
    /*	否	应用名称，上报需要带上的应用名称*/
    private String name;
    /*	是	应用包名，上报需要带上的应用包名*/
    @JsonProperty("package")
    private String packageName;
    /*	否	应用版本，上报需要带上的应用版本*/
    private String version;
}
