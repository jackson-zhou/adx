package com.dezhong.adx.rtb.manager.jfzy;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.jfzy.enums.*;
import com.dezhong.adx.rtb.manager.jfzy.req.JfzyReq;
import com.dezhong.adx.rtb.manager.jfzy.res.JfzyRes;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author by szl on 2023/4/19 14:25.
 */
@Component
public class JfzyParamAdapter extends BasicParamAdapter<JfzyReq, JfzyRes> {
    public JfzyParamAdapter(){mappingResult = JfzyMacroTypeEnum.mappingResult();}

    @Override
    public JfzyReq getRequest(BidRequest bidRequest, Slot slot) {
        for (Imp imp : bidRequest.getImp()){
            Device device = bidRequest.getDevice();
            App app = bidRequest.getApp();
            JfzyReq jfzyReq = JfzyReq.builder()
                    .app_id(slot.getDspSlotExt())
                    .pid(slot.getDspSlotCode())
                    .is_mobile(1)
                    .secure(2)
                    .country("CN")
                    .language("zh")
                    .ip(device.getIp())
                    .app_package(app.getBundle())
                    .app_name(app.getName())
                    .app_ver(app.getVer())
                    .device_geo_lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat() : 0.00 : 0.00)
                    .device_geo_lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon() : 0.00 : 0.00)
                    .device_imei(device.getDid())
                    .device_oaid(device.getOaid())
                    .device_oaidmd5(device.getOaidmd5())
                    .device_caid(device.getCaid())
                    .device_openudid(device.getOpenudid())
                    .device_idfv(device.getIdfv())
                    .device_ppi(device.getPpi())
                    .device_density(device.getDip())
                    .device_mac(device.getMac())
                    .device_type_os(device.getOsv())
                    .device_apiLevel(device.getOsl())
                    .device_type(JfzyDeviceTypeEnum.match(device.getDevicetype()))
                    .device_brand(device.getMake())
                    .device_model(device.getModel())
                    .device_width(device.getW())
                    .device_height(device.getH())
                    .device_imsi(JfzyCarrierTypeReqEnum.match(device.getCarrier()))
                    .device_network(JfzyConnectionTypeReqEnum.match(device.getConnectiontype()))
                    .device_os(JfzyOsTypeEnum.match(device.getOs()))
                    .device_ip(device.getIp())
                    .device_ua(device.getUa())
                    .device_orientation(JfzyOrientationEnum.match(device.getOrientation()))
                    .device_rom_version(device.getRomv())
                    .device_hmscore(device.getHmscore())
                    .device_appstore_ver(device.getAppstore_ver())
                    .device_boot_mark(device.getBootmark())
                    .device_update_mark(device.getUpdatemark())
                    .device_sys_update(device.getSystem_update_sec())
                    .device_sys_init(device.getDevice_start_sec())
                    .device_syscmp_time(device.getSyst())
                    .device_ssid(device.getSsid())
                    .build();
            if (OsTypeEnum.IOS.equals(device.getOs())){
                jfzyReq.setDevice_adid(StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : StringUtils.hasText(device.getIdfamd5()) ? device.getIdfamd5() : null);
            }else if (OsTypeEnum.ANDROID.equals(device.getOs())){
                jfzyReq.setDevice_adid(StringUtils.hasText(device.getDpid()) ? device.getDpid() : StringUtils.hasText(device.getDpidmd5()) ? device.getDpidmd5() : null);
            }

            jfzyReq.setBidfloor(imp.getBidfloor());
            jfzyReq.setRofit(imp.getRofit());
            jfzyReq.setImpid(imp.getId());
            jfzyReq.setTagid(imp.getTagid());
            return jfzyReq;
        }
        return null;
    }

    @Override
    public BidResponse getResponse(JfzyReq req, JfzyRes res, BidRequest bidRequest, Slot slot) {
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
                .basePrice(res.getEcpm())
                .build();

        Creative creative = Creative.builder()
                .clickUrl(CollectionUtil.isNotEmpty(res.getDUrl()) ? res.getDUrl().get(0) : null)
                .deeplink(res.getDeep_link())
                .mini_program_id(res.getWx_username())
                .mini_program_path(res.getWx_path())
                .title(res.getTitle())
                .textDesc(res.getContent())
                .appName(res.getApp_name())
                .appPkg(res.getPackage_name())
                .build();

        tracking.add(macroSubstitution(EventTypeEnum.IMP, res.getMonitorUrl(), JfzyMacroTypeEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, res.getClickUrl(), JfzyMacroTypeEnum.mappingResult()));

        if (StringUtils.hasText(creative.getDeeplink())){
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, res.getDp_succ(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DP_FAIL, res.getDp_fail(), JfzyMacroTypeEnum.mappingResult()));
        }

        if (StringUtils.hasText(creative.getAppPkg())){
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, res.getDn_start(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, res.getDn_succ(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, res.getDn_inst_start(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, res.getDn_inst_succ(), JfzyMacroTypeEnum.mappingResult()));
        }

        if (res.getCreative_type() == 2 && CollectionUtil.isNotEmpty(res.getSrcUrls())){
            creative.setVideoUrl(res.getSrcUrls().get(0));
            creative.setDuration(res.getVideo_duration());
            creative.setVideoWidth(res.getWidth());
            creative.setVideoHeight(res.getHeight());
            if (StringUtils.hasText(res.getVideo_cover())){
                imgs.add(res.getVideo_cover());
            }

            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, res.getVideo_start(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_ONE_QUARTER, res.getVideo_one_quarter(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_HALF, res.getVideo_one_half(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_THREE_QUARTER, res.getVideo_three_quarter(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, res.getVideo_complete(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, res.getVideo_pause(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, res.getVideo_resume(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, res.getVideo_skip(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, res.getVideo_mute(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, res.getVideo_unmute(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, res.getVideo_close(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, res.getVideo_full(), JfzyMacroTypeEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNFULL, res.getVideo_exit_full(), JfzyMacroTypeEnum.mappingResult()));
        }else {
            imgs.addAll(res.getSrcUrls());
            creative.setWidth(res.getWidth());
            creative.setHeight(res.getHeight());
        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }
}
