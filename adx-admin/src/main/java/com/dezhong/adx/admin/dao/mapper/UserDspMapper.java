package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.GetDspInfoReq;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SingleDspRes;
import com.dezhong.adx.admin.dao.entity.UserDsp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * (UserDsp)表数据库访问层
 *
 * @author cjf
 * @since 2021-04-19 11:55:05
 */
public interface UserDspMapper extends BaseMapper<UserDsp> {
    /**
     * 获取dsp列表
     * @param page
     * @param getDspInfoReq
     * @return
     */
    List<GetDspInfoRes> getDspInfoList(Page<GetDspInfoRes> page, @Param("req") GetDspInfoReq getDspInfoReq);

    /**
     * 获取单个dsp列表
     * @param DspId
     * @return
     */
    SingleDspRes getDspInfo(Integer DspId);

    /**
     * 获取DSPId集合
     * @return
     */
    List<Integer> selectIdList();
}
