package com.dezhong.adx.admin.service.impl.report;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.dao.entity.Feedback;
import com.dezhong.adx.admin.dao.mapper.FeedbackMapper;
import com.dezhong.adx.admin.service.wrapper.report.FeedbackService;
import com.dezhong.adx.admin.util.DateUtil;
import org.springframework.stereotype.Service;

/**
 * 数据宽表(Feedback)表服务实现类
 *
 * @author cjf
 * @since 2024-05-08 20:39:50
 */
@Service
public class FeedbackServiceImpl extends ServiceImpl<FeedbackMapper, Feedback> implements FeedbackService {

    @Override
    public void deleteFeedbackDay() {
        String yesterday = DateUtil.yesterday().toString(DatePatternExpand.NORM_DATE_PATTERN);
        for (int i = 0; i < 24; i++) {
            String time = DateUtil.offsetHour(DateUtil.parseDate(yesterday), i)
                    .toString(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN);
            getBaseMapper().deleteFeedbackDay(Integer.valueOf(time));
        }
    }

}

