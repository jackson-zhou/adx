package com.dezhong.adx.rtb.bean.bid;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;

/**
 * 统一封装内部 service 请求类Imp
 *
 * @author by cjf on 2020/03/23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidRequest {

    // @formatter:off
    /** bid request的唯一id */
    @NotEmpty(message = "id 不能为空")
    private String id;
    /** Impression对象数组,但仅包含一个 Impression对象,描述广告位 */
    @Valid
    @NotEmpty(message = "imp 不允许为空")
    private List<Imp> imp;
    /** Device对象,描述设备信息 */
    @Valid
    @NotNull(message = "device 不能为空")
    private Device device;
    /** App对象,描述App信息,仅用于In- App流量 */
    @Valid
    @NotNull(message = "app 不能为空")
    private App app;
    /**用户属性 */
    private User user;
    /** 标识测试模式，拍卖不计价。 0表示实况（非测试）模式，1表示测试模式 */
    private int test;
    /** 正式使用，不用走规则判断。 0表示实况（非测试）模式，1表示测试模式 */
    private int nocheck;
    /**imei idfa不为空的时候写入 */
    private String userId;
    private String userIdMd5;
    private byte[] userIdMd5Byte;
    /** 竞价方式,值固定为2:第二高价加一分 */
    private int at;
    /** 渠道是否是分成模式 */
    private boolean isDividedinto;
    /** 渠道是否是固价 */
    private boolean isFixedPrice;
    private String dealid;
    private long reqStartTime;
    private boolean flagLog;
    /** 校验信息 */
    @JSONField(serialize = false)
    private String checkInfo;
    @JSONField(serialize = false)
    private String province;
    @JSONField(serialize = false)
    private String city;
    /** rta 标记 true 表示执行过*/
    @JSONField(serialize = false)
    private boolean rtaExecFlag;
    /** rta 标记 true 表示黑名单*/
    @JSONField(serialize = false)
    private boolean rtaUserBlackFlag;
    /** rta 标记 true 在dau库*/
    @JSONField(serialize = false)
    private Boolean dauStorageFlag;
    // @formatter:on

    /**
     * DAU 配置ID
     */
    private int dauConfigId;

    public void setDevice(Device device) {
        findIdByDevice(device);
        this.device = device;
    }

    private void findIdByDevice(final Device device) {
        // imei ,md5(imei)
        if (StringUtils.hasText(device.getDid())) {
            setUserId(device.getDid());
        } else if (StringUtils.hasText(device.getDidmd5())) {
            setUserId(device.getDidmd5());
        }
        // oaid , md5(oaid)
        else if (StringUtils.hasText(device.getOaid())) {
            setUserId(device.getOaid());
        }
        //else if (StringUtils.hasText()(device.getOaidmd5())) {
        //    setUserId(device.getOaidmd5());
        //}
        // idfa ,md5(idfa)
        else if (StringUtils.hasText(device.getIdfa())) {
            setUserId(device.getIdfa());
        }
        //else if (StringUtils.hasText()(device.getIdfamd5())) {
        //    setUserId(device.getIdfamd5());
        //}
        // idfv ,md5(idfv)
        else if (StringUtils.hasText(device.getIdfv())) {
            setUserId(device.getIdfv());
        } else if (StringUtils.hasText(device.getCaid())) {
            setUserId(device.getCaid());
        }
    }

    public String getUserId() {
        if (StringUtils.hasText(userId)) {
            return userId;
        }
        if (StringUtils.hasText(device.getDid())) {
            return device.getDid();
        } else if (StringUtils.hasText(device.getDidmd5())) {
            return device.getDidmd5();
        } else if (StringUtils.hasText(device.getOaid())) {
            return device.getOaid();
        } else if (StringUtils.hasText(device.getIdfa())) {
            return device.getIdfa();
        } else if (StringUtils.hasText(device.getIdfv())) {
            return device.getIdfv();
        } else if (StringUtils.hasText(device.getCaid())) {
            return device.getCaid();
        }
        return userId;
    }

    public String getUserIdMd5() {
        if (StringUtils.hasText(userIdMd5)) {
            return userIdMd5;
        }
        String deviceId = "";
        if (StringUtils.hasText(device.getOaid())) {
            deviceId = device.getOaid();
        } else if (StringUtils.hasText(device.getCaid())) {
            deviceId = device.getCaid().toUpperCase(Locale.ROOT);
        } else if (StringUtils.hasText(device.getDid())) {
            deviceId = device.getDid();
        } else if (StringUtils.hasText(device.getDidmd5())) {
            userIdMd5 = device.getDidmd5().toLowerCase(Locale.ROOT);
            userIdMd5Byte = userIdMd5.getBytes();
        } else if (StringUtils.hasText(device.getIdfa())) {
            deviceId = device.getIdfa().toUpperCase(Locale.ROOT);
        }
        if (StringUtils.hasText(deviceId)) {
            userIdMd5Byte = DigestUtils.md5Digest(deviceId.getBytes(StandardCharsets.UTF_8));
            userIdMd5 = new String(StringUtil.encodeHex(userIdMd5Byte));
        }
        return userIdMd5;
    }

    public byte[] getUserIdMd5Byte() {
        if (userIdMd5Byte == null || userIdMd5Byte.length == 0) {
            getUserIdMd5();
        }
        return userIdMd5Byte;
    }
}
