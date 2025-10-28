package com.dezhong.adx.rtb.manager.yixin.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestDeviceReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestExtraReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestImpReq;
import com.dezhong.adx.rtb.manager.yixin.req.bean.YiXinAdRequestUserReq;
import lombok.*;

/**
 * @author Szl
 * @date 2022/4/20 18:14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class YiXinReq extends BasicBidRequest {
    /**
     * ⼴告位ID 由翼信对接同学提供
     */
    private Long adid;
    /**
     * ⽤户信息
     */
    private YiXinAdRequestUserReq adRequestUser;
    /**
     * 设备信息
     */
    private YiXinAdRequestDeviceReq adRequestDevice;
    /**
     * 展示位信息
     */
    private YiXinAdRequestImpReq adRequestImp;
    /**
     * 扩展信息
     */
    private YiXinAdRequestExtraReq adRequestExtra;
}
