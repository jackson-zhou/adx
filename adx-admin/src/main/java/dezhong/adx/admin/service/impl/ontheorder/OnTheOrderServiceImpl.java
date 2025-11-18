package com.dezhong.adx.admin.service.impl.ontheorder;

import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.ontheorder.OnTheOrderReq;
import com.dezhong.adx.admin.dao.mapper.OnTheOrderMapper;
import com.dezhong.adx.admin.service.wrapper.ontheorder.OnTheOrderService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @author Szl
 * @date 2022/2/25 19:18
 */
@Service
public class OnTheOrderServiceImpl implements OnTheOrderService {
    @Resource
    private OnTheOrderMapper onTheOrderMapper;

    /**
     * 根据点击热度来自增id
     * @param req OnTheOrderReq
     */
    @Override
    public void onTheOrder(OnTheOrderReq req) {
        try {
            if ("dspOnThe".equals(req.getMaker())){
                onTheOrderMapper.userDspOnTheOrder(req);
            }else if ("channelOnThe".equals(req.getMaker())){
                onTheOrderMapper.userChannelOnTheOrder(req);
            }else if ("slotInfoOnThe".equals(req.getMaker())){
                onTheOrderMapper.slotInfoOnTheOrder(req);
            }else if ("slotDspOnThe".equals(req.getMaker())){
                onTheOrderMapper.slotDspOnTheOrder(req);
            }else if ("appInfoOnThe".equals(req.getMaker())){
                onTheOrderMapper.appInfoOnTheOrder(req);
            }else if ("budgetTypeOnThe".equals(req.getMaker())){
                onTheOrderMapper.budgetTypeOnTheOrder(req);
            }else if ("slotSizeOnThe".equals(req.getMaker())){
                onTheOrderMapper.slotSizeOnTheOrder(req);
            }
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.ON_THE_ORDER, e);
        }
    }
}
