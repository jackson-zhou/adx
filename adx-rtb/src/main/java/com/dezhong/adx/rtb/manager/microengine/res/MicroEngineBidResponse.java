package com.dezhong.adx.rtb.manager.microengine.res;

import lombok.Data;

import java.util.List;

/**
 * MicroEngine BidResponse
 *
 * @author jackson
 */
@Data
public class MicroEngineBidResponse {
    private String id;
    private String bidid;
    private List<SeatBid> seatbid;

    @Data
    public static class SeatBid {
        private String seat;
        private List<Bid> bid;
    }

    @Data
    public static class Bid {
        private String id;
        private String impid;
        private Float price;
        private String dealid;
        private String crid;
        private String nurl;
        private List<String> lurls;
        private List<String> imp_trackers;
        private List<String> click_trackers;
        private List<String> down_start_trackers;
        private List<String> down_comp_trackers;
        private List<String> install_start_trackers;
        private List<String> install_comp_trackers;
        private List<String> dp_trackers;
        private List<String> video_close_trackers;
        private List<VideoTracker> video_trackers;
        private Adm adm;
    }

    @Data
    public static class VideoTracker {
        private Integer event;
        private String url;
    }

    @Data
    public static class Adm {
        private String title;
        private String desc;
        private List<Image> img;
        private Video video;
        private String land;
        private String h5_land;
        private Integer interact;
        private Integer ctype;
        private Integer formid;
        private String dplink;
        private AdmApp app;
        private AdmExt ext;
    }

    @Data
    public static class Image {
        private String url;
        private Integer w;
        private Integer h;
        private String md5;
    }

    @Data
    public static class Video {
        private String url;
        private Integer w;
        private Integer h;
        private Integer duration;
        private String md5;
    }

    @Data
    public static class AdmApp {
        private String name;
        private String icon;
        private String package_name;
        private String app_id;
        private String app_version;
        private Integer package_size;
        private String privacy;
        private String permission;
        private String app_desc;
        private String app_desc_url;
        private String develop;
        private String app_beian;
        private String app_age;
    }

    @Data
    public static class AdmExt {
        private String icon;
        private String logo;
        private String advertiser_name;
        private String sub_title;
        private String btn;
    }
}

