package com.dezhong.adx.rtb.manager.microengine;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Pmp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.bean.bid.User;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.microengine.enums.MicroEngineMacroTypeEnum;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineApp;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineBidRequest;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineDeal;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineDevice;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineGeo;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineImp;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEnginePmp;
import com.dezhong.adx.rtb.manager.microengine.req.MicroEngineUser;
import com.dezhong.adx.rtb.manager.microengine.res.MicroEngineBidResponse;
import com.dezhong.adx.rtb.service.TrackingTokenService;
import com.dezhong.adx.rtb.service.TrackingTokenService.TrackingTokenContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter responsible for translating between internal ADX request/response and MicroEngine protocol.
 *
 * @author jackson
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class MicroEngineAdapter extends BasicParamAdapter<MicroEngineBidRequest, MicroEngineBidResponse> {

    private final TrackingTokenService trackingTokenService;

    {
        this.mappingResult = MicroEngineMacroTypeEnum.mappingResult();
    }

    @Override
    public MicroEngineBidRequest getRequest(BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(bidRequest) || CollectionUtil.isEmpty(bidRequest.getImp())) {
            return null;
        }
        Imp imp = bidRequest.getImp().get(0);
        Device device = bidRequest.getDevice();
        App app = bidRequest.getApp();
        MicroEngineConfig config = null;
        if (StringUtils.hasText(slot.getDspSlotExt())) {
            config = JSON.parseObject(slot.getDspSlotExt(), MicroEngineConfig.class);
        }
        MicroEngineBidRequest.MicroEngineBidRequestBuilder builder = MicroEngineBidRequest.builder()
                .id(bidRequest.getId())
                .test(bidRequest.getTest() == 1)
                .imp(Collections.singletonList(buildImp(imp, slot, config)))
                .app(buildApp(app, slot))
                .device(buildDevice(device))
                .user(buildUser(bidRequest.getUser()));

        MicroEngineBidRequest request = builder.build();
        request.setImpid(imp.getId());
        request.setTagid(resolveMicroSlotTagId(slot, config, imp));
        int rofit = Optional.ofNullable(imp.getRofit()).orElse(0);
        request.setRofit(rofit);
        int bidfloor = Optional.ofNullable(imp.getBidfloor()).orElse(Optional.ofNullable(slot.getDspBidFloor()).orElse(0));
        request.setBidfloor(bidfloor + rofit);
        request.setUrl(slot.getBidUrl());
        if (log.isInfoEnabled()) {
            log.info("MicroEngineAdapter build request -> requestId:{}, impId:{}, slotId:{}, dspSlotCode:{}, payload:{}",
                    request.getId(), request.getImpid(), slot.getSlotId(), slot.getDspSlotCode(), JSON.toJSONString(request));
        }
        return request;
    }

    @Override
    public BidResponse getResponse(MicroEngineBidRequest req, MicroEngineBidResponse res, BidRequest bidRequest, Slot slot) {
        if (ObjectUtil.isEmpty(res) || CollectionUtil.isEmpty(res.getSeatbid())) {
            return null;
        }
        MicroEngineBidResponse.SeatBid seatBid = res.getSeatbid().get(0);
        if (seatBid == null || CollectionUtil.isEmpty(seatBid.getBid())) {
            return null;
        }
        MicroEngineBidResponse.Bid bid = seatBid.getBid().get(0);
        int reqBidfloor = Optional.ofNullable(req.getBidfloor()).orElse(0);
        int reqRofit = Optional.ofNullable(req.getRofit()).orElse(0);
        int channelBidPrice = Math.max(reqBidfloor - reqRofit, 0);
        int adjustedRofit = reqRofit;
        BidResponse.BidResponseBuilder builder = BidResponse.builder()
                .id(res.getId())
                .bidid(res.getBidid())
                .impid(bid.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(adjustedRofit)
                .bidPrice(channelBidPrice)
                .basePrice(convertPriceToFen(bid.getPrice()))
                .nurl(bid.getNurl())
                .lurl(CollectionUtil.isNotEmpty(bid.getLurls()) ? bid.getLurls().get(0) : null);

        BidResponse bidResponse = builder.build();
        if (StringUtils.hasText(bid.getNurl())) {
            bidResponse.setNurls(Collections.singletonList(bid.getNurl()));
        }
        int basePrice = bidResponse.getBasePrice() != null ? bidResponse.getBasePrice() : 0;
        if (basePrice > 0 && bidResponse.getBidPrice() > 0) {
            int maxRofit = Math.max(basePrice - bidResponse.getBidPrice() - 1, 0);
            if (bidResponse.getRofit() > maxRofit) {
                bidResponse.setRofit(maxRofit);
            }
        }
        if (basePrice > 0) {
            bidResponse.setWinPrice(basePrice);
            bidResponse.setRealBidPrice(Math.max(basePrice - bidResponse.getRofit(), 0));
        }
        bidResponse.setTracking(buildTracking(bid, bidRequest, res));
        bidResponse.setCreative(buildCreative(bid));
        if (log.isInfoEnabled()) {
            log.info("MicroEngineAdapter parse response -> requestId:{}, bidId:{}, impId:{}, price:{}, bidPrice:{}, rofit:{}, creative:{}",
                    req != null ? req.getId() : null,
                    bid != null ? bid.getId() : null,
                    bid != null ? bid.getImpid() : null,
                    bid != null ? bid.getPrice() : null,
                    bidResponse.getBidPrice(),
                    bidResponse.getRofit(),
                    JSON.toJSONString(bidResponse.getCreative()));
        }
        return bidResponse;
    }

    private MicroEngineImp buildImp(Imp imp, Slot slot, MicroEngineConfig config) {
        String slotId = (config != null && StringUtils.hasText(config.getSlotid())) ? config.getSlotid() : slot.getDspSlotCode();
        MicroEngineImp.MicroEngineImpBuilder builder = MicroEngineImp.builder()
                .id(imp.getId())
                .slotid(slotId)
                .w(imp.getW())
                .h(imp.getH())
                .minduration(imp.getVideo() != null ? imp.getVideo().getMinduration() : null)
                .maxduration(imp.getVideo() != null ? imp.getVideo().getMaxduration() : null)
                .bidfloor(convertBidfloor(imp, slot))
                .bidtype(0)
                .formids(resolveFormIds(imp, slot, config))
                .adtype(resolveAdType(imp, slot, config))
                .ctype(resolveCtype(imp, config))
                .support_interact(resolveSupportInteract(config))
                .support_size_type(resolveSupportSizeType(imp, config))
                .secure(resolveSecure(slot, config));

        if (imp.getPmp() != null && CollectionUtil.isNotEmpty(imp.getPmp().getDeals())) {
            builder.pmp(buildPmp(imp.getPmp()));
        }
        return builder.build();
    }

    private MicroEngineApp buildApp(App app, Slot slot) {
        if (app == null && !StringUtils.hasText(slot.getAppName())) {
            return null;
        }
        String name = StringUtils.hasText(slot.getAppName()) ? slot.getAppName() : app != null ? app.getName() : null;
        String bundle = StringUtils.hasText(slot.getAppBundle()) ? slot.getAppBundle() : app != null ? app.getBundle() : null;
        String ver = StringUtils.hasText(slot.getAppVer()) ? slot.getAppVer() : app != null ? app.getVer() : null;
        if (!StringUtils.hasText(name) || !StringUtils.hasText(bundle) || !StringUtils.hasText(ver)) {
            return null;
        }
        return MicroEngineApp.builder()
                .id(app != null ? app.getId() : null)
                .name(name)
                .ver(ver)
                .bundle(bundle)
                .sdk_version(null)
                .cat(Collections.emptyList())
                .build();
    }

    private MicroEngineDevice buildDevice(Device device) {
        if (device == null) {
            return null;
        }
        return MicroEngineDevice.builder()
                .imei(device.getDid())
                .imeimd5(device.getDidmd5())
                .oaid(device.getOaid())
                .oaidmd5(device.getOaidmd5())
                .aid(device.getDpid())
                .aidmd5(device.getDpidmd5())
                .idfa(device.getIdfa())
                .idfamd5(device.getIdfamd5())
                .caid(device.getCaid())
                .caid_version(device.getCaid_version())
                .ali_aaid(device.getAaid())
                .os(mapOs(device.getOs()))
                .osv(device.getOsv())
                .make(device.getMake())
                .model(device.getModel())
                .devicetype(mapDeviceType(device.getDevicetype()))
                .ip(device.getIp())
                .mac(device.getMac())
                .macmd5(device.getMacmd5())
                .ua(device.getUa())
                .carrier(mapCarrier(device.getCarrier()))
                .connection_type(mapConnection(device.getConnectiontype()))
                .sw(device.getW())
                .sh(device.getH())
                .den(device.getDip() != null ? BigDecimal.valueOf(device.getDip()).setScale(0, RoundingMode.HALF_UP).intValue() : null)
                .ori(mapOrientation(device.getOrientation()))
                .geo(buildGeo(device.getGeo()))
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .verCodeOfHms(device.getHmscore())
                .verCodeOfAG(device.getAppstore_ver())
                .agCountry_code(device.getCountry())
                .device_name(device.getHardware_machine())
                .device_model(device.getHardware_model())
                .device_init_time(device.getSystem_init_time())
                .device_startup_time(device.getDevice_start_sec())
                .device_upgrade_time(device.getSystem_update_sec())
                .system_total_mem(device.getMem_total())
                .system_free_mem(null)
                .system_total_disk(device.getDisk_total())
                .system_free_disk(null)
                .language(device.getLanguage())
                .ppi(device.getPpi())
                .paid(device.getPaid())
                .build();
    }

    private MicroEngineGeo buildGeo(Geo geo) {
        if (geo == null) {
            return null;
        }
        MicroEngineGeo.MicroEngineGeoBuilder builder = MicroEngineGeo.builder();
        if (geo.getLat() != null) {
            builder.lat(geo.getLat().floatValue());
        }
        if (geo.getLon() != null) {
            builder.lon(geo.getLon().floatValue());
        }
        builder.city(geo.getCity());
        return builder.build();
    }

    private MicroEngineUser buildUser(User user) {
        if (user == null) {
            return null;
        }
        MicroEngineUser microEngineUser = MicroEngineUser.builder()
                .id(user.getId())
                .gender(user.getGender())
                .age(null)
                .audience_tag(split(user.getKeywords()))
                .app_list(user.getInstalledAppPkgList())
                .build();
        if (CollectionUtil.isEmpty(microEngineUser.getAudience_tag())) {
            microEngineUser.setAudience_tag(null);
        }
        if (CollectionUtil.isEmpty(microEngineUser.getApp_list())) {
            microEngineUser.setApp_list(null);
        }
        return microEngineUser;
    }

    private List<Track> buildTracking(MicroEngineBidResponse.Bid bid,
                                      BidRequest bidRequest,
                                      MicroEngineBidResponse res) {
        List<Track> tracks = new ArrayList<>();
        tracks.add(wrapTrackToken(EventTypeEnum.IMP, bid.getImp_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.CLICK, bid.getClick_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.DOWN_START, bid.getDown_start_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.DOWN_END, bid.getDown_comp_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.INSTALL_START, bid.getInstall_start_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.INSTALL_END, bid.getInstall_comp_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.DP_SUCC, bid.getDp_trackers(), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_CLOSE, bid.getVideo_close_trackers(), bidRequest, bid, res));
        tracks.addAll(buildVideoTrackers(bid.getVideo_trackers(), bidRequest, bid, res));
        tracks.removeIf(track -> track == null || CollectionUtil.isEmpty(track.getUrls()));
        return tracks;
    }

    private List<Track> buildVideoTrackers(List<MicroEngineBidResponse.VideoTracker> trackers,
                                           BidRequest bidRequest,
                                           MicroEngineBidResponse.Bid bid,
                                           MicroEngineBidResponse res) {
        if (CollectionUtil.isEmpty(trackers)) {
            return Collections.emptyList();
        }
        Map<Integer, List<String>> map = new HashMap<>();
        for (MicroEngineBidResponse.VideoTracker tracker : trackers) {
            if (tracker == null || !StringUtils.hasText(tracker.getUrl())) {
                continue;
            }
            map.computeIfAbsent(tracker.getEvent(), k -> new ArrayList<>()).add(tracker.getUrl());
        }
        List<Track> tracks = new ArrayList<>();
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_START, map.get(0), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_ONE_QUARTER, map.get(25), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_HALF, map.get(50), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_THREE_QUARTER, map.get(75), bidRequest, bid, res));
        tracks.add(wrapTrackToken(EventTypeEnum.VIDEO_END, map.get(100), bidRequest, bid, res));
        tracks.removeIf(track -> track == null || CollectionUtil.isEmpty(track.getUrls()));
        return tracks;
    }

    private Track wrapTrackToken(EventTypeEnum eventType, List<String> originalUrls,
                                 BidRequest bidRequest,
                                 MicroEngineBidResponse.Bid bid,
                                 MicroEngineBidResponse res) {
        Track track = macroSubstitution(eventType, originalUrls, mappingResult);
        if (track == null || CollectionUtil.isEmpty(track.getUrls())) {
            return null;
        }
        List<String> proxyUrls = trackingTokenService.buildProxyUrls(
                TrackingTokenContext.builder()
                        .event(eventType)
                        .urls(track.getUrls())
                        .requestId(bidRequest.getId())
                        .impId(bid.getImpid())
                        .bidId(res != null ? res.getBidid() : bid.getId())
                        .build());
        if (CollectionUtil.isEmpty(proxyUrls)) {
            return null;
        }
        track.setUrls(proxyUrls);
        return track;
    }

    private Integer resolveMicroSlotTagId(Slot slot, MicroEngineConfig config, Imp imp) {
        String slotCode = null;
        if (config != null && StringUtils.hasText(config.getSlotid())) {
            slotCode = config.getSlotid();
        } else if (StringUtils.hasText(slot.getDspSlotCode())) {
            slotCode = slot.getDspSlotCode();
        }
        if (!StringUtils.hasText(slotCode)) {
            return imp.getTagid();
        }
        try {
            return Integer.valueOf(slotCode);
        } catch (NumberFormatException e) {
            log.warn("microengine mapping slotId parse error, slotId:{}, fallback to request tagid:{}", slotCode, imp.getTagid());
            return imp.getTagid();
        }
    }

    private Creative buildCreative(MicroEngineBidResponse.Bid bid) {
        MicroEngineBidResponse.Adm adm = bid.getAdm();
        if (adm == null) {
            return null;
        }
        Creative.CreativeBuilder builder = Creative.builder()
                .title(adm.getTitle())
                .textDesc(adm.getDesc())
                .clickUrl(StringUtils.hasText(adm.getLand()) ? adm.getLand() : adm.getH5_land())
                .deeplink(adm.getDplink());

        if (CollectionUtil.isNotEmpty(adm.getImg())) {
            List<String> imgs = adm.getImg().stream()
                    .map(MicroEngineBidResponse.Image::getUrl)
                    .filter(StringUtils::hasText)
                    .collect(Collectors.toList());
            builder.imgUrl(imgs);
            if (CollectionUtil.isNotEmpty(adm.getImg())) {
                MicroEngineBidResponse.Image image = adm.getImg().get(0);
                builder.width(image.getW());
                builder.height(image.getH());
            }
        }
        if (adm.getVideo() != null) {
            builder.videoUrl(adm.getVideo().getUrl());
            builder.videoWidth(adm.getVideo().getW());
            builder.videoHeight(adm.getVideo().getH());
            builder.duration(adm.getVideo().getDuration());
        }
        if (adm.getApp() != null) {
            MicroEngineBidResponse.AdmApp app = adm.getApp();
            builder.appName(app.getName());
            builder.appPkg(app.getPackage_name());
            builder.appIconUrl(app.getIcon());
            builder.appVersionName(app.getApp_version());
            builder.appDownUrl(adm.getLand());
            builder.appPublisher(app.getDevelop());
            builder.appPrivacyAgreement(app.getPrivacy());
            builder.appUserRights(app.getPermission());
        }
        if (adm.getExt() != null) {
            MicroEngineBidResponse.AdmExt ext = adm.getExt();
            builder.logoUrl(ext.getLogo());
            builder.logoSource(ext.getAdvertiser_name());
        }
        return builder.build();
    }

    private MicroEnginePmp buildPmp(Pmp pmp) {
        return MicroEnginePmp.builder()
                .deal(pmp.getDeals().stream()
                        .map(deal -> MicroEngineDeal.builder()
                                .deal(deal.getId())
                                .price(deal.getBidfloor())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }

    private List<Integer> resolveFormIds(Imp imp, Slot slot, MicroEngineConfig config) {
        if (config != null && CollectionUtil.isNotEmpty(config.getFormids())) {
            return config.getFormids();
        }
        Integer type = slot.getDspSlotTypeId();
        if (type == null) {
            type = imp.getType();
        }
        if (type == null) {
            return Collections.singletonList(1);
        }
        switch (type) {
            case 1:
                return Collections.singletonList(3);
            case 2:
            case 3:
                return Collections.singletonList(6);
            case 4:
                return Collections.singletonList(1);
            case 5:
                return Collections.singletonList(4);
            default:
                return Collections.singletonList(1);
        }
    }

    private Integer resolveAdType(Imp imp, Slot slot, MicroEngineConfig config) {
        if (config != null && config.getAdtype() != null) {
            return config.getAdtype();
        }
        Integer type = slot.getDspSlotTypeId();
        if (type == null && imp.getType() != null) {
            type = imp.getType();
        }
        if (type == null) {
            return null;
        }
        switch (type) {
            case 1:
                return 4;
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 7;
            case 5:
                return 10;
            default:
                return null;
        }
    }

    private List<Integer> resolveCtype(Imp imp, MicroEngineConfig config) {
        if (config != null && CollectionUtil.isNotEmpty(config.getCtype())) {
            return config.getCtype();
        }
        if (imp.getVideo() != null) {
            return Collections.singletonList(10);
        }
        return Collections.singletonList(9);
    }

    private List<Integer> resolveSupportInteract(MicroEngineConfig config) {
        if (config != null && CollectionUtil.isNotEmpty(config.getSupportInteract())) {
            return config.getSupportInteract();
        }
        return null;
    }

    private List<Integer> resolveSupportSizeType(Imp imp, MicroEngineConfig config) {
        if (config != null && CollectionUtil.isNotEmpty(config.getSupportSizeType())) {
            return config.getSupportSizeType();
        }
        if (imp.getW() == null || imp.getH() == null || imp.getW().equals(imp.getH())) {
            return null;
        }
        if (imp.getW() > imp.getH()) {
            return Collections.singletonList(1);
        }
        return Collections.singletonList(2);
    }

    private Integer resolveSecure(Slot slot, MicroEngineConfig config) {
        if (config != null && config.getSecure() != null) {
            return config.getSecure();
        }
        return StringUtils.startsWithIgnoreCase(slot.getBidUrl(), "https") ? 1 : 0;
    }

    private Float convertBidfloor(Imp imp, Slot slot) {
        int bidfloor = Optional.ofNullable(imp.getBidfloor()).orElse(Optional.ofNullable(slot.getDspBidFloor()).orElse(0));
        int rofit = Optional.ofNullable(imp.getRofit()).orElse(0);
        BigDecimal value = BigDecimal.valueOf(bidfloor + rofit).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        return value.floatValue();
    }

    private int convertPriceToFen(Float price) {
        if (price == null) {
            return 0;
        }
        return BigDecimal.valueOf(price).setScale(0, RoundingMode.HALF_UP).intValue();
    }

    private List<String> split(String keywords) {
        if (!StringUtils.hasText(keywords)) {
            return Collections.emptyList();
        }
        return java.util.Arrays.stream(keywords.split("[,，]"))
                .filter(StringUtils::hasText)
                .collect(Collectors.toList());
    }

    private Integer mapOs(OsTypeEnum os) {
        if (os == null) {
            return 0;
        }
        if (OsTypeEnum.IOS.equals(os)) {
            return 1;
        }
        if (OsTypeEnum.ANDROID.equals(os)) {
            return 2;
        }
        return 0;
    }

    private Integer mapDeviceType(DeviceTypeEnum type) {
        if (type == null) {
            return null;
        }
        if (DeviceTypeEnum.PHONE.equals(type)) {
            return 1;
        }
        if (DeviceTypeEnum.TABLET.equals(type)) {
            return 2;
        }
        if (DeviceTypeEnum.TELEVISION.equals(type)) {
            return 5;
        }
        if (DeviceTypeEnum.COMPUTER.equals(type)) {
            return 4;
        }
        return 3;
    }

    private Integer mapCarrier(CarrierTypeEnum carrier) {
        if (carrier == null) {
            return 0;
        }
        switch (carrier) {
            case MOBILE:
                return 1;
            case UNICOM:
                return 2;
            case TELECOM:
                return 3;
            default:
                return 0;
        }
    }

    private Integer mapConnection(ConnectionTypeEnum connectiontype) {
        if (connectiontype == null) {
            return 0;
        }
        switch (connectiontype) {
            case WIFI:
                return 1;
            case CELL_2G:
                return 2;
            case CELL_3G:
                return 3;
            case CELL_4G:
                return 4;
            case CELL_5G:
                return 5;
            case ETHERNET:
                return 6;
            default:
                return 0;
        }
    }

    private Integer mapOrientation(OrientationTypeEnum orientation) {
        if (orientation == null) {
            return 0;
        }
        if (OrientationTypeEnum.VERTICAL.equals(orientation)) {
            return 1;
        }
        if (OrientationTypeEnum.HORIZONTAL.equals(orientation)) {
            return 2;
        }
        return 0;
    }
}


