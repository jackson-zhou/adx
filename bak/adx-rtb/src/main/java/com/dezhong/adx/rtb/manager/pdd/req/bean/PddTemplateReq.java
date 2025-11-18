package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddTemplateReq {
    /**
     * template 对象 id，由拼多多分配
     */
    private String template_id;
}
