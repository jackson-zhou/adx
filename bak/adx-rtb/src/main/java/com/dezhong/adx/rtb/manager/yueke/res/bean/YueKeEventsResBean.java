package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeEventsResBean {
    /*   Y     曝光上报地址，备注: 需要宏替换*/
    private List<String> els   ;
    /*   Y     点击上报地址，备注: 需要宏替换*/
    private List<String> cls   ;
    /*   N     开始下载上报地址，备注: 需要宏替换，下载广告必须支持*/
    private List<String> sdls  ;
    /*   N     下载结束上报地址，备注: 需要宏替换，下载广告必须支持*/
    private List<String> edls  ;
    /*   N     开始安装上报地址，备注: 需要宏替换，下载广告必须支持*/
    private List<String> sils  ;
    /*   N     安装完成上报地址，备注: 需要宏替换，下载广告必须支持*/
    private List<String> eils  ;
    /*   N     安装激活上报地址，备注: 需要宏替换，下载广告必须支持*/
    private List<String> ials  ;
    /*   N     开始播放上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> spls  ;
    /*   N     暂停播放上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> ppls  ;
    /*   N     恢复播放上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> gpls  ;
    /*   N     播放结束上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> epls  ;
    /*   N     Deeplink 调起成功上报，备注: 需要宏替换*/
    private List<String> dcls  ;
    /*   N     播放进度上报地址，例如:( Map<“50”, Set<String>> ) 代表播放一半 的时候进行上报，需要宏替换，激励视频必须支持*/
    private Map<String, Set<String>> fpls  ;
    /*   N     静音播放上报地址，备注: 需要宏替换激励视频必须支持*/
    private List<String> mpls  ;
    /*   N     跳过视频上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> skls  ;
    /*   N     关闭视频上报地址，备注: 需要宏替换，激励视频必须支持*/
    private List<String> cpls  ;
}
