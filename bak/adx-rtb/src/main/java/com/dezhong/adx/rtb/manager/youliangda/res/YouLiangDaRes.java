package com.dezhong.adx.rtb.manager.youliangda.res;

import com.dezhong.adx.rtb.manager.youliangda.res.bean.YouLiangDaAdRes;
import lombok.Data;

import java.util.List;

@Data
public class YouLiangDaRes {
    /**
     * 错误码
     */
    private Integer code;
    /**
     * ad对象列表，⼴告列表。
     */
    private List<YouLiangDaAdRes> ads;
}
