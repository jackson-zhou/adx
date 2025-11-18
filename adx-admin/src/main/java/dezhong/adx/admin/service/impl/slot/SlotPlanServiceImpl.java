package com.dezhong.adx.admin.service.impl.slot;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.BrandModel;
import com.dezhong.adx.admin.dao.entity.SlotPlan;
import com.dezhong.adx.admin.dao.entity.SlotTemplate;
import com.dezhong.adx.admin.dao.mapper.BrandModelMapper;
import com.dezhong.adx.admin.dao.mapper.SlotPlanMapper;
import com.dezhong.adx.admin.dao.mapper.SlotTemplateMapper;
import com.dezhong.adx.admin.service.wrapper.slot.SlotPlanService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 广告计划表(SlotPlan)表服务实现类
 *
 * @author Szl
 * @since 2021-10-28 19:27:24
 */
@Service
public class SlotPlanServiceImpl extends ServiceImpl<SlotPlanMapper, SlotPlan> implements SlotPlanService {
    @Resource
    private SlotPlanMapper slotPlanMapper;

    @Resource
    private BrandModelMapper brandModelMapper;

    /**
     * 创建广告计划
     * @param req AddSlotPlanReq
     */
    @Override
    public void addSlotPlan(AddSlotPlanReq req){
        try {
            Date date = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

            SlotPlan slotPlan = BeanUtil.copyProperties(req , SlotPlan.class);    //使用 BeanUtil的copyProperties方法，转型映射
            slotPlan.setCreationTime(Integer.parseInt(formatter.format(date)));
            slotPlanMapper.insert(slotPlan);    //执行添加
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.ADD_SLOT_PLAN,e);    //捕获异常
        }
    }

    /**
     * 获取广告计划列表
     * @param req GetSlotPlanListReq
     * @return GetSlotPlanListRes
     */
    @Override
    public Page<GetSlotPlanListRes> getSlotPlanList(GetSlotPlanListReq req){
        try {
            Page<GetSlotPlanListRes> page = req.getPage(new Page<>() , "plan_id");  //创建分页插件 提供分页参数，及请求参数
            return page.setRecords(slotPlanMapper.getSlotPlanList(page , req));     //使用 setRecords 方法转型，并且查询SlotPlan列表，提供 page 及 req 请求参数
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_SLOT_PLAN_LIST,e);    //捕获异常
        }
    }

    /**
     * 获取单条 广告计划
     * @param req GetOneSlotPlanReq
     * @return GetOneSlotPlanRes
     */
    @Override
    public GetOneSlotPlanRes getOneSlotPlan(GetOneSlotPlanReq req){
        try {
            //查询完后 数据 映射给 GetOneSlotPlanRes 实体
            GetOneSlotPlanRes gospr = slotPlanMapper.getOneSlotPlan(req);
            //得到数据中 多个设备编号 以逗号进行 切割循环查询
            String[] modeIds = gospr.getModelIds().split("[,，]");
            //定义一个 ModelRes 集合 来 存储  设备的  编号和名称
            List<ModelRes> modelResList = new ArrayList<>();
            //执行遍历循环
            for (String id : modeIds){
                //遍历出来的结果不为空的情况下再执行查询
                if(id != null && !"".equals(id)){
                    //根据遍历出来的编号进行查询
                    BrandModel brandModel = brandModelMapper.selectById(id);
                    //先判断查询出来的数据是否未 null
                    if (brandModel != null){
                        //利用 BeanUtil.copyProperties 转型 映射 之后 添加给 modelResList 集合实体
                        modelResList.add(BeanUtil.copyProperties(brandModel , ModelRes.class));
                    }
                }
            }
            //遍历执行完成后 将结果集合 集体 添加到  GetOneSlotPlanRes 的 ModelResList 总结果集中
            gospr.setModelResList(modelResList);
            //返回结果集
            return gospr;
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.GET_ONE_SLOT_PLAN,e);
        }
    }

    /**
     * 下载广告计划列表
     * @param req DownSlotPlanListReq
     * @param response downSlotPlanList
     */
    @Override
    public void downSlotPlanList(DownSlotPlanListReq req, HttpServletResponse response){
        try{
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0,"sheet").head(DownSlotPlanListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy()) //设置样式
                    .build();
            writer.write(slotPlanMapper.downSlotPlanList(req),sheet);   //打开流
            writer.finish();    //关闭流
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.DOWN_SLOT_PLAN_LIST, e); //捕获异常
        }
    }

    /**
     * 根据编号修改广告计划
     * @param req UpdateSlotPlanReq
     */
    @Override
    public void updateOneSlotPlan(UpdateSlotPlanReq req){
        try{
            SlotPlan slotPlan = BeanUtil.copyProperties(req , SlotPlan.class);  //使用 BeanUtil的copyProperties方法，转型映射
            slotPlanMapper.updateById(slotPlan);       //根据编号执行修改
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.UPDATE_ONE_SLOT_PLAN, e);     //捕获异常
        }
    }

    /**
     * 获取广告计划名称与编号
     */
    @Override
    public List<GetPlanNameIdRes> getPlanNameId(){
        try{
            return BeanUtil.copyList(slotPlanMapper.selectList(null) , GetPlanNameIdRes.class);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_PLAN_NAME_ID, e);     //捕获异常
        }
    }

    /**
     * 修改广告计划状态 状态（0-暂停 1-开启 2-删除）
     * @param req UpdatePlanStateReq
     */
    @Override
    public void updatePlanState(UpdatePlanStateReq req) {
        try{
            // 使用 BeanUtil.copyProperties 将 req 的请求对象参数 映射给 SlotPlan 实体对象
            SlotPlan slotPlan = BeanUtil.copyProperties(req , SlotPlan.class);
            // 执行 修改  根据SlotPlan实体对象的主键去修改
            slotPlanMapper.updateById(slotPlan);
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.UPDATE_PLAN_STATE, e);
        }
    }
}

