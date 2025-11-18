package com.dezhong.adx.rtb.manager.liuyi;

import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.liuyi.enums.*;
import com.dezhong.adx.rtb.manager.liuyi.req.LiuYiJsonReq;
import com.dezhong.adx.rtb.manager.liuyi.req.LiuYiReq;
import com.dezhong.adx.rtb.manager.liuyi.req.bean.*;
import com.dezhong.adx.rtb.manager.liuyi.res.LiuYiRes;
import com.dezhong.adx.rtb.manager.liuyi.res.bean.LiuYiAdInfoRes;
import com.dezhong.adx.rtb.manager.liuyi.res.bean.LiuYiMaterialRes;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.apache.commons.codec.binary.Base64;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/3/29 15:46.
 */
@Component
public class LiuYiParamAdapter extends BasicParamAdapter<LiuYiJsonReq, LiuYiRes> {
    public LiuYiParamAdapter(){mappingResult = LiuYiMacroTypeEnum.mappingResult();}

    @Override
    public LiuYiJsonReq getRequest(BidRequest bidRequest, Slot slot) {
        LiuYiJsonReq liuYiJsonReq = LiuYiJsonReq.builder()
                .app(setApp(bidRequest.getApp(), slot))
                .device(setDevice(bidRequest.getDevice()))
                .network(setNetwork(bidRequest.getDevice()))
                .gps(setGps(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()){
            liuYiJsonReq.setAdSlot(setAdSlotInfo(slot, imp));

            liuYiJsonReq.setBidfloor(imp.getBidfloor());
            liuYiJsonReq.setRofit(imp.getRofit());
            liuYiJsonReq.setImpid(imp.getId());
            liuYiJsonReq.setTagid(imp.getTagid());
            return liuYiJsonReq;
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     * @param device Device
     * @return LiuYiGpsInfoReq
     */
    private LiuYiGpsInfoReq setGps(Device device){
        if (ObjectUtil.isNotEmpty(device) && ObjectUtil.isNotEmpty(device.getGeo())){
            return LiuYiGpsInfoReq.builder()
                    .coordinateType(1)
                    .lat(device.getGeo().getLat())
                    .lon(device.getGeo().getLon())
                    .timestamp(System.currentTimeMillis())
                    .build();
        }
        return null;
    }

    /**
     * 手动 device 实体
     * @param device Device
     * @return LiuYiNetworkInfoReq
     */
    private LiuYiNetworkInfoReq setNetwork(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return LiuYiNetworkInfoReq.builder()
                    .ipv4(device.getIp())
                    .connectType(LiuYiConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(LiuYiCarrierTypeReqEnum.match(device.getCarrier()))
                    .bssid(device.getBssid())
                    .build();
        }
        return null;
    }

    /**
     * 手动 device 实体
     * @param device Device
     * @return LiuYiDeviceInfoReq
     */
    private LiuYiDeviceInfoReq setDevice(Device device){
        if (ObjectUtil.isNotEmpty(device)){
            return LiuYiDeviceInfoReq.builder()
                    .deviceType(LiuYiDeviceTypeEnum.match(device.getDevicetype()))
                    .manufacturer(device.getMake())
                    .vendor(device.getMake())
                    .brand(device.getMake())
                    .model(device.getModel())
                    .os(LiuYiOsTypeEnum.match(device.getOs()))
                    .osLevel(0)
                    .osVersion(device.getOsv())
                    .androidId(device.getDpid())
                    .androidIdMd5(device.getDpidmd5())
                    .imei(device.getDid())
                    .idfa(device.getIdfa())
                    .idfaMd5(device.getIdfamd5())
                    .idfv(device.getIdfv())
                    .openudid(device.getOpenudid())
                    .caid(device.getCaid())
                    .serialno("default")
                    .imsi(device.getImsi())
                    .mac(device.getMac())
                    .orientation(LiuYiOrientationEnum.match(device.getOrientation()))
                    .screenWidth(device.getW())
                    .screenHeight(device.getH())
                    .ua(device.getUa())
                    .dpi(device.getDip())
                    .density(ObjectUtil.isNotEmpty(device.getPpi()) ? Double.parseDouble(device.getPpi().toString()) : null)
                    .oaid(device.getOaid())
                    .oaidMd5(device.getOaidmd5())
                    .imeiMd5(device.getDidmd5())
                    .macMd5(device.getMacmd5())
                    .androidIdMd5(device.getDpidmd5())

                    .build();
        }
        return null;
    }

    /**
     * 手动设置 App 实体
     * @param app App
     * @param slot Slot
     * @return LiuYiAppInfoReq
     */
    private LiuYiAppInfoReq setApp(App app, Slot slot){
        if (ObjectUtil.isNotEmpty(app) && ObjectUtil.isNotEmpty(slot)){
            LiuYiConfig liuYiConfig = JSON.parseObject(slot.getDspSlotExt(), LiuYiConfig.class);
            return LiuYiAppInfoReq.builder()
                    .appId(liuYiConfig.getAppid())
                    .appName(app.getName())
                    .packageName(app.getBundle())
                    .versionName(app.getVer())
                    .versionCode(0L)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 imp 实体
     * @param slot Slot
     * @param imp Imp
     * @return LiuYiAdslotInfoReq
     */
    private LiuYiAdslotInfoReq setAdSlotInfo(Slot slot, Imp imp){
        if (ObjectUtil.isNotEmpty(slot) && ObjectUtil.isNotEmpty(imp)){
            return LiuYiAdslotInfoReq.builder()
                    .id(slot.getDspSlotCode())
                    .width(imp.getW())
                    .height(imp.getH())
                    .bidfloor(imp.getBidfloor() + imp.getRofit())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(LiuYiJsonReq req, LiuYiRes res, BidRequest bidRequest, Slot slot) {
        LiuYiAdInfoRes ad = res.getData().get(0);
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
                .build();
        Creative creative = Creative.builder()
                .deeplink(ad.getDeeplink())
                .clickUrl(ad.getClickUrl())
                .build();

        if (ObjectUtil.isNotEmpty(ad.getDownloadInfo())){
            creative.setAppPkg(ad.getDownloadInfo().getAppPackage());
        }

        if (ObjectUtil.isNotEmpty(ad.getMaterial())){
            LiuYiMaterialRes materialRes = ad.getMaterial();
            if ("VIDEO".equals(materialRes.getType())){
                creative.setVideoUrl(materialRes.getMaterialUrls().get(0));
            }else {
                imgs.addAll(materialRes.getMaterialUrls());
                creative.setTitle(materialRes.getTitle());
                creative.setTextDesc(materialRes.getSubtitle());
            }
        }

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClickTrackers(), LiuYiMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDeeplinkTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, ad.getDeeplinkFailedTrackers(), LiuYiMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDownloadStartTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDownloadEndTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInstallStartTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInstallTrackers(), LiuYiMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getVideoUrl())){
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, ad.getStartVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, ad.getStartVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, ad.getQuarterVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, ad.getHalfVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, ad.getCompletelyVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, ad.getPausedVideoImpTrackers(), LiuYiMacroTypeEnum.mappingResult()));
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
