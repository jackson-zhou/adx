package com.dezhong.adx.rtb.controller.sanliuling.res;

import com.dezhong.adx.rtb.controller.sanliuling.res.bean.SanLiuLingDataRes;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/3/22 20:36
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingRes {
    /**
     * 系统响应码，0 为正常，其他为异常。详见系统响应码表
     */
    private Integer code;
    /**
     * 错误提示
     */
    private String msg;
    /**
     * 广告结果信息
     */
    private SanLiuLingDataRes data;
}
