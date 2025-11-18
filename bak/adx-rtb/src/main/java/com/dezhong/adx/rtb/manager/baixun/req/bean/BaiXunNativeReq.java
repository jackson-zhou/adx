package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunNativeReq {
    /**
     * 信息流标题规范
     */
    private BaiXunTitleReq title;
    /**
     * 信息流描述规范
     */
    private BaiXunDescReq desc;
    /**
     * 信息流图片规范
     */
    private List<BaiXunImageReq> images;
}
