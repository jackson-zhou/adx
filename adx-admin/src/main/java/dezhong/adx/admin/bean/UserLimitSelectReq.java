package com.dezhong.adx.admin.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2023/3/11
 */
@Data
public class UserLimitSelectReq {
    private Long offSetNum;
    private Long pageSize;
    private String beginCreateTime;
    private String endCreateTime;
}
