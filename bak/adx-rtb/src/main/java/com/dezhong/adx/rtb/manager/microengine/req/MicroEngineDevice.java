package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MicroEngine Device
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineDevice {

    private String imei;
    private String imeimd5;
    private String oaid;
    private String oaidmd5;
    private String aid;
    private String aidmd5;
    private String idfa;
    private String idfamd5;
    private String caid;
    private String caid_version;
    private String ali_aaid;
    private Integer os;
    private String osv;
    private String make;
    private String model;
    private Integer devicetype;
    private String ip;
    private String mac;
    private String macmd5;
    private String ua;
    private Integer carrier;
    private Integer connection_type;
    private Integer sw;
    private Integer sh;
    private Integer den;
    private Integer ori;
    private MicroEngineGeo geo;
    private String boot_mark;
    private String update_mark;
    private String verCodeOfHms;
    private String verCodeOfAG;
    private String agCountry_code;
    private String device_name;
    private String device_model;
    private String device_init_time;
    private String device_startup_time;
    private String device_upgrade_time;
    private Long system_total_mem;
    private Long system_free_mem;
    private Long system_total_disk;
    private Long system_free_disk;
    private String language;
    private Integer ppi;
    private String paid;
}

