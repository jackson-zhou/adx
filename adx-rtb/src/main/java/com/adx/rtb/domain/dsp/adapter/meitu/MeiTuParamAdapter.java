package com.adx.rtb.domain.dsp.adapter.meitu;

import com.adx.rtb.domain.bid.model.FullBidRequest;
import com.adx.rtb.domain.bid.model.FullBidResponse;
import com.adx.rtb.domain.bid.model.Impression;
import com.adx.rtb.domain.creative.model.Creative;
import com.adx.rtb.domain.slot.model.BiddingSlot;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 美图参数适配器
 * 迁移自旧代码的 MeiTuParamAdapter
 */
@Slf4j
@Component
public class MeiTuParamAdapter {

    private final ObjectMapper objectMapper;

    public MeiTuParamAdapter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * 转换请求格式
     */
    public MeiTuRequest convertRequest(FullBidRequest bidRequest, BiddingSlot slot) {
        try {
            // 解析配置
            MeiTuConfig config = objectMapper.readValue(slot.getDspSlotExt(), MeiTuConfig.class);
            if (config == null || !StringUtils.hasText(config.getAuth_id()) || !StringUtils.hasText(config.getApp_id())) {
                log.warn("美图配置解析失败或配置不完整 - slotId: {}", slot.getSlotId());
                return null;
            }

            if (bidRequest.getImp() == null || bidRequest.getImp().isEmpty()) {
                return null;
            }

            Impression imp = bidRequest.getImp().get(0);

            MeiTuRequest request = new MeiTuRequest();
            request.setRequest_id(generateBidId());
            request.setAuth(setAuth(config));
            request.setDevice(setDevice(bidRequest.getDevice()));
            request.setApp(setApp(bidRequest.getApp(), config));
            request.setUser(setUser(bidRequest.getUser()));
            request.setAd_slot(setAdSlot(imp, slot));
            request.setBidfloor(imp.getBidfloor() != null ? imp.getBidfloor().intValue() : 0);
            request.setRofit(imp.getRofit() != null ? imp.getRofit() : 0);
            request.setImpid(imp.getId());
            request.setTagid(imp.getTagid());

            return request;
        } catch (Exception e) {
            log.error("美图请求转换失败", e);
            return null;
        }
    }

    /**
     * 转换响应格式
     */
    public FullBidResponse convertResponse(MeiTuRequest request, MeiTuResponse response, FullBidRequest bidRequest, BiddingSlot slot) {
        if (response == null || response.getStatus_code() == null || !response.getStatus_code().equals(2000)) {
            return null;
        }

        if (response.getImpression() == null || response.getImpression().getCreative() == null) {
            return null;
        }

        MeiTuImpressionRes impression = response.getImpression();
        MeiTuCreativeRes creativeRes = impression.getCreative();

        // 构建响应
        FullBidResponse bidResponse = FullBidResponse.builder()
                .id(bidRequest.getId())
                .bidid(generateBidId())
                .impid(request.getImpid())
                .tagid(request.getTagid())
                .bidPrice(BigDecimal.valueOf(impression.getEcpm() != null ? impression.getEcpm() : 0))
                .basePrice(BigDecimal.valueOf(request.getBidfloor()))
                .rofit(request.getRofit())
                .slot(slot.getSlotId() != null ? com.adx.rtb.domain.slot.model.Slot.builder().slotId(slot.getSlotId()).build() : null)
                .build();

        // 构建创意
        Creative.CreativeBuilder creativeBuilder = Creative.builder()
                .title(creativeRes.getTitle())
                .textDesc(creativeRes.getDescription());

        // 根据广告目标设置点击URL
        if (impression.getAd_target() != null) {
            if (impression.getAd_target().equals(4)) {
                if (creativeRes.getApp() != null) {
                    creativeBuilder.landingPage(creativeRes.getApp().getDownload_url());
                }
                creativeBuilder.deeplink(creativeRes.getDeeplink_url());
            } else if (impression.getAd_target().equals(3)) {
                creativeBuilder.landingPage(creativeRes.getLanding_url());
                creativeBuilder.deeplink(creativeRes.getDeeplink_url());
            } else if (impression.getAd_target().equals(2)) {
                if (creativeRes.getApp() != null) {
                    creativeBuilder.landingPage(creativeRes.getApp().getDownload_url());
                }
            } else {
                creativeBuilder.landingPage(creativeRes.getLanding_url());
            }
        }

        // 设置应用信息
        if (creativeRes.getApp() != null) {
            creativeBuilder.appPkg(creativeRes.getApp().getPackagex());
        }

        // 设置图片
        List<String> imgs = new ArrayList<>();
        if (creativeRes.getImage() != null && StringUtils.hasText(creativeRes.getImage().getUrl())) {
            imgs.add(creativeRes.getImage().getUrl());
            if (creativeRes.getImage().getWidth() != null) {
                creativeBuilder.width(String.valueOf(creativeRes.getImage().getWidth()));
            }
            if (creativeRes.getImage().getHeight() != null) {
                creativeBuilder.height(String.valueOf(creativeRes.getImage().getHeight()));
            }
        }
        if (creativeRes.getImage_list() != null && !creativeRes.getImage_list().isEmpty()) {
            // 将图片列表合并为逗号分隔的字符串
            creativeBuilder.imgUrl(String.join(",", creativeRes.getImage_list()));
        } else if (!imgs.isEmpty()) {
            creativeBuilder.imgUrl(String.join(",", imgs));
        }

        // 设置视频
        if (creativeRes.getVideo() != null) {
            creativeBuilder.videoUrl(creativeRes.getVideo().getUrl());
            if (creativeRes.getVideo().getSize() != null) {
                creativeBuilder.videoSize(creativeRes.getVideo().getSize());
            }
            if (creativeRes.getVideo().getWidth() != null) {
                creativeBuilder.videoWidth(creativeRes.getVideo().getWidth());
            }
            if (creativeRes.getVideo().getHeight() != null) {
                creativeBuilder.videoHeight(creativeRes.getVideo().getHeight());
            }
            if (creativeRes.getVideo().getDuration() != null) {
                creativeBuilder.duration(creativeRes.getVideo().getDuration());
            }
        }

        // 设置追踪URL
        if (creativeRes.getMonitor() != null) {
            List<String> nurls = new ArrayList<>();
            if (creativeRes.getMonitor().getShow_url() != null) {
                nurls.addAll(macroReplace(creativeRes.getMonitor().getShow_url(), bidRequest));
            }
            bidResponse.setNurls(nurls);
        }

        bidResponse.setCreative(creativeBuilder.build());
        return bidResponse;
    }

    private MeiTuAuthReq setAuth(MeiTuConfig config) {
        MeiTuAuthReq auth = new MeiTuAuthReq();
        auth.setId(config.getAuth_id());
        auth.setTimestamp((int) (System.currentTimeMillis() / 1000));
        String tokenStr = auth.getId() + "_" + config.getApp_id() + "_" + auth.getTimestamp() + "_" + config.getPrivKey();
        auth.setToken(DigestUtils.md5DigestAsHex(tokenStr.getBytes(StandardCharsets.UTF_8)));
        return auth;
    }

    private MeiTuDeviceReq setDevice(com.adx.rtb.domain.bid.model.Device device) {
        if (device == null) {
            return null;
        }
        MeiTuDeviceReq deviceReq = new MeiTuDeviceReq();
        deviceReq.setDevice_type(getDeviceType(device.getOs()));
        deviceReq.setBrand(device.getMake());
        deviceReq.setModel(device.getModel());
        deviceReq.setMac(device.getMac());
        deviceReq.setIdfa(device.getIdfa());
        deviceReq.setIdfv(device.getIdfv());
        deviceReq.setImei(device.getDid());
        deviceReq.setOaid(device.getOaid());
        deviceReq.setAndroid_id(device.getDpid());
        deviceReq.setScreen_width(device.getW());
        deviceReq.setScreen_height(device.getH());
        deviceReq.setOs_type(getOsType(device.getOs()));
        deviceReq.setOs_version(device.getOsv());
        deviceReq.setLanguage(StringUtils.hasText(device.getLanguage()) ? device.getLanguage() : "zh");
        deviceReq.setUser_agent(device.getUa());
        deviceReq.setIp(device.getIp());
        deviceReq.setConnect_type(getConnectionType(device.getConnectiontype()));
        deviceReq.setCarrier(setCarrier(device.getCarrier()));
        deviceReq.setTimezone(getTimeZone());
        return deviceReq;
    }

    private MeiTuAppReq setApp(com.adx.rtb.domain.bid.model.App app, MeiTuConfig config) {
        if (app == null) {
            return null;
        }
        MeiTuAppReq appReq = new MeiTuAppReq();
        appReq.setId(config.getApp_id());
        appReq.setName(app.getName());
        appReq.setPackage_name(app.getBundle());
        appReq.setVersion(app.getVer());
        return appReq;
    }

    private MeiTuUserReq setUser(com.adx.rtb.domain.bid.model.User user) {
        MeiTuUserReq userReq = new MeiTuUserReq();
        if (user != null) {
            userReq.setAge(getAge(user.getYob()));
            if (StringUtils.hasText(user.getGender())) {
                userReq.setGender("F".equals(user.getGender()) ? 1 : "M".equals(user.getGender()) ? 2 : 0);
            } else {
                userReq.setGender(0);
            }
        } else {
            userReq.setAge(0);
            userReq.setGender(0);
        }
        return userReq;
    }

    private MeiTuAdSlotReq setAdSlot(Impression imp, BiddingSlot slot) {
        MeiTuAdSlotReq adSlot = new MeiTuAdSlotReq();
        adSlot.setId(slot.getDspSlotCode());
        adSlot.setAd_width(imp.getW());
        adSlot.setAd_height(imp.getH());
        if (Objects.equals(slot.getDspSettlementType(), 2)) {
            int bidfloor = imp.getBidfloor() != null ? imp.getBidfloor().intValue() : 0;
            int rofit = imp.getRofit() != null ? imp.getRofit() : 0;
            adSlot.setBid_floor(bidfloor + rofit);
        } else {
            adSlot.setBid_floor(0);
        }
        return adSlot;
    }

    private MeiTuCarrierReq setCarrier(String carrier) {
        if (!StringUtils.hasText(carrier)) {
            return null;
        }
        MeiTuCarrierReq carrierReq = new MeiTuCarrierReq();
        String carrierLower = carrier.toLowerCase();
        if (carrierLower.contains("mobile") || carrierLower.contains("移动")) {
            carrierReq.setType(1);
            carrierReq.setName("中国移动");
        } else if (carrierLower.contains("unicom") || carrierLower.contains("联通")) {
            carrierReq.setType(2);
            carrierReq.setName("中国联通");
        } else if (carrierLower.contains("telecom") || carrierLower.contains("电信")) {
            carrierReq.setType(3);
            carrierReq.setName("中国电信");
        } else {
            carrierReq.setType(99);
            carrierReq.setName("其他");
        }
        return carrierReq;
    }

    private Integer getDeviceType(String os) {
        if (!StringUtils.hasText(os)) {
            return 0;
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("android") || osLower.contains("ios")) {
            return 1; // 手机
        }
        return 0; // 未知
    }

    private Integer getOsType(String os) {
        if (!StringUtils.hasText(os)) {
            return 0;
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("android")) {
            return 1; // Android
        } else if (osLower.contains("ios")) {
            return 2; // iOS
        }
        return 0; // 未知
    }

    private Integer getConnectionType(String connectionType) {
        if (!StringUtils.hasText(connectionType)) {
            return 0;
        }
        String ctLower = connectionType.toLowerCase();
        if (ctLower.contains("wifi")) {
            return 1;
        } else if (ctLower.contains("2g")) {
            return 2;
        } else if (ctLower.contains("3g")) {
            return 3;
        } else if (ctLower.contains("4g")) {
            return 4;
        } else if (ctLower.contains("5g")) {
            return 5;
        }
        return 0;
    }

    private Integer getAge(Integer year) {
        if (year != null && year > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
            Date date = new Date();
            int age = Integer.parseInt(sdf.format(date)) - year;
            return (age > 200 || age < 0) ? 0 : age;
        }
        return 0;
    }

    private String getTimeZone() {
        TimeZone localTimeZone = TimeZone.getDefault();
        int rawOffset = localTimeZone.getRawOffset();
        String symbol = "+";
        if (rawOffset < 0) {
            symbol = "-";
        }
        rawOffset = Math.abs(rawOffset);
        int offsetHour = rawOffset / 3600000;
        int offsetMinute = rawOffset % 3600000 / 60000;
        String hour = String.format("%1$02d", offsetHour);
        String minute = String.format("%1$02d", offsetMinute);
        return "GMT" + symbol + hour + ":" + minute;
    }

    private List<String> macroReplace(List<String> urls, FullBidRequest bidRequest) {
        List<String> newUrls = new ArrayList<>();
        if (urls == null || urls.isEmpty() || bidRequest == null || bidRequest.getDevice() == null) {
            return urls != null ? urls : newUrls;
        }

        com.adx.rtb.domain.bid.model.Device device = bidRequest.getDevice();
        String os = String.valueOf(getOsType(device.getOs()) - 1);

        for (String url : urls) {
            try {
                String didMd5 = "__IMEI__";
                String oaid = "__OAID__";
                String mac = "__MAC__";
                String androidId = "__ANDROIDID__";

                if (StringUtils.hasText(device.getDidmd5()) && device.getDidmd5().length() == 32) {
                    didMd5 = device.getDidmd5();
                } else if (StringUtils.hasText(device.getDid())) {
                    didMd5 = DigestUtils.md5DigestAsHex(device.getDid().getBytes(StandardCharsets.UTF_8));
                }

                if (StringUtils.hasText(device.getOaidmd5()) && device.getOaidmd5().length() == 32) {
                    oaid = device.getOaidmd5();
                } else if (StringUtils.hasText(device.getOaid())) {
                    oaid = DigestUtils.md5DigestAsHex(device.getOaid().getBytes(StandardCharsets.UTF_8));
                }

                if (StringUtils.hasText(device.getMacmd5()) && device.getMacmd5().length() == 32) {
                    mac = device.getMacmd5();
                } else if (StringUtils.hasText(device.getMac())) {
                    mac = DigestUtils.md5DigestAsHex(device.getMac().getBytes(StandardCharsets.UTF_8));
                }

                if (StringUtils.hasText(device.getDpidmd5()) && device.getDpidmd5().length() == 32) {
                    androidId = device.getDpidmd5();
                } else if (StringUtils.hasText(device.getDpid())) {
                    androidId = DigestUtils.md5DigestAsHex(device.getDpid().getBytes(StandardCharsets.UTF_8));
                }

                String replaced = url.replace("__OS__", StringUtils.hasText(os) ? os : "__OS__")
                        .replace("__IMEI__", didMd5)
                        .replace("__OAID__", oaid)
                        .replace("__MAC__", mac)
                        .replace("__IDFA__", StringUtils.hasText(device.getIdfa()) ? device.getIdfa() : "__IDFA__")
                        .replace("__IDFV__", StringUtils.hasText(device.getIdfv()) ? device.getIdfv() : "__IDFV__")
                        .replace("__IP__", StringUtils.hasText(device.getIp()) ? device.getIp() : "__IP__")
                        .replace("__ANDROIDID__", androidId)
                        .replace("__TERM__", StringUtils.hasText(device.getModel()) ? URLEncoder.encode(device.getModel(), "UTF-8") : "__TERM__");
                newUrls.add(replaced);
            } catch (UnsupportedEncodingException e) {
                log.warn("URL编码失败", e);
                newUrls.add(url);
            }
        }
        return newUrls;
    }

    private String generateBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    // DTO类定义
    @Data
    public static class MeiTuRequest {
        private String request_id;
        private MeiTuAuthReq auth;
        private MeiTuDeviceReq device;
        private MeiTuAppReq app;
        private MeiTuUserReq user;
        private MeiTuAdSlotReq ad_slot;
        private Integer bidfloor;
        private Integer rofit;
        private String impid;
        private String tagid;
    }

    @Data
    public static class MeiTuAuthReq {
        private String id;
        private Integer timestamp;
        private String token;
    }

    @Data
    public static class MeiTuDeviceReq {
        private Integer device_type;
        private String brand;
        private String model;
        private String mac;
        private String idfa;
        private String idfv;
        private String imei;
        private String oaid;
        private String android_id;
        private Integer screen_width;
        private Integer screen_height;
        private Integer os_type;
        private String os_version;
        private String language;
        private String user_agent;
        private String ip;
        private Integer connect_type;
        private MeiTuCarrierReq carrier;
        private String timezone;
    }

    @Data
    public static class MeiTuAppReq {
        private String id;
        private String name;
        private String package_name;
        private String version;
    }

    @Data
    public static class MeiTuUserReq {
        private Integer gender;
        private Integer age;
    }

    @Data
    public static class MeiTuAdSlotReq {
        private String id;
        private Integer ad_width;
        private Integer ad_height;
        private Integer bid_floor;
    }

    @Data
    public static class MeiTuCarrierReq {
        private Integer type;
        private String name;
    }

    @Data
    public static class MeiTuResponse {
        private String request_id;
        private Integer status_code;
        private Integer expiration_time;
        private MeiTuImpressionRes impression;
        private String pass_through_param;
    }

    @Data
    public static class MeiTuImpressionRes {
        private String ad_id;
        private String ad_type;
        private Integer ad_target;
        private MeiTuCreativeRes creative;
        private Integer ecpm;
    }

    @Data
    public static class MeiTuCreativeRes {
        private String title;
        private String description;
        private String source;
        private String button_text;
        private String phone_num;
        private MeiTuIconRes icon;
        private MeiTuImageRes image;
        private List<String> image_list;
        private MeiTuVideoRes video;
        private MeiTuAppRes app;
        private String deeplink_url;
        private String landing_url;
        private MeiTuMonitorRes monitor;
    }

    @Data
    public static class MeiTuIconRes {
        private String url;
        private Integer size;
        private Integer width;
        private Integer height;
    }

    @Data
    public static class MeiTuImageRes {
        private String url;
        private Integer size;
        private Integer width;
        private Integer height;
    }

    @Data
    public static class MeiTuVideoRes {
        private String url;
        private Integer size;
        private Integer width;
        private Integer height;
        private Integer duration;
    }

    @Data
    public static class MeiTuAppRes {
        private Integer os_type;
        private String name;
        @com.fasterxml.jackson.annotation.JsonProperty("package")
        private String packagex;
        private String version;
        private String download_url;
        private String app_privacy_policy_url;
        private String app_developer;
        private String app_icon_url;
        private String app_size;
    }

    @Data
    public static class MeiTuMonitorRes {
        private List<String> show_url;
        private List<String> click_url;
        private List<String> download_begin_url;
        private List<String> download_succ_url;
        private List<String> install_begin_url;
        private List<String> install_succ_url;
        private List<String> deeplink_open_url;
    }
}

