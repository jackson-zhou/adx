package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiExtVideoReq {
    /**
     * 图片宽
     */
    private Integer w;
    /**
     * 图片高
     */
    private Integer h;
    /**
     * 可接受的最短时长
     */
    private Integer minduration;
    /**
     * 可接受的最长时长
     */
    private Integer maxduration;
    /**
     * 可接受的最小比特率 Kbps
     */
    private Integer minbitrate;
    /**
     * 可接受的最大比特率 Kbps
     */
    private Integer maxbitrate;
    /**
     * 可接受的内容类型。image/mp4 image/flv image/3gp image/avi
     * 若为空，表示可接受所有类型
     */
    private List<String> mimes;
}
