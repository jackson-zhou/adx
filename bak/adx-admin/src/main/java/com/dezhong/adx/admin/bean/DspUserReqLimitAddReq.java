package com.dezhong.adx.admin.bean;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2023/1/16
 */
@Data
@Accessors(chain = true)
public class DspUserReqLimitAddReq {

    private Integer fillFlag;
    private Integer limitCount;
    private Integer limitDays;
    private Long offSetNum;
    private Long pageSize;

    private String beginTime;
    private String endTime;

}
