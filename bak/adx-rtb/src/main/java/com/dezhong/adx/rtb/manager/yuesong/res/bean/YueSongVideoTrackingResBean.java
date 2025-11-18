package com.dezhong.adx.rtb.manager.yuesong.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueSongVideoTrackingResBean {
    /*是 	通过预览图播放*/
    private List<String> cardClick ;
    /*是 	0 为图片,1 为 H5*/
    private Integer vidst ;
    /*是 	开始播放*/
    private List<String> start ;
    /*是 	关闭上报*/
    private List<String> close ;
    /*是 	结束上报*/
    private List<String> end ;
    /*是 	全屏播放上报*/
    private List<String> full ;
    /*是 	跳过上报*/
    private List<String> skip ;
    /*是 	静音播放上报*/
    private List<String> mute ;
    /*是 	取消静音上报*/
    private List<String> cancelMute ;
    /*是 	暂停上报*/
    private List<String> suspend ;
    /*是 	取消暂停上报*/
    private List<String> cancelSuspend ;
    /*否 	播放 1/4 上报*/
    private List<String> firstQuartile ;
    /*否 	播放 1/2 上报*/
    private List<String> midPoint ;
    /*否 	播放 3/4 上报*/
    private List<String> thirdQuartile ;

}
