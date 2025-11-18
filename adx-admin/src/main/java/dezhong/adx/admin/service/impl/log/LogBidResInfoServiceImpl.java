package com.dezhong.adx.admin.service.impl.log;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.DatePatternExpand;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.log.DownLogBidResReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetDspDataProReq;
import com.dezhong.adx.admin.controller.bean.req.log.GetLogBidResReq;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.log.*;
import com.dezhong.adx.admin.dao.entity.LogBidResInfo;
import com.dezhong.adx.admin.dao.mapper.LogBidResInfoMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidResInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.FastImageInfo;
import com.dezhong.adx.admin.util.ServletUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * (LogBidResInfo)表服务实现类
 *
 * @author Szl
 * @since 2022-03-30 09:51:58
 */
@Service
public class LogBidResInfoServiceImpl extends ServiceImpl<LogBidResInfoMapper, LogBidResInfo> implements LogBidResInfoService {

    @Resource
    private LogBidResInfoMapper logBidResInfoMapper;
    @Resource
    private TokenService tokenService;

    @Override
    public Page<GetLogResBidRes> getLogBidResList(GetLogBidResReq req) {
        if (ObjectUtil.isEmpty(req.getHoursOrDays())){
            return null;
        }

        LoginRes loginUser = tokenService.getAuthUser(ServletUtil.getRequest());
        if (req.getHoursOrDays() == 1) {
            req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
        }
        Page<GetLogResBidRes> page = req.getPage(new Page<>(), "temp.timeHour");
        return page.setRecords(logBidResInfoMapper.getLogBidResList(page, req,loginUser.getUser().getAccountId()));
    }

    @Override
    public Page<GetDataViewRes> getDataViewList(GetLogBidResReq req) {
        if (req.getHoursOrDays() == 1) {
            req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
        }
        Page<GetDataViewRes> page = req.getPage(new Page<>(), "temp.timeHour");
        List<GetDataViewRes> list = logBidResInfoMapper.getDataViewList(page, req);
        // 处理查询结果数据变为展示需要的。
        for (GetDataViewRes res : list) {
            String resBody = res.getResBody();
            GetDataViewRes temp = JSONObject.parseObject(resBody, GetDataViewRes.class);
            if (temp == null) {
                continue;
            }
            res.setCreative(temp.getCreative());
            res.setResBody(null);
        }
        return page.setRecords(list);
    }

    @Override
    public void downLogBidResList(HttpServletResponse response, DownLogBidResReq req) {
        try {

            if (ObjectUtil.isEmpty(req.getHoursOrDays())){
                return;
            }

            if (req.getHoursOrDays() == 1) {
                req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
                req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            }

            Page<DownLogResBidRes> page = req.getPage(new Page<>(), "temp.timeHour");
            EasyExcel.write(response.getOutputStream(), DownLogResBidRes.class).sheet("模板").doWrite(logBidResInfoMapper.downLogBidResList(page,req));
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.GET_LOGBID_RES_LIST, e);
        }
    }

    @Override
    public void addLogBidResInfo(List<LogBidResInfo> datas) {
        saveBatch(datas);
    }



    /**
     * 删除七天前的数据
     */
    @Override
    public void deleteLogBidResInfo() {
        try {
            String time = LocalDateTimeUtil.offset(LocalDateTime.now(), -7, ChronoUnit.DAYS)
                    .format(DateTimeFormatter.ofPattern(DatePatternExpand.PURE_DATETIME_HOUR_DD));
            logBidResInfoMapper.delete(new QueryWrapper<LogBidResInfo>().le("time_hour",Integer.parseInt(time+"00")));
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DELETE_LOG_BID_RES_INFO, e);
        }
    }

    @Override
    public void downViewList(HttpServletResponse response, GetLogBidResReq req) {
        try {
            if (req.getHoursOrDays() == 1) {
                req.setStartTime(Integer.parseInt(req.getStartTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
                req.setEndTime(Integer.parseInt(req.getEndTime().toString().substring(0, req.getEndTime().toString().length() - 2)));
            }
            Page<GetDataViewRes> page = req.getPage(new Page<>(), "temp.timeHour");
            List<GetDataViewRes> list = logBidResInfoMapper.getDataViewList(page, req);


            List<DownViewRes> result = new ArrayList<>();
            // 处理查询结果数据变为展示需要的。
            for (GetDataViewRes res : list) {
                String resBody = res.getResBody();
                GetDataViewRes temp = JSONObject.parseObject(resBody, GetDataViewRes.class);
                GetDataViewRes.Idea creative = temp.getCreative();
                DownViewRes downViewRes = BeanUtil.copyProperties(creative, DownViewRes.class);
                downViewRes.setUrl(creative.getImgUrl().get(0));

                URL url = new URL(downViewRes.getUrl());
                FastImageInfo fastImageInfo = new FastImageInfo(url.openStream());
                String size =fastImageInfo.getWidth()+ "*" + fastImageInfo.getHeight();
                downViewRes.setSize(size);
                downViewRes.setImg(url);
                downViewRes.setChannelName(res.getChannelName());
                downViewRes.setSlotName(res.getSlotName());
                downViewRes.setDspName(res.getDspName());
                downViewRes.setDspSlotName(res.getDspSlotName());
                result.add(downViewRes);
            }
            EasyExcel.write(response.getOutputStream(), DownViewRes.class).sheet("模板").doWrite(result);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ServiceException(SystemErrorEnum.GET_LOGBID_REQ_LIST, e);
        }

    }

    @Override
    public List<GetDspDataProRes> getDspDataPro(GetDspDataProReq req) {
        if (req.getProType().equals(1)){
            return logBidResInfoMapper.getDspDataTitlePro(req);
        }else if (req.getProType().equals(2)){
            return logBidResInfoMapper.getDspDataDomainNamePro(req);
        }
        return logBidResInfoMapper.getDspDataPricePro(req);
    }

    @Override
    public void downDspDataPro(HttpServletResponse response, GetDspDataProReq req) {
        try{
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(DownDspDataProRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<GetDspDataProRes> dspDataProRes = new ArrayList<>();
            if (req.getProType().equals(1)){
                dspDataProRes.addAll(logBidResInfoMapper.getDspDataTitlePro(req));
            }else if (req.getProType().equals(2)){
                dspDataProRes.addAll(logBidResInfoMapper.getDspDataDomainNamePro(req));
            }else {
                dspDataProRes.addAll(logBidResInfoMapper.getDspDataPricePro(req));
            }

            //写入数据
            writer.write(dspDataProRes,sheet);
            writer.finish();       //关闭流
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_CF_LIST, e);
        }
    }
}

