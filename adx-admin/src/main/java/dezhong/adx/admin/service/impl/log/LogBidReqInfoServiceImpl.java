package com.dezhong.adx.admin.service.impl.log;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidReqReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.log.DownLogBidRes;
import com.dezhong.adx.admin.controller.bean.res.log.GetLogBidRes;
import com.dezhong.adx.admin.dao.entity.LogBidReqInfo;
import com.dezhong.adx.admin.dao.mapper.LogBidReqInfoMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidReqInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * (LogBidReqInfo)表服务实现类
 *
 * @author Szl
 * @since 2022-02-22 16:06:45
 */
@Service
public class LogBidReqInfoServiceImpl extends ServiceImpl<LogBidReqInfoMapper, LogBidReqInfo> implements LogBidReqInfoService {

    @Resource
    private LogBidReqInfoMapper logBidReqInfoMapper;
    @Resource
    private TokenService tokenService;

    @Override
    public Page<GetLogBidRes> getLogBidReqList(GetLogBidReqReq req) {
        LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
        if (req.getHoursOrDays() == 1) {
            req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
        }
        Page<GetLogBidRes> page = req.getPage(new Page<>(), "temp.timeHour");
        return page.setRecords(logBidReqInfoMapper.getLogBidReqList(page, req,loginUser.getUser().getAccountId()));
    }

    @Override
    @Transactional
    public void addLogBidReqInfo(List<LogBidReqInfo> datas) {
        saveBatch(datas);
    }

    @Override
    public void downLogBidReqList(HttpServletResponse response, DownLogBidReqReq req) {
        try {
            if (req.getHoursOrDays() == 1) {
                req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
                req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            }
            Page<DownLogBidRes> page = req.getPage(new Page<>(), "temp.timeHour");
            EasyExcel.write(response.getOutputStream(), DownLogBidRes.class).sheet("模板").doWrite(logBidReqInfoMapper.downLogBidReqList(page,req));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_LOGBID_REQ_LIST, e);
        }
    }

    /**
     * 删除七天前的数据
     */
    @Override
    public void deleteLogBidReqInfo() {
        try {
            String time = LocalDateTimeUtil.offset(LocalDateTime.now(), -7, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD));
            logBidReqInfoMapper.delete(new QueryWrapper<LogBidReqInfo>().le("time_hour",Integer.parseInt(time+"00")));
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DELETE_LOG_BID_REQ_INFO, e);
        }
    }
}

