package com.dezhong.adx.rtb.bean.index;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class CreativeDelivery {
    /** 广告创意ID */
    private Integer creativeId;
    /** DSP创意ID， 保证DSP层级下的唯一性，作为竞价时的唯一创意ID */
    private String crid;
    /** 创意 MD5 */
    private String crmd5;
    /** 渠道广告位ID */
    private Integer slotId;
    /** 所属DSP */
    private Integer dspId;
    /** DSP广告位ID */
    private Integer dspSlotId;
    /** 创意类型（广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频） */
    private Integer creativeType;
    /** 推广类型（必填，1:链接推广,2:应用推广,3:快应用推广，4deeplink 推广+应用下载） */
    private Integer contentType;
    /** 创意状态 0:正常,1:禁用,2:删除 */
    private Integer creativeStatus;
    /** 统一审核状态  0:待审核,1审核通过，2审核不通过 */
    private Integer cert;
    /** 统一审核原因 */
    private String refuseReason;
    /** Deeplink */
    private String dpAddress;
    /** 落地页url (content_type为1、3时必填) */
    private String landingPage;
    /** 应用包名 (content_type为2时必填) */
    private String appPkg;

    /** 应用名 */
    private String appName;

    /** 图片url (多张图片用","分隔) */
    private String imgUrl;
    /** 视频url */
    private String videoUrl;
    /** 视频大小 */
    private Integer videoSize;
    /** 视频时长 */
    private Integer duration;
    /** 图片宽度(多张图片用","分隔) */
    private String width;
    /** 图片高度(多张图片用","分隔) */
    private String height;
    /** 图片大小(多张图片用","分隔) */
    private String imgSize;
    /** 标题 */
    private String title;
    /** 文本描述 */
    private String textDesc;
    /** 品牌描述 */
    private String brand;
    /** 按钮描述 */
    private String button;
    /** 视频宽度 */
    private Integer videoWidth;
    /** 视频高度 */
    private Integer videoHeight;
    /** 视频文件类型 */
    private String videoType;
    /** 扩展信息 */
    private Ext ext;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Ext {
        private String oppoCrid;
    }

}




























