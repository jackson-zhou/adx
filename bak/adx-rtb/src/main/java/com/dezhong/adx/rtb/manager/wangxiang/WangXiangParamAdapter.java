package com.dezhong.adx.rtb.manager.wangxiang;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.wangxiang.enums.*;
import com.dezhong.adx.rtb.manager.wangxiang.req.WangXiangReq;
import com.dezhong.adx.rtb.manager.wangxiang.req.bean.*;
import com.dezhong.adx.rtb.manager.wangxiang.res.WangXiangRes;
import com.dezhong.adx.rtb.manager.wangxiang.res.bean.WangXiangBidRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * @author by szl on 2023/12/27 10:13.
 */
@Component
public class WangXiangParamAdapter extends BasicParamAdapter<WangXiangReq, WangXiangRes> {
    public WangXiangParamAdapter(){mappingResult = WangXiangMacroTypeEnum.mappingResult();
    }

    @Override
    public WangXiangReq getRequest(BidRequest bidRequest, Slot slot) {
        WangXiangConfig config = JSON.parseObject(slot.getDspSlotExt(), WangXiangConfig.class);

        WangXiangReq wangXiangReq = WangXiangReq.builder()
                .id(getBidId())
                .version("3.0.0")
                .app(setApp(bidRequest.getApp()))
                .device(setDevice(bidRequest.getDevice()))
                .isHttps(0)
                .build();

        for (Imp imp : bidRequest.getImp()) {
            wangXiangReq.setImp(Collections.singletonList(setImp(imp, slot, config)));

            wangXiangReq.setBidfloor(imp.getBidfloor());
            wangXiangReq.setRofit(imp.getRofit());
            wangXiangReq.setImpid(imp.getId());
            wangXiangReq.setTagid(imp.getTagid());
            return wangXiangReq;
        }
        return null;
    }

    private WangXiangDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            WangXiangDeviceReq.WangXiangDeviceReqBuilder sysmemory = WangXiangDeviceReq.builder()
                    .ua(device.getUa())
                    .geo(WangXiangGeoReq.builder()
                            .lat(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat().toString() : "0.00" : "0.00"))
                            .lon(Float.parseFloat(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon().toString() : "0.00" : "0.00"))
                            .geo_type(1)
                            .build())
                    .ip(device.getIp())
                    .devicetype(WangXiangDeviceTypeEnum.match(device.getDevicetype()))
                    .make(device.getMake())
                    .model(device.getModel())
                    .os(WangXiangOsTypeEnum.match(device.getOs()))
                    .osv(device.getOsv())
                    .oaid(device.getOaid())
                    .oaid_md5(device.getOaidmd5())
                    .h(device.getH())
                    .w(device.getW())
                    .carrier(WangXiangCarrierTypeReqEnum.match(device.getCarrier()))
                    .connectiontype(WangXiangConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .imei(device.getDid())
                    .didmd5(device.getDidmd5())
                    .androidid(device.getDpid())
                    .dpidmd5(device.getDpidmd5())
                    .mac(device.getMac())
                    .macmd5(device.getMacmd5())
                    .idfv(device.getIdfv())
                    .idfa(device.getIdfa())
                    .openudid(device.getOpenudid())
                    .device_start_sec(device.getDevice_start_sec())
                    .device_update_soc(device.getSystem_update_sec())
                    .bootmark(device.getBootmark())
                    .updatemark(device.getUpdatemark())
                    .sysdisksize(ObjectUtil.isNotEmpty(device.getDisk_total()) ? String.valueOf(device.getDisk_total()) : null)
                    .sysmemory(ObjectUtil.isNotEmpty(device.getMem_total()) ? String.valueOf(device.getMem_total()) : null);
            if(StringUtils.hasText(device.getCaid())){
                sysmemory.caid(Collections.singletonList(WangXiangCaidReq.builder()
                        .id(device.getCaid())
                        .version(device.getCaid_version()).build()));
            }
            return sysmemory.build();
        }
        return null;
    }

    private WangXiangAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return WangXiangAppReq.builder()
                    .bundle(app.getBundle())
                    .name(app.getName())
                    .ver(app.getVer())
                    .build();
        }
        return null;
    }

    private WangXiangImpressionReq setImp(Imp imp, Slot slot, WangXiangConfig config) {
        if (ObjectUtil.isNotEmpty(imp)) {
            WangXiangImpressionReq xiangImpressionReq = WangXiangImpressionReq.builder()
                    .id(imp.getId())
                    .tagid(slot.getDspSlotCode())
                    .build();

            if (imp.getBidfloor() > 0) {
                xiangImpressionReq.setBidfloor(imp.getBidfloor().floatValue() + imp.getRofit().floatValue());
            }

            if (slot.getDspSlotTypeId().equals(1) || slot.getDspSlotTypeId().equals(2) || slot.getDspSlotTypeId().equals(3)) {
                xiangImpressionReq.setBanner(WangXiangBannerReq.builder()
                        .w(config.getWidth())
                        .h(config.getHeight())
                        .mimes(imp.getMimes())
                        .build());
            }
            if (slot.getDspSlotTypeId().equals(4)) {
                xiangImpressionReq.setNativex(WangXiangNativeReq.builder()
                        .ext(WangXiangNativeExtReq.builder()
                                .w(config.getWidth())
                                .h(config.getHeight())
                                .mimes(imp.getMimes())
                                .build())
                        .build());
            }
            if (slot.getDspSlotTypeId().equals(5)) {
                xiangImpressionReq.setVideo(WangXiangVideoReq.builder()
                        .w(config.getWidth())
                        .h(config.getHeight())
                        .mimes(imp.getMimes())
                        .build());
            }
            return xiangImpressionReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(WangXiangReq req, WangXiangRes res, BidRequest bidRequest, Slot slot) {
        WangXiangBidRes ad = res.getSeatbid().get(0).getBid().get(0);
        List<Track> tracking = new ArrayList<>();
        //封装图片集合
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(ObjectUtil.isNotEmpty(ad.getPrice()) ? ad.getPrice().intValue() : 0)
                .nurls(ad.getWurl())
                .build();


        Creative creative = Creative.builder()
                .title(ad.getTitle())
                .textDesc(ad.getDescription())
                .clickUrl(ad.getClkurl())
                .deeplink(ad.getDeeplink())
                .appName(ad.getPackagename())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImpmonurl(), WangXiangMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClkmonurl(), WangXiangMacroTypeEnum.mappingResult()));

        if (containsSupportedFormat(ad.getAdurl())){
            creative.setVideoUrl(ad.getAdurl());
            creative.setDuration(ad.getVideoduration());
            creative.setVideoWidth(ad.getW());
            creative.setVideoHeight(ad.getH());

            if (ObjectUtil.isNotEmpty(ad.getExt())){
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, ad.getExt().getClosepalyurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, ad.getExt().getSkippalyurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getExt().getEndpalyurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, ad.getExt().getMute(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, ad.getExt().getUnmute(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, ad.getExt().getVideoloaded(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, ad.getExt().getPause(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, ad.getExt().getContinue(), WangXiangMacroTypeEnum.mappingResult()));
            }
        }else {
            String[] img = ad.getAdurl().split("[|]");
            imgs.addAll(Arrays.asList(img));
            creative.setWidth(ad.getW());
            creative.setHeight(ad.getH());
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ObjectUtil.isNotEmpty(ad.getExt()) ? ad.getExt().getDeeplink_app_invoke_success() : null, WangXiangMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getAppPkg())){
            if (ObjectUtil.isNotEmpty(ad.getExt())){
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getExt().getDownloadurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getExt().getDownloadedurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getExt().getInstallurl(), WangXiangMacroTypeEnum.mappingResult()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getExt().getInstalledurl(), WangXiangMacroTypeEnum.mappingResult()));
            }
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private static boolean containsSupportedFormat(String input) {
        // 定义支持的文件格式数组
        String[] supportedFormats = {"avi", "wmv", "mp4", "mkv", "rm", "rmvb", "mov", "flv", "mpg", "mpeg", "vob", "dat", "3gp"};

        // 将输入字符串转换为小写，以便进行不区分大小写的比较
        String lowercasedInput = input.toLowerCase();

        // 检查输入字符串是否包含任何支持的文件格式
        for (String format : supportedFormats) {
            if (lowercasedInput.contains(format)) {
                return true;
            }
        }

        return false;
    }
}
