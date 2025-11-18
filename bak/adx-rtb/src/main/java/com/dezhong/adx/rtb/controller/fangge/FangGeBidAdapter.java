package com.dezhong.adx.rtb.controller.fangge;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.fangge.enums.FangGeMacroEnum;
import com.dezhong.adx.rtb.controller.fangge.enums.FangGeMatchObject;
import com.dezhong.adx.rtb.controller.fangge.req.FangGeReq;
import com.dezhong.adx.rtb.controller.fangge.req.bean.FangGeAppReq;
import com.dezhong.adx.rtb.controller.fangge.req.bean.FangGeDeviceReq;
import com.dezhong.adx.rtb.controller.fangge.req.bean.FangGeImpReq;
import com.dezhong.adx.rtb.controller.fangge.res.FangGeRes;
import com.dezhong.adx.rtb.controller.fangge.res.bean.*;
import com.dezhong.adx.rtb.support.BidConfigure;
import com.dezhong.adx.rtb.util.DoubleClickCrypto;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.SignatureException;
import java.util.*;

/**
 * @author by szl on 2024/3/13 17:31.
 */
@Component
public class FangGeBidAdapter extends BaseBidAdapter {
    public static DoubleClickCrypto.Price clickCrypto = null;

    static {
        try {
            DoubleClickCrypto.Keys keys = new DoubleClickCrypto.Keys(BidConfigure.fangGeEkey, BidConfigure.fangGeIkey);
            clickCrypto = new DoubleClickCrypto.Price(keys);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws SignatureException {
//        System.out.println(clickCrypto.encodePriceMicros(12, null));
        System.out.println(clickCrypto.decodePriceMicros("1B2M2Y8AsgTpgAmY7PhCfillTtAhSEp3pVpA9A"));
    }

    public static BidRequest getBidRequest(FangGeReq req) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getId());
        setDevice(req, bidRequest);
        setImp(req, bidRequest);

        return bidRequest;
    }

    /**
     * 手动设置 imp 实体
     *
     * @param req        FangGeReq
     * @param bidRequest BidRequest
     */
    private static void setImp(FangGeReq req, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(req.getImp())) {
            FangGeImpReq impReq = req.getImp().get(0);
            if (ObjectUtil.isEmpty(impReq.getSlot_id())) {
                return;
            }

            bidRequest.setImp(Collections.singletonList(Imp.builder()
                    .id(req.getId())
                    .bidfloor(impReq.getBid_floor())
                    .tagid(Integer.parseInt(impReq.getSlot_id()))
                    .build()));

            setApp(req, bidRequest, Integer.parseInt(impReq.getSlot_id()));
        }
    }

    /**
     * 手动设置 app 实体
     *
     * @param req        FangGeReq
     * @param bidRequest BidRequest
     * @param appId      Integer
     */
    private static void setApp(FangGeReq req, BidRequest bidRequest, Integer appId) {
        FangGeAppReq appReq = req.getApp();
        bidRequest.setApp(App.builder()
                .id(String.valueOf(appId).substring(0, 5))
                .name(appReq.getName())
                .bundle(appReq.getBundle())
                .ver(appReq.getVersion())
                .build());
    }

    /**
     * 手动设置 device 实体
     *
     * @param req        FangGeReq
     * @param bidRequest BidRequest
     */
    private static void setDevice(FangGeReq req, BidRequest bidRequest) {
        if (ObjectUtil.isNotEmpty(req.getDevice())) {
            FangGeDeviceReq deviceReq = req.getDevice();
            bidRequest.setDevice(Device.builder()
                    .ip(deviceReq.getIp())
                    .ua(deviceReq.getUa())
                    .devicetype(FangGeMatchObject.matchDeviceType(deviceReq.getDevicetype()))
                    .h(deviceReq.getH())
                    .w(deviceReq.getW())
                    .orientation(FangGeMatchObject.matchOrientation(deviceReq.getOrientation()))
                    .carrier(FangGeMatchObject.carrierType(deviceReq.getCarrier()))
                    .connectiontype(FangGeMatchObject.matchConnectionType(deviceReq.getConnection_type()))
                    .os(FangGeMatchObject.matchOsType(deviceReq.getOs()))
                    .geo(Geo.builder()
                            .lat(Double.parseDouble(ObjectUtil.isNotEmpty(deviceReq.getGeo()) ? ObjectUtil.isNotEmpty(deviceReq.getGeo().getLat()) ? String.valueOf(deviceReq.getGeo().getLat()) : "0.00" : "0.00"))
                            .lon(Double.parseDouble(ObjectUtil.isNotEmpty(deviceReq.getGeo()) ? ObjectUtil.isNotEmpty(deviceReq.getGeo().getLon()) ? String.valueOf(deviceReq.getGeo().getLon()) : "0.00" : "0.00"))
                            .build())
                    .make(deviceReq.getMake())
                    .model(deviceReq.getModel())
                    .osv(deviceReq.getOsv())
                    .mac(deviceReq.getMac())
                    .macmd5(deviceReq.getMac_md5())
                    .did(deviceReq.getImei())
                    .didmd5(deviceReq.getImei_md5())
                    .oaid(deviceReq.getOaid())
                    .oaidmd5(deviceReq.getOaid_md5())
                    .idfa(deviceReq.getIdfa())
                    .idfamd5(deviceReq.getIdfa_md5())
                    .dpid(deviceReq.getAndroid_id())
                    .dpidmd5(deviceReq.getAndroid_id_md5())
                    .caid(deviceReq.getCaid())
                    .caid_version(deviceReq.getCaid_version())
                    .bootmark(deviceReq.getBoot_mark())
                    .updatemark(deviceReq.getUpdate_mark())
                    .device_start_sec(deviceReq.getBoot_time())
                    .system_update_sec(deviceReq.getUpdate_time())
                    .country(deviceReq.getCountry_code())
                    .hmscore(deviceReq.getVercode_hms())
                    .build());
        }
    }

    public static List<FangGeSeatBidRes> getBidRes(BidRequest bidRequest, BidResponse bidResponse, FangGeReq req, FangGeRes res) {
        Creative creative = bidResponse.getCreative();
        FangGeSeatBidRes fangGeBidRes = FangGeSeatBidRes.builder()
                .seat("")
                .build();

        FangGeBidRes bidRes = FangGeBidRes.builder()
                .id(req.getId())
                .impid(req.getId())
                .creative_id(getFangGeCreativeMd5(creative, bidResponse.getSlot()))
                .price(ObjectUtil.isNotEmpty(bidResponse.getRealBidPrice()) ? bidResponse.getRealBidPrice() : 0)
                .nurl(bidResponse.getNurl())
                .build();
        if (StringUtils.hasText(creative.getClickUrl()) && StringUtils.hasText(creative.getDeeplink()) && !StringUtils.hasText(creative.getAppPkg())) {
            bidRes.setSupport_action(2);
        } else if (StringUtils.hasText(creative.getClickUrl()) && !StringUtils.hasText(creative.getDeeplink()) && !StringUtils.hasText(creative.getAppPkg())) {
            bidRes.setSupport_action(0);
        } else if (StringUtils.hasText(creative.getAppPkg())) {
            bidRes.setSupport_action(1);

            bidRes.setApp(FangGeAppRes.builder()
                    .name(creative.getAppName())
                    .package_name(creative.getAppPkg())
                    .app_id(creative.getAppId())
                    .app_version(creative.getAppVersionCode())
                    .developer(creative.getDeveloperName())
                    .app_privacy(creative.getPrivacyUrl())
                    .app_permission(creative.getPermission_url())
                    .app_desc_url(creative.getIntroUrl())
                    .build());
        } else if (StringUtils.hasText(creative.getMini_program_id()) && StringUtils.hasText(creative.getMini_program_path())) {
            bidRes.setSupport_action(3);
        }
        FangGeNativeRes nativeRes = new FangGeNativeRes();
        List<Integer> templateIds = new ArrayList<>();
        if (CollectionUtil.isEmpty(req.getImp().get(0).getTemplate_id())) {
            templateIds.add(1);
            templateIds.add(5);
            templateIds.add(6);
            templateIds.add(7);
            templateIds.add(9);
            templateIds.add(11);
        } else {
            templateIds.addAll(req.getImp().get(0).getTemplate_id());
        }
        switch (creative.getImgUrl().size()) {
            case 1:
                if (StringUtils.hasText(creative.getVideoUrl()) && templateIds.contains(6)) {
                    nativeRes.setTemplate_id(6);
                } else if (StringUtils.hasText(creative.getTitle()) && StringUtils.hasText(creative.getTextDesc()) && templateIds.contains(1)) {
                    nativeRes.setTemplate_id(1);
                } else if (StringUtils.hasText(creative.getAppIconUrl()) && templateIds.contains(9)) {
                    nativeRes.setTemplate_id(7);
                } else {
                    nativeRes.setTemplate_id(11);
                }
                break;
            case 2:
            case 3:
                if (StringUtils.hasText(creative.getTitle()) && StringUtils.hasText(creative.getTextDesc()) && templateIds.contains(5)) {
                    nativeRes.setTemplate_id(5);
                } else if (StringUtils.hasText(creative.getAppIconUrl()) && templateIds.contains(9)) {
                    nativeRes.setTemplate_id(9);
                }
                break;
            default:
                if (StringUtils.hasText(creative.getVideoUrl())) {
                    nativeRes.setTemplate_id(6);
                }
        }

        List<FangGeAssetRes> assetRes = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            creative.getImgUrl().forEach(img -> {
                assetRes.add(FangGeAssetRes.builder()
                        .image(FangGeImageRes.builder()
                                .type(1)
                                .url(img)
                                .w(creative.getWidth())
                                .h(creative.getHeight())
                                .build())
                        .build());
            });
        }
        if (StringUtils.hasText(creative.getVideoUrl())) {
            assetRes.add(FangGeAssetRes.builder()
                    .video(FangGeVideoRes.builder()
                            .url(creative.getVideoUrl())
                            .w(creative.getVideoWidth())
                            .h(creative.getVideoHeight())
                            .duration(creative.getDuration())
                            .cover_url(CollectionUtil.isNotEmpty(creative.getImgUrl()) ? creative.getImgUrl().get(0) : null)
                            .build())
                    .build());
        }
        if (StringUtils.hasText(creative.getTitle())) {
            assetRes.add(FangGeAssetRes.builder()
                    .data(FangGeDataRes.builder()
                            .type(1)
                            .value(creative.getTitle())
                            .build())
                    .build());
        }
        if (StringUtils.hasText(creative.getTextDesc())) {
            assetRes.add(FangGeAssetRes.builder()
                    .data(FangGeDataRes.builder()
                            .type(2)
                            .value(creative.getTextDesc())
                            .build())
                    .build());
        }

        FangGeTrackingRes trackingRes = FangGeTrackingRes.builder()
                .landing_page(creative.getClickUrl())
                .deep_link(creative.getDeeplink())
                .wx_program_id(creative.getMini_program_id())
                .wx_program_path(creative.getMini_program_path())
                .build();

        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, FangGeMacroEnum.mappingResult());
            // @formatter:off
            switch (item.getEvent()) {
                case IMP:
                    trackingRes.setImp_trackers(callback);
                    break;
                case CLICK:
                    trackingRes.setClk_trackers(callback);
                    break;
                case DP_SUCC:
                    trackingRes.setDeeplink_tracker(callback);
                    break;
                case DOWN_START:
                    trackingRes.setDownload_start(callback);
                    break;
                case DOWN_END:
                    trackingRes.setDownload_end(callback);
                    break;
                case INSTALL_START:
                    trackingRes.setInstall_start(callback);
                    break;
                case INSTALL_END:
                    trackingRes.setInstall_end(callback);
                    break;
                case VIDEO_START:
                    trackingRes.setVideo_start_play(callback);
                    break;
                case VIDEO_ONE_QUARTER:
                    trackingRes.setVideo_25_play(callback);
                    break;
                case VIDEO_HALF:
                    trackingRes.setVideo_50_play(callback);
                    break;
                case VIDEO_THREE_QUARTER:
                    trackingRes.setVideo_70_play(callback);
                    break;
            }
        });

        nativeRes.setAssets(assetRes);
        bidRes.setTracking(trackingRes);
        bidRes.setNativex(nativeRes);
        fangGeBidRes.setBid(Collections.singletonList(bidRes));
        return Collections.singletonList(fangGeBidRes);
    }

    /**
     * 生成创意唯一id
     *
     * @param creative Creative
     * @return 唯一id
     */
    public static String getFangGeCreativeMd5(Creative creative, Slot slot) {
        StringJoiner target = new StringJoiner(",");
        if (StringUtils.hasText(creative.getAppPkg())) {
            target.add(creative.getAppPkg());
            if (StringUtils.hasText(creative.getOppoChannel())) {
                target.add(creative.getOppoChannel());
            }
        } else if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            for (String img : creative.getImgUrl()) {
                int finishIndex = !img.contains("?") ? img.length() : img.indexOf("?");
                target.add(img.substring(0, finishIndex));
            }
        }
        return DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8));
    }

    public static Integer getWinPrice(String ap) throws SignatureException {
        Long Price = clickCrypto.decodePriceMicros(ap);
        return Price.intValue();
    }
}
