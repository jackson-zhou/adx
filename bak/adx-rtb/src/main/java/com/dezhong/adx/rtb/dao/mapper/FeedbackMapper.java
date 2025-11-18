package com.dezhong.adx.rtb.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.rtb.bean.CpaLogData;
import com.dezhong.adx.rtb.dao.entity.Feedback;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 数据宽表(FeedbackReq)表数据库访问层
 *
 * @author cjf
 * @since 2024-05-08 20:39:50
 */
public interface FeedbackMapper extends BaseMapper<Feedback> {


    void addLogFeedback(@Param("list") List<CpaLogData> datas);

    void addLogFeedbackDay(@Param("list") List<CpaLogData> datas);

    void addReport(@Param("list") List<CpaLogData> datas);
}

