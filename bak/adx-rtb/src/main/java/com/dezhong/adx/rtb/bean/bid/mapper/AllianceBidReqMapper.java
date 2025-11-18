package com.dezhong.adx.rtb.bean.bid.mapper;

import com.dezhong.adx.rtb.bean.bid.App;
import com.dezhong.adx.rtb.bean.bid.Banner;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.bean.bid.Geo;
import com.dezhong.adx.rtb.bean.bid.Imp;
import com.dezhong.adx.rtb.bean.bid.ImpExt;
import com.dezhong.adx.rtb.bean.bid.Pmp;
import com.dezhong.adx.rtb.bean.bid.User;
import com.dezhong.adx.rtb.bean.bid.Video;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.alliance.req.AllianceBidReq;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceAppReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceDeviceReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceImpExtReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceImpReqBean;
import com.dezhong.adx.rtb.controller.alliance.req.bean.AllianceUserReqBean;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import org.springframework.core.convert.converter.Converter;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/2/10
 */

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AllianceBidReqMapper extends Converter<AllianceBidReq, BidRequest> {

    BidRequest convert(AllianceBidReq allianceBidReq);

    /** device 转换 */
    @Mappings({
            @Mapping(source = "devicetype", target = "devicetype"),
            @Mapping(source = "os", target = "os"),
            @Mapping(source = "carrier", target = "carrier"),
            @Mapping(source = "connectiontype", target = "connectiontype"),
            @Mapping(source = "orientation", target = "orientation")
    })
    Device toDevice(AllianceDeviceReqBean deviceReqBean);

    /** device.devicetype 枚举转换 */
    default DeviceTypeEnum toDeviceType(Integer devicetype) {
        for (DeviceTypeEnum value : DeviceTypeEnum.values()) {
            if (value.getIndex().equals(devicetype)) {
                return value;
            }
        }
        return DeviceTypeEnum.UNKNOWN;
    }

    /** device.os 枚举转换 */
    default OsTypeEnum toOs(String os) {
        for (OsTypeEnum value : OsTypeEnum.values()) {
            if (value.getIndex().equals(os)) {
                return value;
            }
        }
        return OsTypeEnum.UNKNOWN;
    }

    /** device.carrier 枚举转换 */
    default CarrierTypeEnum toCarrier(Integer carrier) {
        for (CarrierTypeEnum value : CarrierTypeEnum.values()) {
            if (value.getIndex().equals(carrier)) {
                return value;
            }
        }
        return CarrierTypeEnum.UNKNOWN;
    }

    /** device.connectiontype 枚举转换 */
    default ConnectionTypeEnum toConnectiontype(Integer connectiontype) {
        for (ConnectionTypeEnum value : ConnectionTypeEnum.values()) {
            if (value.getIndex().equals(connectiontype)) {
                return value;
            }
        }
        return ConnectionTypeEnum.CONNECTION_UNKNOWN;
    }

    /** device.orientation 枚举转换 */
    default OrientationTypeEnum toOrientation(Integer orientation) {
        for (OrientationTypeEnum value : OrientationTypeEnum.values()) {
            if (value.getId().equals(orientation)) {
                return value;
            }
        }
        return OrientationTypeEnum.UNKNOWN;
    }

    /** device.geo 转换 */
    Geo toGeo(AllianceDeviceReqBean.Geo geo);

    /** app 转换 */
    App toApp(AllianceAppReqBean app);

    /** 用户转换 */
    User toUser(AllianceUserReqBean user);

    /** impList 转换 */
    List<Imp> toImpList(List<AllianceImpReqBean> impList);

    /** Imp 转换 */
    Imp toImp(AllianceImpReqBean imp);

    /** Imp.banner 转换 */
    Banner toBanner(AllianceImpReqBean.Banner banner);

    /** Imp.video 转换 */
    Video toVideo(AllianceImpReqBean.Video video);

    /** Imp.ext 转换 */
    ImpExt toExt(AllianceImpExtReqBean ext);

    /** Imp.pmp 转换 */
    Pmp toPmp(Pmp pmp);

}
