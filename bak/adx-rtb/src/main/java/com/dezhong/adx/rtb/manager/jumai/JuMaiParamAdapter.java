package com.dezhong.adx.rtb.manager.jumai;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.jumai.enums.*;
import com.dezhong.adx.rtb.manager.jumai.req.JuMaiReq;
import com.dezhong.adx.rtb.manager.jumai.req.bean.JuMaiAppReq;
import com.dezhong.adx.rtb.manager.jumai.req.bean.JuMaiDeviceReq;
import com.dezhong.adx.rtb.manager.jumai.res.JuMaiRes;
import com.dezhong.adx.rtb.manager.jumai.res.bean.JuMaiAdRes;
import com.dezhong.adx.rtb.manager.jumai.res.bean.JuMaiExtendTrackingRes;
import com.dezhong.adx.rtb.manager.jumai.res.bean.JuMaiPlaytrackersRes;
import com.dezhong.adx.rtb.manager.jumai.res.bean.JuMaiVideosRes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Szl
 * @date 2022/1/6 15:53
 */
@Slf4j
@Component
public class JuMaiParamAdapter extends BasicParamAdapter<JuMaiReq, JuMaiRes> {

    public JuMaiParamAdapter() {
        mappingResult = JuMaiMacroTypeEnum.mappingResult();
    }

    @Override
    public JuMaiReq getRequest(BidRequest bidRequest, Slot slot) {
        //md5 算法：pid+key+毫秒
        long time = System.currentTimeMillis();
        String token = slot.getDspSlotCode() + slot.getDspSlotExt() + time;
        JuMaiReq juMaiReq = JuMaiReq.builder()
                .rid(bidRequest.getId())
                .pid(slot.getDspSlotCode())
                .time(time)
                .token(DigestUtils.md5DigestAsHex(token.getBytes(StandardCharsets.UTF_8)).toUpperCase())
                .deviceinfo(setDeviceReq(bidRequest.getDevice()))
                .build();
        for (Imp imp : bidRequest.getImp()) {
            juMaiReq.setImpid(imp.getId());
            juMaiReq.setTagid(imp.getTagid());
            juMaiReq.setAppinfo(
                    JuMaiAppReq.builder()
                            .appver(bidRequest.getApp().getVer())
                            .appname(bidRequest.getApp().getName())
                            .pkgname(bidRequest.getApp().getBundle())
                            .h(imp.getH())
                            .w(imp.getW())
                            .build()
            );
            return juMaiReq;
        }
        return null;
    }

    public JuMaiDeviceReq setDeviceReq(Device device) {

        return JuMaiDeviceReq.builder()
                .ip(device.getIp())
                .net(JuMaiConnectionTypeReqEnum.match(device.getConnectiontype()))
                .carrier(JuMaiCarrierTypeReqEnum.match(device.getCarrier()))
                .ua(device.getUa())
                .type(JuMaiDeviceTypeEnum.match(device.getDevicetype()))
                .os(JuMaiOsTypeEnum.match(device.getOs()))
                .osv(device.getOsv())
                .imsi(device.getImsi())
                .imei(device.getDid())
                .imeimd5(device.getDidmd5())
                .aid(device.getDpid())
                .mac(device.getMac())
                .idfv(device.getIdfv())
                .idfa(device.getIdfa())
                .oid(device.getOpenudid())
                //型号及品牌都用 Model
                .brand(device.getModel())
                //型号及品牌都用 Model
                .model(device.getModel())
                .density(device.getDip())
                .sw(device.getW())
                .sh(device.getH())
                .so(JuMaiOrientationEnum.match(device.getOrientation()))
                .lon(device.getGeo() != null ? device.getGeo().getLon() != null ? device.getGeo().getLon() : 0.00 : 0.00)
                .lat(device.getGeo() != null ? device.getGeo().getLat() != null ? device.getGeo().getLat() : 0.00 : 0.00)
                .oaid(device.getOaid())
                .acid(device.getCaid())
                .boot_mark(device.getBootmark())
                .update_mark(device.getUpdatemark())
                .build();
    }




    @Override
    public BidResponse getResponse(JuMaiReq juMaiReq, JuMaiRes juMaiRes, BidRequest bidRequest, Slot slot) {

        JuMaiAdRes jm = juMaiRes.getAds().get(0);
        List<Track> tracking = new ArrayList<>();
        // 封装图片类型
        List<String> imgs = new ArrayList<>();
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .impid(juMaiReq.getImpid())
                .tagid(juMaiReq.getTagid())
                .slot(slot)
                .rofit(juMaiReq.getRofit())
                .bidPrice(juMaiReq.getBidfloor())
                .basePrice(jm.getPrice())
//                .basePrice()
                .build();
        //此处用实例化，后面还会继续用到
        Creative creative = new Creative();

        //判断 Ads 对象是否为空
        if (jm != null) {
            bidResponse.setSw(jm.getW());
            bidResponse.setSh(jm.getH());

            creative = Creative.builder()
                    .title(jm.getTitle())
                    .textDesc(jm.getDesc())
                    .clickUrl(jm.getUrl())
                    .deeplink(jm.getDurl())
                    .appPkg(jm.getPkgname())
                    .videoUrl(jm.getVideos() != null ? jm.getVideos().getVideo_url() != null ? jm.getVideos().getVideo_url() : "" : "")
                    .duration(jm.getVideos() != null ? jm.getVideos().getVideo_duration() != null ? jm.getVideos().getVideo_duration() : 0 : 0)
                    .logoUrl(jm.getIcon())
                    .build();

            tracking.add(macroSubstitution(EventTypeEnum.CLICK, jm.getCklist()));
            tracking.add(macroSubstitution(EventTypeEnum.IMP, jm.getExlist()));


            JuMaiExtendTrackingRes jmek = jm.getExttracking();
            JuMaiVideosRes jmvr = jm.getVideos();

            if (jmek != null) {
                tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, jmek.getDktracking()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, jmek.getIstart()));
                tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, jmek.getIcomplete()));

                //判断是否下载
                if (jm.getAction() == 2 || jm.getAction() == 3) {
                    tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, jmek.getDlstart()));
                    tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, jmek.getDlcomplete()));
                }
            }
            if (jmvr != null) {

                JuMaiPlaytrackersRes jmrk = jmvr.getPlay_trackers();

                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_LOAD_SUCCESS, jmvr.getVideo_loaded_trackers()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, jmvr.getStart_play_trackers()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_END, jmvr.getEnd_play_trackers()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_CLOSE, jmvr.getVideo_close()));
                tracking.add(macroSubstitution(EventTypeEnum.VIDEO_SKIP, jmvr.getVideo_skip()));

                if (jmrk != null) {
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_MUTE, jmrk.getMute()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_UNMUTE, jmrk.getUnmute()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_START, jmrk.getPlay()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_PAUSE, jmrk.getPause()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_REPLAY, jmrk.getReplay()));
                    tracking.add(macroSubstitution(EventTypeEnum.VIDEO_FULL, jmrk.getUnfullscreen()));

                }

            }

            if (CollectionUtil.isNotEmpty(jm.getImgs())) {
                imgs.addAll(jm.getImgs());
                creative.setWidth(jm.getW());
                creative.setHeight(jm.getH());
            }
        }
//        if (xy.getVideo_cover() != null) {
//            imgs.add(xy.getVideo_cover().getUrl());
//            creative.setWidth(jm.getW());
//            creative.setHeight(jm.getH());
//        }

        creative.setImgUrl(imgs);
        tracking.removeIf(Objects::isNull);
        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);
        return bidResponse;
    }

    public static void main(String[] args) {
        String token = "1c928676-bcfc-4169-a87c-1c65bb8c372b" + "B7BCB9B1D05940399EF8AA12B1F454D1" + System.currentTimeMillis();
        System.out.println(DigestUtils.md5DigestAsHex(token.getBytes(StandardCharsets.UTF_8)));
    }
}
