package com.dezhong.adx.admin.service.impl.cubject;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.subject.AddSubjectReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectListReq;
import com.dezhong.adx.admin.controller.bean.req.subject.GetSubjectMatDataReq;
import com.dezhong.adx.admin.controller.bean.req.subject.UpSubjectReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetTimeReportRes;
import com.dezhong.adx.admin.controller.bean.res.subject.*;
import com.dezhong.adx.admin.dao.entity.SubjectInfo;
import com.dezhong.adx.admin.dao.mapper.ReportMatMapper;
import com.dezhong.adx.admin.dao.mapper.SubjectInfoMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.subject.SubjectInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.QueryFilterUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * (SubjectInfo)表服务实现类
 *
 * @author makejava
 * @since 2022-11-24 16:55:30
 */
@Service
public class SubjectInfoServiceImpl extends ServiceImpl<SubjectInfoMapper, SubjectInfo> implements SubjectInfoService {

    @Resource
    private SubjectInfoMapper subjectInfoMapper;
    @Resource
    private ReportMatMapper reportMatMapper;
    @Resource
    private TokenService tokenService;


    @Override
    public void updateChannelSubject(Integer subjectId) {
        subjectInfoMapper.channelSubjectUpdate(subjectId, tokenService.getAccountTypeId());
    }

    @Override
    public Boolean getChannelSubject() {
        Integer channelId = tokenService.getAccountTypeId();
        if (!channelId.equals(0)) {
            return CollectionUtil.isNotEmpty(subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("channel_subject", channelId)));
        }
        return true;
    }

    @Override
    public List<GetSubjectNameRes> getSubject(Integer subjectId) {
        if (Objects.nonNull(subjectId)) {
            return BeanUtil.copyList(Collections.singletonList(subjectInfoMapper.selectById(subjectId)), GetSubjectNameRes.class);
        } else {
            return BeanUtil.copyList(subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("subject_type", 1)), GetSubjectNameRes.class);
        }
    }

    @Override
    public List<GetSubjectNameRes> getSlotMasterName() {
        return BeanUtil.copyList(subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("subject_type", 2)), GetSubjectNameRes.class);
    }

    @Override
    public List<GetSubjectNameRes> getSlotChannelName() {
        return BeanUtil.copyList(subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("subject_type", 3)), GetSubjectNameRes.class);
    }

    @Override
    public List<GetSubjectNameRes> getInvoicingSubject() {
        return BeanUtil.copyList(subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("subject_type", 4)), GetSubjectNameRes.class);
    }

    @Override
    public Page<GetSubjectListRes> getSubjectList(GetSubjectListReq req) {
        Page<GetSubjectListRes> page = req.getPage(new Page<>(), "subject_id");
        if (!tokenService.getAccountTypeId().equals(0)) {
            return page.setRecords(subjectInfoMapper.getSubjectList(page, req, tokenService.getAccountTypeId()));
        }
        return page.setRecords(subjectInfoMapper.getSubjectList(page, req, null));
    }

    @Override
    public void downSubjectXlsx(GetSubjectListReq req, HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownSubjectListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            Page<DownSubjectListRes> page = req.getPage(new Page<>(), "subject_id");
            if (!tokenService.getAccountTypeId().equals(0)) {
                //写入数据
                writer.write(subjectInfoMapper.downSubjectXlsx(page, req, tokenService.getAccountTypeId()), sheet);
            } else {
                //写入数据
                writer.write(subjectInfoMapper.downSubjectXlsx(page, req, null), sheet);
            }

            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_DETAIL_CF_LIST, e);
        }
    }


    @Override
    public void addSubject(AddSubjectReq req) {
        SubjectInfo subjectInfo = BeanUtil.copyProperties(req, SubjectInfo.class);
        Integer channelId = tokenService.getAccountTypeId();
        if (!channelId.equals(0)) {
            subjectInfo.setSubjectType(3);
            subjectInfo.setChannelSubject(channelId);
        }
        subjectInfoMapper.insert(subjectInfo);

        if (!channelId.equals(0) && subjectInfoMapper.selectList(new QueryWrapper<SubjectInfo>().eq("channel_subject", channelId)).size() == 1) {
            subjectInfoMapper.channelSubjectUpdate(subjectInfo.getSubjectId(), channelId);
        }
    }

    @Override
    public void updateSubject(UpSubjectReq req) {
        SubjectInfo subjectInfo = BeanUtil.copyProperties(req, SubjectInfo.class);
        if (!tokenService.getAccountTypeId().equals(0)) {
            subjectInfo.setSubjectType(3);
            subjectInfo.setChannelSubject(tokenService.getAccountTypeId());
        }
        subjectInfoMapper.updateById(subjectInfo);
    }

    @Override
    public void deleteSubject(Integer subjectId) {
        subjectInfoMapper.deleteById(subjectId);
    }

    @Override
    public Page<GetSubjectMatDataRes> getSubjectMatData(GetSubjectMatDataReq req) {
        try {
            if (QueryFilterUtil.queryCrossYear(String.valueOf(req.getStartTime()), String.valueOf(req.getEndTime()))) {
                throw new ServiceException(SystemErrorEnum.GET_SUBJECTMAT_DATA);
            }
            Page<GetSubjectMatDataRes> page = req.getPage(new Page<>(), "stat.uniShowSmt");
            return page.setRecords(reportMatMapper.getSubjectMatData(page, req, QueryFilterUtil.queryThenYear(String.valueOf(req.getStartTime()), String.valueOf(req.getEndTime()))));
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_SUBJECTMAT_DATA, e);
        }
    }

    @Override
    public void downSubjectMatData(GetSubjectMatDataReq req, HttpServletResponse response) {
        try {
            if (QueryFilterUtil.queryCrossYear(String.valueOf(req.getStartTime()), String.valueOf(req.getEndTime()))) {
                throw new ServiceException(SystemErrorEnum.DOWN_SUBJECTMA_TDATA);
            }

            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownSubjectMatDataRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            Page<DownSubjectMatDataRes> page = req.getPage(new Page<>(), "stat.uniShowSmt");
            List<DownSubjectMatDataRes> subjectListRes = reportMatMapper.downSubjectMatData(page, req, QueryFilterUtil.queryThenYear(String.valueOf(req.getStartTime()), String.valueOf(req.getEndTime())));
            if (req.getShowType().equals(0)) {
                for (DownSubjectMatDataRes su : subjectListRes) {
                    su.setTimeHour("-");
                }
            }
            //写入数据
            writer.write(subjectListRes, sheet);
            writer.finish();       //关闭流
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_SUBJECTMA_TDATA, e);
        }
    }


}

