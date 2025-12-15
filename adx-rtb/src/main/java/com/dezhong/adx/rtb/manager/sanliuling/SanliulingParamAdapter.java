package com.dezhong.adx.rtb.manager.sanliuling;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.pdd.PddConfig;
import com.dezhong.adx.rtb.manager.pdd.enums.PddCarrierTypeReqEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddConnectionTypeReqEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddDeviceTypeEnum;
import com.dezhong.adx.rtb.manager.pdd.enums.PddOsTypeEnum;
import com.dezhong.adx.rtb.manager.pdd.req.PddReq;
import com.dezhong.adx.rtb.manager.pdd.req.bean.*;
import com.dezhong.adx.rtb.manager.pdd.res.PddRes;
import com.dezhong.adx.rtb.manager.pdd.res.bean.PddAdmRes;
import com.dezhong.adx.rtb.manager.pdd.res.bean.PddBidRes;
import com.dezhong.adx.rtb.manager.sanliuling.enums.SanliulingDeviceIdTypeEnum;
import com.dezhong.adx.rtb.manager.sanliuling.enums.SanliulingHashTypeEnum;
import com.dezhong.adx.rtb.manager.sanliuling.enums.SanliulingMacroTypeEnum;
import com.dezhong.adx.rtb.manager.sanliuling.req.SanliulingReq;
import com.dezhong.adx.rtb.manager.sanliuling.req.bean.*;
import com.dezhong.adx.rtb.manager.sanliuling.res.SanliulingRes;
import com.dezhong.adx.rtb.manager.sanliuling.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.*;

@Component
public class SanliulingParamAdapter extends BasicParamAdapter<SanliulingReq, SanliulingRes> {
    @Override
    public SanliulingReq getRequest(BidRequest bidRequest, Slot slot) {
        SanliulingSlotExtConfig config = JSON.parseObject(slot.getDspSlotExt(), SanliulingSlotExtConfig.class);

        SanliulingReq sanliulingReq = SanliulingReq.builder()
                .bid(getBidId())
                .ua(bidRequest.getDevice().getUa())
                .app(setApp(bidRequest.getApp(), config))
                .device(setDevice(bidRequest.getDevice()))
                .network(setNetwork(bidRequest.getDevice()))
                .gps(setGps(bidRequest.getDevice().getGeo()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            sanliulingReq.setAdspaces(Collections.singletonList(setAdspace(imp, bidRequest.getUser(), slot)));
            return sanliulingReq;
        }
        return null;
    }

    /**
     * 手动设置 app实体
     *
     * @param app App
     * @return SanliulingAppReq
     */
    private SanliulingAppReq setApp(App app, SanliulingSlotExtConfig config) {
        if (ObjectUtil.isEmpty(app)) {
            return null;
        }
        String appId = null;
        if (config != null) {
            appId = config.getAppId();
        }
        return SanliulingAppReq.builder()
                .app_id(appId)
                .app_name(app.getName())
                .package_name(app.getBundle())
                .app_version(app.getVer())
                .query_word(app.getKeywords())
                .build();
    }

    /**
     * 手动设置 device实体
     *
     * @param device Device
     * @return SanliulingDeviceReq
     */
    private SanliulingDeviceReq setDevice(Device device) {
        if (ObjectUtil.isEmpty(device)) {
            return null;
        }
        String imeiMd5 = StringUtils.hasText(device.getDidmd5()) ? device.getDidmd5() :
                StringUtils.hasText(device.getDid()) ? DigestUtils.md5DigestAsHex(device.getDid().getBytes()) : "";
        String oaidMd5 = StringUtils.hasText(device.getOaidmd5()) ? device.getOaidmd5() :
                StringUtils.hasText(device.getOaid()) ? DigestUtils.md5DigestAsHex(device.getOaid().getBytes()) : "";
        String idfaMd5 = StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() :
                StringUtils.hasText(device.getIdfa()) ? DigestUtils.md5DigestAsHex(device.getIdfa().getBytes()) : "";
        String androidMd5 = StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5() :
                StringUtils.hasText(device.getDpid()) ? DigestUtils.md5DigestAsHex(device.getDpid().getBytes()) : "";
        // imei
        List<SanliulingDeviceIdReq> device_id = new ArrayList<>();
        if (StringUtils.hasText(device.getDid())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getDid())
                    .device_id_type(SanliulingDeviceIdTypeEnum.IMEI_MD5.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // imeiMd5
        if (StringUtils.hasText(imeiMd5)) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(imeiMd5)
                    .device_id_type(SanliulingDeviceIdTypeEnum.IMEI_MD5.getId())
                    .hash_type(SanliulingHashTypeEnum.MD5.getId())
                    .build();
            device_id.add(deviceId);
        }
        // idfa
        if (StringUtils.hasText(device.getIdfa())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getIdfa())
                    .device_id_type(SanliulingDeviceIdTypeEnum.IDFA.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // idfaMd5
        if (StringUtils.hasText(idfaMd5)) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(idfaMd5)
                    .device_id_type(SanliulingDeviceIdTypeEnum.IDFA.getId())
                    .hash_type(SanliulingHashTypeEnum.MD5.getId())
                    .build();
            device_id.add(deviceId);
        }
        // oaid
        if (StringUtils.hasText(device.getOaid())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getOaid())
                    .device_id_type(SanliulingDeviceIdTypeEnum.OAID.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // oaidMd5
        if (StringUtils.hasText(oaidMd5)) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(oaidMd5)
                    .device_id_type(SanliulingDeviceIdTypeEnum.OAID.getId())
                    .hash_type(SanliulingHashTypeEnum.MD5.getId())
                    .build();
            device_id.add(deviceId);
        }
        // androidId
        if (StringUtils.hasText(device.getDpid())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getDpid())
                    .device_id_type(SanliulingDeviceIdTypeEnum.AAID.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // androidIdMd5
        if (StringUtils.hasText(androidMd5)) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(androidMd5)
                    .device_id_type(SanliulingDeviceIdTypeEnum.AAID.getId())
                    .hash_type(SanliulingHashTypeEnum.MD5.getId())
                    .build();
            device_id.add(deviceId);
        }
        // idfv
        if (StringUtils.hasText(device.getIdfv())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getIdfv())
                    .device_id_type(SanliulingDeviceIdTypeEnum.IDFV.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // mac
        if (StringUtils.hasText(device.getMac())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getMac())
                    .device_id_type(SanliulingDeviceIdTypeEnum.MAC.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // macMd5
        if (StringUtils.hasText(device.getMacmd5())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getMacmd5())
                    .device_id_type(SanliulingDeviceIdTypeEnum.MAC.getId())
                    .hash_type(SanliulingHashTypeEnum.MD5.getId())
                    .build();
            device_id.add(deviceId);
        }
        // imsi
        if (StringUtils.hasText(device.getImsi())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getImsi())
                    .device_id_type(SanliulingDeviceIdTypeEnum.IMSI.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // 序列号
        if (StringUtils.hasText(device.getSerialno())) {
            SanliulingDeviceIdReq deviceId = SanliulingDeviceIdReq.builder()
                    .device_id(device.getSerialno())
                    .device_id_type(SanliulingDeviceIdTypeEnum.SERIALID.getId())
                    .hash_type(SanliulingHashTypeEnum.NONE.getId())
                    .build();
            device_id.add(deviceId);
        }
        // osType
        int osType = 0;
        if (device.getOs() != null) {
            switch (device.getOs()) {
                case IOS:
                    osType = 1;
                    break;
                case ANDROID:
                    osType = 2;
                    break;
                default:
                    osType = 0;
                    break;
            }
        }
        // deviceType
        int deviceType = 0;
        if (device.getDevicetype() != null) {
            switch (device.getDevicetype()) {
                case PHONE:
                    deviceType = 2;
                    break;
                case TABLET:
                    deviceType = 1;
                    break;
                case TELEVISION:
                    deviceType = 3;
                    break;
                default:
                    deviceType = 0;
                    break;
            }
        }
        // screenDensity
        double screenDensity = 2;
        if (device.getDip() != null) {
            screenDensity = device.getDip() / 2;
        }
        // screenOrientation
        int screenOrientation = 0;
        if (device.getOrientation() != null) {
            switch (device.getOrientation()) {
                case VERTICAL:
                    screenOrientation = 1;
                    break;
                case HORIZONTAL:
                    screenOrientation = 2;
                    break;
                default:
                    screenOrientation = 0;
                    break;
            }
        }
        // caid
        List<SanliulingCaidReq> caidReqs = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(device.getCaids())) {
            for (Caid caid : device.getCaids()) {
                SanliulingCaidReq caidReq = SanliulingCaidReq.builder()
                        .ver(caid.getVersion())
                        .caid(caid.getCaid())
                        .build();
                caidReqs.add(caidReq);
            }
        }

        return SanliulingDeviceReq.builder()
                .device_id(device_id)
                .os_type(osType)
                .os_version(device.getOsv())
                .brand(device.getMake())
                .model(device.getModel())
                .device_type(deviceType)
                .screen_width(device.getW())
                .screen_height(device.getH())
                .screen_density(screenDensity)
                .screen_orientation(screenOrientation)
                .ostimezone(device.getTime_zone())
                .start_up_time(device.getDevice_start_sec())
                .sys_cpm_time(device.getSyst())
                .mb_time(device.getSystem_update_sec())
                .disk_total(device.getDisk_total())
                .mem_total(device.getMem_total())
                .update_mark(device.getUpdatemark())
                .boot_mark(device.getBootmark())
                .wifi_mac(device.getBssid())
                .caid(caidReqs)
                .device_name_md5(device.getDevice_name_md5())
                .machine(device.getHardware_machine())
                .appstorevc(device.getAppstore_ver())
                .manufacture("")
                .build();
    }

    /**
     * 手动设置 network实体
     *
     * @param device Device
     * @return SanliulingNetworkReq
     */
    private SanliulingNetworkReq setNetwork(Device device) {
        if (ObjectUtil.isEmpty(device)) {
            return null;
        }
        int networkType = 0;
        if (device.getConnectiontype() != null) {
            switch (device.getConnectiontype()) {
                case WIFI:
                    networkType = 1;
                    break;
                case CELL_2G:
                    networkType = 2;
                    break;
                case CELL_3G:
                    networkType = 3;
                    break;
                case CELL_4G:
                    networkType = 4;
                    break;
                case CELL_5G:
                    networkType = 5;
                    break;
                default:
                    networkType = 0;
                    break;
            }
        }
        int carrierId = 0;
        String realCarrierId = null;
        if (device.getCarrier() != null) {
            switch (device.getCarrier()) {
                case MOBILE:
                    carrierId = 70120;
                    break;
                case TELECOM:
                    carrierId = 70121;
                    break;
                case UNICOM:
                    carrierId = 70123;
                    break;
                default:
                    break;
            }
            realCarrierId = device.getCarrier().getIndex().toString();
        }
        return SanliulingNetworkReq.builder()
                .ip(device.getIp())
                .network_type(networkType)
                .carrier_id(carrierId)
                .real_carrier_id(realCarrierId)
                .build();
    }

    /**
     * 手动设置 geo实体
     *
     * @param geo Geo
     * @return SanliulingGpsReq
     */
    private SanliulingGpsReq setGps(Geo geo) {
        if (ObjectUtil.isEmpty(geo)) {
            return null;
        }
        int type = 2;
        if (geo.getType() != null) {
            if (geo.getType() == 1) {
                type = 1;
            }
        }
        return SanliulingGpsReq.builder()
                .type(type)
                .longitude(geo.getLon())
                .latitude(geo.getLat())
                .timestamp(System.currentTimeMillis())
                .build();
    }

    /**
     * 手动设置 adspace 实体
     *
     * @param imp          Imp
     * @param user         User
     * @param slot         Slot
     * @return PddImpReq
     */
    private SanliulingAdspaceReq setAdspace(Imp imp, User user, Slot slot) {
        if (ObjectUtil.isEmpty(imp) || ObjectUtil.isEmpty(slot)) {
            return null;
        }
        int adspaceType = 4;
        if (imp.getType() != null) {
            if (imp.getType() == 1 || imp.getType() == 2 ||  imp.getType() == 3 || imp.getType() == 4) {
                // 横幅、开屏、插屏、信息流
                adspaceType = imp.getType();
            } else if (imp.getType() == 5) {
                // 激励视频
                adspaceType = 8;
            }
        }
        List<String> installedPkgs = null;
        if (user != null) {
            installedPkgs = user.getInstalledAppPkgList();
        }
        SanliulingVideoObjectReq videoObjectReq = null;
        if (imp.getVideo() != null) {
            Video video = imp.getVideo();
            videoObjectReq = SanliulingVideoObjectReq.builder()
                    .w(video.getW())
                    .h(video.getH())
                    .maxduration(video.getMaxduration())
                    .minduration(video.getMinduration())
                    .format(0)
                    .build();
        }
        return SanliulingAdspaceReq.builder()
                .adspace_id(slot.getDspSlotCode())
                .adspace_type(adspaceType)
                .width(imp.getW())
                .height(imp.getH())
                .impression_num(1)
                .open_type(0)
                .interaction_type(Collections.singletonList(0))
                .installed_pkgs(installedPkgs)
                .bid_floor(imp.getBidfloor())
                .video_object(videoObjectReq)
                .build();
    }

    @Override
    public BidResponse getResponse(SanliulingReq req, SanliulingRes res, BidRequest bidRequest, Slot slot) {
        SanliulingCreativeRes creativeRes = res.getAds().get(0).getCreative().get(0);
        // 各种事件回调
        List<Track> tracking = new ArrayList<>();
        List<String> impUrls = null;
        List<String> clickUrls = null;
        List<String> startDownloadUrls = null;
        List<String> endDownloadUrls = null;
        List<String> startInstallUrls = null;
        List<String> endInstallUrls = null;
        List<String> deeplinkSuccessUrls = null;
        List<String> startPlayUrls = null;
        List<String> endPlayUrls = null;
        List<String> winUrls = null;
        for (SanliulingEventTrackRes eventTrack : creativeRes.getEvent_track()) {
            // 曝光回调
            if (eventTrack.getEvent_type().equals("1")) {
                if (impUrls == null) {
                    impUrls = new ArrayList<>();
                }
                impUrls.add(eventTrack.getNotify_url());
            }
            // 点击回调
            if (eventTrack.getEvent_type().equals("2")) {
                if (clickUrls == null) {
                    clickUrls = new ArrayList<>();
                }
                clickUrls.add(eventTrack.getNotify_url());
            }
            // 开始下载回调
            if (eventTrack.getEvent_type().equals("3")) {
                if (startDownloadUrls == null) {
                    startDownloadUrls = new ArrayList<>();
                }
                startDownloadUrls.add(eventTrack.getNotify_url());
            }
            // 下载完成回调
            if (eventTrack.getEvent_type().equals("4")) {
                if (endDownloadUrls == null) {
                    endDownloadUrls = new ArrayList<>();
                }
                endDownloadUrls.add(eventTrack.getNotify_url());
            }
            // 开始安装回调
            if (eventTrack.getEvent_type().equals("8")) {
                if (startInstallUrls == null) {
                    startInstallUrls = new ArrayList<>();
                }
                startInstallUrls.add(eventTrack.getNotify_url());
            }
            // 安装完成回调
            if (eventTrack.getEvent_type().equals("5")) {
                if (endInstallUrls == null) {
                    endInstallUrls = new ArrayList<>();
                }
                endInstallUrls.add(eventTrack.getNotify_url());
            }
            // deeplink成功回调
            if (eventTrack.getEvent_type().equals("9")) {
                if (deeplinkSuccessUrls == null) {
                    deeplinkSuccessUrls = new ArrayList<>();
                }
                deeplinkSuccessUrls.add(eventTrack.getNotify_url());
            }
            // 视频播放开始回调
            if (eventTrack.getEvent_type().equals("14")) {
                if (startPlayUrls == null) {
                    startPlayUrls = new ArrayList<>();
                }
                startPlayUrls.add(eventTrack.getNotify_url());
            }
            // 视频播放结束回调
            if (eventTrack.getEvent_type().equals("16")) {
                if (endPlayUrls == null) {
                    endPlayUrls = new ArrayList<>();
                }
                endPlayUrls.add(eventTrack.getNotify_url());
            }
            // 竞胜通知回调
            if (eventTrack.getEvent_type().equals("22")) {
                if (winUrls == null) {
                    winUrls = new ArrayList<>();
                }
                winUrls.add(eventTrack.getNotify_url());
            }
        }
        tracking.add(macroSubstitution(EventTypeEnum.IMP, impUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, clickUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, startDownloadUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, endDownloadUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, startInstallUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, endInstallUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, deeplinkSuccessUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, startPlayUrls, SanliulingMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, endPlayUrls, SanliulingMacroTypeEnum.mappingResult()));

        Track winTrack = macroSubstitution(EventTypeEnum.WIN, winUrls, SanliulingMacroTypeEnum.mappingResult());
        winUrls = winTrack.getUrls();

        // 构建 creative
        SanliulingInteractionObjectReq interactionObject = creativeRes.getInteraction_object();
        String clickUrl = null;
        String deeplink = null;
        String appIntroUrl = null;
        if (interactionObject != null) {
            clickUrl = interactionObject.getUrl();
            deeplink = interactionObject.getDeeplink();
            appIntroUrl = interactionObject.getIntro_url();
        }

        int width = 0;
        int height = 0;
        String title = null;
        String desc = null;
        List<String> imageUrls = null;
        String iconUrl = null;
        String buttonImgUrl = null;
        String buttonTxt = null;
        String videoUrl = null;
        Integer duration = null;
        if (creativeRes.getNative() != null) {
            // native
            SanliulingNativeRes nativeAd = creativeRes.getNative();
            if (nativeAd.getTitle() != null) {
                title = nativeAd.getTitle().getText();
            }
            desc = nativeAd.getDesc();
            buttonTxt =  nativeAd.getButtonTxt();
            if (CollectionUtil.isNotEmpty(nativeAd.getImgList())) {
                for (SanliulingImgRes imgRes : nativeAd.getImgList()) {
                    if (imgRes.getType().equals(1)) {
                        //主图
                        if (imageUrls == null) {
                            imageUrls = new ArrayList<>();
                            width =  imgRes.getWidth();
                            height = imgRes.getHeight();
                        }
                        imageUrls.add(imgRes.getUrl());
                    } else if (imgRes.getType().equals(2)) {
                        // icon
                        iconUrl = imgRes.getUrl();
                    } else if (imgRes.getType().equals(3)) {
                        // buttonImg
                        buttonImgUrl = imgRes.getUrl();
                    }
                }
            }
            if (nativeAd.getVid() != null) {
                videoUrl = nativeAd.getVid().getUrl();
                width = nativeAd.getVid().getWidth();
                height = nativeAd.getVid().getHeight();
                impUrls = new ArrayList<>();
                impUrls.add(nativeAd.getVid().getImgSrc());
                duration =  nativeAd.getVid().getDuration();
            }
        }

        Creative.CreativeBuilder creativeBuilder = Creative.builder()
                .deeplink(deeplink)
                .clickUrl(clickUrl)
                .mini_program_id(creativeRes.getMp_id())
                .mini_program_path(creativeRes.getMp_path())
                .imgUrl(imageUrls)
                .videoUrl(videoUrl)
                .duration(duration)
                .videoWidth(width)
                .videoHeight(height)
                .width(width)
                .height(height)
                .title(title)
                .textDesc(desc)
                .logoUrl(iconUrl)
                ;

            if (creativeRes.getDownload_object() != null) {
                SanliulingDownloadObjectRes downloadObj = creativeRes.getDownload_object();
                String appVersionCode = null;
                if (downloadObj.getApp_version_code() != null) {
                    appVersionCode =  downloadObj.getApp_version_code().toString();
                }
                creativeBuilder.appPkg(downloadObj.getPackage_name())
                        .appName(downloadObj.getApp_name())
                        .appDownUrl(downloadObj.getUrl())
                        .appIconUrl(iconUrl)
                        .appVersionCode(appVersionCode)
                        .appVersionName(downloadObj.getApp_version())
                        .appPublisher(downloadObj.getAuthor())
                        .appUserRights(downloadObj.getApp_permissions())
                        .appPrivacyAgreement(downloadObj.getPrivacy_url())
                        .developerName(downloadObj.getAuthor())
                        .ver(downloadObj.getApp_version())
                        .privacyUrl(downloadObj.getPrivacy_url())
                        .permission_url(downloadObj.getPermission_url())
                        .introUrl(downloadObj.getFunction_desc_url())
                        .md5(downloadObj.getMd5());

            }

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(req.getBid())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(creativeRes.getPrice())
                .nurls(winUrls)
                .build();



        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creativeBuilder.build());
        return bidResponse;
    }
}
