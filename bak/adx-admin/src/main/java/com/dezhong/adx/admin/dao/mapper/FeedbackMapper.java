package com.dezhong.adx.admin.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dezhong.adx.admin.dao.entity.Feedback;
import org.apache.ibatis.annotations.Param;

/**
 * 数据宽表(Feedback)表数据库访问层
 *
 * @author cjf
 * @since 2024-05-08 20:39:50
 */
public interface FeedbackMapper extends BaseMapper<Feedback> {


    void deleteFeedbackDay(@Param("time") Integer time);
}

