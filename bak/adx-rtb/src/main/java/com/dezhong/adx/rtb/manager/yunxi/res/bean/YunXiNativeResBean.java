package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiNativeResBean {
    /*标题                                       信息流标题*/
    private String title;
    /*描述                                       ["描述1","描述2"]*/
    private List<String> des;
    /*配图，字段定义参考3.2.1.3 Image定义        -*/
    private List<YunXiImageResBean> imgs;
    /*按钮文字                                   查看详情*/
    private String bt;
    /*信息流视频，字段定义参考3.2.1.4 Image定义  -*/
    private List<YunXiNativeVideoResBean> video;
}
