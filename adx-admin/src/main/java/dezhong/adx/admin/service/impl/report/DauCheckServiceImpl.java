package com.dezhong.adx.admin.service.impl.report;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.service.wrapper.report.DauCheckService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;

/**
 * @author by wenfang.shen on 2022/12/23
 */
@Slf4j
@Service
public class DauCheckServiceImpl implements DauCheckService {

    /**
     * 计算开始时间到结束时间范围列表
     */
    @Override
    public LinkedList<String> dateTimeRange(String startTime, String endTime) {
        String minTimeKey = startTime;
        String format = DatePatternExpand.PURE_DATETIME_HOUR_DD;
        LocalDateTime min = LocalDateTimeUtil.parse(startTime, format);
        LocalDateTime max = LocalDateTimeUtil.parse(endTime, format);

        LinkedList<String> dataList = new LinkedList<>();
        dataList.add(startTime);
        while (LocalDateTimeUtil.between(min, max, ChronoUnit.DAYS) > 0L) {
            min = LocalDateTimeUtil.parse(minTimeKey, format);
            minTimeKey = LocalDateTimeUtil.offset(min, +1, ChronoUnit.DAYS).format(DateTimeFormatter.ofPattern(format));
            dataList.add(minTimeKey);
        }

        return dataList;
    }
}
