package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.bean.MacroReplacementWarning;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCoordDefineListRes;
import com.dezhong.adx.admin.dao.entity.WebCoordDefine;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author makejava
 * @since 2022-06-01 16:37:27
 */
public interface WebCoordDefineMapper extends BaseMapper<WebCoordDefine> {
    /**
     * 分页条件查询坐标宏列表
     * @param page
     * @param req
     * @return
     */
    List<GetCoordDefineListRes> listPage(Page<GetCoordDefineListRes> page, @Param("req") GetCoordDefineListReq req);

    /**
     * 获取按照小时合并的数据
     * @param groupTime
     * @param mark
     * @return
     */
    List<WebCoordDefine> groupByHour(@Param("groupTime") String groupTime, @Param("mark")int mark);

    /**
     * 获取
     * @param page
     * @param req
     * @return
     */
    List<GetCoordDefineListRes> downList(Page<GetCoordDefineListRes> page, DownCoordDefineListReq req);

    List<GetClkCoordRes.ClkData> getClkCoord(@Param("req") GetClkCoordReq req);

    List<GetClkCoordCSVRes> getClkCoordCsv(@Param("req")GetClkCoordReq req);

    /**
     * 查询异常次数预警运营
     * @param startTime 开始日期
     * @param endTime 结束日期
     * @return data
     */
    List<MacroReplacementWarning> macroReplacementWarning(@Param("startTime")String startTime, @Param("endTime")String endTime);
}

