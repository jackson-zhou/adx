package com.dezhong.adx.rtb.controller.meitumax;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.bean.index.CreativeDelivery;
import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.meitumax.enums.MeiTuMaxMatchObject;
import com.dezhong.adx.rtb.controller.meitumax.protobuf.MeiTuMaxRtb;
import com.dezhong.adx.rtb.index.impl.ChannelMapIndex;
import com.dezhong.adx.rtb.index.impl.CreativeDeliveryIndex;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DateUtil;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.ObjectUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.Getter;
import org.codehaus.groovy.tools.StringHelper;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.security.SignatureException;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

/**
 * @author by szl on 2023/2/20 18:44.
 */
@Component
public class MeiTuMaxAdapter extends BaseBidAdapter {

    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.meiTuMaxEkey, BidConfigure.meiTuMaxIkey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    @Getter
//    enum AdType {
//        //android 正常样式适配
//        MEIYANXIANGJI_ANDROID_40("40", "美图相机_开屏_Android", 9184705),
//        MEIYANXIANGJI_ANDROID_300004("300004", "美图相机_保分横版单流样式_Android", 9184704),
//        //        MEIYANXIANGJI_ANDROID_800006(800006, "美图相机_保存分享页弹窗_Android", 9182507),
////        MEIYANXIANGJI_ANDROID_100426(100426, "美图相机_一键配方（二排）_Android", 9182508),
//        MEIYANXIANGJI_ANDROID_72("72", "美颜相机_开屏_Android", 9182509),
//        //        MEIYANXIANGJI_ANDROID_100020(100020, "美颜相机_首页背景板_Android", 9182510),
//        MEIYANXIANGJI_ANDROID_140("140", "美拍_开屏_Android", 9182511),
//        MEIYANXIANGJI_ANDROID_73("73", "潮自拍_开屏_Android", 9182512),
//        MEIYANXIANGJI_ANDROID_63("63", "美妆相机_开屏_Android", 9182513),
//        //android 摇一摇样式适配
//        MEIYANXIANGJI_ANDROID_40_YIY("40_YIY", "美图相机_开屏_Android_YIY", 9182514),
//        MEIYANXIANGJI_ANDROID_72_YIY("72_YIY", "美颜相机_开屏_AndroidYIY", 9182518),
//        MEIYANXIANGJI_ANDROID_140_YIY("140_YIY", "美拍_开屏_AndroidYIY", 9182515),
//        MEIYANXIANGJI_ANDROID_73_YIY("73_YIY", "潮自拍_开屏_AndroidYIY", 9182516),
//        MEIYANXIANGJI_ANDROID_63_YIY("63_YIY", "美妆相机_开屏_AndroidYIY", 9182517),
//
//
//        MEIYANXIANGJI_IOS_38("38", "美图相机_开屏_iOS", 9182602),
//        MEIYANXIANGJI_IOS_300003("300003", "美图相机_保分横版单流样式_iOS", 9182603),
//        //        MEIYANXIANGJI_IOS_800005(800005, "美图相机_保存分享页弹窗_iOS", 9182604),
////        MEIYANXIANGJI_IOS_100425(100425, "美图相机_一键配方（二排）_iOS", 9182605),
//        MEIYANXIANGJI_IOS_71("71", "美颜相机_开屏_iOS", 9182606),
//        //        MEIYANXIANGJI_IOS_100019(100019, "美颜相机_首页背景板_iOS", 9182607),
//        MEIYANXIANGJI_IOS_139("139", "美拍_开屏_iOS", 9182608),
//        MEIYANXIANGJI_IOS_74("74", "潮自拍_开屏_iOS", 9182609),
//        MEIYANXIANGJI_IOS_55("55", "美妆相机_开屏_iOS", 9182610),
//
//        ;
//
//        // adx 内部广告位id
//        private final Integer tagid;
//        // 广告位名称
//        private final String name;
//        // oppo 对应的素材类型编号
//        private final String formatType;
//
//        AdType(String formatType, String name, Integer tagid) {
//            this.formatType = formatType;
//            this.name = name;
//            this.tagid = tagid;
//        }
//
//        public static int getFormatType(String formatType) {
//            for (MeiTuMaxAdapter.AdType value : MeiTuMaxAdapter.AdType.values()) {
//                if (value.getFormatType() != null && formatType.equals(value.getFormatType())) {
//                    return value.getTagid();
//                }
//            }
//            return 0;
//        }
//    }

    @Resource
    private CreativeDeliveryIndex creativeDeliveryIndex;
    @Resource
    private StringRedisTemplate redis;

    BidRequest getBidRequest(MeiTuMaxRtb.BidRequest rtbRequest, ChannelMapIndex channelMapIndex) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(rtbRequest.getId());
        bidRequest.setImp(Collections.singletonList(setImp(rtbRequest.getImp(0), channelMapIndex, bidRequest)));
        bidRequest.setApp(setApp(rtbRequest.getApp()));
        bidRequest.setDevice(setDevice(rtbRequest.getDevice()));
        bidRequest.setTest(rtbRequest.getTest() ? 1 : 0);
        return bidRequest;
    }

    /**
     * 手动设置 Device 实体
     *
     * @param rtbDevice MeiTuMaxRtb.BidRequest.Device
     * @return Device
     */
    private Device setDevice(MeiTuMaxRtb.BidRequest.Device rtbDevice) {
        if (ObjectUtil.isNotEmpty(rtbDevice)) {
            Device device = Device.builder()
                    .ua(rtbDevice.getUa())
                    .ip(rtbDevice.getIp())
                    .geo(Geo.builder()
                            .lat(ObjectUtil.isNotEmpty(rtbDevice.getGeo()) ? rtbDevice.getGeo().getLat() : 0)
                            .lon(ObjectUtil.isNotEmpty(rtbDevice.getGeo()) ? rtbDevice.getGeo().getLon() : 0)
                            .build())
                    .didmd5(rtbDevice.getDidmd5())
                    .dpidmd5(rtbDevice.getDpidmd5())
                    .carrier(MeiTuMaxMatchObject.matchCarrierType(rtbDevice.getCarrier()))
                    .language(rtbDevice.getLanguage())
                    .make(rtbDevice.getMake())
                    .model(rtbDevice.getModel())
                    .os(MeiTuMaxMatchObject.matchOsType(rtbDevice.getOs()))
                    .osv(rtbDevice.getOsv())
                    .w(rtbDevice.getW())
                    .connectiontype(MeiTuMaxMatchObject.matchConnectionType(rtbDevice.getConnectiontype()))
                    .macmd5(rtbDevice.getMacmd5())
                    .mac(rtbDevice.getMac())
                    .did(rtbDevice.getDid())
                    .oaid(rtbDevice.getOaid())
                    .build();
            if (device.getOs().equals(OsTypeEnum.ANDROID)) {
                device.setDpid(rtbDevice.getIfa());
            } else if (device.getOs().equals(OsTypeEnum.IOS)) {
                device.setIdfa(rtbDevice.getIfa());
            }
            return device;
        }
        return null;
    }

    /**
     * 手动设置 App 实体
     *
     * @param rtbApp MeiTuMaxRtb.BidRequest.App
     * @return App
     */
    private App setApp(MeiTuMaxRtb.BidRequest.App rtbApp) {
        if (ObjectUtil.isNotEmpty(rtbApp)) {
            return App.builder()
                    .id(rtbApp.getId())
                    .name(rtbApp.getName())
                    .ver(rtbApp.getVer())
                    .bundle(rtbApp.getBundle())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp实体
     *
     * @param rtbImp          MeiTuMaxRtb.BidRequest.Imp
     * @param channelMapIndex ChannelMapIndex
     * @return Imp
     */
    private Imp setImp(MeiTuMaxRtb.BidRequest.Imp rtbImp, ChannelMapIndex channelMapIndex, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(rtbImp) && ObjectUtil.isNotEmpty(channelMapIndex)) {
            Integer tagid = channelMapIndex.get(rtbImp.getTagid());
            if (ObjectUtil.isEmpty(tagid)) {
                return null;
            }
            Imp imp = Imp.builder()
                    .id(rtbImp.getId())
                    .tagid(tagid)
                    .build();

            try {
                if (!ObjectUtils.isEmpty(rtbImp.getPmp()) && !ObjectUtils.isEmpty(rtbImp.getPmp().getDeals(0)) && !ObjectUtils.isEmpty(rtbImp.getPmp().getDeals(0).getId())) {
                    bidRequest.setDealid(rtbImp.getPmp().getDeals(0).getId());
                }
            } catch (Exception e) {
                log.info("{}", e.getMessage());
            }

            if (rtbImp.getBidfloor() > 0) {
                Double price = rtbImp.getBidfloor();
                Deal deal = new Deal();
                deal.setBidfloor(price.intValue());
                imp.setPmp(Pmp.builder().deals(Collections.singletonList(deal)).build());
            }
            return imp;
        }
        return null;
    }

    /* =======================================================================以上为 - 请求封装 - ====================================================================*/

    //\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//\//

    /* =======================================================================以下为 - 响应封装 - ====================================================================*/

    MeiTuMaxRtb.BidResponse getRtbResponse(BidResponse bidResponse, BidRequest bidRequest, MeiTuMaxRtb.BidRequest rtbRequest) {
        return MeiTuMaxRtb.BidResponse.newBuilder()
                .setId(rtbRequest.getId())
                .setBidid(rtbRequest.getImp(0).getId())
                .addSeatbid(getSeatBid(bidResponse, bidRequest, rtbRequest))
                .build();
    }

    private MeiTuMaxRtb.BidResponse.SeatBid getSeatBid(BidResponse bidResponse, BidRequest bidRequest, MeiTuMaxRtb.BidRequest rtbRequest) {
        return MeiTuMaxRtb.BidResponse.SeatBid.newBuilder()
                .addBid(getBid(bidResponse, bidRequest, rtbRequest))
                .setSeat("shidai")
                .build();
    }

    private MeiTuMaxRtb.BidResponse.SeatBid.Bid getBid(BidResponse bidResponse, BidRequest bidRequest, MeiTuMaxRtb.BidRequest rtbRequest) {
        Map<EventTypeEnum, List<String>> map = new HashMap<>();
        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, null);
            map.put(item.getEvent(), callback);
        });
        String crid = getMeiTuCreatiMeiveMd5(bidResponse, bidRequest);
        MeiTuMaxRtb.BidResponse.SeatBid.Bid.Builder bid = MeiTuMaxRtb.BidResponse.SeatBid.Bid.newBuilder()
                .setId(rtbRequest.getId())
                .setImpid(rtbRequest.getImp(0).getId())
                .setPrice(bidResponse.getRealBidPrice())
                .setAdid(rtbRequest.getImp(0).getTagid())
                .setNurl(bidResponse.getNurl())
                .setCrid(crid)
                .setDealid(StringUtils.hasText(bidRequest.getDealid()) ? bidRequest.getDealid() : "0")
                .setAdmNative(getAdmNative(bidResponse, bidRequest, rtbRequest, map))
                .addAllImpTrackUrls(map.get(EventTypeEnum.IMP));
//        ThreadLocalRandom.current().nextInt(10) > 5
        if (crid.contains("mt_shake_splash")) {
            bid.setTemplateId("mt_shake_splash");
        }
        return bid.build();
    }

    private MeiTuMaxRtb.NativeResponse getAdmNative(BidResponse bidResponse, BidRequest bidRequest, MeiTuMaxRtb.BidRequest rtbRequest, Map<EventTypeEnum, List<String>> map) {
        MeiTuMaxRtb.NativeResponse.Builder natives = MeiTuMaxRtb.NativeResponse.newBuilder()
                .addAllAssets(getAssets(bidResponse.getCreativeDelivery(), map))
                .addAllImptrackers(map.get(EventTypeEnum.IMP))
                .setLink(getLink(map, bidResponse));
        return natives.build();
    }

    private List<MeiTuMaxRtb.NativeResponse.Asset> getAssets(CreativeDelivery creativeDelivery, Map<EventTypeEnum, List<String>> map) {
        List<MeiTuMaxRtb.NativeResponse.Asset> assets = new ArrayList<>();
        //标题设置
        if (StringUtils.hasText(creativeDelivery.getTitle())) {
            assets.add(MeiTuMaxRtb.NativeResponse.Asset.newBuilder()
                    .setId(3)
                    .setTitle(MeiTuMaxRtb.NativeResponse.Asset.Title.newBuilder()
                            .setText(creativeDelivery.getTitle())
                            .build())
                    .build());
        }
        //描述文本设置
        if (StringUtils.hasText(creativeDelivery.getTextDesc())) {
            assets.add(MeiTuMaxRtb.NativeResponse.Asset.newBuilder()
                    .setId(4)
                    .setData(MeiTuMaxRtb.NativeResponse.Asset.Data.newBuilder()
                            .setValue(creativeDelivery.getTextDesc())
                            .build())
                    .build());
        }
        //图片设置
        if (StringUtils.hasText(creativeDelivery.getImgUrl())) {
            //单图设置
            if (StringUtils.hasText(creativeDelivery.getImgUrl())) {
                assets.add(MeiTuMaxRtb.NativeResponse.Asset.newBuilder()
                        .setId(2)
                        .setImg(MeiTuMaxRtb.NativeResponse.Asset.Image.newBuilder()
                                .setUrl(creativeDelivery.getImgUrl())
                                .setH(StringUtils.hasText(creativeDelivery.getHeight()) ? Integer.parseInt(creativeDelivery.getHeight()) : 0)
                                .setW(StringUtils.hasText(creativeDelivery.getWidth()) ? Integer.parseInt(creativeDelivery.getWidth()) : 0)
                                .build())
                        .build());
            }
//            else {
//                //多图设置
//                List<MeiTuMaxRtb.NativeResponse.Asset.Image> mtImgs = new ArrayList<>();
//                creative.getImgUrl().forEach(url -> {
//                    mtImgs.add(MeiTuMaxRtb.NativeResponse.Asset.Image.newBuilder()
//                            .setUrl(url)
//                            .setH(creative.getHeight())
//                            .setW(creative.getWidth())
//                            .build());
//                });
//                assets.add(MeiTuMaxRtb.NativeResponse.Asset.newBuilder()
//                        .setId(2)
//                        .setGroupimg(MeiTuMaxRtb.NativeResponse.Asset.GroupImage.newBuilder()
//                                .addAllImg(mtImgs)
//                                .build())
//                        .build());
//            }
        }
//        //视频设置
//        if (StringUtils.hasText(creative.getVideoUrl())) {
//            assets.add(MeiTuMaxRtb.NativeResponse.Asset.newBuilder()
//                    .setId()
//                    .setVideo(MeiTuMaxRtb.NativeResponse.Asset.Video.newBuilder()
//                            .setUrl(creative.getVideoUrl())
//                            .setDuration(creative.getDuration())
//                            .setW(creative.getVideoWidth())
//                            .setH(creative.getVideoHeight())
//                            .build())
//                    .build());
//        }
        return assets;
    }

    private MeiTuMaxRtb.NativeResponse.Link getLink(Map<EventTypeEnum, List<String>> map, BidResponse bidResponse) {
        Creative creative = bidResponse.getCreative();
        MeiTuMaxRtb.NativeResponse.Link.Builder link = MeiTuMaxRtb.NativeResponse.Link.newBuilder()
                .setUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getDeeplink() : bidResponse.getCreativeDelivery().getLandingPage())
                .addAllClicktrackers(map.get(EventTypeEnum.CLICK))
                .addAllDplinktrackers(CollectionUtil.isNotEmpty(map.get(EventTypeEnum.DP_SUCC)) ? mtDp(map.get(EventTypeEnum.DP_SUCC)) : new ArrayList<>())
                .setFallback(StringUtils.hasText(creative.getDeeplink()) ? bidResponse.getCreativeDelivery().getLandingPage() : "");

        if (StringUtils.hasText(creative.getAppPkg())) {
            link.setDownload(MeiTuMaxRtb.NativeResponse.Link.Download.newBuilder()
                    .setPackageName(StringUtils.hasText(creative.getAppPkg()) ? creative.getAppPkg() : "")
                    .setAppName(StringUtils.hasText(creative.getAppName()) ? creative.getAppName() : "")
                    .setDetailUrl(StringUtils.hasText(creative.getDeeplink()) ? creative.getClickUrl() : "")
                    .setVersionCode(StringUtils.hasText(creative.getAppVersionCode()) ? creative.getAppVersionCode() : "")
                    .build());
        }

        if (StringUtils.hasText(creative.getMini_program_id()) && StringUtils.hasText(creative.getMini_program_path())) {
            link.setApplet(MeiTuMaxRtb.NativeResponse.Link.Applet.newBuilder()
                    .setUsername(creative.getMini_program_id())
                    .setType("0")
                    .setPath(creative.getMini_program_path())
                    .build());
        }

        return link.build();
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
                log.info("meitumax creative submit review crmd5:{}", key);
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
            log.info("meitumax creative pust:{}", JSON.toJSONString(creativeDelivery));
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

        String crMd5 = DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8)) + "_" + (bidRequest.getDevice().getOs().equals(OsTypeEnum.IOS) ? "ios" : "android");
        if (ThreadLocalRandom.current().nextInt(10) > 5 && bidding.getSlot().getSlotTypeId().equals(2)){
            return  crMd5 + "_mt_shake_splash";
        }
        return crMd5;
    }

    public static void main(String[] args) throws SignatureException {
        System.out.println(clickCrypto.decodePriceMicros("W0MurQAE0TsAAAAAAAAAAIyVqvVgIk7wra1pTQ=="));
    }
}
