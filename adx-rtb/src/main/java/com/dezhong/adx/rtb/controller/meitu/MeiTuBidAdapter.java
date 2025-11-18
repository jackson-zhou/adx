package com.dezhong.adx.rtb.controller.meitu;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.meitu.enums.MeiTuObjectEnum;
import com.dezhong.adx.rtb.controller.meitu.protobuf.MeiTuRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.index.impl.CreativeDeliveryIndex;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DateUtil;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.google.protobuf.InvalidProtocolBufferException;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.security.SignatureException;
import java.util.*;

@Component
public class MeiTuBidAdapter extends BaseBidAdapter {
    @Resource
    private CreativeDeliveryIndex creativeDeliveryIndex;
    @Resource
    private StringRedisTemplate redis;
    private final Logger templog = LoggerFactory.getLogger("temp");
    @Getter
    enum AdType {
        /**
         * 美图秀秀广告位
         **/
        MEITU_ANDROID_40(40, "美图秀秀_开屏_Android", 9570201),
        MEITU_ANDROID_800006(800006, "美图秀秀_保分插屏样式_Android", 9570202),
        MEITU_ANDROID_300004(300004, "美图秀秀_保分横版单流样式_Android", 9570203),
        MEITU_ANDROID_44(44, "美图秀秀_照片选择页_Android", 9570204),
        MEITU_ANDROID_100089(100089, "美图秀秀_相册列表页_Android", 9570205),
        MEITU_ANDROID_500002(500002, "美图秀秀_拍后确认页_Android", 9570206),
        /**
         * 美颜相机
         **/
        MEITU_ANDROID_72(72, "美颜相机_开屏_Android", 9570401),
        MEITU_ANDROID_214(214, "美颜相机_保存分享页_Android", 9570402),
        MEITU_ANDROID_88(88, "美颜相机_照片选择页_Android", 9570403),
        MEITU_ANDROID_300025(300025, "美颜相机_拍后确认页_Android", 9570404),
        /**
         * 美妆相机
         **/
        MEITU_ANDROID_63(63, "美妆相机_开屏_Android", 9570601),
        MEITU_ANDROID_65(65, "美妆相机_首屏icon_Android", 9570602),
        MEITU_ANDROID_67(67, "美妆相机_保存分享页_Android", 9570603),
        /**
         * 潮自拍
         **/
        MEITU_ANDROID_73(73, "潮自拍_开屏_Android", 9570801),
        MEITU_ANDROID_200308(200308, "潮自拍_相册列表页_Android", 9570802),
        /**
         * 美拍
         **/
        MEITU_ANDROID_140(140, "美拍_开屏_Android", 9571001),
        MEITU_ANDROID_100055(100055, "美拍_热门信息流_Android", 9571002),
        MEITU_ANDROID_100321(100321, "美拍_关注流精选_Android", 9571003),
        MEITU_ANDROID_100522(100522, "美拍_评论区banner_Android", 9571004),

//------------------------------------------上 android 下 iOS -------------------------------------------------------------

        /**
         * 美图秀秀广告位置
         **/
        MEITU_IOS_38(38, "美图秀秀_开屏_iOS", 9570301),
        MEITU_IOS_800005(800005, "美图秀秀_保分插屏样式_iOS", 9570302),
        MEITU_IOS_300003(300003, "美图相机_保分横版单流样式_iOS", 9570303),
        MEITU_IOS_45(45, "美图相机_照片选择页_iOS", 9570304),
        MEITU_IOS_100088(100088, "美图相机_相册列表页_iOS", 9570305),
        MEITU_IOS_500001(500001, "美图相机_拍后确认页_iOS", 9570306),
        /**
         * 美颜相机广告位
         **/
        MEITU_IOS_71(71, "美颜相机_开屏_iOS", 9570501),
        MEITU_IOS_213(213, "美颜相机_保存分享页_iOS", 9570502),
        MEITU_IOS_89(89, "美颜相机_照片选择页_iOS", 9570503),
        MEITU_IOS_300026(300026, "美颜相机_拍后确认页_iOS", 9570504),
        /**
         * 美妆相机
         **/
        MEITU_IOS_55(55, "美颜相机_开屏_iOS", 9570701),
        MEITU_IOS_57(57, "美颜相机_首屏icon_iOS", 9570702),
        MEITU_IOS_59(59, "美颜相机_保存分享页_iOS", 9570703),
        /**
         * 潮自拍
         **/
        MEITU_IOS_74(74, "潮自拍_开屏_iOS", 9570901),
        MEITU_IOS_200309(200309, "潮自拍_相册列表页_iOS", 9570902),
        /**
         * 美拍
         **/
        MEITU_IOS_139(139, "美拍_开屏_iOS", 9571101),
        MEITU_IOS_100054(100054, "美拍_热门信息流_iOS", 9571102),
        MEITU_IOS_100322(100322, "美拍_关注流精选_iOS", 9571103),
        MEITU_IOS_100521(100521, "美拍_评论区banner_iOS", 9571104),

//        /**
//         * 美图秀秀广告位
//         **/
//        MEITU_ANDROID_40(40, "美图秀秀_开屏_Android", 9182522),
//        MEITU_ANDROID_800006(800006, "美图秀秀_保分插屏样式_Android", 9182523),
//        MEITU_ANDROID_300004(300004, "美图秀秀_保分横版单流样式_Android", 9182524),
//        MEITU_ANDROID_44(44, "美图秀秀_照片选择页_Android", 9182525),
//        MEITU_ANDROID_100089(100089, "美图秀秀_相册列表页_Android", 9182526),
//        MEITU_ANDROID_500002(500002, "美图秀秀_拍后确认页_Android", 9182527),
//        /**
//         * 美颜相机
//         **/
//        MEITU_ANDROID_72(72, "美颜相机_开屏_Android", 9182528),
//        MEITU_ANDROID_214(214, "美颜相机_保存分享页_Android", 9182529),
//        MEITU_ANDROID_88(88, "美颜相机_照片选择页_Android", 9182530),
//        MEITU_ANDROID_300025(300025, "美颜相机_拍后确认页_Android", 9182531),
//        /**
//         * 美妆相机
//         **/
//        MEITU_ANDROID_63(63, "美妆相机_开屏_Android", 9182532),
//        MEITU_ANDROID_65(65, "美妆相机_首屏icon_Android", 9182533),
//        MEITU_ANDROID_67(67, "美妆相机_保存分享页_Android", 9182534),
//        /**
//         * 潮自拍
//         **/
//        MEITU_ANDROID_73(73, "潮自拍_开屏_Android", 9182535),
//        MEITU_ANDROID_200308(200308, "潮自拍_相册列表页_Android", 9182536),
//        /**
//         * 美拍
//         **/
//        MEITU_ANDROID_140(140, "美拍_开屏_Android", 9182537),
//        MEITU_ANDROID_100055(100055, "美拍_热门信息流_Android", 9182538),
//        MEITU_ANDROID_100321(100321, "美拍_关注流精选_Android", 9182539),
//        MEITU_ANDROID_100522(100522, "美拍_评论区banner_Android", 9182540),
//
//
//        /**
//         * 美图秀秀广告位置
//         **/
//        MEITU_IOS_38(38, "美图秀秀_开屏_iOS", 9182611),
//        MEITU_IOS_800005(800005, "美图秀秀_保分插屏样式_iOS", 9182612),
//        MEITU_IOS_300003(300003, "美图相机_保分横版单流样式_iOS", 9182615),
//        MEITU_IOS_45(45, "美图相机_照片选择页_iOS", 9182613),
//        MEITU_IOS_100088(100088, "美图相机_相册列表页_iOS", 9182614),
//        MEITU_IOS_500001(500001, "美图相机_拍后确认页_iOS", 9182616),
//        /**
//         * 美颜相机广告位
//         **/
//        MEITU_IOS_71(71, "美颜相机_开屏_iOS", 9182617),
//        MEITU_IOS_213(213, "美颜相机_保存分享页_iOS", 9182618),
//        MEITU_IOS_89(89, "美颜相机_照片选择页_iOS", 9182619),
//        MEITU_IOS_300026(300026, "美颜相机_拍后确认页_iOS", 9182620),
//        /**
//         * 美妆相机
//         **/
//        MEITU_IOS_55(55, "美颜相机_开屏_iOS", 9182621),
//        MEITU_IOS_57(57, "美颜相机_首屏icon_iOS", 9182622),
//        MEITU_IOS_59(59, "美颜相机_保存分享页_iOS", 9182623),
//        /**
//         * 潮自拍
//         **/
//        MEITU_IOS_74(74, "潮自拍_开屏_iOS", 9182624),
//        MEITU_IOS_200309(200309, "潮自拍_相册列表页_iOS", 9182625),
//        /**
//         * 美拍
//         **/
//        MEITU_IOS_139(139, "美拍_开屏_iOS", 9182626),
//        MEITU_IOS_100054(100054, "美拍_热门信息流_iOS", 9182627),
//        MEITU_IOS_100322(100322, "美拍_关注流精选_iOS", 9182628),
//        MEITU_IOS_100521(100521, "美拍_评论区banner_iOS", 9182629),
        ;

        // adx 内部广告位id
        private final Integer tagid;
        // 广告位名称
        private final String name;
        // oppo 对应的素材类型编号
        private final Integer formatType;

        AdType(Integer formatType, String name, Integer tagid) {
            this.formatType = formatType;
            this.name = name;
            this.tagid = tagid;
        }

        public static int getFormatType(Integer tagid) {
            for (MeiTuBidAdapter.AdType value : MeiTuBidAdapter.AdType.values()) {
                if (value.getTagid() != null && value.getFormatType().equals(tagid)) {
                    return value.getTagid();
                }
            }
            return 0;
        }
    }

    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.meiTuEkey, BidConfigure.meiTuIkey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    BidRequest getBidRequest(MeiTuRtb.BidRequest rtbRequest, ChannelMapIndex channelMapIndex) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(getBidId());
        bidRequest.setImp(Collections.singletonList(setImp(rtbRequest.getImp(0), bidRequest, channelMapIndex)));
        bidRequest.setApp(setApp(rtbRequest.getApp()));
        bidRequest.setDevice(setDevice(rtbRequest.getDevice()));
        return bidRequest;
    }

    private Device setDevice(MeiTuRtb.BidRequest.Device rtbDevice) {
        if (ObjectUtil.isNotEmpty(rtbDevice)) {
            Device device = Device.builder()
                    .ua(rtbDevice.getUa())
                    .ip(rtbDevice.getIp())
                    .geo(Geo.builder()
                            .lat(ObjectUtil.isNotEmpty(rtbDevice.getGeo()) ? rtbDevice.getGeo().getLat() : 0)
                            .lon(ObjectUtil.isNotEmpty(rtbDevice.getGeo()) ? rtbDevice.getGeo().getLon() : 0)
                            .build())
                    .did(rtbDevice.getDid())
                    .didmd5(rtbDevice.getDidmd5())
                    .dpidmd5(rtbDevice.getDpidmd5())
                    .carrier(MeiTuObjectEnum.carrier(rtbDevice.getCarrier()))
                    .make(rtbDevice.getMake())
                    .model(rtbDevice.getModel())
                    .osv(rtbDevice.getOsv())
                    .w(rtbDevice.getW())
                    .h(rtbDevice.getH())
                    .mac(rtbDevice.getMac())
                    .connectiontype(MeiTuObjectEnum.connectionType(rtbDevice.getConnectiontype()))
                    .oaid(rtbDevice.getOaid())
                    .caid(rtbDevice.getCaid())
                    .hmscore(rtbDevice.getHmsVersion())
                    .build();
            OsTypeEnum os = MeiTuObjectEnum.osType(rtbDevice.getOs());
            if (os == OsTypeEnum.ANDROID) {
                device.setDpid(rtbDevice.getIfa());
//                device.setOaid("a7aef15e-6fd9-a13d-e7cd-3df3ba5e8f9e");
            } else if (os == OsTypeEnum.IOS) {
                device.setIdfa(rtbDevice.getIfa());
//                device.setIdfa("7EB1485D-69E2-4411-8876-F21F60351425");
            }
            device.setOs(os);

            return device;
        }
        return null;
    }

    /**
     * 手动设置 app
     *
     * @param app MeiTuRtb.BidRequest.App
     * @return App
     */
    private App setApp(MeiTuRtb.BidRequest.App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return App.builder()
                    .id(app.getId())
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .ver(app.getVer())
                    .storeurl(app.getStoreurl())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param rtbImp          MeiTuRtb.BidRequest.Imp
     * @param bidRequest      BidRequest
     * @param channelMapIndex ChannelMapIndex
     * @return Imp
     */
    private Imp setImp(MeiTuRtb.BidRequest.Imp rtbImp, BidRequest bidRequest, ChannelMapIndex channelMapIndex) {
        Integer tagId = AdType.getFormatType(Integer.parseInt(rtbImp.getTagid()));
        if (ObjectUtil.isEmpty(tagId)) {
            return null;
        }
        Double bidFloor = rtbImp.getBidfloor();
        Imp imp = Imp.builder()
                .id(rtbImp.getId())
                .bidfloor(bidFloor.intValue())
                .tagid(tagId)
                .build();
        if (ObjectUtil.isNotEmpty(rtbImp.getPmp())) {
            MeiTuRtb.BidRequest.Imp.Pmp pmp = rtbImp.getPmp();
            if (CollectionUtil.isNotEmpty(pmp.getDealsList()) && ObjectUtil.isNotEmpty(pmp.getDeals(0))) {
                bidRequest.setDealid(pmp.getDeals(0).getId());
//                Deal deal = new Deal();
//                Double dealBidFloor = pmp.getDeals(0).getBidfloor();
//                deal.setBidfloor(dealBidFloor.intValue());
//                deal.setId(pmp.getDeals(0).getId());
//                imp.setPmp(Pmp.builder()
//                        .deals(Collections.singletonList(deal))
//                        .build());
            }
        }
//        if (ObjectUtil.isNotEmpty(rtbImp.getBanner())) {
//            MeiTuRtb.BidRequest.Imp.Banner banner = rtbImp.getBanner();
//            imp.setBanner(Banner.builder()
//                    .h(banner.getH())
//                    .w(banner.getW())
//
//                    .build());
//        }else if (ObjectUtil.isNotEmpty(rtbImp.getNative())){
//
//        }
        return imp;
    }

    /* =======================================================================以上为 - 请求封装 - ====================================================================*/

    //\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//

    /* =======================================================================以下为 - 响应封装 - ====================================================================*/

    MeiTuRtb.BidResponse getRtbResponse(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest) {
        return MeiTuRtb.BidResponse.newBuilder()
                .setId(rtbRequest.getId())
                .addSeatbid(getSeatBid(bidResponse, bidRequest, rtbRequest))
                .setBidid(rtbRequest.getImp(0).getId())
                .build();
    }

    private MeiTuRtb.BidResponse.SeatBid getSeatBid(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest) {
        return MeiTuRtb.BidResponse.SeatBid.newBuilder()
                .addBid(getBid(bidResponse, bidRequest, rtbRequest))
                .setSeat("shidai")
                .build();
    }

    private String adapterStyle(List<String> style){
        List<String> newStyle = new ArrayList<>(style);
        if (newStyle.contains("28")) {
            return "28";
        } else if (newStyle.contains("31")) {
            return "31";
        }
        Collections.shuffle(newStyle);
        return style.get(0);
    }

    private MeiTuRtb.BidResponse.SeatBid.Bid getBid(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest) {
        Map<EventTypeEnum, List<String>> map = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, null);
            map.put(item.getEvent(), callback);
        });
//        String styleId = MeiTuAdaptationObject.adapterStyle(bidResponse.getSlot(), CollectionUtil.isNotEmpty(rtbRequest.getImp(0).getStyleIdsList()) ? rtbRequest.getImp(0).getStyleIdsList() : new ArrayList<>(), bidResponse.getCreative());
        String styleId = adapterStyle(rtbRequest.getImp(0).getStyleIdsList());
        return MeiTuRtb.BidResponse.SeatBid.Bid.newBuilder()
                .setId(rtbRequest.getImp(0).getId())
                .setImpid(rtbRequest.getImp(0).getId())
                .setPrice(bidResponse.getRealBidPrice())
//                .setAdid(rtbRequest.getImp(0).getTagid())
                .setNurl(Objects.requireNonNull(macroSubstitution(getTrackerUrlEncode(bidRequest, bidResponse, new Track(EventTypeEnum.WIN, null)), null)).get(0))
                .setAdid(getMeiTuCreatiMeiveMd5(bidResponse, bidRequest))
                .setDealid(StringUtils.hasText(bidRequest.getDealid()) ? bidRequest.getDealid() : "")
                .setStyleId(styleId)
                .addAllImpTrackUrls(map.get(EventTypeEnum.IMP))
                .setAdmNative(getNativeResponse(bidResponse, bidRequest, rtbRequest, map))
//                .setCrid(getMeiTuCreatiMeiveMd5(bidResponse, bidRequest))
                .build();
    }

    private MeiTuRtb.NativeResponse getNativeResponse(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest, Map<EventTypeEnum, List<String>> map) {
        return MeiTuRtb.NativeResponse.newBuilder()
                .addAllAssets(getAsset(bidResponse, bidRequest, rtbRequest, map))
                .addAllImptrackers(map.get(EventTypeEnum.IMP))
                .setLink(getLink(bidResponse, bidRequest, rtbRequest, map))
                .build();
    }

    private MeiTuRtb.NativeResponse.Link getLink(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest, Map<EventTypeEnum, List<String>> map) {
        MeiTuRtb.NativeResponse.Link.Builder link = MeiTuRtb.NativeResponse.Link.newBuilder()
                .addAllClicktrackers(map.get(EventTypeEnum.CLICK))
//                .setUrl(StringUtils.hasText(bidResponse.getCreativeDelivery().getDpAddress()) ? bidResponse.getCreativeDelivery().getDpAddress() : bidResponse.getCreativeDelivery().getLandingPage())
                .setUrl(StringUtils.hasText(bidResponse.getCreative().getDeeplink()) ? bidResponse.getCreative().getDeeplink() : bidResponse.getCreative().getClickUrl())
                .addAllDplinktrackers(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.DP_SUCC)) ? mtDp(map.get(EventTypeEnum.DP_SUCC)) : new ArrayList<>())
                .setFallback(StringUtils.hasText(bidResponse.getCreative().getDeeplink()) ? bidResponse.getCreative().getClickUrl() : "");
//                .setFallback(StringUtils.hasText(bidResponse.getCreativeDelivery().getDpAddress()) ? bidResponse.getCreativeDelivery().getLandingPage() : "");
//        log.info("url：{}", mtDp(map.get(EventTypeEnum.DP_SUCC)));

        //判断是否下载地址
        if (StringUtils.hasText(bidResponse.getCreative().getAppPkg())) {
            link.setDownload(MeiTuRtb.NativeResponse.Link.Download.newBuilder()
                    .setPackageName(StringUtils.hasText(bidResponse.getCreative().getAppPkg()) ? bidResponse.getCreative().getAppPkg() : "")
                    .setAppName(StringUtils.hasText(bidResponse.getCreative().getAppName()) ? bidResponse.getCreative().getAppName() : "")
                    .addAllDownloadBeginUrl(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.DOWN_START)) ? map.get(EventTypeEnum.DOWN_START) : new ArrayList<>())
                    .addAllDownloadSuccUrl(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.DOWN_END)) ? map.get(EventTypeEnum.DOWN_END) : new ArrayList<>())
                    .addAllInstallBeginUrl(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.INSTALL_START)) ? map.get(EventTypeEnum.INSTALL_START) : new ArrayList<>())
                    .addAllInstallSuccUrl(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.INSTALL_END)) ? map.get(EventTypeEnum.INSTALL_END) : new ArrayList<>())
                    .addAppPermission(MeiTuRtb.NativeResponse.Link.AppPermission.newBuilder()
                            .setDescribe(StringUtils.hasText(bidResponse.getCreative().getAppUserRights()) ? bidResponse.getCreative().getAppUserRights() : "")
                            .build())
//                    .setDetailUrl(StringUtils.hasText(bidResponse.getCreativeDelivery().getDpAddress()) ? bidResponse.getCreativeDelivery().getLandingPage() : "")
                    .setDetailUrl(StringUtils.hasText(bidResponse.getCreative().getDeeplink()) ? bidResponse.getCreative().getClickUrl() : "")
                    .setVersionCode(StringUtils.hasText(bidResponse.getCreative().getAppVersionCode()) ? bidResponse.getCreative().getAppVersionCode() : "")
                    .build());
        }
//        else {
//            link.setFallback(StringUtils.hasText(bidResponse.getCreative().getDeeplink()) ? bidResponse.getCreative().getClickUrl() : "");
//        }
        return link.build();
    }


    private List<MeiTuRtb.NativeResponse.Asset> getAsset(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest, Map<EventTypeEnum, List<String>> map) {
        List<MeiTuRtb.NativeResponse.Asset> assetList = new ArrayList<>();
        if (StringUtils.hasText(bidResponse.getCreative().getTitle())) {
            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                    .setId(3)
                    .setTitle(MeiTuRtb.NativeResponse.Asset.Title.newBuilder()
                            .setText(bidResponse.getCreative().getTitle())
                            .build())
                    .build());
        }
        if (StringUtils.hasText(bidResponse.getCreative().getTextDesc())) {
            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                    .setId(4)
                    .setData(MeiTuRtb.NativeResponse.Asset.Data.newBuilder()
                            .setValue(bidResponse.getCreative().getTextDesc())
                            .build())
                    .build());
        }else {
            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                    .setId(4)
                    .setData(MeiTuRtb.NativeResponse.Asset.Data.newBuilder()
                            .setValue(bidResponse.getCreative().getTitle())
                            .build())
                    .build());
        }
        if (StringUtils.hasText(bidResponse.getCreative().getVideoUrl())) {
            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                    .setId(8)
                    .setVideo(MeiTuRtb.NativeResponse.Asset.Video.newBuilder()
                            .setUrl(bidResponse.getCreative().getVideoUrl())
                            .setW(ObjectUtil.isNotEmpty(bidResponse.getCreative().getVideoWidth()) ? bidResponse.getCreative().getVideoWidth() : 0)
                            .setH(ObjectUtil.isNotEmpty(bidResponse.getCreative().getVideoHeight()) ? bidResponse.getCreative().getVideoHeight() : 0)
                            .build())
                    .build());
        }
        if (CollectionUtil.isNotEmpty(bidResponse.getCreative().getImgUrl())) {
            if (adaptationStyle(rtbRequest.getImp(0).getTagid()).equals(2)) {
                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                        .setId(1)
                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
                                .setUrl("https://static.timewit.cn/image/20230322/ffd1eb38e14f4cd3a1797209e230322Logo.png")
                                .setW(100)
                                .setH(100)
                                .build())
                        .build());
                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                        .setId(2)
                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
                                .setUrl(bidResponse.getCreative().getImgUrl().get(0))
                                .setW(ObjectUtil.isNotEmpty(bidResponse.getCreative().getWidth()) ? bidResponse.getCreative().getWidth() : 0)
                                .setH(ObjectUtil.isNotEmpty(bidResponse.getCreative().getHeight()) ? bidResponse.getCreative().getHeight() : 0)
                                .build())
                        .build());
            }else if (adaptationStyle(rtbRequest.getImp(0).getTagid()).equals(1)) {
                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                        .setId(1)
                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
                                .setUrl(bidResponse.getCreative().getImgUrl().get(0))
                                .setW(ObjectUtil.isNotEmpty(bidResponse.getCreative().getWidth()) ? bidResponse.getCreative().getWidth() : 0)
                                .setH(ObjectUtil.isNotEmpty(bidResponse.getCreative().getHeight()) ? bidResponse.getCreative().getHeight() : 0)
                                .build())
                        .build());
                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                        .setId(5)
                        .setData(MeiTuRtb.NativeResponse.Asset.Data.newBuilder()
                                .setValue("点击参与")
                                .build())
                        .build());
            }else {
                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
                        .setId(2)
                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
                                .setUrl(bidResponse.getCreative().getImgUrl().get(0))
                                .setW(ObjectUtil.isNotEmpty(bidResponse.getCreative().getWidth()) ? bidResponse.getCreative().getWidth() : 0)
                                .setH(ObjectUtil.isNotEmpty(bidResponse.getCreative().getHeight()) ? bidResponse.getCreative().getHeight() : 0)
                                .build())
                        .build());
            }
        }
        return assetList;
    }

//    private List<MeiTuRtb.NativeResponse.Asset> getAsset(BidResponse bidResponse, BidRequest bidRequest, MeiTuRtb.BidRequest rtbRequest, Map<EventTypeEnum, List<String>> map) {
//        List<MeiTuRtb.NativeResponse.Asset> assetList = new ArrayList<>();
//        if (StringUtils.hasText(bidResponse.getCreativeDelivery().getTitle())) {
//            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                    .setId(3)
//                    .setTitle(MeiTuRtb.NativeResponse.Asset.Title.newBuilder()
//                            .setText(bidResponse.getCreative().getTitle())
//                            .build())
//                    .build());
//        }
//        if (StringUtils.hasText(bidResponse.getCreativeDelivery().getTextDesc())) {
//            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                    .setId(4)
//                    .setData(MeiTuRtb.NativeResponse.Asset.Data.newBuilder()
//                            .setValue(bidResponse.getCreativeDelivery().getTextDesc())
//                            .build())
//                    .build());
//        }
//        if (StringUtils.hasText(bidResponse.getCreativeDelivery().getVideoUrl())) {
//            assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                    .setId(8)
//                    .setVideo(MeiTuRtb.NativeResponse.Asset.Video.newBuilder()
//                            .setUrl(bidResponse.getCreativeDelivery().getVideoUrl())
//                            .setW(ObjectUtil.isNotEmpty(bidResponse.getCreativeDelivery().getVideoWidth()) ? bidResponse.getCreativeDelivery().getVideoWidth() : 0)
//                            .setH(ObjectUtil.isNotEmpty(bidResponse.getCreativeDelivery().getVideoHeight()) ? bidResponse.getCreativeDelivery().getVideoHeight() : 0)
//                            .build())
//                    .build());
//        }
//        if (StringUtils.hasText(bidResponse.getCreativeDelivery().getImgUrl())) {
//            //            if (bidResponse.getCreative().getImgUrl().size() > 1) {
////                idType = 10;
////            } else if (StringUtils.hasText(bidResponse.getCreativeDelivery().getVideoUrl())) {
////                idType = 9;
////            }
//            if (adaptationStyle(rtbRequest.getImp(0).getTagid()).equals(2)) {
//                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                        .setId(1)
//                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
//                                .setUrl("https://static.timewit.cn/image/20230322/ffd1eb38e14f4cd3a1797209e230322Logo.png")
//                                .setW(100)
//                                .setH(100)
//                                .build())
//                        .build());
//                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                        .setId(2)
//                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
//                                .setUrl(bidResponse.getCreativeDelivery().getImgUrl())
//                                .setW(StringUtils.hasText(bidResponse.getCreativeDelivery().getWidth()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getWidth()) : 0)
//                                .setH(StringUtils.hasText(bidResponse.getCreativeDelivery().getHeight()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getHeight()) : 0)
//                                .build())
//                        .build());
//            }else if (adaptationStyle(rtbRequest.getImp(0).getTagid()).equals(1)) {
//                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                        .setId(1)
//                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
//                                .setUrl(bidResponse.getCreativeDelivery().getImgUrl())
//                                .setW(StringUtils.hasText(bidResponse.getCreativeDelivery().getWidth()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getWidth()) : 0)
//                                .setH(StringUtils.hasText(bidResponse.getCreativeDelivery().getHeight()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getHeight()) : 0)
//                                .build())
//                        .build());
//                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                        .setId(5)
//                        .setData(MeiTuRtb.NativeResponse.Asset.Data.newBuilder()
//                                .setValue("点击参与")
//                                .build())
//                        .build());
//            }else {
//                assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
//                        .setId(2)
//                        .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
//                                .setUrl(bidResponse.getCreativeDelivery().getImgUrl())
//                                .setW(StringUtils.hasText(bidResponse.getCreativeDelivery().getWidth()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getWidth()) : 0)
//                                .setH(StringUtils.hasText(bidResponse.getCreativeDelivery().getHeight()) ? Integer.parseInt(bidResponse.getCreativeDelivery().getHeight()) : 0)
//                                .build())
//                        .build());
//            }
//
//
//
////            bidResponse.getCreative().getImgUrl().forEach(img -> assetList.add(MeiTuRtb.NativeResponse.Asset.newBuilder()
////                    .setId(finalIdType)
////                    .setImg(MeiTuRtb.NativeResponse.Asset.Image.newBuilder()
////                            .setUrl(img)
////                            .setH(ObjectUtil.isNotEmpty(bidResponse.getCreative().getHeight()) ? bidResponse.getCreative().getHeight() : 0)
////                            .setW(ObjectUtil.isNotEmpty(bidResponse.getCreative().getWidth()) ? bidResponse.getCreative().getWidth() : 0)
////                            .build())
////                    .build()));
//        }
//        return assetList;
//    }

    private Integer adaptationStyle(String meiTuTagid) {
        switch (meiTuTagid) {
            case "44":
            case "45":
            case "88":
            case "89":
            case "100088":
            case "100089":
            case "300025":
            case "300026":
            case "500001":
            case "500002":
                return 1;
            case "300003":
            case "300004":
            case "213":
            case "214":
                return 2;
            default:
                return 3;
        }
    }

    public static Integer getWinPrice(String ap) throws SignatureException {
        Long Price = clickCrypto.decodePriceMicros(ap);
        return Price.intValue();
    }

    private List<String> mtDp(List<String> dpLinks) {
        List<String> dpLink = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(dpLinks)) {
            dpLinks.forEach(url -> {
                if (url.contains("127.0.0.1:8082") || url.contains("adx.timewit.cn") || url.contains("123.56.162.212:8085")) {
                    dpLink.add(url + "&mt_dp=__DP_RESULT__");
                } else {
                    dpLink.add(url);
                }
            });
        }
        return dpLink;
    }

    /**
     * 获取创意信息
     * 1、根据 slotId_dspSlotId_素材md5值，判断改创意是否提交 oppo 审核过了
     * 2、如果没有审核，则将数据放到 redis，由 adx-admin 后台系统定时获取提交给 oppo
     * 3、如果审核通过，这将素材设置到 BidResponse
     */
    public boolean getCreative(BidResponse bidding, BidRequest bidRequest) {
        Slot slot = bidding.getSlot();

        //if (SlotTypeEnum.BANNER.getIndex().equals(slot.getSlotTypeId()) ||
        //        SlotTypeEnum.INTERSTITIAL.getIndex().equals(slot.getSlotTypeId())) {
        //    return false;
        //}
        Creative creative = bidding.getCreative();
        String crmd5 = getMeiTuCreatiMeiveMd5(bidding, bidRequest);
        String key = slot.getSlotId() + "_" + slot.getDspSlotId() + "_" + crmd5;
        CreativeDelivery creativeDelivery = creativeDeliveryIndex.get(key);
        if (creativeDelivery == null) {
            // 如果有添加过该创意
            if (redis.opsForHash().hasKey(RedisConstants.CREATIVE_PUSH_START, key)) {
                templog.info("meitu_channel 有填充的 slot：{}，key：{}",bidRequest.getImp().get(0).getTagid(), key);
//                log.info("meitu creative submit review crmd5:{}", key);
                return true;
            }
            creativeDelivery = new CreativeDelivery();
            creativeDelivery.setSlotId(slot.getSlotId());
            creativeDelivery.setDspSlotId(slot.getDspSlotId());
            creativeDelivery.setImgUrl(CollectionUtil.join(creative.getImgUrl(), ","));
            creativeDelivery.setTitle(creative.getTitle());
            creativeDelivery.setTextDesc(creative.getTextDesc());
            creativeDelivery.setBrand(creative.getLogoSource());
            creativeDelivery.setDpAddress(creative.getDeeplink());
            creativeDelivery.setLandingPage(creative.getClickUrl());
            creativeDelivery.setCrid(bidding.getCrid());
            creativeDelivery.setDspId(slot.getDspId());
            creativeDelivery.setCreativeType(slot.getSlotTypeId());
            creativeDelivery.setCrmd5(crmd5);
            creativeDelivery.setAppPkg(creative.getAppPkg());
            redis.opsForHash().putIfAbsent(RedisConstants.CREATIVE_PUSH, crmd5, JSON.toJSONString(creativeDelivery));
            redis.opsForHash().putIfAbsent(RedisConstants.CREATIVE_PUSH_START, key, DateUtil.today());
            templog.info("meitu creative pust:{}", JSON.toJSONString(creativeDelivery));
            templog.info("meitu_channel 有填充的 slot：{}，创意Id获取空：{}",bidRequest.getImp().get(0).getTagid(), crmd5);
            return true;
        } else {
            if (StringUtils.hasText(creative.getAppPkg())) {
                creativeDelivery.setAppPkg(creative.getAppPkg());
            }
            bidding.setCreativeDelivery(creativeDelivery);
            return false;
        }
    }


    /**
     * 生成创意唯一id
     *
     * @param bidding bidRequest
     * @return 唯一id
     */
    public String getMeiTuCreatiMeiveMd5(BidResponse bidding, BidRequest bidRequest) {
        Creative creative = bidding.getCreative();
        StringJoiner target = new StringJoiner(",");
        target.add(String.valueOf(bidding.getSlot().getSlotId()));
        target.add(String.valueOf(bidding.getSlot().getDspSlotId()));
        if (StringUtils.hasText(creative.getAppPkg())) {
            target.add(creative.getAppPkg());
//            if (StringUtils.hasText(creative.getOppoChannel())) {
//                target.add(creative.getOppoChannel());
//            }
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            for (String img : creative.getImgUrl()) {
                int finishIndex = !img.contains("?") ? img.length() : img.indexOf("?");
                target.add(img.substring(0, finishIndex));
            }
        }
//
//        String crMd5 = DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8)) + "_" + (bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS) ? "ios" : "android");
//        if (ThreadLocalRandom.current().nextInt(10) > 5 && bidding.getSlot().getSlotTypeId().equals(2)){
//            return  crMd5 + "_mt_shake_splash";
//        }
        return DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8)) + "_" + (bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS) ? "ios" : "android");
    }

    public static void main(String[] args) throws InvalidProtocolBufferException {
        List<String> aa = new ArrayList<>();
        System.out.println(aa.size());
//        String reqJson = "{ \"id\": \"D1C3568E-DC83-40BD-B1EE-4AC742BC6B75\", \"imp\": [ { \"id\": \"5e2d4540-342c-493a-98ee-1c618b0247f7\", \"tagid\": \"176\", \"bidfloor\": 1200, \"iframebuster\": [ ], \"pmp\": { \"deals\": [ { \"id\": \"meitu_xxx\", \"bidfloor\": 1200, \"wseat\": [ ], \"wadomain\": [ ] } ] }, \"native\": { \"request_native\": { \"assets\": [ { \"id\": 1, \"img\": { \"type\": 1, \"w\": 100, \"h\": 100, \"mimes\": [ ] } }, { \"id\": 2, \"img\": { \"type\": 3, \"w\": 640, \"h\": 900, \"mimes\": [ ] } }, { \"id\": 3, \"title\": { \"len\": 30 } }, { \"id\": 4, \"data\": { \"type\": 2, \"len\": 100 } }, { \"id\": 5, \"data\": { \"type\": 12, \"len\": 10 } }, { \"id\": 8, \"video\": { \"w\": 100, \"h\": 200 } } ] }, \"api\": [ ], \"battr\": [ ] } } ], \"app\": { \"cat\": [ ], \"sectioncat\": [ ], \"pagecat\": [ ], \"ver\": \"6.9.7\", \"bundle\": \"com.meitu.mtxx\" }, \"device\": { \"ua\": \"Mozilla/5.0 (iPhone; CPU iPhone OS 11_4 like Mac OS X) AppleWebKit/6 05.1.15 (KHTML, like Gecko) Mobile/15F79 CreativeMall/6.9.7com.meitu.mtxx/6.9. 7 (iOS11.4)/lang:zh_CN\", \"ip\": \"222.83.132.149\", \"didsha1\": \"2cb6f19163b80dbd37a2fb195113b89ee1c37a86\", \"didmd5\": \"7f431997b410a9dd05bc1aab1e8f0772\", \"carrier\": \"460\", \"language\": \"zh-Hans-CN\", \"model\": \"iPhone8,1\", \"os\": \"iOS\", \"osv\": \"11.4\", \"connectiontype\": 2, \"ifa\": \"89AAFF34-3B25-48FB-843D-4AF47BC52DC3\", \"macsha1\": \"c1976429369bfe063ed8b3409db7c7e7d87196d9\", \"macmd5\": \"0f607264fc6318a92b9e13c65db7cd3c\" }, \"wseat\": [ ], \"cur\": [ ], \"bcat\": [ ], \"badv\": [ ], \"bapp\": [ ] }";
//        MeiTuRtb.BidRequest.Builder builder = MeiTuRtb.BidRequest.newBuilder();
//        JsonFormat.parser().merge(reqJson, builder);
//        System.out.println(JsonFormat.printer().preservingProtoFieldNames().print(builder));
//
//价格
//        System.out.println(clickCrypto.decodePriceMicros("W0MurQAE0MEAAAAAAAAAAB95lZS2Do1SAA7qCw=="));
    }

}
