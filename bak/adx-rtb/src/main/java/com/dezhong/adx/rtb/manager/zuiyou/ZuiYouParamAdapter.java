package com.dezhong.adx.rtb.manager.zuiyou;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.zuiyou.enums.ZuiYouMacroTypeEnum;
import com.dezhong.adx.rtb.manager.zuiyou.enums.ZuiYouMatchObject;
import com.dezhong.adx.rtb.manager.zuiyou.protobuf.ZuiYouRtb;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * @author Szl
 * @date 2022/1/24 11:02
 */
@Slf4j
@Component
public class ZuiYouParamAdapter extends BasicParamAdapter<BasicBidRequest, ZuiYouRtb.VulcanResponse> {

    public ZuiYouParamAdapter() {
        mappingResult = ZuiYouMacroTypeEnum.mappingResult();
    }

    @Override
    public BasicBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        BasicBidRequest zuiYouReq = new BasicBidRequest();
        ZuiYouRtb.VulcanRequest.Builder req = ZuiYouRtb.VulcanRequest.newBuilder();
        req.setApiVersion("1.0");
        req.setRequestId(bidRequest.getId());
        req.setTimeout(500);
        req.setApp(ZuiYouRtb.VulcanRequest.App.newBuilder()
                .setAppid(slot.getDspSlotExt())
                .setName(bidRequest.getApp().getName())
                .setPackageName(bidRequest.getApp().getBundle())
                .setVersion(bidRequest.getApp().getVer())
                .build()
        );
        Device device = bidRequest.getDevice();

        ZuiYouRtb.VulcanRequest.Device.Builder zyDevice = ZuiYouRtb.VulcanRequest.Device.newBuilder()
                .setUa(device.getUa())
                .setIp(device.getIp())
                .setMake(device.getMake())
                .setModel(device.getModel())
                .setDeviceType(ZuiYouMatchObject.matchDeviceType(device.getDevicetype()))
                .setOsType(ZuiYouMatchObject.matchOsType(device.getOs()))
                .setOsVersion(device.getOsv())
                .setConnType(ZuiYouMatchObject.matchConnectionType(device.getConnectiontype()))
                .setCarrier(ZuiYouMatchObject.matchCarrierType(device.getCarrier()))
                .setMac(device.getMac() == null ? "" : device.getMac())
                .setIdfa(device.getIdfa() == null ? "" : device.getIdfa())
                .setIdfaMd5(device.getIdfamd5() == null ? "" : device.getIdfamd5())
                .setImei(device.getDid() == null ? "" : device.getDid())
                .setImeiMd5(device.getDidmd5() == null ? "" : device.getDidmd5())
                .setOaid(device.getOaid() == null ? "" : device.getOaid())
                .setAndroidId(device.getDpid() == null ? "" : device.getDpid())
                .setGeo(ZuiYouRtb.VulcanRequest.Device.Geo.newBuilder()
                        .setLatitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0" : "0"))
                        .setLongitude(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0" : "0"))
                        .setCity(device.getGeo() != null ? device.getGeo().getCity() != null ? device.getGeo().getCity() : "" : "")
                        //此处 由于地区和省份 不知道用的是否同一个 只能暂时同时填写
                        .setProvince(device.getGeo() != null ? device.getGeo().getRegion() != null ? device.getGeo().getRegion() : "" : "")
                        .setDistrict(device.getGeo() != null ? device.getGeo().getRegion() != null ? device.getGeo().getRegion() : "" : "")
                        .build()
                )
                .setScreenWidth(device.getW())
                .setScreenHeight(device.getH())
                .setMemTotal(device.getMem_total() == null ? 0L : device.getMem_total())
                .setDiskTotal(device.getDisk_total() == null ? 0L : device.getDisk_total())
                .setMbTime(device.getSystem_update_sec()== null ? "" : device.getSystem_update_sec())
                .setDeviceModel(StringUtils.hasText(device.getHardware_model()) ? device.getHardware_model() : "")
                .setLocalTzTime(StringUtils.hasText(device.getTime_zone()) ? device.getTime_zone() : "")
                .setOrgModel(StringUtils.hasText(device.getHardware_model()) ? device.getHardware_model() : "")
                .setMacMd5(StringUtils.hasText(device.getMacmd5()) ? device.getMacmd5() : "")
                .setCaid(StringUtils.hasText(device.getCaid()) ? device.getCaid() : "")
                .setCaidVersion(StringUtils.hasText(device.getCaid_version()) ? device.getCaid_version() : "");

        if (StringUtils.hasText(device.getAppstore_ver()) && StringUtils.hasText(device.getMake())){
            if (device.getMake().toLowerCase(Locale.ROOT).contains("vivo") && StringUtils.hasText(device.getRomv())){
                zyDevice.setVivoInfo(setVivoDevInfo(device));
            }else if (device.getMake().toLowerCase(Locale.ROOT).contains("oppo")){
                zyDevice.setOppoInfo(setOppoDevInfo(device));
            }else if (device.getMake().toLowerCase(Locale.ROOT).contains("huawei") && StringUtils.hasText(device.getHmscore())){
                zyDevice.setHwInfo(setHWDevInfo(device));
            }
        }

        req.setDevice(zyDevice.build());

        User user = bidRequest.getUser();
        if (!ObjectUtils.isEmpty(user)) {
            req.setUser(ZuiYouRtb.VulcanRequest.User.newBuilder()
                    .setUid(user.getId() == null ? "" : user.getId())
                    .setGender(ZuiYouMatchObject.matchGender(user.getGender()))
                    .setYob(user.getYob() == null ? 0 : user.getYob())
                    .build()
            );
        }

        for (Imp imp : bidRequest.getImp()) {
            // 没带价格不请求
            if (imp.getBidfloor() == 0 || imp.getRofit() == 0) {
                continue;
            }
            req.setAdslot(ZuiYouRtb.VulcanRequest.Adslot.newBuilder()
                    .setAdType(ZuiYouMatchObject.matchAdType(slot.getSlotTypeId()))
                    .addMaterialTypes(ZuiYouRtb.VulcanRequest.Adslot.MaterialType.ONE_IMG)
                    .addInteractionTypes(ZuiYouRtb.VulcanRequest.Adslot.InteractionType.LANDING_PAGE)
                    .addInteractionTypes(ZuiYouRtb.VulcanRequest.Adslot.InteractionType.INVOKE)
                    .addInteractionTypes(ZuiYouRtb.VulcanRequest.Adslot.InteractionType.DOWNLOAD)
                    .addInteractionTypes(ZuiYouRtb.VulcanRequest.Adslot.InteractionType.BROWSER)
                    .addSize(ZuiYouRtb.VulcanRequest.Adslot.Size.newBuilder().setWidth(imp.getH()).setHeight(imp.getW()))
                    .setTagId(slot.getDspSlotCode())
                    .setCnt(1)
                    .setPrice(imp.getBidfloor() + imp.getRofit())
                    .build()
            );
            zuiYouReq.setPdFormat(req);
            zuiYouReq.setRofit(imp.getRofit());
            zuiYouReq.setBidfloor(imp.getBidfloor());
            zuiYouReq.setImpid(imp.getId());
            return zuiYouReq;
        }
        return null;
    }

    public static void main(String[] args) {
        String aa = "VIvO".toLowerCase(Locale.ROOT);
        System.out.println(aa.contains("vivo"));
    }

    /**
     * 手动设置 华为信息
     * @param device Device
     * @return ZuiYouRtb.VulcanRequest.Device.HWDevInfo
     */
    private ZuiYouRtb.VulcanRequest.Device.HWDevInfo setHWDevInfo(Device device) {
        return ZuiYouRtb.VulcanRequest.Device.HWDevInfo.newBuilder()
                .setAgVersion(device.getAppstore_ver())
                .setHmsVersion(device.getHmscore())
                .build();
    }

    /**
     * 填写oppo信息
     *
     * @param device Device
     * @return ZuiYouRtb.VulcanRequest.Device.OppoDevInfo
     */
    private ZuiYouRtb.VulcanRequest.Device.OppoDevInfo setOppoDevInfo(Device device) {
        return ZuiYouRtb.VulcanRequest.Device.OppoDevInfo.newBuilder()
                .setOppoAppstoreVersion(device.getAppstore_ver())
                .build();
    }

    /**
     * 填写vivo信息
     *
     * @param device Device
     * @return ZuiYouRtb.VulcanRequest.Device.VivoDevInfo
     */
    private ZuiYouRtb.VulcanRequest.Device.VivoDevInfo setVivoDevInfo(Device device) {
        return ZuiYouRtb.VulcanRequest.Device.VivoDevInfo.newBuilder()
                .setVivoAppstoreVersion(device.getAppstore_ver())
                .setVivoSystemVersion(device.getRomv())
                .build();
    }

    @Override
    public BidResponse getResponse(BasicBidRequest zuiYouReq, ZuiYouRtb.VulcanResponse vulcanResponse, BidRequest bidRequest, Slot slot) {

        List<Track> tracking = new ArrayList<>();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(vulcanResponse.getResponseId())
                .rofit(zuiYouReq.getRofit())
                .bidPrice(zuiYouReq.getBidfloor())
                .impid(zuiYouReq.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();
        Creative creative = new Creative();
        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(vulcanResponse.getAdsList())) {
            ZuiYouRtb.VulcanResponse.Ad ad = vulcanResponse.getAds(0);
            bidResponse.setBasePrice(Integer.parseInt(String.valueOf(ad.getPrice())));
            bidResponse.setCrid(ad.getCreativeId());
            bidResponse.setNurl(ad.getWinUrl());
            if (!ObjectUtils.isEmpty(ad.getPrice())) {
                int price = new BigDecimal(ad.getPrice()).multiply(new BigDecimal("0.9")).intValue();
                if (price >= zuiYouReq.getBidfloor() + zuiYouReq.getRofit() + 1) {
                    bidResponse.setBasePrice(Integer.parseInt(String.valueOf(ad.getPrice())));
                    bidResponse.setRofit(price - zuiYouReq.getBidfloor() - 1);
                } else {
                    bidResponse.setBasePrice(price);
                }
            } else {
                bidResponse.setBasePrice(0);
            }


            creative.setLogoUrl(ad.getMaterial().getIconUrl());
            creative.setTitle(ad.getMaterial().getName());
            creative.setTextDesc(ad.getMaterial().getDesc());

            //如果是下载类就必须要
            if (StringUtils.hasText(ad.getInteraction().getDownloadUrl())) {
                creative.setAppPkg(ad.getInteraction().getPkgName());
                creative.setAppPublisher(ad.getInteraction().getDeveloperName());
                creative.setAppVersionCode(ad.getInteraction().getAppVersion());
                creative.setAppUserRights(ad.getInteraction().getPermissionUrl());
                creative.setAppPrivacyAgreement(ad.getInteraction().getPrivacyUrl());
                creative.setMini_program_id(ad.getInteraction().getWechatAppUsername());
                creative.setMini_program_path(ad.getInteraction().getWechatAppPath());
            }

            creative.setDeeplink(ad.getInteraction().getInvokeUrl());
            if (StringUtils.hasText(ad.getInteraction().getLandingUrl())) {
                creative.setClickUrl(ad.getInteraction().getLandingUrl());
            } else if (StringUtils.hasText(ad.getInteraction().getBrowserUrl())) {
                creative.setClickUrl(ad.getInteraction().getBrowserUrl());
            } else {
                creative.setClickUrl(ad.getInteraction().getDownloadUrl());
            }
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getTracking().getClickTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getTracking().getImpTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));

            if (StringUtils.hasText(ad.getInteraction().getInvokeUrl())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getTracking().getInvokeWaitSuccTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getTracking().getInvokeFailedTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
            }

            //设置视频时间上报
            if (!ObjectUtils.isEmpty(ad.getMaterial().getVideo())) {
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getTracking().getVideoStartTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getTracking().getVideoFinishTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getTracking().getVideoCloseTrackingList(), ZuiYouMacroTypeEnum.mappingResult()));
            }

            if (!ObjectUtils.isEmpty(ad.getMaterial().getImg())) {
                if (CollectionUtil.isNotEmpty(ad.getMaterial().getImg().getImgUrlsList())) {
                    imgs.addAll(ad.getMaterial().getImg().getImgUrlsList());
                } else if (StringUtils.hasText(ad.getMaterial().getImg().getCoverUrl())) {
                    imgs.add(ad.getMaterial().getImg().getCoverUrl());
                }
                creative.setWidth(ad.getMaterial().getImg().getWidth());
                creative.setHeight(ad.getMaterial().getImg().getHeight());
            }
            if (!ObjectUtils.isEmpty(ad.getMaterial().getVideo()) && StringUtils.hasText(ad.getMaterial().getVideo().getVideoUrl())) {
                creative.setVideoUrl(ad.getMaterial().getVideo().getVideoUrl());
                imgs.add(ad.getMaterial().getVideo().getCoverUrl());
                creative.setWidth(ad.getMaterial().getVideo().getWidth());
                creative.setHeight(ad.getMaterial().getVideo().getHeight());
                creative.setDuration(ad.getMaterial().getVideo().getDur());
            }

        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

}
