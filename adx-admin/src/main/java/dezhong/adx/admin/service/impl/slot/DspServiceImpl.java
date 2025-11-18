package com.dezhong.adx.admin.service.impl.slot;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.bean.DspSlotExcel;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.BudgetType;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import com.dezhong.adx.admin.dao.entity.UserDsp;
import com.dezhong.adx.admin.dao.mapper.BudgetTypeMapper;
import com.dezhong.adx.admin.dao.mapper.SlotDspMapper;
import com.dezhong.adx.admin.dao.mapper.SlotFlowMapper;
import com.dezhong.adx.admin.dao.mapper.UserDspMapper;
import com.dezhong.adx.admin.service.wrapper.slot.DspService;
import com.dezhong.adx.admin.support.R;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.DspSlotDataListener;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.StringUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.*;

/**
 * Created by Szl on 2021/10/9 16:10
 */
@Slf4j
@Service
public class DspServiceImpl implements DspService {
    @Resource
    private UserDspMapper userDspMapper;

    @Resource
    private BudgetTypeMapper budgetTypeMapper;

    @Resource
    private SlotDspMapper slotDspMapper;

    @Resource
    private SlotFlowMapper slotFlowMapper;

    @Resource
    private StringRedisTemplate redis;

    /**
     * 添加Dsp公司信息
     * @param addDspReq AddDspReq
     */
    @Override
    public R<Object> addDspInfo(AddDspReq addDspReq){
        log.info("添加DPS广告位信息 req:{}", JSON.toJSONString(addDspReq));

        //准备空集合  将重复添加的预算类型id收集到集合
//        List<Integer> listAdd = new ArrayList<>();
//        //集合去重
//        Set<Integer> set = new HashSet<>();

        UserDsp userDsp = BeanUtil.copyProperties(addDspReq , UserDsp.class);
//        StringBuilder budgetTypes = new StringBuilder();
//        if (addDspReq.getBudget() != null && !addDspReq.getBudget().equals("")){
//            List<BudgetType> list = budgetTypeMapper.selectList(null);
//            System.out.println(addDspReq.getBudget());
//
//            //切割字符串 不分中英文符号
//            String[] split = addDspReq.getBudget().split("[,，]");
//            for (String s : split) {
//                //判断是否切割到字符
//                if (s.length() > 0) {
//                    //指定属性值
//                    List<String> budgetName = list.stream().map(BudgetType::getBudgetName).collect(Collectors.toList());
//                    //指定属性值
//                    List<Integer> budgetId = list.stream().map(BudgetType::getBudgetId).collect(Collectors.toList());
//                    for (int j = 0; j < budgetName.size(); j++) {
//                        if (!budgetName.contains(s)) {
//                            BudgetType budgetType = BeanUtil.copyProperties(addDspReq, BudgetType.class);
//                            budgetType.setBudgetName(s);
//                            budgetTypeMapper.insert(budgetType);
//                            budgetTypes.append(budgetType.getBudgetId()).append(",");
//                            break;
//                        }else {
//                            listAdd.add(budgetId.get(j));
//                        }
//                    }
//                }
//            }
//        }
//        //去重
//        set.addAll(listAdd);
//        //遍历成字符串
//        for (Integer i : set){
//            budgetTypes.append(i).append(",");
//        }
//
//        userDsp.setBudget(budgetTypes.toString());
        userDspMapper.insert(userDsp);
        return R.ok();
    }

    /**
     * 查询Dsp列表
     * @param getDspInfoReq GetDspInfoReq
     * @return GetDspInfoRes
     */
    @Override
    public Page<GetDspInfoRes> getDspInfoList(GetDspInfoReq getDspInfoReq){
        //使用  page 插件进行分页
        Page<GetDspInfoRes> page = getDspInfoReq.getPage(new Page<>(), "dsp_id");
        //使用 getDspInfoResList 得到 userDspMapper.getDspInfoList 映射出来的数据集
        List<GetDspInfoRes> getDspInfoResList = userDspMapper.getDspInfoList(page , getDspInfoReq);

        Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
        for (BudgetType bt : budgetTypeMapper.selectList(null)){
            budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
        }

        //判断 getDspInfoResList 不等于 空
        if(getDspInfoResList != null){
            //开始遍历 getDspInfoResList
            for (GetDspInfoRes gdir : getDspInfoResList){
                //判断 getBudget 不等于空
                if (!"".equals(gdir.getBudget()) && gdir.getBudget() != null){
                    //定义集合
                    List<GetDspBudget> budgetNameList = new ArrayList<>();
                    //开始切割
                    String[] budget = gdir.getBudget().split("[,，]");
                    //开始遍历 并且查询
                    for (String budgetId : budget){
                        //判断 不为空
                        if(!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null){
                            //执行查询并且添加给 budgetNameList
                            budgetNameList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId) , GetDspBudget.class));
                        }
                    }
                    //设置集合
                    gdir.setBudgetNameIdList(budgetNameList);
                }
            }
        }
        //返回
        return page.setRecords(getDspInfoResList);
    }

    /**
     * 查询Dsp单条数据
     * @param DspId Integer
     * @return SingleDspRes
     */
    @Override
    public SingleDspRes getDspInfo(Integer DspId){
        return userDspMapper.getDspInfo(DspId);
    }

    /**
     * 修改Dsp数据
     * @param updateDspReq UpdateDspReq
     */
    @Override
    public R<Object> updateDspInfo(UpdateDspReq updateDspReq){
        log.info("更新DPS信息 req:{}", JSON.toJSONString(updateDspReq));
        UserDsp userDsp = BeanUtil.copyProperties(updateDspReq, UserDsp.class);
        userDspMapper.updateById(userDsp);
        return R.ok();
    }

    /**
     * 查询DSP广告ID管理列表
     * @param getDspSlotInfoReq GetDspSlotInfoReq
     * @return GetDspSlotInfoRes
     */
    @Override
    public Page<GetDspSlotInfoRes> getDspSlotList(GetDspSlotInfoReq getDspSlotInfoReq){
        if (!StringUtils.hasText(getDspSlotInfoReq.getAsc()) || !StringUtils.hasText(getDspSlotInfoReq.getDesc())){
            getDspSlotInfoReq.setAsc("isEnable");
        }
        Page<GetDspSlotInfoRes> page = getDspSlotInfoReq.getPage(new Page<>(), "isEnable");

        Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
        for (BudgetType bt : budgetTypeMapper.selectList(null)) {
            GetDspBudget getDspBudget = new GetDspBudget();
            getDspBudget.setBudgetId(bt.getBudgetId());
            getDspBudget.setBudgetName(bt.getBudgetName());
            budgetTypeMap.put(bt.getBudgetId().toString(),getDspBudget);
        }
        List<GetDspSlotInfoRes> dspSlotList = slotDspMapper.getDspSlotList(page, getDspSlotInfoReq);
        for (GetDspSlotInfoRes res : dspSlotList) {

            if (StringUtil.hasText(res.getBudget())){
                String[] budgetIds = res.getBudget().split("[,，]");
                List<GetDspBudget> budgets = new ArrayList<>();
                for (String budgetId : budgetIds) {
                    if (StringUtil.hasText(budgetId) && budgetTypeMap.get(budgetId) != null) {
                        GetDspBudget getDspBudget = budgetTypeMap.get(budgetId);
                        budgets.add(getDspBudget);
                    }
                }
                res.setBudgetNameIdList(budgets);
            }
            res.appTypeMap();
        }
        return page.setRecords(dspSlotList);
    }

    /**
     * 根据ID查询单个dsp广告信息
     * @param dspSlotId Integer
     * @return GetOneDspInfoRes
     */
    @Override
    public GetOneDspInfoRes getOneDspInfo(Integer dspSlotId){
        return slotDspMapper.getOneDspInfo(dspSlotId);
    }

    /**
     * 创建DSP广告位
     * @param addDspSlotInfoReq AddDspSlotInfoReq
     * @return addDspSlotInfo
     */
    @Override
    public R<Object> addDspSlotInfo(AddDspSlotInfoReq addDspSlotInfoReq){
        log.info("创建DPS广告位信息 req:{}", JSON.toJSONString(addDspSlotInfoReq));
        SlotDsp slotDsp = BeanUtil.copyProperties(addDspSlotInfoReq , SlotDsp.class);
        slotDsp.setIsEnable(0); //DSP状态默认开启
        slotDspMapper.insert(slotDsp);
        return R.ok();

    }

    /**
     * 修改DSP广告位
     * @param updateDspSlotInfoReq UpdateDspSlotInfoReq
     * @return Object
     */
    @Override
    public R<Object> updateDspSlotInfo(UpdateDspSlotInfoReq updateDspSlotInfoReq){
        log.info("更新DPS广告位信息 req:{}", JSON.toJSONString(updateDspSlotInfoReq));
        SlotDsp slotDsp = BeanUtil.copyProperties(updateDspSlotInfoReq , SlotDsp.class);
        slotDspMapper.updateById(slotDsp);
        redis.convertAndSend(RedisConstants.DATA_UPDATE, updateDspSlotInfoReq.getDspSlotId().toString());
        return R.ok();
    }

    /**
     * 删除多个或单个 以匹配媒体
     */
    @Override
    public void deleteDspFlowInfo( DeleteFlowsReq deleteFlowsReq){
        String[] slotIds = deleteFlowsReq.getSlotId().split("[,，]");
        String[] dspSlotIds = deleteFlowsReq.getDspSlotId().split("[,，]");
        Map<String , Object> map = new HashMap<>();
        for (String slotId : slotIds){
            for (String dspSlotId : dspSlotIds){
                map.put("slot_id",slotId);
                map.put("dsp_slot_id",dspSlotId);
                slotFlowMapper.deleteByMap(map);
            }
        }
    }

    /**
     * 修改DSP广告位 状态
     * @param reviseDspState void
     */
    @Override
    public void reviseDspState(ReviseDspState reviseDspState) {
        SlotDsp slotDsp = SlotDsp.builder()
                .dspSlotId(reviseDspState.getDspSlotId())
                .isEnable(reviseDspState.getIsEnable())
                .build();
        slotDspMapper.updateById(slotDsp);
        redis.convertAndSend(RedisConstants.DATA_UPDATE, reviseDspState.getDspSlotId().toString());
    }

    @Override
    public void importDspSlot(MultipartFile file) {
        DspSlotDataListener dspSlotDataListener = new DspSlotDataListener();
        try {
            EasyExcel.read(file.getInputStream(), DspSlotExcel.class, dspSlotDataListener).sheet().doRead();
        } catch (ServiceException e) {
            throw new ServiceException(SystemErrorEnum.DATA_IMPORT,e.getMessage(), e);
        } catch (Exception e) {  // 导入失败。
            log.error("importDspSlot error:{}", e.getMessage(), e);
            throw new ServiceException(SystemErrorEnum.DATA_IMPORT,dspSlotDataListener.message.toString(), e);
        }
    }

    @Override
    public void downBatchTemplate(HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DspSlotExcel.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<DspSlotExcel> list = new ArrayList<>();
            // 示例数据
            DspSlotExcel dspSlotExcel = new DspSlotExcel();
            dspSlotExcel.setDspId(2001);
            dspSlotExcel.setBillingType("CPM");
            dspSlotExcel.setDspSlotCode("db9fe296");
            dspSlotExcel.setDspSlotName("直播吧-信息流安卓OPPO");
            dspSlotExcel.setSlotType("横幅");
            dspSlotExcel.setSettlementType("固价");
            dspSlotExcel.setCpmPrice("10");
            dspSlotExcel.setDspSlotExt("xxxxx");

            list.add(dspSlotExcel);
            //写入数据
            writer.write(list, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_BATCH_TEMPLATE, e);
        }
    }

    @Override
    public List<String> getDspSlotTagList(GetTagReq req) {
        List<String> tags = slotDspMapper.selectDspSlotTagList(req);
        return tags;
    }

}
