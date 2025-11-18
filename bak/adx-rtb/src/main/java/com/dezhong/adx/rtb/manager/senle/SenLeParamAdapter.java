package com.dezhong.adx.rtb.manager.senle;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Creative;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.Track;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.manager.BasicParamAdapter;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeConnEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeDTypeEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeMncEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeOsEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeEventTypeEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeMacroEnum;
import com.dezhong.adx.rtb.manager.senle.enums.SenLeTypeEnum;
import com.dezhong.adx.rtb.manager.senle.req.SenLeReq;
import com.dezhong.adx.rtb.manager.senle.res.SenLeRes;
import com.dezhong.adx.rtb.manager.senle.res.bean.SenLeAdResBean;
import com.dezhong.adx.rtb.manager.senle.res.bean.SenLeTrackResBean;
import com.dezhong.adx.rtb.manager.senle.res.bean.SenLeVideoResBean;
import io.netty.util.internal.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author by wenfang.shen on 2022/10/17
 */
@Slf4j
@Component
public class SenLeParamAdapter extends BasicParamAdapter<SenLeReq, SenLeRes> {

    public SenLeParamAdapter() {
        mappingResult = SenLeMacroEnum.mappingResult();
    }

    @Override
    public SenLeReq getRequest(BidRequest bidRequest, Slot slot) {
        Imp imp = bidRequest.getImp().get(0);
        App app = bidRequest.getApp();
        Device device = bidRequest.getDevice();
        SenLeReq senLeReq = SenLeReq.builder()
                .id(slot.getDspSlotCode())
                .type(SenLeTypeEnum.match(slot.getSlotTypeId()))
                .adw(imp.getW().toString())
                .adh(imp.getH().toString())
                .pkg(app.getBundle())
                .appv(app.getVer())
                .aname(app.getName())
                .ua(device.getUa())
                .os(SenLeOsEnum.match(device.getOs()))
                .osv(device.getOsv())
                .mnc(SenLeMncEnum.match(device.getCarrier()))
                .conn(SenLeConnEnum.match(device.getConnectiontype()))
                .ip(device.getIp())
                .maker(device.getMake())
                .brand(device.getMake())
                .model(device.getModel())
                .uuid(StringUtil.isNullOrEmpty(device.getDid()) ? device.getIdfa() : device.getDid())
                .anid(device.getDpid())
                .oaid(device.getOaid())
                .mac(device.getMac())
                .idfv(device.getIdfv())
                .caid(device.getCaid())
                .oudid(device.getOpenudid())
                .umd5(StringUtil.isNullOrEmpty(device.getDidmd5()) ? device.getIdfamd5() : device.getDidmd5())
                .mmd5(device.getMacmd5())
                .amd5(device.getDpidmd5())
                .imsi(device.getImsi())
                .isdp("1")
                .pw(Objects.nonNull(device.getW()) ? device.getW().toString() : null)
                .ph(Objects.nonNull(device.getH()) ? device.getH().toString() : null)
                .den(Objects.nonNull(device.getDip()) ? device.getDip().toString() : null)
                .ppi(Objects.nonNull(device.getPpi()) ? device.getPpi().toString() : null)
                .ori(Objects.nonNull(device.getOrientation()) ? device.getOrientation().getId().toString() : null)
                .dtype(SenLeDTypeEnum.match(device.getDevicetype()))
                .wmac(device.getBssid())
                .ssid(device.getSsid())
                .rver(device.getRomv())
                .sysc(device.getSyst())
                .hmsver(device.getHmscore())
                .appsver(device.getAppstore_ver())
                .bootmark(device.getBootmark())
                .updatemark(device.getUpdatemark())
                .memory(Objects.isNull(device.getMem_total()) ? null : device.getMem_total().toString())
                .hdisk(Objects.isNull(device.getDisk_total()) ? null : device.getDisk_total().toString())
                .cpunum(Objects.isNull(device.getCpu_num()) ? null : device.getCpu_num().toString())
                .idfapolicy("3")
                .build();

        Geo geo = device.getGeo();
        if (Objects.nonNull(geo)) {
            String lat = Objects.nonNull(geo.getLat()) ? geo.getLat().toString() : null;
            String lng = Objects.nonNull(geo.getLon()) ? geo.getLon().toString() : null;
            senLeReq.setLat(lat);
            senLeReq.setLon(lng);
        }

        senLeReq.setImpid(imp.getId());
        senLeReq.setTagid(imp.getTagid());
        senLeReq.setBidfloor(imp.getBidfloor());
        senLeReq.setRofit(imp.getRofit());
        return senLeReq;
    }

    @Override
    public BidResponse getResponse(SenLeReq req, SenLeRes res, BidRequest bidRequest, Slot slot) {
        BidResponse bidResponse = BidResponse.builder()
                .id(bidRequest.getId())
                .bidid(getBidId())
                .rofit(req.getRofit())
                .bidPrice(req.getBidfloor())
                .impid(req.getImpid())
                .tagid(slot.getSlotId())
                .slot(slot)
                .build();

        SenLeAdResBean ad = res.getAds().get(0);
        Creative creative = Creative.builder()
                .deeplink(ad.getDplink())
                .clickUrl(ad.getCurl())
                .imgUrl(StringUtil.isNullOrEmpty(ad.getImgurl()) ? ad.getImgs() : Collections.singletonList(ad.getImgurl()))
                .title(ad.getTitle())
                .textDesc(ad.getText())
                .appPkg(ad.getAdpkg())
                .appName(ad.getAname())
                .appIconUrl(ad.getIcon())
                .build();

        List<Track> tracking = new ArrayList<>();
        // 上报-展示点击
        tracking.add(macroSubstitution(EventTypeEnum.IMP, ad.getImps(), SenLeMacroEnum.mappingResult()));
        tracking.add(macroSubstitution(EventTypeEnum.CLICK, ad.getClicks(), SenLeMacroEnum.mappingResult()));

        if (Objects.nonNull(ad.getVideo())) {
            // 设置素材相关事件
            SenLeVideoResBean video = ad.getVideo();
            creative.setVideoUrl(video.getUrl())
                    .setDuration(video.getDur())
                    .setVideoWidth(video.getWidth())
                    .setVideoHeight(video.getHeight())
                    .setVideoSize(Objects.nonNull(video.getLength()) ? video.getLength() * 1024L : null);

            if (CollectionUtils.isEmpty(ad.getImps())) {
                tracking.add(macroSubstitution(EventTypeEnum.IMP, video.getImpurls(), SenLeMacroEnum.mappingResult()));
            }
            if (CollectionUtils.isEmpty(ad.getClicks())) {
                tracking.add(macroSubstitution(EventTypeEnum.CLICK, video.getClkurls(), SenLeMacroEnum.mappingResult()));
            }

            // 上报-视频
            List<SenLeTrackResBean> plays = video.getPlays();
            if (!CollectionUtils.isEmpty(plays)) {
                Map<EventTypeEnum, SenLeTrackResBean> evenMap = plays.stream().collect(Collectors.toMap(
                        obj -> SenLeEventTypeEnum.match(obj.getTtype()), val -> val, (k1, k2) -> k1));
                evenMap.forEach((key, val) -> tracking.add(macroSubstitution(key, val.getUrls(), SenLeMacroEnum.mappingResult())));
            }
        }

        // 上报-dp
        if (!StringUtil.isNullOrEmpty(ad.getDplink())) {
            tracking.add(macroSubstitution(EventTypeEnum.DP_SUCC, ad.getDpurls(), SenLeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_START, ad.getDurls(), SenLeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.DOWN_END, ad.getDdurls(), SenLeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_START, ad.getIurls(), SenLeMacroEnum.mappingResult()));
            tracking.add(macroSubstitution(EventTypeEnum.INSTALL_END, ad.getIdurls(), SenLeMacroEnum.mappingResult()));
        }

        bidResponse.setTracking(tracking);
        bidResponse.setCreative(creative);

        return bidResponse;
    }
}
