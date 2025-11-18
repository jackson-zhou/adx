package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.SlotTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/12/17 11:28
 */
@Getter
public enum ZuiYouAdaptiveEnum {
    PIPPI_FUNNY_ANDROID_OPEN_SCREEN_SMALL("zuiyouadx1100010000" , "皮皮搞笑 android 开屏小" , SlotTypeEnum.SPLASHSCREEN , 9149901),
    PIPPI_FUNNY_ANDROID_OPEN_SCREEN_BIG("zuiyouadx1100010001" , "皮皮搞笑 android 开屏大" , SlotTypeEnum.SPLASHSCREEN , 9149902),
    PIPPI_FUNNY_IOS_OPEN_SCREEN_SMALL("zuiyouadx1000010000" , "皮皮搞笑 IOS 开屏小" , SlotTypeEnum.SPLASHSCREEN , 9150001),
    PIPPI_FUNNY_IOS_OPEN_SCREEN_BIG("zuiyouadx1000010001" , "皮皮搞笑 IOS 开屏大" , SlotTypeEnum.SPLASHSCREEN , 9150002),
    RIGHT_ANDROID_OPEN_SCREEN_SMALL("zuiyouadx0100010000" , "最右 android 开屏小" , SlotTypeEnum.SPLASHSCREEN , 9150101),
    RIGHT_ANDROID_OPEN_SCREEN_BIG("zuiyouadx0100010001" , "最右 android 开屏大" , SlotTypeEnum.SPLASHSCREEN , 9150102),
    RIGHT_IOS_OPEN_SCREEN_SMALL("zuiyouadx0000010000" , "最右 IOS 开屏小" , SlotTypeEnum.SPLASHSCREEN , 9150201),
    RIGHT_IOS_OPEN_SCREEN_BIG("zuiyouadx0000010001" , "最右 IOS 开屏大" , SlotTypeEnum.SPLASHSCREEN , 9150202),
    THUNDER_ANDROID_OPEN_SCREEN_SMALL("zuiyouadx2100010000" , "迅雷 android 开屏小" , SlotTypeEnum.SPLASHSCREEN , 9150301),
    THUNDER_ANDROID_OPEN_SCREEN_BIG("zuiyouadx2100010001" ,"迅雷 android 开屏大" , SlotTypeEnum.SPLASHSCREEN ,9150302),
    PIPPI_FUNNY_IOS_INFO_FLOW("zuiyouadx1001040000","皮皮搞笑 IOS 信息流" , SlotTypeEnum.NATIVE , 9150003),
    PIPPI_FUNNY_ANDROID_INFO_FLOW("zuiyouadx1101040000" , "皮皮搞笑 android 信息流" , SlotTypeEnum.NATIVE , 9149903),
    RIGHT_FUNNY_IOS_INFO_FLOW("zuiyouadx0001040000","最右 IOS 信息流" , SlotTypeEnum.NATIVE , 9150203),
    RIGHT_FUNNY_ANDROID_INFO_FLOW("zuiyouadx0101040000" , "最右 android 信息流" , SlotTypeEnum.NATIVE , 9150103),
    PIPPI_FUNNY_IOS_DETAILS_PAGE("zuiyouadx1002010000","皮皮搞笑 IOS 详情页" , SlotTypeEnum.NATIVE , 9150004),
    PIPPI_FUNNY_ANDROID_DETAILS_PAGE("zuiyouadx1102010000" , "皮皮搞笑 android 详情页" , SlotTypeEnum.NATIVE , 9149904),
    RIGHT_FUNNY_IOS_DETAILS_PAGE("zuiyouadx0002010000","最右 IOS 详情页" , SlotTypeEnum.NATIVE , 9150204),
    RIGHT_FUNNY_ANDROID_DETAILS_PAGE("zuiyouadx0102010000" , "最右 android 详情页" , SlotTypeEnum.NATIVE , 9150104),
    THUNDER_ANDROID_SEARCH_BANNER("zuiyouadx2104010000" , "迅雷 android 搜索页 banner" , SlotTypeEnum.BANNER , 9150303),
    THUNDER_ANDROID_DOWNLOAD_BANNER("zuiyouadx2103010000" , "迅雷 android 下载详情页 banner" , SlotTypeEnum.BANNER , 9150304),
    THUNDER_ANDROID_DOWNLOAD_NATIVE1("zuiyouadx2105010000" , "android 下载列表-下载中" , SlotTypeEnum.NATIVE , 9150307),
    THUNDER_ANDROID_DOWNLOAD_NATIVE2("zuiyouadx2106010000" , "android 下载列表-已完成" , SlotTypeEnum.NATIVE , 9150308),
    THUNDER_ANDROID_BEFORE_THE_PATCH("zuiyouadx2107010000" , "迅雷 android 前贴片 视频" , SlotTypeEnum.VIDEO , 9150305),
    THUNDER_ANDROID_AFTER_THE_PATCH("zuiyouadx2108010000" , "迅雷 android 后贴片 插屏" , SlotTypeEnum.INTERSTITIAL , 9150306),
    ;


    //最右广告唯一标识
    private final String uniquelyId;
    //广告名称
    private final String slotName;
    //广告类型
    private final SlotTypeEnum slotType;
    //adx 广告编号
    private final Integer tagid;

    ZuiYouAdaptiveEnum(String uniquelyId , String slotName , SlotTypeEnum slotType , Integer tagid){
        this.slotName = slotName;
        this.slotType = slotType;
        this.uniquelyId = uniquelyId;
        this.tagid = tagid;
    }

    public static ZuiYouAdaptiveEnum getTagid(String uniquelyId) {
        for (ZuiYouAdaptiveEnum value : ZuiYouAdaptiveEnum.values()) {
            if (value.uniquelyId.equals(uniquelyId)) {
                return value;
            }
        }
        return null;
    }
}


