package com.dezhong.adx.rtb.bean.bid;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * 对特定的展现的描述容器，至少1个。
 *
 * @author by cjf on 2020/03/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Imp {
    // @formatter:off
    /** 曝光ID，在同一次请求中，区分不同的广告位 */
    @NotEmpty(message = "imp#id 不允许为空")
    private String id;
    /** 广告位类型： 1 – banner 2 – 开屏 3 – 插屏 4 – 原生 5 – 激励视频 */
    private Integer type;
    /** 广告位ID */
    @NotNull(message = "imp#tagid 不允许为空")
    private Integer tagid;
    /** banner对象（单图/三图信息流、插屏、开屏、banner） */
    private Banner banner;
    /** video对象（非激励视频、激励视频）*/
    private Video video;
    /** 私有市场交易 */
    private Pmp pmp;
    /** 是否支持deeplink，0-不支持 1-支持（默认0） */
    private Integer dplink;
    /** 底价,分 */
    private Integer bidfloor;
    /** 利润,分 */
    private Integer rofit;
    private ImpExt ext;
    // @formatter:on

    public Integer getW() {
        if (ObjectUtils.isNotEmpty(banner)) {
            return banner.getW();
        } else if (ObjectUtils.isNotEmpty(video)) {
            return video.getW();
        }
        return 0;
    }

    public Integer getH() {
        if (ObjectUtils.isNotEmpty(banner)) {
            return banner.getH();
        } else if (ObjectUtils.isNotEmpty(video)) {
            return video.getH();
        }
        return 0;
    }

    public List<String> getMimes(){
        if (ObjectUtils.isNotEmpty(banner)) {
            return banner.getMimes();
        } else if (ObjectUtils.isNotEmpty(video)) {
            return video.getMimes();
        }
        return new ArrayList<>();
    }
}
