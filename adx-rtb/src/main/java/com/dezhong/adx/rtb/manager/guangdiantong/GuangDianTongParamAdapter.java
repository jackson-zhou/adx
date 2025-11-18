package com.dezhong.adx.rtb.manager.guangdiantong;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.crypto.SecureUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.guangdiantong.enums.*;
import com.dezhong.adx.rtb.manager.guangdiantong.req.GuangDianTongReq;
import com.dezhong.adx.rtb.manager.guangdiantong.req.bean.*;
import com.dezhong.adx.rtb.manager.guangdiantong.res.GuangDianTongRes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * @author Szl
 * @date 2022/5/30 11:10
 */
@Slf4j
@Component
public class GuangDianTongParamAdapter extends BasicParamAdapter<GuangDianTongReq, GuangDianTongRes> {


    public GuangDianTongParamAdapter() {
        mappingResult = GuangDianTongMacroTypeEnum.mappingResult();
    }


    @Override
    public GuangDianTongReq getRequest(BidRequest bidRequest, Slot slot) {
        for (Imp imp : bidRequest.getImp()) {
            GuangDianTongConfig guangDianTongConfig = JSON.parseObject(slot.getDspSlotExt(), GuangDianTongConfig.class);
            GuangDianTongReq guangDianTongReq = GuangDianTongReq.builder()
                    .api_version("3.17")
                    .support_https(1)
                    .support_app_store(0)
                    .pos(JSON.toJSONString(setPos(imp, slot, guangDianTongConfig)))
                    .media(JSON.toJSONString(setMedia(bidRequest.getApp(), guangDianTongConfig)))
                    .device(JSON.toJSONString(setDevice(bidRequest.getDevice(), slot)))
                    .network(JSON.toJSONString(setNetwork(bidRequest.getDevice())))
                    .geo(JSON.toJSONString(setGeo(ObjectUtils.isNotEmpty(bidRequest.getDevice()) ? bidRequest.getDevice().getGeo() : null)))
                    .config(guangDianTongConfig)
                    .build();

            guangDianTongReq.setImpid(imp.getId());
            guangDianTongReq.setTagid(imp.getTagid());
            guangDianTongReq.setBidfloor(imp.getBidfloor());
            guangDianTongReq.setRofit(imp.getRofit());
            guangDianTongReq.setTime_stamp(String.valueOf(System.currentTimeMillis()));
            guangDianTongReq.setSign(generateSign(guangDianTongReq, guangDianTongConfig));
            return guangDianTongReq;
        }
        return null;
    }


    /**
     * 手动设置 geo实体
     *
     * @param geo Geo
     * @return TenXunLianMengGeoBeanReq
     */
    private GuangDianTongGeoBeanReq setGeo(Geo geo) {
        if (ObjectUtils.isNotEmpty(geo)) {
            return GuangDianTongGeoBeanReq.builder()
                    .lat(geo.getLat() != null ? geo.getLat().intValue() : 0)
                    .lng(geo.getLon() != null ? geo.getLon().intValue() : 0)
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Network 实体
     *
     * @param device Device
     * @return TenXunLianMengNetworkBeanReq
     */
    private GuangDianTongNetworkBeanReq setNetwork(Device device) {
        if (ObjectUtils.isNotEmpty(device)) {
            return GuangDianTongNetworkBeanReq.builder()
                    .connect_type(GuangDianTongConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .carrier(GuangDianTongCarrierTypeReqEnum.match(device.getCarrier()))
                    .ip(device.getIp())
                    .ua(device.getUa())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 Device实体
     *
     * @param device Device
     * @return GuangDianTongDeviceBeanReq
     */
    private GuangDianTongDeviceBeanReq setDevice(Device device, Slot slot) {
        String deviceStartSec = device.getDevice_start_sec();
        if (StringUtils.hasText(deviceStartSec)) {
            if (deviceStartSec.contains(".")) {
                deviceStartSec = deviceStartSec.substring(0, deviceStartSec.indexOf("."));
            }
        }
        String systemUpdateSec = device.getSystem_update_sec();
        if (StringUtils.hasText(systemUpdateSec)) {
            if (systemUpdateSec.length() > 17) {
                systemUpdateSec = new BigDecimal(systemUpdateSec).setScale(6, RoundingMode.HALF_UP).toString();
            }
        }

        if (ObjectUtils.isNotEmpty(device)) {
            GuangDianTongDeviceBeanReq deviceBeanReq = GuangDianTongDeviceBeanReq.builder()
                    .os(GuangDianTongOsTypeEnum.match(device.getOs()))
                    .os_version(device.getOsv())
                    .model(device.getModel())
                    .manufacturer(device.getMake())
                    .device_type(GuangDianTongDeviceTypeEnum.match(device.getDevicetype()))
                    .orientation(GuangDianTongOrientationEnum.match(device.getOrientation()))
                    .imei(device.getDid())
                    .android_id(device.getDpid())
                    .oaid(device.getOaid())
                    .idfa(device.getIdfa())
                    .screen_width(device.getW())
                    .screen_height(device.getH())
                    .country(StringUtils.hasText(device.getCountry()) ? device.getCountry().toUpperCase() : "CN")
                    .language(device.getLanguage())
                    .device_start_sec(deviceStartSec)
                    .device_name_md5(StringUtils.hasText(device.getDevice_name_md5()) ? device.getDevice_name_md5() : null)
                    .hardware_machine(device.getModel())
                    .time_zone(device.getTime_zone())
                    .physical_memory_byte(ObjectUtils.isNotEmpty(device.getMem_total()) ? device.getMem_total().toString() : null)
                    .harddisk_size_byte(ObjectUtils.isNotEmpty(device.getDisk_total()) ? device.getDisk_total().toString() : null)
                    .hardware_model(device.getHardware_model())
                    .system_update_sec(systemUpdateSec)
                    .build();
            return deviceBeanReq;
        }
        return null;
    }

    /**
     * 手动设置 Media 实体
     *
     * @param app                 App
     * @param guangDianTongConfig GuangDianTongConfig
     * @return GuangDianTongMediaBeanReq
     */
    private GuangDianTongMediaBeanReq setMedia(App app, GuangDianTongConfig guangDianTongConfig) {
        if (ObjectUtils.isNotEmpty(app) && ObjectUtils.isNotEmpty(guangDianTongConfig)) {
            app.setId(guangDianTongConfig.getAppid());
            return GuangDianTongMediaBeanReq.builder()
                    .app_id(guangDianTongConfig.getAppid())
                    .app_bundle_id(app.getBundle())
                    .build();
        }
        return null;
    }

    /**
     * 手动设置 setPos实体
     *
     * @param imp  Imp
     * @param slot Slot
     * @return GuangDianTongPosBeanReq
     */
    private GuangDianTongPosBeanReq setPos(Imp imp, Slot slot, GuangDianTongConfig guangDianTongConfig) {
        if (ObjectUtils.isNotEmpty(imp) && ObjectUtils.isNotEmpty(slot)) {
            return GuangDianTongPosBeanReq.builder()
                    .id(Long.parseLong(slot.getDspSlotCode()))
                    .width(guangDianTongConfig.getWidth())
                    .height(guangDianTongConfig.getHeight())
                    .deep_link_version(1)
                    .ad_count(1)
                    .build();
        }
        return null;
    }

    @Override
    public BidResponse getResponse(GuangDianTongReq req, GuangDianTongRes res, BidRequest bidRequest, Slot slot) {
        List<Track> tracking = new ArrayList<>();
        // 封装图片类型
        List<String> imgs = new ArrayList<>();

        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(req.getImpid())
                .tagid(req.getTagid())
                .slot(slot)
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .basePrice(ObjectUtils.isNotEmpty(res.getEcpm()) ? res.getEcpm() : 0)
                .nurl(res.getWin_notice_url())
                .lurl(res.getLoss_notice_url())
                .build();
        String link = StringUtils.hasText(res.getCustomized_invoke_url()) ? res.getCustomized_invoke_url() : res.getUniversal_link();
        Creative creative = Creative.builder()
                .title(res.getTitle())
                .textDesc(res.getDescription())
                .appPkg(res.getPackage_name())
                .appName(res.getApp_name())
                .appPublisher(res.getAdvertiser_name())
                .appVersionCode(res.getApp_version())
                .deeplink(link)
                .clickUrl(StringUtils.hasText(res.getMarket_url()) ? res.getMarket_url() : StringUtils.hasText(res.getPackage_url()) ? res.getPackage_url() : StringUtils.hasText(res.getLanding_page_url()) ? res.getLanding_page_url() : "")
                .build();

        String clickLink = res.getClick_link();
        if (ObjectUtils.isNotEmpty(req.getConfig().getWidth()) && ObjectUtils.isNotEmpty(req.getConfig().getHeight())) {
            clickLink = clickLink.replace("__REQ_WIDTH__", req.getConfig().getWidth().toString()).replace("__REQ_HEIGHT__", req.getConfig().getHeight().toString());
            res.setClick_link(clickLink);
        }
        tracking.add(macroSubstitution(EventTypeEnum.IMP, Collections.singletonList(res.getImpression_link()), GuangDianTongMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(res.getVideo_view_link())) {
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, Collections.singletonList(res.getVideo_view_link().replace("__TYPE__", "1")), GuangDianTongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, Collections.singletonList(res.getVideo_view_link().replace("__TYPE__", "2")), GuangDianTongMacroTypeEnum.mappingResult()));
        }
        if (StringUtils.hasText(res.getConversion_link())) {
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, Collections.singletonList(res.getConversion_link().replace("__ACTION_ID__", "5")), GuangDianTongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, Collections.singletonList(res.getConversion_link().replace("__ACTION_ID__", "6")), GuangDianTongMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, Collections.singletonList(res.getConversion_link().replace("__ACTION_ID__", "7")), GuangDianTongMacroTypeEnum.mappingResult()));
        }

        //判断是否唤起
        if (StringUtils.hasText(creative.getDeeplink())) {
            if (StringUtils.hasText(res.getConversion_link())) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, Collections.singletonList(res.getConversion_link().replace("__ACTION_ID__", "246")), GuangDianTongMacroTypeEnum.mappingResult()));
            } else {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, null, GuangDianTongMacroTypeEnum.mappingResult()));
            }
        }

        if (StringUtils.hasText(res.getImg_url())) {
            imgs.add(res.getImg_url());
            creative.setHeight(res.getImg_height());
            creative.setWidth(res.getImg_width());
        } else if (CollectionUtil.isNotEmpty(res.getImg_list())) {
            imgs.addAll(res.getImg_list());
            creative.setHeight(res.getImg_height());
            creative.setWidth(res.getImg_width());
        } else if (StringUtils.hasText(res.getVideo_url())) {
            creative.setVideoUrl(res.getVideo_url());
            creative.setVideoWidth(res.getVideo_width());
            creative.setVideoHeight(res.getVideo_height());
            creative.setDuration(res.getVideo_duration());
        }
        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    private static String generateSign(GuangDianTongReq requestDTO, GuangDianTongConfig config) {
        if (StringUtils.hasText(requestDTO.getConfig().getKey())) {
            String sign = "device=" + requestDTO.getDevice() + "&" + "media=" + requestDTO.getMedia() + "&" + "network=" + requestDTO.getNetwork() + "&" + "pos=" + requestDTO.getPos() + "&" + "time_stamp=" + requestDTO.getTime_stamp();
            return SecureUtil.hmacSha256(config.getKey()).digestHex(sign);
        }
        return null;
    }

}
