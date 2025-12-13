package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

import java.util.List;

/**
 * Creative Object - 创意对象详述
 * ▼ 3.1.1.1 Creative Object详述
 */
@Data
public class SanliulingCreativeRes {
    
    /**
     * 创意id
     * 类型：String
     * 必填：Y
     * 示例：1029837
     */
    private String banner_id;
    
    /**
     * 落地页打开类型
     * 类型：int
     * 必填：Y
     * 描述：落地页打开类型。取值范围：
     * 0(ALL-由媒体决定)、1(INNER-内开)、2(OUTER-外开)
     */
    private Integer open_type;
    
    /**
     * 交互行为类型
     * 类型：string
     * 必填：非html类素材：Y
     * 描述：定义广告的交互行为类型。取值范围：
     * 0(ANY-接受任何交互)、1(NO_INTERACTION-不交互)、2(BROWSE-浏览)、3(DOWNLOAD-应用下载)、7(VIDEO-视频广告)、8(DEEPLINK-直达链接)、9(MINI_APP-微信小程序)
     */
    private String interaction_type;
    
    /**
     * InteractionObject对象
     * 类型：object
     * 必填：非html类素材：Y
     * 描述：用于描述与用户交互动作，跟interaction_type相对应
     */
    private SanliulingInteractionObjectReq interaction_object;
    
    /**
     * 广告素材类型编码
     * 类型：string
     * 必填：Y
     * 描述：广告素材类型编码。取值范围：
     * 0(PIC-图片素材)、1(HTML-HTML素材)、3(NATIVE-原生素材)、4(VIDEO-视频素材)、9(MINI-小程序素材)
     */
    private String adm_type;
    
    /**
     * Native广告素材对象
     * 类型：object
     * 必填：原生素材：Y
     */
    private SanliulingNativeRes Native;
    
    /**
     * EventTrack对象列表
     * 类型：list of object
     * 必填：Y
     * 描述：用于各种事件的追踪
     */
    private List<SanliulingEventTrackRes> event_track;
    
    /**
     * 广告位类型
     * 类型：int
     * 必填：Y
     * 描述：同Adspace. Adspace_type
     */
    private Integer adSpaceType;
    
    /**
     * 返回单价
     * 类型：int32
     * 必填：Y
     * 描述：返回单价，单位为分
     */
    private Integer price;
    
    /**
     * 下载类素材
     * 类型：object
     * 必填：N
     */
    private SanliulingDownloadObjectRes download_object;
    
    /**
     * 微信小程序ID
     * 类型：String
     * 必填：N
     * 描述：微信小程序ID，交互类型为微信小程序时必填
     */
    private String mp_id;
    
    /**
     * 微信小程序路径
     * 类型：String
     * 必填：N
     */
    private String mp_path;
    
    /**
     * 坐标点击类型和宏替换默认值
     * 类型：List<CoordinateValue>
     * 必填：N
     */
    private List<SanliulingCoordinateValueRes> coordinateValue;
}