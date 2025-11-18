package com.dezhong.adx.admin.service.impl.log;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.dao.mapper.LogBidMapper;
import com.dezhong.adx.admin.dao.entity.LogBid;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidService;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * RTB 数据宽表(LogBid)表服务实现类
 *
 * @author Szl
 * @since 2022-02-14 18:43:51
 */
@Service
public class LogBidServiceImpl extends ServiceImpl<LogBidMapper, LogBid> implements LogBidService {

    @Resource
    private LogBidMapper logBidMapper;

    @Override
    public void deleteLogBidInfo() {
        Integer timeHour = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), -145, ChronoUnit.DAYS)
                .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN)));
        QueryWrapper<LogBid> qw = new QueryWrapper<>();
        qw.le("time_hour_res", timeHour);
        logBidMapper.delete(qw);
    }

    @Override
    public void deleteLogBidData() {
        int i = 0;
//        2021112711
        while (true){
            int timeHour = Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.of(2022,4, 4, 0,0), i++, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN)));
            System.out.println(timeHour);
            if (timeHour == Integer.parseInt(LocalDateTimeUtil.offset(LocalDateTime.now(), 0, ChronoUnit.HOURS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_PATTERN)))){
                return;
            }
            while (true){
                if (logBidMapper.deleteLogBidReqSmtData(timeHour) <= 0){
                    break;
                }
//                if (logBidMapper.deleteLogBidResSmtData(timeHour) <= 0 && logBidMapper.deleteLogBidReqDurationData(timeHour) <= 0){
//                    break;
//                }
//                if ( <= 0){
//                    break;
//                }
//                if ( <= 0){
//                    break;
//                }
            }
        }

    }

    @Override
    public void updateTable(String newTableName){
        // 更新老表名
        logBidMapper.updateTableName(newTableName);
        // 创建新表
        logBidMapper.createTable(newTableName);
    }
}

