package com.dezhong.adx.admin.service.wrapper.account;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.res.account.GetDspNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.DspSlotNameRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDpsSlotNameRes;
import com.dezhong.adx.admin.dao.entity.UserDsp;
import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;

import java.util.List;

/**
 * (UserDsp)表服务接口
 *
 * @author cjf
 * @since 2021-04-19 11:55:05
 */
public interface UserDspService extends IService<UserDsp> {

    /**
     * dsp 名称列表
     * @param dspType 类别
     * @return DspNameRes
     */
    List<DspNameRes> getDspName(Integer dspType);


    /**
     * dsp 名称列表广告流量配置
     * @param dspType 类别
     * @return DspNameRes
     */
    List<DspNameRes> getDspNameSlotFlow(Integer dspType);

    /**
     * dsp 无条件名称列表
     * @return
     */
    List<GetDspNameRes> getGetDspName();

    /**
     * 根据编号获取dspSlotName 获取DSP广告位信息名称
     * @return
     */
    GetDpsSlotNameRes getDspSlotName(Integer dspId);

    /**
     * 无条件获取dspSlotName 获取DSP广告位信息名称
     * @return
     */
    List<DspSlotNameRes> getDspSlotName();
}
