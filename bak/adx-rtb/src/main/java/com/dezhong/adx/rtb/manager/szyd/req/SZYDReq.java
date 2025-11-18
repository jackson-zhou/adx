package com.dezhong.adx.rtb.manager.szyd.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDAppReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDDeviceReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDImpReq;
import com.dezhong.adx.rtb.manager.szyd.req.bean.SZYDUserReq;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2024/1/2 18:45.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDReq extends BasicBidRequest {
    /**
     * 由商务提供，dsp侧⽆需使⽤
     */
    private String token;
    /**
     * 请求标识 ID，由媒体⽣成，请确保全局唯⼀
     */
    private String id;
    /**
     * 展现⼴告资源位描述，查看 Imp 对象
     */
    private List<SZYDImpReq> imp;
    /**
     * 展⽰⼴告内容的应⽤相关信息，查看 App 对象
     */
    private SZYDAppReq app;
    /**
     * 展⽰⼴告内容的设备信息对象，查看 Device 对象
     */
    private SZYDDeviceReq device;
    /**
     * 展⽰⼴告内容的⽤⼾信息对象，查看 User 对象
     */
    private SZYDUserReq user;

}
