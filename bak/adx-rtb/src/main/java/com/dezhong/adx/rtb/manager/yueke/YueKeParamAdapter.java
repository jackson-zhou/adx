package com.dezhong.adx.rtb.manager.yueke;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.Banner;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.bean.bid.Video;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yueke.enums.YueKeMacroEnum;
import com.dezhong.adx.rtb.manager.yueke.enums.YueKeOrientationEnum;
import com.dezhong.adx.rtb.manager.yueke.req.YueKeReq;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeAppReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeAssetsReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeBannerReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeDataReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeDeviceReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeGeoReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeImgReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeImpReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeNativeReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeTitleReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeUserReqBean;
import com.dezhong.adx.rtb.manager.yueke.req.bean.YueKeVideoReqBean;
import com.dezhong.adx.rtb.manager.yueke.res.YueKeRes;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeAppResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeAsstesResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeBannerResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeBidResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeDataResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeEventsResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeImgResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeNativeResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeTitleResBean;
import com.dezhong.adx.rtb.manager.yueke.res.bean.YueKeVideoResBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * @author by wenfang.shen on 2022/10/27
 * 注释字段为必填但我们没值的
 */
@Slf4j
@Component
public class YueKeParamAdapter extends BasicParamAdapter<YueKeReq, YueKeRes> {

    public YueKeParamAdapter() {
        mappingResult = YueKeMacroEnum.mappingResult();
    }


    @Override
    public YueKeReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);

        Video video = imp.getVideo();
        boolean videoNonNull = Objects.nonNull(video);

        // 构建 ImpReqBean.native
        YueKeAssetsReqBean yueKeAssetsReqBean = YueKeAssetsReqBean.builder()
                .title(YueKeTitleReqBean.builder().len(1000).build())
                .data(YueKeDataReqBean.builder().len(1000).build())
                .yueKeImgReqBean(YueKeImgReqBean.builder().w(imp.getW()).h(imp.getH()).build())
                .build();
        if (videoNonNull) {
            yueKeAssetsReqBean.setVideo(YueKeVideoReqBean.builder()
                    .w(video.getW())
                    .h(video.getH())
                    .minduration(video.getMinduration())
                    .maxduration(video.getMaxduration())
                    .build());
        }
        YueKeNativeReqBean yueKeNativeReqBean = YueKeNativeReqBean.builder().assets(Collections.singletonList(yueKeAssetsReqBean)).build();

        // 构建 YueKeReq.imp
        YueKeImpReqBean yueKeImpReqBean = YueKeImpReqBean.builder()
                .id("1")
                .aw(imp.getW())
                .ah(imp.getH())
                .tagid(slot.getDspSlotCode())
                .bidfloor(imp.getBidfloor()+imp.getRofit().floatValue())
                .nativeObj(yueKeNativeReqBean)
                .build();

        Banner banner = imp.getBanner();
        if (Objects.nonNull(banner)) {
            yueKeImpReqBean.setBanner(YueKeBannerReqBean.builder()
                    .w(banner.getW())
                    .h(banner.getH())
                    .build());
        }

        if (videoNonNull) {
            yueKeImpReqBean.setVideo(YueKeVideoReqBean.builder()
                    .w(video.getW())
                    .h(video.getH())
                    .minduration(video.getMinduration())
                    .maxduration(video.getMaxduration())
                    .build());
        }
        // 固价模式需要传递
/*        Pmp pmp = imp.getPmp();
        if (Objects.nonNull(pmp)) {
            List<YueKeDealReqBean> dealReqBeans = new ArrayList<>();
            List<Deal> deals = pmp.getDeals();
            for (Deal deal : deals) {
                dealReqBeans.add(BeanUtil.copyProperties(deal, YueKeDealReqBean.class));
            }
            yueKeImpReqBean.setPmp(YueKePmpReqBean.builder().private_auction(pmp.getPrivate_auction()).deals(dealReqBeans).build());
        }*/

        List<YueKeImpReqBean> yueKeImpReqBeanList = Collections.singletonList(yueKeImpReqBean);

        // 构建 YueKeReq.app
        App app = bidRequest.getApp();
        YueKeAppReqBean yueKeAppReqBean = YueKeAppReqBean.builder()
                .id(slot.getDspSlotExt())
                .bundle(app.getBundle())
                .name(app.getName())
                .ver(app.getVer())
                .build();

        // 构建 YueKeReq.device
        Device device = bidRequest.getDevice();
        YueKeDeviceReqBean yueKeDeviceReqBean = YueKeDeviceReqBean.builder()
                .ua(device.getUa())
                .ip(device.getIp())
                .devicetype(device.getDevicetype().getIndex()>3?DeviceTypeEnum.PHONE.getIndex():device.getDevicetype().getIndex())
                .make(Objects.isNull(device.getMake())?"":device.getMake())
                .model(device.getModel())
                .os(device.getOs().name().toLowerCase())
                .osv(device.getOsv())
                .h(device.getH())
                .w(device.getW())
//                .sw(device)
//                .sh()
                .ppi(device.getPpi())
                .dpi(Objects.nonNull(device.getDip())?device.getDip().intValue():null)
                .caid(device.getCaid())
                //.caidVer(device.getC)
                .ifa(device.getIdfa())
                .ifamd5(device.getIdfamd5())
                .ifv(device.getIdfv())
                //.ifvmd5(device.get)
                .udid(device.getOpenudid())
                //.udidmd5(device.getO)
                .did(device.getDid())
                .didmd5(device.getDidmd5())
                .dpid(device.getDpid())
                .dpidmd5(device.getDpidmd5())
                .oaid(device.getOaid())
                .mac(device.getMac())
                .macmd5(device.getMacmd5())
                .carrier(device.getCarrier().getIndex().toString())
                .connectiontype(device.getConnectiontype().getIndex())
                .imsi(device.getImsi())
                .orientation(YueKeOrientationEnum.match(device.getOrientation()))
                .appstore(device.getAppstore_ver())
                //.hms(device.())
                //.startupTime(device.get)
                .country("CN")
                .memorySize(Objects.nonNull(device.getMem_total())?device.getMem_total().intValue():null)
                .diskSize(Objects.nonNull(device.getDisk_total())?device.getDisk_total().intValue():null)
                .idfaPolicy(3)
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();

        Geo geo = device.getGeo();
        if (Objects.nonNull(geo)){
            YueKeGeoReqBean yueKeGeoReqBean = YueKeGeoReqBean.builder()
                    .lat(Objects.nonNull(geo.getLat()) ? geo.getLat().floatValue() : null)
                    .lon(Objects.nonNull(geo.getLon()) ? geo.getLon().floatValue() : null)
                    .build();
            yueKeDeviceReqBean.setGeo(yueKeGeoReqBean);
        }

        YueKeReq yueKeReq = YueKeReq.builder()
                .id(getBidId())
                .version("2.0.0")
                .imp(yueKeImpReqBeanList)
                .app(yueKeAppReqBean)
                .device(yueKeDeviceReqBean)
                .user(YueKeUserReqBean.builder().id(bidRequest.getUserId()).build())
                .build();

        yueKeReq.setImpid(imp.getId());
        yueKeReq.setTagid(imp.getTagid());
        yueKeReq.setBidfloor(imp.getBidfloor());
        yueKeReq.setRofit(imp.getRofit());
        return yueKeReq;
    }

    @Override
    public BidResponse getResponse(YueKeReq req, YueKeRes res, BidRequest bidRequest, Slot slot) {
        List<YueKeBidResBean> bid = res.getSeatbid().get(0).getBid();
        YueKeBidResBean ad = bid.get(0);

        BidResponse bidResponse = BidResponse.builder()
                .tagid(req.getTagid())
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .slot(slot)
                .crid(ad.getCrid())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(Objects.nonNull(ad.getPrice())?ad.getPrice().intValue():0)
                .nurl(ad.getNurl())
                .build();


        Creative creative = Creative.builder()
                .deeplink(ad.getDeepLink())
                .clickUrl(ad.getTarget())
                .build();

        if (Objects.nonNull(ad.getApp())) {
            YueKeAppResBean app = ad.getApp();
            creative.setAppPkg(app.getPack());
            creative.setAppName(app.getName());
            creative.setAppIconUrl(app.getIcon());
            creative.setAppVersionCode(app.getVers());
            creative.setMd5(app.getMd5());
        }

//        UNKNOWN(0, "UNKNOWN"),
//        BANNER(1, "横幅（BANNER）"),
//        SPLASHSCREEN(2, "开屏（SPLASHSCREEN）"),
//        INTERSTITIAL(3, "插屏（INTERSTITIAL）"),
//        NATIVE(4, "原生（native）"),
//        VIDEO(5, "视频（VIDEO）"),
        Integer slotTypeId = slot.getSlotTypeId();

        //广告位为 "开屏" , "插屏" , "横幅" 或 "焦点图" 样式,slotTypeId:1,2,3
        YueKeBannerResBean yueKeBannerResBean = ad.getBanner();
        if (slotTypeId<=3 && Objects.nonNull(yueKeBannerResBean)){
            creative.setWidth(yueKeBannerResBean.getW());
            creative.setHeight(yueKeBannerResBean.getH());
            creative.setImgUrl(Collections.singletonList(yueKeBannerResBean.getIurl()));
            creative.setDuration(yueKeBannerResBean.getDuration());
            creative.setVideoUrl(yueKeBannerResBean.getVideoUrl());
        }

        //原生物料，广告位为 "原生广告" 和 "视频信息流" 4,5
        YueKeNativeResBean yueKeNativeResBean = ad.getNativeObj();
        boolean videoNonNull = false;
        if (slotTypeId>3 && Objects.nonNull(yueKeNativeResBean)) {
            List<YueKeAsstesResBean> assets = yueKeNativeResBean.getAssets();

            YueKeImgResBean img = null;
            YueKeTitleResBean title = null;
            YueKeVideoResBean video = null;
            YueKeDataResBean data = null;


            for (YueKeAsstesResBean yueKeAsstesResBean : assets) {
                img = Objects.isNull(img) ? yueKeAsstesResBean.getImg() : img;
                title = Objects.isNull(title) ? yueKeAsstesResBean.getTitle() : title;
                video = Objects.isNull(video) ? yueKeAsstesResBean.getVideo() : video;
                data = Objects.isNull(data) ? yueKeAsstesResBean.getData() : data;
            }

            if (Objects.nonNull(img)) {
                creative.setImgUrl(Collections.singletonList(img.getIurl()));
                creative.setWidth(img.getW());
                creative.setHeight(img.getH());
            }

            if (Objects.nonNull(title)) {
                creative.setTitle(title.getText());
            }

            if (Objects.nonNull(data)) {
                creative.setTextDesc(data.getValue());
            }

            if (Objects.nonNull(video)) {
                creative.setVideoUrl(video.getIurl());
                creative.setVideoSize(Objects.nonNull(video.getSize()) ? video.getSize().longValue() : null);
                creative.setDuration(video.getDuration());
                creative.setVideoWidth(video.getW());
                creative.setVideoHeight(video.getH());
                YueKeImgResBean cover = video.getCover();
                if (Objects.nonNull(cover)) {
                    creative.setImgUrl(Collections.singletonList(cover.getIurl()));
                    creative.setWidth(cover.getW());
                    creative.setHeight(cover.getH());
                }
                videoNonNull = true;
            }
        }

        List<Track> tracking = new ArrayList<>();
        YueKeEventsResBean events = ad.getEvents();

        tracking.add(macroSubstitution(EventTypeEnum.IMP,events.getEls(),YueKeMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK,events.getCls(),YueKeMacroEnum.mappingResult()));

        if (StringUtils.hasText(ad.getDeepLink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC,events.getDcls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START,events.getSdls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END,events.getEdls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START,events.getSils(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END,events.getEils(),YueKeMacroEnum.mappingResult()));
        }

        if (videoNonNull){
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START,events.getSpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END,events.getEpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK,events.getEpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE,events.getCpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP,events.getSkls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE,events.getMpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE,events.getPpls(),YueKeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY,events.getGpls(),YueKeMacroEnum.mappingResult()));

            if (!CollectionUtils.isEmpty(events.getFpls())){
                Map<String, Set<String>> fpls = events.getFpls();
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, new ArrayList<>(fpls.get("25")),YueKeMacroEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, new ArrayList<>(fpls.get("50")),YueKeMacroEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, new ArrayList<>(fpls.get("75")),YueKeMacroEnum.mappingResult()));
            }

        }

        bidResponse.setCreative(creative);
        bidResponse.setTracking(tracking);
        return bidResponse;
    }
}
