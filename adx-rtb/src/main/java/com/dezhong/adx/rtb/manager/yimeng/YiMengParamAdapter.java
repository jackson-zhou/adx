package com.dezhong.adx.rtb.manager.yimeng;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yimeng.enums.YiMengMacroTypeEnum;
import com.dezhong.adx.rtb.manager.yimeng.enums.YiMengMatchObject;
import com.dezhong.adx.rtb.manager.yimeng.protobuf.YiMengRtb;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import java.util.*;

/**
 * @author by szl on 2023/4/6 10:05.
 */
@Component
public class YiMengParamAdapter extends BasicParamAdapter<BasicBidRequest, YiMengRtb.BidResponse> {

    public YiMengParamAdapter(){mappingResult = YiMengMacroTypeEnum.mappingResult();}

    @Override
    public BasicBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        BasicBidRequest basicBidRequest = new BasicBidRequest();
        YiMengRtb.BidRequest.Builder req = YiMengRtb.BidRequest.newBuilder();
        req.setRequestId(req.getRequestId());
        req.setApp(setApp(bidRequest.getApp()));
        req.setSite(setSite(slot));
        req.setDevice(setDevice(bidRequest.getDevice()));
        req.setTmax(350);
        for (Imp imp : bidRequest.getImp()){
            req.setImp(setImp(imp));

            basicBidRequest.setBidfloor(imp.getBidfloor());
            basicBidRequest.setRofit(imp.getRofit());
            basicBidRequest.setImpid(imp.getId());
            basicBidRequest.setPdFormat(req);
            return basicBidRequest;
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     * @param device Device
     * @return YiMengRtb.Device
     */
    private YiMengRtb.Device setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return YiMengRtb.Device.newBuilder()
                    .setUa(StringUtils.hasText(device.getUa()) ? device.getUa() : "")
                    .setIpv4(StringUtils.hasText(device.getIp()) ? device.getIp() : "")
                    .setIdfa(StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "")
                    .setIdfaMd5(StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() : "")
                    .setIdfv(StringUtils.hasText(device.getIdfv()) ? device.getIdfv() : "")
                    .setImei(StringUtils.hasText(device.getDid()) ? device.getDid() : "")
                    .setImeiMd5(StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() : "")
                    .setOaid(StringUtils.hasText(device.getOaid()) ? device.getOaid() : "")
                    .setOaidMd5(StringUtils.hasText(device.getOaidmd5()) ? device.getOaidmd5() : "")
                    .setAndroidId(StringUtils.hasText(device.getDpid()) ? device.getDpid() : "")
                    .setAndroidIdMd5(StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5() : "")
                    .setDeviceType(YiMengMatchObject.deviceTypeMatch(device.getDevicetype()))
                    .setH(ObjectUtil.isNotEmpty(device.getH()) ? device.getH() : 0)
                    .setW(ObjectUtil.isNotEmpty(device.getW()) ? device.getW() : 0)
                    .setOs(YiMengMatchObject.osTypeMatch(device.getOs()))
                    .setOsv(StringUtils.hasText(device.getOsv()) ? device.getOsv() : "")
                    .setMake(StringUtils.hasText(device.getMake()) ? device.getMake() : "")
                    .setModel(StringUtils.hasText(device.getModel()) ? device.getModel() : "")
                    .setCarrier(YiMengMatchObject.carrierTypeMatch(device.getCarrier()))
                    .setConnType(YiMengMatchObject.connectionTypeMatch(device.getConnectiontype()))
                    .setBootSecond(StringUtils.hasText(device.getDevice_start_sec()) ? device.getDevice_start_sec() : "")
                    .setUpdateSecond(StringUtils.hasText(device.getSystem_update_sec()) ? device.getSystem_update_sec() : "")
                    .setCpuNumber(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num() : 0)
                    .setCaid(StringUtils.hasText(device.getCaid()) ? device.getCaid() : "")
                    .setCaidVersion(StringUtils.hasText(device.getCaid_version()) ? device.getCaid_version() : "")
                    .setCountryCode("CN")
                    .setLanguage("zh-Hans-CN")
                    .setPhoneNameMd5(StringUtils.hasText(device.getDevice_name_md5()) ? device.getDevice_name_md5() : "")
                    .setMemorySize(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total() : 0)
                    .setDiskSize(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total() : 0)
                    .setModelCode(StringUtils.hasText(device.getModel()) ? device.getModel() : "")
                    .setTimeZone(StringUtils.hasText(device.getTime_zone()) ? device.getTime_zone() : "")
                    .setGeo(YiMengRtb.Geo.newBuilder()
                            .setLat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .setLon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .build())
                    .setBirthTime(ObjectUtil.isNotEmpty(device.getSystem_init_time()) ? device.getSystem_init_time() : "")
                    .setMac(StringUtils.hasText(device.getMac()) ? device.getMac() : "")
                    .setMacMd5(StringUtils.hasText(device.getMacmd5()) ? device.getMacmd5() : "")
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Imp 实体
     * @param imp Imp
     * @return YiMengRtb.Imp
     */
    private YiMengRtb.Imp setImp(Imp imp){
        if (ObjectUtil.isNotEmpty(imp)){
            return YiMengRtb.Imp.newBuilder()
                    .setFloorPrice(imp.getBidfloor() + imp.getRofit())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 slot 实体
     * @param slot Slot
     * @return YiMengRtb.Site
     */
    private YiMengRtb.Site setSite(Slot slot){
        if (ObjectUtil.isNotEmpty(slot)){
            YiMengConfig yiMengConfig = JSON.parseObject(slot.getDspSlotExt(), YiMengConfig.class);
            return YiMengRtb.Site.newBuilder()
                    .setId(slot.getDspSlotCode())
                    .setAdType(YiMengMatchObject.adType(slot.getDspSlotTypeId()))
                    .addAllCreativeSpecs(Arrays.asList(YiMengRtb.CreativeSpecs.newBuilder()
                            .setSupportCreativeType(YiMengRtb.CreativeType.CREATIVE_TYPE_UNKNOWN)
                            .setSupportSizes(YiMengRtb.Size.newBuilder()
                                    .setH(yiMengConfig.getHeight())
                                    .setW(yiMengConfig.getWidth())
                                    .build())
                            .build(), YiMengRtb.CreativeSpecs.newBuilder()
                            .setSupportCreativeType(YiMengRtb.CreativeType.IMAGE)
                            .setSupportSizes(YiMengRtb.Size.newBuilder()
                                    .setH(yiMengConfig.getHeight())
                                    .setW(yiMengConfig.getWidth())
                                    .build())
                            .build(), YiMengRtb.CreativeSpecs.newBuilder()
                            .setSupportCreativeType(YiMengRtb.CreativeType.VIDEO)
                            .setSupportSizes(YiMengRtb.Size.newBuilder()
                                    .setH(yiMengConfig.getHeight())
                                    .setW(yiMengConfig.getWidth())
                                    .build())
                            .build(), YiMengRtb.CreativeSpecs.newBuilder()
                            .setSupportCreativeType(YiMengRtb.CreativeType.GIF)
                            .setSupportSizes(YiMengRtb.Size.newBuilder()
                                    .setH(yiMengConfig.getHeight())
                                    .setW(yiMengConfig.getWidth())
                                    .build())
                            .build(), YiMengRtb.CreativeSpecs.newBuilder()
                            .setSupportCreativeType(YiMengRtb.CreativeType.MUTI_IMAGE)
                            .setSupportSizes(YiMengRtb.Size.newBuilder()
                                    .setH(yiMengConfig.getHeight())
                                    .setW(yiMengConfig.getWidth())
                                    .build())
                            .build()))
                    .addAllSupportInteractionType(Arrays.asList(YiMengRtb.InteractionType.DOWNLOAD, YiMengRtb.InteractionType.DEEPLINK, YiMengRtb.InteractionType.DEEPLINK, YiMengRtb.InteractionType.WECHAT_MINI_PROG))
                    .setSupport302(true)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app实体
     * @param app App
     * @return YiMengRtb.App
     */
    private YiMengRtb.App setApp(App app){
        if (ObjectUtil.isNotEmpty(app)){
            return YiMengRtb.App.newBuilder()
                    .setAppName(app.getName())
                    .setBundleId(app.getBundle())
                    .setVersion(app.getVer())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(BasicBidRequest req, YiMengRtb.BidResponse res, BidRequest bidRequest, Slot slot) {
        YiMengRtb.Ad ad = res.getAd();
        List<Track> tracking = new ArrayList<>();
        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(res.getRequestId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();
        if (ObjectUtil.isNotEmpty(res.getImp())){
            bidResponse.setBasePrice((int) res.getImp().getPrice());
        }
        YiMengRtb.Interaction interaction = ad.getInteraction();
        Creative creative = Creative.builder()
                .clickUrl(interaction.getTargetUrl())
                .mini_program_id(interaction.getOriginId())
                .deeplink(interaction.getDeeplinkUrl())
                .build();
        if (ObjectUtil.isNotEmpty(interaction.getApp())){
            YiMengRtb.App app = ad.getInteraction().getApp();
            creative.setAppPkg(app.getBundleId());
            creative.setAppName(app.getAppName());
        }
        YiMengRtb.Native na = ad.getNative();
        if (ObjectUtil.isNotEmpty(na)){
            if (ObjectUtil.isNotEmpty(na.getText())){
                YiMengRtb.Text text = na.getText();
                creative.setTitle(text.getTitle());
                creative.setTextDesc(text.getDesc());
            }
            if (ObjectUtil.isNotEmpty(na.getImage()) && StringUtils.hasText(na.getImage().getUrl())){
                YiMengRtb.Image image = na.getImage();
                creative.setWidth(image.getW());
                creative.setHeight(image.getH());
                imgs.add(image.getUrl());
            }
            if (StringUtils.hasText(na.getWinnoticeTracker())){
                bidResponse.setNurl(na.getWinnoticeTracker());
            }
            if (ObjectUtil.isNotEmpty(na.getVideo())){
                YiMengRtb.Video video = na.getVideo();
                creative.setVideoUrl(video.getUrl());
                creative.setDuration(video.getDuration());
                if (StringUtils.hasText(video.getCoverUrl())){
                    imgs.add(video.getCoverUrl());
                }
                creative.setVideoWidth(video.getW());
                creative.setVideoHeight(video.getH());
            }
            tracking.add(macroSubstitution(EventTypeEnum.IMP, na.getImpressionTrackersList(), YiMengMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.CLICK, na.getClickTrackersList(), YiMengMacroTypeEnum.mappingResult()));

            if (CollectionUtil.isNotEmpty(na.getConversionTrackersList())){
                Map<String, List<String>> tr = new HashMap<>();
                for (YiMengRtb.Tracker tracker : na.getConversionTrackersList()){
                    switch (tracker.getEventType()){
                        case VIDEO_START:
                            tr.put("VIDEO_START", tracker.getTrackerUrlsList());
                        case VIDEO_FIRST_QUARTILE:
                            tr.put("VIDEO_ONE_QUARTER", tracker.getTrackerUrlsList());
                        case VIDEO_MID_POINT:
                            tr.put("VIDEO_HALF", tracker.getTrackerUrlsList());
                        case VIDEO_THIRD_QUARTILE:
                            tr.put("VIDEO_THREE_QUARTER", tracker.getTrackerUrlsList());
                        case VIDEO_COMPLETE:
                            tr.put("VIDEO_END", tracker.getTrackerUrlsList());
                        case VIDEO_PAUSE:
                            tr.put("VIDEO_PAUSE", tracker.getTrackerUrlsList());
                        case DOWNLOAD_START:
                            tr.put("DOWN_START", tracker.getTrackerUrlsList());
                        case DOWNLOAD_FINISH:
                            tr.put("DOWN_END", tracker.getTrackerUrlsList());
                        case INSTALL_FINISH:
                            tr.put("INSTALL_END", tracker.getTrackerUrlsList());
                        case DEEPLINK_SUCCESS:
                            tr.put("DP_SUCC", tracker.getTrackerUrlsList());
                        case DEEPLINK_FALLBACK:
                            tr.put("DP_FAIL", tracker.getTrackerUrlsList());
                    }
                }
                if (StringUtils.hasText(creative.getVideoUrl())){
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, tr.get("VIDEO_START"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, tr.get("VIDEO_ONE_QUARTER"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, tr.get("VIDEO_HALF"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, tr.get("VIDEO_THREE_QUARTER"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, tr.get("VIDEO_END"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, tr.get("VIDEO_PAUSE"), YiMengMacroTypeEnum.mappingResult()));
                }
                if (StringUtils.hasText(creative.getAppPkg())){
                    tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, tr.get("DOWN_START"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, tr.get("DOWN_END"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, tr.get("INSTALL_END"), YiMengMacroTypeEnum.mappingResult()));
                }
                if (StringUtils.hasText(creative.getDeeplink())){
                    tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, tr.get("DP_SUCC"), YiMengMacroTypeEnum.mappingResult()));
                    tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, tr.get("DP_FAIL"), YiMengMacroTypeEnum.mappingResult()));
                }
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
