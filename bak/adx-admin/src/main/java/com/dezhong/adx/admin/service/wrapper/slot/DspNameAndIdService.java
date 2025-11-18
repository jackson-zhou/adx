package com.dezhong.adx.admin.service.wrapper.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetDspNameAndId;
import com.dezhong.adx.admin.controller.bean.res.slot.SingleDspRes;

import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/9 20:23
 */
public interface DspNameAndIdService {
    /**
     * 获取 dsp的名称与编号
     * @return SingleDspRes
     */
    List<GetDspNameAndId> getDspInfo();
}
