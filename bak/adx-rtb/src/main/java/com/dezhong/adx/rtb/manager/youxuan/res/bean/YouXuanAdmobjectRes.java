package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:24
 */
@Data
public class YouXuanAdmobjectRes {
    /**
     * 原生素材对象
     */
    @JSONField(name = "native")
    private YouXuanNativeRes nativex;
    /**
     * 视频素材对象
     */
    private YouXuanVideoRes video;
}
