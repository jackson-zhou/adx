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
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.springframework.core.convert.converter.Converter;

import java.util.List;

/**
 * @author by wenfang.shen on 2023/2/2
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BidRequestMapper extends Converter<BidRequest, BidRequest> {

    BidRequest convert(BidRequest bidRequest);

    Device toDevice(Device device);

    /** device.geo 转换 */
    Geo toGeo(Geo geo);


    /** app 转换 */
    App toApp(App app);

    /** 用户转换 */
    User toUser(User user);

    /** impList 转换 */
    List<Imp> toImpList(List<Imp> imp);

    /** Imp 转换 */
    Imp toImp(Imp imp);

    /** Imp.banner 转换 */
    Banner toBanner(Banner banner);

    /** Imp.video 转换 */
    Video toVideo(Video video);

    /** Imp.ext 转换 */
    ImpExt toExt(ImpExt ext);

    /** Imp.pmp 转换 */
    Pmp toPmp(Pmp pmp);

}
