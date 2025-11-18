package com.dezhong.adx.rtb.manager.yangyang;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.bean.bid.Video;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yangyang.enums.YangYangAdTypeEnum;
import com.dezhong.adx.rtb.manager.yangyang.enums.YangYangDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.yangyang.enums.YangYangMacroEnum;
import com.dezhong.adx.rtb.manager.yangyang.enums.YangYangNetworkEnum;
import com.dezhong.adx.rtb.manager.yangyang.enums.YangYangOsEnum;
import com.dezhong.adx.rtb.manager.yangyang.req.YangYangReq;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangAppReqBean;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangDeviceReqBean;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangGeoReqBean;
import com.dezhong.adx.rtb.manager.yangyang.req.bean.YangYangImpReqBean;
import com.dezhong.adx.rtb.manager.yangyang.res.JiaLiangRes;
import com.dezhong.adx.rtb.manager.yangyang.res.YangYangRes;
import com.dezhong.adx.rtb.manager.yangyang.res.bean.*;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Slf4j
@Component
public class YangYangParamAdapter extends BasicParamAdapter<YangYangReq, YangYangRes> {

    public YangYangParamAdapter() {
        mappingResult = YangYangMacroEnum.mappingResult();
    }

    @Override
    public YangYangReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);

        YangYangReq yangYangReq = YangYangReq.builder()
                .request_id(getBidId())
                .version("1.0.2")
                .app_id(slot.getDspSlotExt())
                .pid(slot.getDspSlotCode())
                .imp(buildImp(imp,slot.getSlotTypeId()))
                .app(buildApp(bidRequest.getApp()))
                .device(buildDevice(bidRequest.getDevice()))
                .build();

        yangYangReq.setImpid(imp.getId());
        yangYangReq.setTagid(imp.getTagid());
        yangYangReq.setBidfloor(imp.getBidfloor());
        yangYangReq.setRofit(imp.getRofit());
        return yangYangReq;
    }

    @Override
    public BidResponse getResponse(YangYangReq req, YangYangRes res, BidRequest bidRequest, Slot slot) {
        List<Track> tracking = new ArrayList<>();
        YangYangBidResBean bid = res.getData().getBid().get(0);
        YangYangEventsResBean events = bid.getEvents();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        YangYangAdInfoResBean adInfo = bid.getAd_info();
        Creative creative = Creative.builder()
                .deeplink(bid.getDeep_link())
                .clickUrl(bid.getClick_url())
                .title(adInfo.getTitle())
                .textDesc(adInfo.getDesc())
                .logoUrl(adInfo.getIcon())
                .build();

        YangYangAppResBean app = bid.getApp();
        if (Objects.nonNull(app)){
            creative.setAppPkg(app.getPackageName())
                    .setAppName(app.getName())
                    .setAppIconUrl(app.getIcon())
                    .setAppVersionCode(app.getVersion());
        }

        YangYangImgResBean img = bid.getImg();
        if (Objects.nonNull(img)){
            creative.setImgUrl(img.getUrl())
                    .setVideoUrl(img.getVideo_url())
                    .setWidth(img.getW())
                    .setHeight(img.getH());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP,events.getIms(),YangYangMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK,events.getCls(),YangYangMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLOSE,events.getAdc(),YangYangMacroEnum.mappingResult()));

        YangYangVideoResBean video = bid.getVideo();
        if (Objects.nonNull(video)) {

            creative.setVideoSize(Objects.nonNull(video.getSize()) ? video.getSize() * 1024L : null)
                    .setDuration(Objects.nonNull(video.getDuration()) ? Integer.getInteger(video.getDuration()) : null);

            List<YangYangImgResBean> videoPictureList = video.getPicture();
            if (!CollectionUtils.isEmpty(videoPictureList)){
                YangYangImgResBean videoPicture = videoPictureList.get(0);
                creative.setImgUrl(videoPicture.getUrl())
                        .setVideoUrl(videoPicture.getVideo_url())
                        .setWidth(videoPicture.getW())
                        .setHeight(videoPicture.getH())
                        .setVideoWidth(videoPicture.getW())
                        .setVideoHeight(videoPicture.getH());
            }
            // 上报-视频
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START,events.getVds(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END,events.getVdw(),YangYangMacroEnum.mappingResult()));
            //tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK,events.get(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE,events.getAdc(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP,events.getVdt(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE,events.getVdj(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE,events.getVdq(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE,events.getVde(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY,events.getVdg(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL,events.getVda(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL,events.getVdp(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS,events.getIml(),YangYangMacroEnum.mappingResult()));
            //tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL,events.get(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER,events.getVdf(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF,events.getVdh(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER,events.getVdz(),YangYangMacroEnum.mappingResult()));
        }

        if (!StringUtil.isEmpty(bid.getDeep_link())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC,events.getDls(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL,events.getDlf(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START,events.getDws(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END,events.getDwc(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START,events.getIns(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END,events.getInc(),YangYangMacroEnum.mappingResult()));
        }


        bidResponse.setCreative(creative);
        bidResponse.setTracking(tracking);

        return bidResponse;
    }

    public BidResponse getResponse(YangYangReq req, JiaLiangRes res, BidRequest bidRequest, Slot slot) {
        List<Track> tracking = new ArrayList<>();
        JiaLiangDataRes bid = res.getData().get(0);
        YangYangEventsResBean events = bid.getEvents();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        YangYangAdInfoResBean adInfo = bid.getAd_info();
        Creative creative = Creative.builder()
                .deeplink(bid.getDeep_link())
                .clickUrl(bid.getClick_url())
                .title(adInfo.getTitle())
                .textDesc(adInfo.getDesc())
                .logoUrl(adInfo.getIcon())
                .build();

        YangYangAppResBean app = bid.getApp();
        if (Objects.nonNull(app)){
            creative.setAppPkg(app.getPackageName())
                    .setAppName(app.getName())
                    .setAppIconUrl(app.getIcon())
                    .setAppVersionCode(app.getVersion());
        }

        YangYangImgResBean img = bid.getImg();
        if (Objects.nonNull(img)){
            creative.setImgUrl(img.getUrl())
                    .setVideoUrl(img.getVideo_url())
                    .setWidth(img.getW())
                    .setHeight(img.getH());
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP,events.getIms(),YangYangMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK,events.getCls(),YangYangMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLOSE,events.getAdc(),YangYangMacroEnum.mappingResult()));

        YangYangVideoResBean video = bid.getVideo();
        if (Objects.nonNull(video)) {

            creative.setVideoSize(Objects.nonNull(video.getSize()) ? video.getSize() * 1024L : null)
                    .setDuration(Objects.nonNull(video.getDuration()) ? Integer.getInteger(video.getDuration()) : null);

            List<YangYangImgResBean> videoPictureList = video.getPicture();
            if (!CollectionUtils.isEmpty(videoPictureList)){
                YangYangImgResBean videoPicture = videoPictureList.get(0);
                creative.setImgUrl(videoPicture.getUrl())
                        .setVideoUrl(videoPicture.getVideo_url())
                        .setWidth(videoPicture.getW())
                        .setHeight(videoPicture.getH())
                        .setVideoWidth(videoPicture.getW())
                        .setVideoHeight(videoPicture.getH());
            }
            // 上报-视频
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START,events.getVds(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END,events.getVdw(),YangYangMacroEnum.mappingResult()));
            //tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLICK,events.get(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE,events.getAdc(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP,events.getVdt(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE,events.getVdj(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE,events.getVdq(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE,events.getVde(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY,events.getVdg(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL,events.getVda(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL,events.getVdp(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS,events.getIml(),YangYangMacroEnum.mappingResult()));
            //tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_FAIL,events.get(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER,events.getVdf(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF,events.getVdh(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER,events.getVdz(),YangYangMacroEnum.mappingResult()));
        }

        if (!StringUtil.isEmpty(bid.getDeep_link())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC,events.getDls(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL,events.getDlf(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START,events.getDws(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END,events.getDwc(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START,events.getIns(),YangYangMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END,events.getInc(),YangYangMacroEnum.mappingResult()));
        }


        bidResponse.setCreative(creative);
        bidResponse.setTracking(tracking);

        return bidResponse;
    }

    private YangYangImpReqBean buildImp(Imp imp, Integer slotTypeId) {
        YangYangImpReqBean yangYangImpReqBean = YangYangImpReqBean.builder()
                .aw(imp.getW())
                .ah(imp.getH())
                .ad_type(YangYangAdTypeEnum.match(slotTypeId))
                .build();

        Video video = imp.getVideo();
        if (Objects.nonNull(video)) {
            yangYangImpReqBean.setMax_duration(video.getMaxduration())
                    .setMin_duration(video.getMinduration());
        }
        return yangYangImpReqBean;
    }

    private YangYangAppReqBean buildApp(App app) {
        return YangYangAppReqBean.builder()
                .name(app.getName())
                .bundle(app.getBundle())
                .pkg_version(app.getVer())
                .paid(app.getPaid())
                .build();
    }

    private YangYangDeviceReqBean buildDevice(Device device) {
        Geo geo = device.getGeo();
        YangYangGeoReqBean yangYangGeoReqBean = YangYangGeoReqBean.builder()
                .lat(Objects.nonNull(geo.getLat()) ? geo.getLat().floatValue() : null)
                .lng(Objects.nonNull(geo.getLon()) ? geo.getLon().floatValue() : null)
                .build();
        return YangYangDeviceReqBean.builder()
                .ua(device.getUa())
                .geo(yangYangGeoReqBean)
                .ipv4(device.getIp())
                .device_type(YangYangDeviceTypeEnum.match(device.getOs(), device.getDevicetype()))
                .refer(device.getReferer())
                .made_in(device.getMake())
                .brand(device.getMake())
                .model(device.getModel())
                //.hww
                .hw_machine(device.getModel())
                .os(YangYangOsEnum.match(device.getOs()))
                .os_version(device.getOsv())
                //.os_version_code(de)
                .rom_version(device.getRomv())
                .os_com_time(device.getSyst())
                //.api_level(device.getL)
                .rh(device.getH())
                .rw(device.getW())
                //.sh()
                //.sw()
                //.density()
                .ppi(device.getPpi())
                .screen_size(Objects.nonNull(device.getPpi()) ? device.getPpi().toString() : null)
                .idfa(device.getIdfa())
                .idfa_md5(device.getIdfamd5())
                .idfv(device.getIdfv())
                //.idfv_md5()
                .caid(device.getCaid())
                //.caid_md5(device.getCaid())
                .imei(device.getDid())
                .imei_md5(device.getDidmd5())
                .oaid(device.getOaid())
                .oaid_md5(device.getOaidmd5())
                .android(device.getDpid())
                .android_md5(device.getDpidmd5())
                .mac(device.getMac())
                .mac_md5(device.getMacmd5())
                .operator(Objects.nonNull(device.getCarrier()) ? device.getCarrier().getIndex().toString() : "46000")
                .network(YangYangNetworkEnum.match(device.getConnectiontype()))
                .open_udid(device.getOpenudid())
                .serial_num(device.getSerialno())
                .imsi(device.getImsi())
                .source_direction(device.getOrientation().getId())
                .app_store_ver(device.getAppstore_ver())
                .ssid(device.getSsid())
                .wifi_mac(device.getBssid())
                .cpu_num(device.getCpu_num())
                .memory(Objects.nonNull(device.getMem_total()) ? device.getMem_total().toString() : null)
                .disk(Objects.nonNull(device.getDisk_total()) ? device.getDisk_total().toString() : null)
                .boot_time(device.getBootmark())
                .lmt("3")
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .hms(device.getHmscore())
                .build();
    }
}
