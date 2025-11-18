package com.dezhong.adx.rtb.manager.jugao.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author by cjf on 2021/03/18.
 */
public enum JuGaoTrackerTyepResEnum {

    VSTART(1, "视频开始播放"),
    VCOMPLETE(5, "播放完成"),
    VCLOSE(9, "视频关闭"),
    VSKIP(8, "视频跳过播放"),
    VMUTE(6, "视频静音"),
    VPFQ(2, "视频播放1/4"),
    VPM(3, "视频播放1/2"),
    VPTQ(4, "视频播放3/4");

    private final Integer key;
    private final String desc;

    JuGaoTrackerTyepResEnum(Integer key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    @JSONField
    public Integer getKey() {
        return key;
    }

    @JSONCreator
    public static JuGaoTrackerTyepResEnum getEventType(Integer key) {
        for (JuGaoTrackerTyepResEnum type : JuGaoTrackerTyepResEnum.values()) {
            if (type.key.equals(key)) {
                return type;
            }
        }
        return null;
    }
}
