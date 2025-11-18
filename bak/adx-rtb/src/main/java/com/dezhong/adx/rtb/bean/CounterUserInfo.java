package com.dezhong.adx.rtb.bean;

import com.dezhong.adx.rtb.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.StringUtils;

/**
 * @author by cjf on 2021/09/24.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CounterUserInfo {

    private Integer source;
    private String date;
    private String make;
    private String model;
    private String appid;
    private String imei;
    private String imeiMd5;
    private String oaid;
    private String oaidMd5;
    private String idfa;
    private String idfaMd5;
    private Integer os;
    private String userId;
    private String caid;
    private String caidMd5;
    private String caids;
    private String caidVers;
    private String deviceStartSec;
    private String country;
    private String language;
    private String deviceNameMd5;
    private String physicalMemoryByte;
    private String harddiskSizeByte;
    private String systemUpdateSec;
    private String timeZone;
    private String ip;
    private String andoridId;
    private String bootMark;
    private String updateMark;


    public String getAndoridId() {
        return StringUtil.checkStrLength(andoridId, 50);
    }

    public String getBootMark() {
        return StringUtil.checkStrLength(bootMark, 50);
    }

    public String getUpdateMark() {
        return StringUtil.checkStrLength(updateMark, 50);
    }

    public String getImei() {
        return StringUtil.checkStrLength(imei, 50);
    }

    public String getImeiMd5() {
        return StringUtil.checkStrLength(imei, 40);
    }

    public String getOaid() {
        return StringUtil.checkStrLength(oaid, 150);
    }

    public String getOaidMd5() {
        return StringUtil.checkStrLength(oaidMd5, 40);
    }

    public String getIdfa() {
        return StringUtil.checkStrLength(idfa, 50);
    }

    public String getIdfaMd5() {
        return StringUtil.checkStrLength(idfaMd5, 40);
    }

    public String getMake() {
        return StringUtil.checkStrLength(make, 32);
    }

    public String getModel() {
        return StringUtil.checkStrLength(model, 32);
    }

    public String getIp() {
        return StringUtil.checkStrLength(ip, 15);
    }

    public String getCaid() {
        return StringUtil.checkStrLength(caid, 150);
    }

    public String getCaidMd5() {
        return StringUtil.checkStrLength(ip, 40);
    }

    public String getDeviceStartSec() {
        return StringUtil.checkStrLength(deviceStartSec,20);
    }

    public String getCountry() {
        return StringUtil.checkStrLength(country,5);
    }

    public String getLanguage() {
        return StringUtil.checkStrLength(language,20);
    }

    public String getDeviceNameMd5() {
        return StringUtil.checkStrLength(deviceNameMd5,40);
    }

    public String getPhysicalMemoryByte() {
        return StringUtil.checkStrLength(physicalMemoryByte,20);
    }

    public String getHarddiskSizeByte() {
        return StringUtil.checkStrLength(harddiskSizeByte,20);
    }

    public String getSystemUpdateSec() {
        return StringUtil.checkStrLength(systemUpdateSec,20);
    }

    public String getTimeZone() {
        return StringUtil.checkStrLength(timeZone,10);
    }

    public String getCaids() {
        return StringUtil.checkStrLength(caids, 150);
    }

    public String getCaidVers() {
        return StringUtil.checkStrLength(caidVers, 40);
    }

    public String getUserId() {
        if (StringUtils.hasText(imei)) {
            return getImei();
        } else if (StringUtils.hasText(imeiMd5)) {
            return getImeiMd5();
        } else if (StringUtils.hasText(oaid)) {
            return getOaid();
        } else if (StringUtils.hasText(oaidMd5)) {
            return getOaidMd5();
        } else if (StringUtils.hasText(idfa)) {
            return getIdfa();
        } else if (StringUtils.hasText(idfaMd5)) {
            return getIdfaMd5();
        } else if (StringUtils.hasText(caid)) {
            return getCaid();
        } else if (StringUtils.hasText(caidMd5)) {
            return getCaidMd5();
        }
        return "";
    }
}
