package com.dezhong.adx.admin.service.impl.account;


import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;
import com.dezhong.adx.admin.controller.bean.res.account.GetDspNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.DspSlotNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDpsSlotNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SlotDspNameRes;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import com.dezhong.adx.admin.dao.entity.UserChannel;
import com.dezhong.adx.admin.dao.entity.UserDsp;
import com.dezhong.adx.admin.dao.mapper.SlotDspMapper;
import com.dezhong.adx.admin.dao.mapper.UserDspMapper;
import com.dezhong.adx.admin.service.wrapper.account.UserDspService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * (UserDsp)表服务实现类
 *
 * @author cjf
 * @since 2021-04-19 11:55:06
 */
@Service
public class UserDspServiceImpl extends ServiceImpl<UserDspMapper, UserDsp> implements UserDspService {

    @Resource
    private UserDspMapper mapper;

    @Resource
    private SlotDspMapper slotDspMapper;

    @Override
    public List<DspNameRes> getDspName(Integer dspType) {
        List<UserDsp> data;
        if (dspType != null) {
            data = mapper.selectList(new LambdaQueryWrapper<UserDsp>().eq(UserDsp::getDspType, dspType).orderByDesc(UserDsp::getOnTheOrder));
        } else {
            data = mapper.selectList(new LambdaQueryWrapper<UserDsp>().orderByDesc(UserDsp::getOnTheOrder));
        }

        return BeanUtil.copyList(data, DspNameRes.class);
    }


    @Override
    public List<DspNameRes> getDspNameSlotFlow(Integer dspType) {
        List<UserDsp> data;

        if (dspType != null) {
            //dspType 加1 的原因是在 广告计费方式 0-CPM ,1-CPD ,2-CPA 《--这是 渠道广告的标识，而 dsp的标识是 dsp类型：1：cpm 2: cpd 3:通用
            data = mapper.selectList(new LambdaQueryWrapper<UserDsp>().eq(UserDsp::getDspType, dspType + 1).orderByDesc(UserDsp::getOnTheOrder));
        } else {
            data = mapper.selectList(new LambdaQueryWrapper<UserDsp>().orderByDesc(UserDsp::getOnTheOrder));
        }

        return BeanUtil.copyList(data, DspNameRes.class);
    }

    @Override
    public List<GetDspNameRes> getGetDspName() {
        List<UserDsp> data = mapper.selectList(null);
        return BeanUtil.copyList(data, GetDspNameRes.class);
    }

    @Override
    public GetDpsSlotNameRes getDspSlotName(Integer dspId) {
        try {
            SlotDsp slotDsp = slotDspMapper.selectOne(new LambdaQueryWrapper<SlotDsp>().eq(SlotDsp::getDspId, dspId));
            return BeanUtil.copyProperties(slotDsp, GetDpsSlotNameRes.class);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.FILE_UPLOAD_ERROR, e);
        }
    }


    @Override
    public List<DspSlotNameRes> getDspSlotName() {
        List<SlotDsp> slotDspList = slotDspMapper.selectList(new LambdaQueryWrapper<SlotDsp>()
                .eq(SlotDsp::getIsEnable, 0)
                .orderByDesc(SlotDsp::getOnTheOrder)
        );
        return BeanUtil.copyList(slotDspList, DspSlotNameRes.class);
    }
}
