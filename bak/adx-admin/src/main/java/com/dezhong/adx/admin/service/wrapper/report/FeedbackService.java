package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.dao.entity.Feedback;

/**
 * 数据宽表(Feedback)表服务接口
 *
 * @author cjf
 * @since 2024-05-08 20:39:50
 */
public interface FeedbackService extends IService<Feedback> {

    void deleteFeedbackDay();
}

