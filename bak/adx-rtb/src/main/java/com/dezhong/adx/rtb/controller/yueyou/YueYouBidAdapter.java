package com.dezhong.adx.rtb.controller.yueyou;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import com.dezhong.adx.rtb.controller.BaseBidAdapter;
import com.dezhong.adx.rtb.controller.yueyou.enums.YueYouObjectEnum;
import com.dezhong.adx.rtb.controller.yueyou.req.YueYouReq;
import com.dezhong.adx.rtb.controller.yueyou.req.bean.YueYouAppReq;
import com.dezhong.adx.rtb.controller.yueyou.req.bean.YueYouDeviceReq;
import com.dezhong.adx.rtb.controller.yueyou.res.YueYouRes;
import com.dezhong.adx.rtb.controller.yueyou.res.bean.*;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author by szl on 2023/10/25 17:59.
 */
public class YueYouBidAdapter extends BaseBidAdapter {
    public static BidRequest getBidRequest(YueYouReq req, Map<String, Integer> mapSlotId) {
        BidRequest bidRequest = new BidRequest();
        bidRequest.setId(req.getRequestid());
        setImp(req, bidRequest, mapSlotId);
        setDevice(req, bidRequest);
        return bidRequest;
    }

    /**
     * 手动设置 device 实体
     * @param req YueYouReq
     * @param bidRequest BidRequest
     */
    private static void  setDevice(YueYouReq req, BidRequest bidRequest){
        YueYouDeviceReq deviceReq = req.getDevice();
        bidRequest.setDevice(Device.builder()
                        .os(YueYouObjectEnum.osType(deviceReq.getOs()))
                        .ua(deviceReq.getUa())
                        .dpid(deviceReq.getAndroidid())
                        .dpidmd5(deviceReq.getAndroididmd5())
                        .devicetype(YueYouObjectEnum.deviceType(deviceReq.getDevicetype()))
                        .osv(deviceReq.getOsv())
                        .dip(StringUtils.hasText(deviceReq.getDpi()) ? Double.valueOf(deviceReq.getDpi()) : null)
                        .ppi(ObjectUtil.isNotEmpty(deviceReq.getPpi()) ? Integer.valueOf(deviceReq.getPpi()) : null)
                        .orientation(YueYouObjectEnum.orientation(deviceReq.getOrientation()))
                        .h(deviceReq.getH())
                        .w(deviceReq.getW())
                        .carrier(YueYouObjectEnum.carrier(deviceReq.getCarrier()))
                        .connectiontype(YueYouObjectEnum.connection(deviceReq.getConnectiontype()))
                        .idfa(deviceReq.getIdfa())
                        .idfamd5(deviceReq.getIdfamd5())
                        .idfv(deviceReq.getIdfv())
                        .mac(deviceReq.getMac())
                        .macmd5(deviceReq.getMacmd5())
                        .make(deviceReq.getMake())
                        .model(deviceReq.getModel())
                        .did(deviceReq.getImei())
                        .didmd5(deviceReq.getImeimd5())
                        .oaid(deviceReq.getOaid())
                        .oaidmd5(deviceReq.getOaidmd5())
                        .ip(deviceReq.getIpv4())
                        .bootmark(deviceReq.getBootmark())
                        .updatemark(deviceReq.getUpdatemark())
                        .device_name_md5(deviceReq.getDevicenamemd5())
                        .mem_total(StringUtils.hasText(deviceReq.getMemory()) ? Long.parseLong(deviceReq.getMemory()) : null)
                        .disk_total(StringUtils.hasText(deviceReq.getHarddisk()) ? Long.parseLong(deviceReq.getHarddisk()) : null)
                        .time_zone(deviceReq.getTimezone())
                        .caid(deviceReq.getCaid())
                        .language(deviceReq.getLanguage())
                        .geo(Geo.builder()
                                .lon(deviceReq.getLon())
                                .lat(deviceReq.getLat())
                                .build())
                        .device_start_sec(deviceReq.getDeviceStartSec())
                        .cpu_num(deviceReq.getSysCpuNum())
                        .romv(deviceReq.getRomVersion())
                        .appstore_ver(StringUtils.hasText(deviceReq.getVivostorever()) ? deviceReq.getVivostorever() : StringUtils.hasText(deviceReq.getOppostorever()) ? deviceReq.getOppostorever() : null)
                .build());
    }

    /**
     * 手动设置 imp 实体
     * @param req YueYouReq
     * @param bidRequest BidRequest
     * @param mapSlotId Map<String, Integer>
     */
    private static void setImp(YueYouReq req, BidRequest bidRequest, Map<String, Integer> mapSlotId) {
//        Integer slotId = mapSlotId.get(req.getPlaceid());
        Integer slotId = Integer.parseInt(req.getPlaceid());
        if (!ObjectUtil.isNotEmpty(slotId)) {
            return;
        }

        bidRequest.setImp(Collections.singletonList(Imp.builder()
                .id(req.getRequestid())
                .bidfloor(req.getBidfloor())
                .tagid(slotId)
                .build()));

        setApp(req, bidRequest, slotId);
    }

    /**
     * 手动设置 app 实体
     * @param req YueYouReq
     * @param bidRequest BidRequest
     * @param slotId Integer
     */
    private static void setApp(YueYouReq req, BidRequest bidRequest, Integer slotId){
        YueYouAppReq appReq = req.getApp();
        bidRequest.setApp(App.builder()
                        .id(slotId.toString().substring(0,5))
                        .name(appReq.getName())
                        .bundle(appReq.getBundle())
                        .ver(appReq.getVer())
                .build());
    }

    public static List<YueYouAdContentListRes> setBidRes(BidRequest bidRequest, BidResponse bidResponse, YueYouReq req, YueYouRes res){
        Creative creative = bidResponse.getCreative();
        List<YueYouImageRes> imageRes = new ArrayList<>();
        List<YueYouVideoRes> videoRes = new ArrayList<>();
        YueYouMonitorRes monitorRes = new YueYouMonitorRes();
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())){
            creative.getImgUrl().forEach(img -> {
                imageRes.add(YueYouImageRes.builder()
                                .url(img)
                                .w(creative.getWidth())
                                .h(creative.getHeight())
                        .build());
            });
        }

        if (StringUtils.hasText(creative.getVideoUrl())){
            videoRes.add(YueYouVideoRes.builder()
                            .url(creative.getVideoUrl())
                            .w(creative.getVideoWidth())
                            .h(creative.getVideoHeight())
                            .cover_url(CollectionUtil.isNotEmpty(creative.getImgUrl()) ? creative.getImgUrl().get(0) : null)
                            .duration(creative.getDuration())
                    .build());
        }
        YueYouAdContentListRes adContentListRes = YueYouAdContentListRes.builder()
                .request_id(req.getRequestid())
                .bid_id(req.getRequestid())
                .place_id(req.getPlaceid())
                .title(creative.getTitle())
                .desc(creative.getTextDesc())
                .price(bidResponse.getRealBidPrice())
                .is_encrypt(0)
                .ad_type(StringUtils.hasText(creative.getVideoUrl()) ? 2 : 1)
                .action_type(StringUtils.hasText(creative.getAppPkg()) ? 2 : StringUtils.hasText(creative.getDeeplink()) ? 3 : StringUtils.hasText(creative.getMini_program_path()) ? 4 : 1)
                .land_paging_url(creative.getClickUrl())
                .deeplink_url(creative.getDeeplink())
                .applet_id(creative.getMini_program_id())
                .applet_path(creative.getMini_program_path())
                .image_list(imageRes)
                .video_list(videoRes)
                .build();

        if (StringUtils.hasText(creative.getAppPkg())){
            adContentListRes.setApp_list(Collections.singletonList(YueYouAppRes.builder()
                            .package_name(creative.getAppPkg())
                            .pkg_name(creative.getAppName())
                            .download_url(creative.getAppDownUrl())
                            .icon(creative.getAppIconUrl())
                            .version(creative.getAppVersionCode())
                            .developer_name(creative.getDeveloperName())
                            .privacy_url(creative.getPrivacyUrl())
                    .build()));
        }

        monitorRes.setWin_notice_urls(CollectionUtil.isNotEmpty(bidResponse.getNurls()) ? bidResponse.getNurls() : StringUtils.hasText(bidResponse.getNurl()) ? Collections.singletonList(bidResponse.getNurl()) : null);

        bidResponse.getTracking().forEach(item -> {
            List<String> callback = getTrackerUrlEncode(bidRequest, bidResponse, item);
            callback = macroSubstitution(callback, null);
            // @formatter:off
            switch (item.getEvent()) {
                case IMP:
                    monitorRes.setImp_urls(callback);
                    break;
                case CLICK:
                    monitorRes.setClick_urls(callback);
                    break;
                case INSTALL_START:
                    monitorRes.setApp_start_install_urls(callback);
                    break;
                case INSTALL_END:
                    monitorRes.setApp_installed_urls(callback);
                    break;
                case DOWN_START:
                    monitorRes.setDownload_start(callback);
                    break;
                case DOWN_END:
                    monitorRes.setDownload_finish(callback);
                    break;
                case VIDEO_START:
                    monitorRes.setStart_urls(callback);
                    break;
                case VIDEO_ONE_QUARTER:
                    monitorRes.setFirst_quartile_urls(callback);
                    break;
                case VIDEO_HALF:
                    monitorRes.setMid_quartile_urls(callback);
                    break;
                case VIDEO_THREE_QUARTER:
                    monitorRes.setThird_quartile_urls(callback);
                    break;
                case VIDEO_END:
                    monitorRes.setComplete_urls(callback);
                    break;
                case VIDEO_PAUSE:
                    monitorRes.setPause_urls(callback);
                    break;
                case VIDEO_REPLAY:
                    monitorRes.setResume_urls(callback);
                    break;
                case VIDEO_CLOSE:
                    monitorRes.setClose_urls(callback);
                    break;
                case VIDEO_SKIP:
                    monitorRes.setSkip_urls(callback);
                    break;
                case DP_SUCC:
                    monitorRes.setDeeplink_success(callback);
                    break;
                case DP_FAIL:
                    monitorRes.setDeeplink_failed(callback);
            }
            // @formatter:on
        });

        adContentListRes.setMonitor(monitorRes);
        adContentListRes.setMacro(YueYouMacroRes.builder()
                        .c_down_x(MacroEnum.PNT_DOWN_X.getMarco())
                        .c_down_y(MacroEnum.PNT_DOWN_Y.getMarco())
                        .c_up_x(MacroEnum.PNT_UP_X.getMarco())
                        .c_up_y(MacroEnum.PNT_UP_Y.getMarco())
                        .c_down_offset_x(MacroEnum.DOWN_X.getMarco())
                        .c_down_offset_y(MacroEnum.DOWN_Y.getMarco())
                        .c_up_offset_x(MacroEnum.UP_X.getMarco())
                        .c_up_offset_y(MacroEnum.UP_Y.getMarco())
                        .width(MacroEnum.WIDTH.getMarco())
                        .height(MacroEnum.HEIGHT.getMarco())
                        .x_max_acc(MacroEnum.X_MAX_ACC.getMarco())
                        .y_max_acc(MacroEnum.Y_MAX_ACC.getMarco())
                        .z_max_acc(MacroEnum.Z_MAX_ACC.getMarco())
                        .tss(MacroEnum.TS_S.getMarco())
                .build());
        return Collections.singletonList(adContentListRes);
    }


    public static Integer getWinPrice(String ap) throws Exception {
        return Double.valueOf(ap).intValue();
    }
}
