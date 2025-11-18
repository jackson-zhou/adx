package com.dezhong.adx.admin.service.impl.slot;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.ChannelAdSlotCreation;
import com.dezhong.adx.admin.bean.ChannelSlotExcel;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.report.ImportFielReq;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.*;
import com.dezhong.adx.admin.dao.mapper.*;
import com.dezhong.adx.admin.service.helper.WebsiteMessageService;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.account.UserChannelService;
import com.dezhong.adx.admin.service.wrapper.account.UserDspService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotDspService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotInfoService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.support.listener.ChannelAdSlotCreationListener;
import com.dezhong.adx.admin.support.listener.ChannelSlotDataListener;
import com.dezhong.adx.admin.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.dezhong.adx.admin.constant.RedisConstants.*;

/**
 * 广告位信息(SlotInfo)表服务实现类
 *
 * @author cjf
 * @since 2021-04-19 11:55:10
 */
@Slf4j
@Service
public class SlotInfoServiceImpl extends ServiceImpl<SlotInfoMapper, SlotInfo> implements SlotInfoService {

    @Resource
    private SlotInfoMapper mapper;

    @Resource
    private BudgetTypeMapper budgetTypeMapper;

    @Resource
    private TokenService tokenService;

    @Resource
    private StringRedisTemplate redis;

    @Resource
    private UserChannelService userChannelService;

    @Resource
    private WebsiteMessageService websiteMessageService;

    @Resource
    private SlotDspService slotDspService;

    @Resource
    private UserDspService userDspService;

    @Resource
    private SlotFlowMapper slotFlowMapper;

    @Resource
    private SlotDspMapper slotDspMapper;

    @Resource
    private UserDspMapper userDspMapper;

    @Override
    public void headerEarlyWarning() {
        try {
            String textTitle = "<div>\n" +
                    "    <includetail>\n" +
                    "        <div style=\"text-align: center;\">\n" +
                    "            <font size=\"5\"><b><font color=\"#ff0000\">\n" +
                    "                </font><i><font color=\"#ff0000\">\n" +
                    "                    \n" +
                    "                        携带 header 广告位预警\n" +
                    "                    </font>\n" +
                    "                </i>\n" +
                    "            </b>\n" +
                    "        </font></div>\n" +
                    "        <br>\n" +
                    "        <table border=\"1\" cellpadding=\"10\" cellspacing=\"0\" align=\"center\" style=\"text-align: center;\">\n" +
                    "            <tbody>\n" +
                    "                <tr>\n" +
                    "                    <th>\n" +
                    "                        渠道编号\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        渠道名称\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        渠道广告编号\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        渠道广告名称\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        已配置预算\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        headerJSON\n" +
                    "                    </th>\n" +
                    "                    <th>\n" +
                    "                        停放预算广告id：\n" +
                    "                    </th>\n" +
                    "                </tr>";

            String text = "";
            Cursor<Map.Entry<Object, Object>> cursor = redis.opsForHash().scan(SLOT_HEADER_DATE, ScanOptions.NONE);

            Map<String, SlotInfo> slotInfoMap = new HashMap<>();
            for (SlotInfo slotInfo : mapper.selectList(null)) {
                slotInfoMap.put(slotInfo.getSlotId().toString(), slotInfo);
            }
            Map<String, UserChannel> channelMap = new HashMap<>();
            for (UserChannel userChannel : userChannelService.list()) {
                channelMap.put(userChannel.getChannelId().toString(), userChannel);
            }
            Map<String, UserDsp> dspMap = new HashMap<>();
            for (UserDsp userDsp : userDspService.list()) {
                dspMap.put(userDsp.getDspId().toString(), userDsp);
            }
            String configureFileName = ApplicationUtil.getPropertie("spring.profiles.active", String.class);

            while (cursor.hasNext()) {
                String parkingInfo = "";
                Map.Entry<Object, Object> entry = cursor.next();
                if (redis.opsForHash().putIfAbsent(SLOT_HEADER_REPEAT, entry.getKey(), entry.getValue())) {

                    Cursor<Map.Entry<Object, Object>> kvs = redis.opsForHash().scan(PAUSE_PACKAGE_NAMES, ScanOptions.NONE);

                    while (kvs.hasNext()) {
                        Map.Entry<Object, Object> kv = kvs.next();
                        JSONObject json = JSON.parseObject(entry.getValue().toString().contains("落地页请求头携带包名") ?
                                entry.getValue().toString().split("落地页请求头携带包名")[1] : entry.getValue().toString());
                        String keyword = "";
                        if (ObjectUtil.isNotEmpty(json.get("user-agent"))) {
                            keyword += json.get("user-agent").toString();
                        }
                        if (ObjectUtil.isNotEmpty(json.get("x-requested-with"))) {
                            keyword += json.get("x-requested-with").toString();
                        }
                        if (keyword.contains(kv.getKey().toString())) {
                            if (!"ALL".equals(kv.getValue().toString()) && StringUtils.hasText(kv.getValue().toString())) {
                                for (String dspId : kv.getValue().toString().split("[,，]")) {
                                    List<SlotDsp> slotDsps = slotDspService.getBaseMapper().selectList(new QueryWrapper<SlotDsp>().eq("dsp_id", dspId));
                                    slotFlowMapper.updateFlowStopStatus(slotDsps.stream().map(SlotDsp::getDspSlotId).collect(Collectors.toList()).toString().replace("[", "").replace("]", ""), entry.getKey().toString());
                                    redis.convertAndSend(RedisConstants.DATA_UPDATE, "携带包名停放刷新！");
                                    parkingInfo += "预算名称：" + dspMap.get(dspId).getDspName() + "_" + dspId + " 的广告已经被停放  ";
                                }
                            } else if ("ALL".equals(kv.getValue().toString())) {
                                slotFlowMapper.updateFlowStopStatus(null, entry.getKey().toString());
                                redis.convertAndSend(RedisConstants.DATA_UPDATE, "携带包名停放刷新！");
                                parkingInfo += " 配置对应：" + entry.getKey().toString() + "的DSP广告已经被停放  ";
                            }
                        }
                    }
                    text += "                <tr>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            slotInfoMap.get(entry.getKey().toString()).getChannelId() +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            channelMap.get(slotInfoMap.get(entry.getKey().toString()).getChannelId().toString()).getChannelName() +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            slotInfoMap.get(entry.getKey().toString()).getSlotId() +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            slotInfoMap.get(entry.getKey().toString()).getSlotName() +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            dspIdAdapter(slotInfoMap.get(entry.getKey().toString()).getSlotId()) +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            entry.getValue() +
                            "                    </td>\n" +
                            "                    <td style=\"text-align: center;\">\n" +
                            parkingInfo +
                            "                    </td>\n" +
                            "                </tr>";

                }
            }


            if (StringUtils.hasText(text)) {
                websiteMessageService.sendEmail(textTitle + text + "</tbody></table></includetail></div>", 4);
                log.info("header头预警成功！");
            }
            log.info("configureFileName:{}，配置文件", configureFileName);

            //更新一下两个键的有效值
            redis.expire(SLOT_HEADER_DATE, MorningTimerUtil.getZeroPointS(), TimeUnit.SECONDS);
            redis.expire(SLOT_HEADER_REPEAT, MorningTimerUtil.getZeroPointS(), TimeUnit.SECONDS);
        } catch (Exception e) {
            log.info("header头预警失败！");
            throw new ServiceException(SystemErrorEnum.HEADER_EARLY_WARNING, e);
        }
    }

    public String dspIdAdapter(Integer slotId) {
        Set<Integer> dspIds = new HashSet<>();
        String dspName = null;
        List<SlotFlow> slotFlows = slotFlowMapper.selectList(new QueryWrapper<SlotFlow>().eq("slot_id", slotId));
        if (CollectionUtil.isNotEmpty(slotFlows)) {
            slotFlows.forEach(slotFlow -> {
                dspIds.add(slotDspMapper.selectOne(new QueryWrapper<SlotDsp>().eq("dsp_slot_id", slotFlow.getDspSlotId())).getDspId());
            });
        }
        if (CollectionUtil.isNotEmpty(dspIds)) {
            for (Integer dspId : dspIds) {
                dspName += userDspMapper.selectOne(new QueryWrapper<UserDsp>().eq("dsp_id", dspId)).getDspName();
            }
        }
        return dspName;
    }

    @Override
    public List<SlotNameRes> getChannelSlotName(GetChannelSlotNameReq req) {
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (1 == loginRes.getUser().getAccountType()) {
            req.setChannelId(tokenService.getAccountTypeId());
        }
        return BeanUtil.copyList(mapper.getChannelSlotName(req), SlotNameRes.class);
    }

    @Override
    public Integer addChannelSlot(AddChannelSlotReq req, Integer isEnable, Integer channelId) {
        try {
            log.info("添加渠道广告位信息 req:{}", JSON.toJSONString(req));
            //此处防止前端传了 空字符
            if (!StringUtils.hasText(req.getMapSlotId())) {
                req.setMapSlotId(null);
            }
            int slotId;
            SlotInfo calculate = this.getOne(new QueryWrapper<SlotInfo>().lambda().eq(SlotInfo::getAppId, req.getAppId()).orderByDesc(SlotInfo::getSlotId).last("limit 1"));
            if (ObjectUtil.isNotNull(calculate)) {
                slotId = calculate.getSlotId() + 1;
            } else {
                slotId = req.getAppId() * 100 + 1;
            }

            SlotInfo slotInfo = BeanUtil.copyProperties(req, SlotInfo.class);
            //添加广告应该默认时未审核
            slotInfo.setIsEnable(isEnable);

            //如果存在自填尺寸将录入自填尺寸，选择尺寸将无效！
            if (req.getCustomizeSize() != null && !Objects.equals(req.getCustomizeSize(), "")) {
                slotInfo.setSizeId(0);
                slotInfo.setCustomizeSize(req.getCustomizeSize());
            }
            if (req.getChannelId() != null) {
                slotInfo.setChannelId(req.getChannelId());
            } else {
                slotInfo.setChannelId(tokenService.getAccountTypeId());
            }
            slotInfo.setSlotId(slotId);
            mapper.insert(slotInfo);
            return slotInfo.getSlotId();
        } catch (DuplicateKeyException duplicateKeyException) {
            throw new ServiceException(SystemErrorEnum.SLOT_FLOW_MAP_SLOT_ID, duplicateKeyException);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.ADD_SLOT_FLOW, e);
        }
    }

    @Override
    public GetChannelSlotRes getChannelSlot(Integer slotId) {
        SlotInfo slotInfo = this.getOne(new LambdaQueryWrapper<SlotInfo>().eq(SlotInfo::getSlotId, slotId));
        return BeanUtil.copyProperties(slotInfo, GetChannelSlotRes.class);
    }

    @Override
    public Page<GetChannelSlotRes> getChannelSlotList(GetChannelSlotReq req) {
        int channelId = 0;
        Page<GetChannelSlotRes> page = req.getPage(new Page<>(), " wsi.create_time");
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        if (1 == loginRes.getUser().getAccountType()) {
            channelId = tokenService.getAccountTypeId();
        }

        Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
        for (BudgetType bt : budgetTypeMapper.selectList(null)) {
            budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
        }

        List<GetChannelSlotRes> getChannelSlotResList = mapper.getChannelSlotList(page, req, channelId);
        if (getChannelSlotResList != null) {
            for (GetChannelSlotRes gmc : getChannelSlotResList) {
                if (!"".equals(gmc.getBudget()) && gmc.getBudget() != null) {
                    List<GetDspBudget> budgetNameIdList = new ArrayList<>();
                    String[] budgetIds = gmc.getBudget().split("[,，]");
                    for (String budgetId : budgetIds) {
                        if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                            budgetNameIdList.add(BeanUtil.copyProperties(budgetTypeMap.get(budgetId), GetDspBudget.class));
                        }
                    }
                    gmc.setBudgetNameIdList(budgetNameIdList);
                }
            }
        }
        return page.setRecords(getChannelSlotResList);
    }

    @Override
    public void updateChannelSlot(UpdateChannelSlotReq req) {
        try {
            log.info("更新渠道广告位信息 req:{}", JSON.toJSONString(req));
            SlotInfo slotInfo = BeanUtil.copyProperties(req, SlotInfo.class);
            if (req.getCustomizeSize() == null || "".equals(req.getCustomizeSize())) {
                slotInfo.setCustomizeSize("");
            }
//        if (req.channelId != null) {
//            slotInfo.setChannelId(channelId);
//        } else {
//            slotInfo.setChannelId(tokenService.getAccountTypeId());
//        }
            mapper.update(slotInfo, new QueryWrapper<SlotInfo>().lambda().eq(SlotInfo::getSlotId, req.getSlotId()));
        } catch (DuplicateKeyException duplicateKeyException) {
            throw new ServiceException(SystemErrorEnum.SLOT_FLOW_MAP_SLOT_ID, duplicateKeyException);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.UPDATE_MATCH_SET_FLOW, e);
        }
    }

    @Override
    public Page<GetChannelSlotReportRes> getChannelSlotReport(GetChannelSlotReportReq req) {
        Page<GetChannelSlotReportRes> page = req.getPage(new Page<>(), "showSmt");
        page.setRecords(mapper.getChannelSlotReport(page, req, tokenService.getAccountTypeId()));
        return page;
    }

    @Override
    public Boolean getChannelDaraAllShow(GetChannelDataAllShowReq req) {
        if (!StringUtils.hasText(req.getStartTime()) && !StringUtils.hasText(req.getEndTime())) {
            return null;
        }
        Double isTrue = mapper.getChannelDaraAllShow(req, tokenService.getAccountTypeId());
        if (ObjectUtil.isNotNull(isTrue)) {
            return isTrue.equals(1D);
        }
        return null;
    }

    @Override
    public String downChannelSlotReport(GetChannelSlotReportReq req) {
        List<GetChannelSlotReportRes> data = mapper.getChannelSlotReport(null, req, tokenService.getAccountTypeId());
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, GetChannelSlotReportRes.class);
    }

    @Override
    public List<String> importChannelSlotData(ImportFielReq req) {
        ChannelAdSlotCreationListener channelAdSlotCreationListener = new ChannelAdSlotCreationListener();
        ExcelReader excelReader = null;
        try {
            excelReader = EasyExcel.read(req.getFile().getInputStream(), ChannelAdSlotCreation.class, channelAdSlotCreationListener).build();
            // 构建一个sheet 这里可以指定名字或者no
            ReadSheet readSheet = EasyExcel.readSheet(0).build();
            // 读取一个sheet
            excelReader.read(readSheet);
            return channelAdSlotCreationListener.message;
        } catch (Exception e) {
            channelAdSlotCreationListener.message.add(e.getMessage());
            throw new ServiceException(channelAdSlotCreationListener.message.toString(), e);
        } finally {
            if (excelReader != null) {
                excelReader.finish();
            }
        }
    }

    @Override
    public void importChannelSlot(MultipartFile file) {
        ChannelSlotDataListener channelSlotDataListener = new ChannelSlotDataListener();
        try {
            EasyExcel.read(file.getInputStream(), ChannelSlotExcel.class, channelSlotDataListener).sheet().doRead();

        } catch (ServiceException e) {
            throw new ServiceException(SystemErrorEnum.DATA_IMPORT, e.getMessage(), e);
        } catch (Exception e) {  // 导入失败。
            log.error("importChannelSlot error:{}", e.getMessage(), e);
            if (channelSlotDataListener.message.size() > 0) {
                throw new ServiceException(SystemErrorEnum.DATA_IMPORT, channelSlotDataListener.message.toString(), e);
            } else {
                throw new ServiceException(SystemErrorEnum.DATA_IMPORT, channelSlotDataListener.toString(), e);
            }
        }
    }

    @Override
    public void downBatchTemplate(HttpServletResponse response) {
        try {
            //创建Excel表格样式
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(ChannelSlotExcel.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();    //设置一个拦截器给表格设置样式
            List<ChannelSlotExcel> list = new ArrayList<>();
            // 样例数据
            ChannelSlotExcel channelSlotExcel = new ChannelSlotExcel();
            channelSlotExcel.setChannelId(1001);
            channelSlotExcel.setAppBundle("com.douban.frodo");
            channelSlotExcel.setAppName("懂球帝");
            channelSlotExcel.setAdType("安卓");
            channelSlotExcel.setAppUrl("com.dongqiudi.news");
            channelSlotExcel.setSlotName("知乎-原生-android");
            channelSlotExcel.setSlotType("原生");
            channelSlotExcel.setBillingType("CPD");
            channelSlotExcel.setSettlementType("RTB");
            channelSlotExcel.setLowPrice("20");
            channelSlotExcel.setDp("是");
            channelSlotExcel.setDown("是");
            channelSlotExcel.setMapSlotId("10011");

            list.add(channelSlotExcel);

            //写入数据
            writer.write(list, sheet);
            writer.finish();       //关闭流
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_BATCH_TEMPLATE, e);
        }
    }

    @Override
    public String downChannelSlot(DownSlotReq req) {
        List<DownSlotRes> data = mapper.downChannelSlotList(null, req);

        Map<String, GetDspBudget> budgetTypeMap = new HashMap<>();
        for (BudgetType bt : budgetTypeMapper.selectList(null)) {
            budgetTypeMap.put(bt.getBudgetId().toString(), BeanUtil.copyProperties(bt, GetDspBudget.class));
        }

        for (DownSlotRes item : data) {
            // 结算方式匹配映射。
            matchingSettlementType(item);
            // 广告类型映射。
            matchingSlotType(item);
            // 广告位状态映射。
            matchingIsEnable(item);
            // 包含预算映射
            matchingBudget(item, budgetTypeMap);
            if (!StringUtils.hasText(item.getSlotSize())) {
                item.setSlotSize("未知");
            }
        }

        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        return CSVUtil.generateCsvContent(data, DownSlotRes.class);
    }

    @Override
    public List<SlotNameRes> getChannelSlotNameDim(GetChannelSlotNameDimReq req) {
        List<SlotInfo> slotInfos = mapper.selectList(new QueryWrapper<SlotInfo>().lambda()
                .select(SlotInfo::getSlotName, SlotInfo::getSlotId).like(SlotInfo::getSlotName, req.getSlotName().trim()));
        return cn.hutool.core.bean.BeanUtil.copyToList(slotInfos, SlotNameRes.class);
    }

    private void matchingBudget(DownSlotRes item, Map<String, GetDspBudget> budgetTypeMap) {
        if (!"".equals(item.getBudget()) && item.getBudget() != null) {
            String[] budgetIds = item.getBudget().split("[,，]");
            List<String> strings = new ArrayList<>();
            for (String budgetId : budgetIds) {
                if (!"".equals(budgetId) && budgetId != null && budgetTypeMap.get(budgetId) != null) {
                    strings.add(budgetTypeMap.get(budgetId).getBudgetName());
                }
            }
            item.setBudget(strings.toString().substring(1, strings.toString().length() - 1).replace(',', '，'));
        }
    }

    private void matchingIsEnable(DownSlotRes item) {
        if (item.getIsEnable() == null) {
            item.setIsEnable("未知");
            return;
        }
        switch (item.getIsEnable()) {
            case "0":
                item.setIsEnable("审核通过");
                break;
            case "1":
                item.setIsEnable("未通过");
                break;
            case "2":
                item.setIsEnable("未审核");
                break;
            default:
                item.setIsEnable("未知");
        }
    }

    private void matchingSlotType(DownSlotRes item) {
        if (item.getSlotTypeId() == null) {
            item.setSlotTypeId("未知");
            return;
        }
        switch (item.getSlotTypeId()) {
            case "1":
                item.setSlotTypeId("横幅");
                break;
            case "2":
                item.setSlotTypeId("开屏");
                break;
            case "3":
                item.setSlotTypeId("插屏");
                break;
            case "4":
                item.setSlotTypeId("原生");
                break;
            case "5":
                item.setSlotTypeId("视频");
                break;
            default:
                item.setSlotTypeId("未知");
        }
    }

    private void matchingSettlementType(DownSlotRes item) {
        if (item.getSettlementType() == null) {
            item.setSettlementType("未知");
            return;
        }
        switch (item.getSettlementType()) {
            case "0":
                item.setSettlementType("固价");
                break;
            case "1":
                item.setSettlementType("分成");
                break;
            case "2":
                item.setSettlementType("RTB竞价");
                break;
            default:
                item.setSettlementType("未知");
        }

    }
}
