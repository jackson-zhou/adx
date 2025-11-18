package com.dezhong.adx.admin.service.impl.slot;

import com.dezhong.adx.admin.controller.bean.res.slot.GetDspNameAndId;
import com.dezhong.adx.admin.dao.mapper.UserDspMapper;
import com.dezhong.adx.admin.service.wrapper.slot.DspNameAndIdService;
import com.dezhong.adx.admin.util.BeanUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @author Created by Szl on
 * @date 2021/11/9 20:26
 */
@Service
public class DspNameAndIdImpl implements DspNameAndIdService {

    @Resource
    UserDspMapper userDspMapper;

    /**
     * 获取 dsp的名称与编号
     * @return SingleDspRes
     */
    @Override
    public List<GetDspNameAndId> getDspInfo() {
        return BeanUtil.copyList(userDspMapper.selectList(null) , GetDspNameAndId.class);
    }
}
