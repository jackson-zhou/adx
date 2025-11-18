package com.dezhong.adx.rtb.manager.yuanjie;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.yuanjie.enums.YuanJieMacroTypeEnum;
import com.dezhong.adx.rtb.manager.yuanjie.enums.YuanJieMatchObject;
import com.dezhong.adx.rtb.manager.yuanjie.req.YuanJieReq;
import com.dezhong.adx.rtb.manager.yuanjie.req.bean.*;
import com.dezhong.adx.rtb.manager.yuanjie.res.YuanJieRes;
import com.dezhong.adx.rtb.manager.yuanjie.res.bean.YuanJieResultRes;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/3/1 15:02.
 */
@Component
public class YuanJieParamAdapter extends BasicParamAdapter<YuanJieReq, YuanJieRes> {
    public YuanJieParamAdapter(){mappingResult = YuanJieMacroTypeEnum.mappingResult();}

    @Override
    public YuanJieReq getRequest(BidRequest bidRequest, Slot slot) {
        YuanJieReq miHuaTangReq = YuanJieReq.builder()
                .adslot(setAdSlot(slot))
                .app(setApp(bidRequest.getApp()))
                .network(setNetwork(bidRequest.getDevice()))
                .device(setDevice(bidRequest.getDevice()))
                .location(location(bidRequest.getDevice().getGeo()))
                .build();

        for (Imp imp : bidRequest.getImp()){
            miHuaTangReq.setBidfloor(imp.getBidfloor());
            miHuaTangReq.setRofit(imp.getRofit());
            miHuaTangReq.setImpid(imp.getId());
            miHuaTangReq.setTagid(imp.getTagid());

            return miHuaTangReq;
        }
        return null;
    }

    /**
     * 手动设置 Geo 实体
     * @param geo Geo
     * @return MiHuaTangLocationReq
     */
    private YuanJieLocationReq location(Geo geo){
        if (ObjectUtil.isNotEmpty(geo)){
            return YuanJieLocationReq.builder()
                    .timestamp(System.currentTimeMillis())
                    .lng(ObjectUtil.isNotEmpty(geo.getLon()) ? geo.getLon().toString() : null)
                    .lat(ObjectUtil.isNotEmpty(geo.getLat()) ? geo.getLat().toString() : null)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device 实体
     * @param device Device
     * @return MiHuaTangDeviceReq
     */
    private YuanJieDeviceReq setDevice(Device device) {
        if (ObjectUtil.isNotEmpty(device)){
            return YuanJieDeviceReq.builder()
                    .os_type(YuanJieMatchObject.osType(device.getOs()))
                    .os_version(device.getOsv())
                    .screen_height(ObjectUtil.isNotEmpty(device.getH()) ? device.getH().toString() : null)
                    .screen_width(ObjectUtil.isNotEmpty(device.getW()) ? device.getW().toString() : null)
                    .density(ObjectUtil.isNotEmpty(device.getDip()) ? device.getDip().floatValue() : null)
                    .ppi(ObjectUtil.isNotEmpty(device.getPpi()) ? device.getPpi().floatValue() : null)
                    .vendor(device.getMake())
                    .model(device.getModel())
                    .product(device.getMake())
                    .ua(device.getUa())
                    .androidid(device.getDpid())
                    .oaid(device.getOaid())
                    .mac(device.getMac())
                    .imei(device.getDid())
                    .idfa(device.getIdfa())
                    .idfv(device.getIdfv())
                    .openudid(device.getOpenudid())
                    .boot_time(StringUtils.hasText(device.getDevice_start_sec()) ? Long.parseLong(device.getDevice_start_sec()) : null)
                    .os_update_time(StringUtils.hasText(device.getSystem_update_sec()) ? Long.parseLong(device.getSystem_update_sec()) : null)
                    .disk_size(ObjectUtil.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().toString() : null)
                    .memory_size(ObjectUtil.isNotEmpty(device.getMem_total()) ? device.getMem_total().toString() : null)
                    .cpu_mumber(ObjectUtil.isNotEmpty(device.getCpu_num()) ? device.getCpu_num().toString() : null)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Network 实体
     *
     * @param device Device
     * @return MiHuaTangNetworkReq
     */
    private YuanJieNetworkReq setNetwork(Device device) {
        if (ObjectUtil.isNotEmpty(device)) {
            return YuanJieNetworkReq.builder()
                    .ip(device.getIp())
                    .ssid(device.getSsid())
                    .connect_type(YuanJieMatchObject.connectionType(device.getConnectiontype()))
                    .operator(YuanJieMatchObject.carrierType(device.getCarrier()))
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 app 实体
     *
     * @param app App
     * @return MiHuaTangAppReq
     */
    private YuanJieAppReq setApp(App app) {
        if (ObjectUtil.isNotEmpty(app)) {
            return YuanJieAppReq.builder()
                    .name(app.getName())
                    .pkg(app.getBundle())
                    .version(app.getVer())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 AdSlot实体
     *
     * @param slot Slot
     * @return MiHuaTangAdSlotReq
     */
    private YuanJieAdSlotReq setAdSlot(Slot slot) {
        if (ObjectUtil.isNotEmpty(slot)) {
            YuanJieConfig yuanJieConfig = JSON.parseObject(slot.getDspSlotExt(), YuanJieConfig.class);
            return YuanJieAdSlotReq.builder()
                    .ad_type(YuanJieMatchObject.slotType(slot.getSlotTypeId()))
                    .appid(yuanJieConfig.getAppId())
                    .adid(slot.getDspSlotCode())
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(YuanJieReq req, YuanJieRes res, BidRequest bidRequest, Slot slot) {
        YuanJieResultRes ad = res.getResult();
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
                .clickUrl(ad.getLdp())
                .deeplink(ad.getDeeplink())
                .title(ad.getTitle())
                .textDesc(ad.getDescription())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getDisplayReport(), YuanJieMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClickReport(), YuanJieMacroTypeEnum.mappingResult()));

        if (CollectionUtil.isNotEmpty(ad.getDldb())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDldb(), YuanJieMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDlde(), YuanJieMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getInsb(), YuanJieMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getInse(), YuanJieMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDps(), YuanJieMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(ad.getImg())){
            imgs.add(ad.getImg());
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
