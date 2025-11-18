package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:23.
 */
@Data
public class HongTuDongLiAdmobjectRes {
    /**
     * 原生素材对象
     */
    @JSONField(name = "native")
    private HongTuDongLiNativeRes nativex;
    /**
     * 视频素材对象
     */
    private HongTuDongLiVideoRes video;
}
