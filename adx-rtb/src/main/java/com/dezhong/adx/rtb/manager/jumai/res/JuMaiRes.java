package com.dezhong.adx.rtb.manager.jumai.res;

import com.dezhong.adx.rtb.manager.jumai.res.bean.JuMaiAdRes;
import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 15:55
 */
@Data
public class JuMaiRes {
    /**
     * True/false,成功/失败
     */
    private Boolean status;
    /**
     * 错误消息
     */
    private String message;
    /**
     * 广告信息
     */
    private List<JuMaiAdRes> ads;
}
