package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 16:22.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiUserReq {
    /**
     * 用户 id 【注意，当携带 site 结构时，必须填
     * 充 user 结构中的 id 字段】
     */
    private String id;
    /**
     * 性别，取值 M：男， F：女
     */
    private String gender;
    /**
     * 年龄
     */
    private Integer yob;
    /**
     * 用户关键字/词标签，多个直接用“,”分割
     */
    private String keywords;
    /**
     * 其他用户数据
     */
    private List<HongTuDongLiSegmentReq> segments;
}
