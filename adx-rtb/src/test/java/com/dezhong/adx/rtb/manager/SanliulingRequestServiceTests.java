package com.dezhong.adx.rtb.manager;

import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.constant.enums.*;
import com.dezhong.adx.rtb.manager.sanliuling.SanliulingRequestServiceImpl;
import com.dezhong.adx.rtb.manager.sanliuling.req.bean.*;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

public class SanliulingRequestServiceTests {
    private SanliulingRequestServiceImpl service = new SanliulingRequestServiceImpl();

    @Test
    public void testBidding() {
        BidRequest bidRequest = getBidRequest();
        Slot slot = getSlot();

        service.bidding(bidRequest, slot);
        System.out.println(bidRequest);
    }
    private BidRequest getBidRequest() {
        Imp imp = Imp.builder()
                .tagid(1)
                .bidfloor(1500)
                .build();
        Device device = Device.builder()
                .ua("Mozilla/5.0 (Linux; Android 14; SM-S9180 Build/UP1A.231005.007; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/117.0.0.0 Mobile Safari/537.36")
                .ip("10.40.71.37")
                .oaid("85d1d060be96f0743f44ce3e6d5d861f0e3405d242c33d116825ea09f15051f4")
                .os(OsTypeEnum.ANDROID)
                .osv("14")
                .make("samsung")
                .model("SM-S9180")
                .devicetype(DeviceTypeEnum.PHONE)
                .language("zh")
                .w(1080)
                .h(2241)
                .dip(480D)
                .connectiontype(ConnectionTypeEnum.CONNECTION_UNKNOWN)
                .carrier(CarrierTypeEnum.UNKNOWN)
                .orientation(OrientationTypeEnum.VERTICAL)
                .mem_total(11565289472L)
                .disk_total(247704715264L)
                .updatemark("1709016963.389889785")
                .bootmark("12533af2-27d6-40fc-910b-4c78cf80e181")
                .build();
        App app = App.builder()
                .id("1282")
                .name("com.ceshi.cn")
                .bundle("com.ceshi.cn")
                .build();
        User user = User.builder()
                .installedAppPkgList(Arrays.asList("com.jingdong.app.mall"))
                .build();
        BidRequest bidRequest = BidRequest.builder()
                .id("B78B361A142CDC079414DAC07509AE5F")
                .imp(Collections.singletonList(imp))
                .device(device)
                .app(app)
                .user(user)
                .build();
        return bidRequest;
    }

    private Slot getSlot() {
        Slot slot = new Slot();
        slot.setDspName("Sanliuling");
        slot.setDspSlotExt("{\"appId\":\"1282\"}");
        slot.setDspSlotCode("6603768");
        slot.setBidUrl("http://adx.qiku.com/s/bid?ver=1&appId=1282");
        return slot;
    }
}
