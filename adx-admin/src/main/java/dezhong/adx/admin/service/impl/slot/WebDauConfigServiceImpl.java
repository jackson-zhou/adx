package com.dezhong.adx.admin.service.impl.slot;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.account.DspNameRes;
import com.dezhong.adx.admin.controller.bean.res.account.LoginRes;
import com.dezhong.adx.admin.controller.bean.res.slot.*;
import com.dezhong.adx.admin.dao.entity.SlotDsp;
import com.dezhong.adx.admin.dao.entity.WebDauConfig;
import com.dezhong.adx.admin.dao.entity.WebDauSlotDsp;
import com.dezhong.adx.admin.dao.mapper.WebDauConfigMapper;
import com.dezhong.adx.admin.service.wrapper.account.TokenService;
import com.dezhong.adx.admin.service.wrapper.account.UserDspService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotDspService;
import com.dezhong.adx.admin.service.wrapper.slot.WebDauConfigService;
import com.dezhong.adx.admin.service.wrapper.slot.WebDauSlotDspService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.ServletUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * (WebDauConfig)
 *
 * @author makejava
 * @since 2022-12-01 18:51:13
 */
@Service
@Slf4j
public class WebDauConfigServiceImpl extends ServiceImpl<WebDauConfigMapper, WebDauConfig> implements WebDauConfigService {

    @Resource
    private WebDauConfigMapper webDauConfigMapper;

    @Resource
    private TokenService tokenService;

    @Resource
    private WebDauSlotDspService webDauSlotDspService;


    @Resource
    private SlotDspService slotDspService;

    @Resource
    private UserDspService userDspService;

    @Resource
    private StringRedisTemplate redis;


    @Override
    public Page<GetDauListRes> getDauList(GetDauListReq req) {
        Page<GetDauListRes> page = req.getPage(new Page<>(), "uniShowSmt");
        List<GetDauListRes> list = webDauConfigMapper.selectDauList(page, req);

        String format = DateUtil.format(new Date(), DatePattern.PURE_DATE_FORMAT);
        if (req.getEndTime().equals(format) && req.getStartTime().equals(format)) {
            for (GetDauListRes getDauListRes : list) {
                String totalDau = redis.opsForValue().get(RedisConstants.DAU_TOTAL + getDauListRes.getDauId());
                if (totalDau != null) {
                    getDauListRes.setTotalDau(Long.parseLong(totalDau));
                }
            }
        }

        return page.setRecords(list);
    }

    //思路：获取dauId，查春此id的所有子级配置，计算

    @Override
    @Transactional
    public void addDauConfig(AddDauConfigReq req) {
        log.info("操作人：{},添加DAU配置请求{}", tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName(), JSONObject.toJSONString(req));
        if (ObjectUtils.isEmpty(req.getAddDauConfigInfos())) {
            throw new ServiceException(SystemErrorEnum.DAU_LACK_DSP_SLOT);
        }
        List<Integer> dspSlotIds = new ArrayList<>();
        req.getAddDauConfigInfos().forEach(info -> dspSlotIds.add(info.getDspSlotId()));
        // 查询DSP ID信息。封装成map  k = dspSlotId  v = dspId
        Map<Integer, Integer> dspMap = slotDspService.listByIds(dspSlotIds).stream().collect(Collectors.toMap(SlotDsp::getDspSlotId, SlotDsp::getDspId));

        // 判断DSP只能绑定一个dau。
        List<WebDauSlotDsp> dauSlotDspList = webDauSlotDspService.list(new QueryWrapper<WebDauSlotDsp>()
                .lambda().in(WebDauSlotDsp::getDspSlotId, dspSlotIds).eq(WebDauSlotDsp::getStatus, 0).groupBy(WebDauSlotDsp::getDauId));

        if (!CollectionUtils.isEmpty(dauSlotDspList)) { // 表示此DSP之前绑定过一个DAU。
            throw new ServiceException("DSP ID=" + dauSlotDspList.get(0).getDspId() + " 已绑定过别的DAU");
        }


        // 添加Dau配置。
        WebDauConfig webDauConfig = new WebDauConfig();
        webDauConfig.setDauName(req.getDauName());
        webDauConfig.setDauNum(req.getDauNum());
        LoginRes loginRes = tokenService.getAuthUser(ServletUtil.getRequest());
        String accountName = loginRes.getUser().getAccountName();
        webDauConfig.setUpdateBy(accountName);
        save(webDauConfig);

        // 添加关联DSP
        ArrayList<WebDauSlotDsp> list = new ArrayList<>();
        for (AddDauConfigInfoReq infoReq : req.getAddDauConfigInfos()) {
            WebDauSlotDsp webDauSlotDsp = new WebDauSlotDsp();
            webDauSlotDsp.setDauId(webDauConfig.getDauId());
            webDauSlotDsp.setDspSlotId(infoReq.getDspSlotId());
            webDauSlotDsp.setDspId(dspMap.get(infoReq.getDspSlotId()));
            webDauSlotDsp.setDauProportion(infoReq.getDauProportion());
            webDauSlotDsp.setDauProportionNum(new BigDecimal(String.valueOf(infoReq.getDauProportion())).divide(new BigDecimal("100"))
                    .multiply(new BigDecimal(req.getDauNum())).setScale(0, RoundingMode.DOWN).longValue());
            webDauSlotDsp.setDauProportionSet(infoReq.getDauProportion() > 0 ? 1 : 0);
            list.add(webDauSlotDsp);
        }
        webDauSlotDspService.saveBatch(list);

        calcAllDauDspNum(webDauConfig.getDauId());

        redis.convertAndSend(RedisConstants.DATA_UPDATE, webDauConfig.getDauId().toString());   // 通知。
    }


    private void calcAllDauDspNum(Integer dauId) {
        List<WebDauSlotDsp> webDauSlotDsps = webDauSlotDspService.list(new QueryWrapper<WebDauSlotDsp>().eq("dau_id", dauId).gt("dau_proportion", 0).eq("status", 0));
        if (CollectionUtil.isNotEmpty(webDauSlotDsps)){
            Long dauNum = webDauConfigMapper.selectOne(new QueryWrapper<WebDauConfig>().eq("dau_id", dauId)).getDauNum();
            for (WebDauSlotDsp webDauSlotDsp : webDauSlotDsps) {
                dauNum -= webDauSlotDsp.getDauProportionNum();
            }
            webDauSlotDspService.update(new UpdateWrapper<WebDauSlotDsp>().lambda().set(WebDauSlotDsp::getDauProportionNum, dauNum).set(WebDauSlotDsp::getDauProportionSet, 2)
                    .eq(WebDauSlotDsp::getDauId, dauId).eq(WebDauSlotDsp::getDauProportion, 0).eq(WebDauSlotDsp::getStatus, 0));
        }

    }

    @Override
    @Transactional
    public void updateDauConfig(UpdateDauConfigReq req) {
        log.info("操作人：{},更新DAU配置请求{}", tokenService.getAuthUser(ServletUtil.getRequest()).getUser().getAccountName(), JSONObject.toJSONString(req));

        if (CollectionUtils.isEmpty(req.getAddDauConfigInfos())) {
            throw new ServiceException(SystemErrorEnum.DAU_LACK_DSP_SLOT);
        }
//        if (CollectionUtils.isEmpty(req.getDspSlotId())) {
//            webDauSlotDspService.update(new UpdateWrapper<WebDauSlotDsp>().lambda()
//                    .set(WebDauSlotDsp::getStatus, 1).eq(WebDauSlotDsp::getDauId, req.getDauId()));
//            return;
//        }
        List<Integer> dspSlotIds = new ArrayList<>();
        Map<Integer, Integer> addDauConfigMap = req.getAddDauConfigInfos().stream().collect(Collectors.toMap(AddDauConfigInfoReq::getDspSlotId, AddDauConfigInfoReq::getDauProportion));
        req.getAddDauConfigInfos().forEach(info -> dspSlotIds.add(info.getDspSlotId()));
        // 查询DSP ID信息。封装成map  k = dspSlotId  v = dspId
        Map<Integer, Integer> dspMap = slotDspService.listByIds(dspSlotIds).stream().collect(Collectors.toMap(SlotDsp::getDspSlotId, SlotDsp::getDspId));


        // 查询之前的DAU信息绑定信息。
        List<WebDauSlotDsp> old = webDauSlotDspService.list(new QueryWrapper<WebDauSlotDsp>().lambda()
                .eq(WebDauSlotDsp::getStatus, 0)
                .eq(WebDauSlotDsp::getDauId, req.getDauId()));
        List<Integer> oldList = old.stream().map(WebDauSlotDsp::getDspSlotId).collect(Collectors.toList());


        // 找出需要删除的和新增的。
        List<Integer> delete = new ArrayList<>();
        List<Integer> add = new ArrayList<>();

        // 需要删除的。 (请求里没有->但是数据库中有) (包含不一定是新增。   不包含一定是删除)
        for (WebDauSlotDsp webDauSlotDsp : old) {
//            for (AddDauConfigInfoReq addDauConfigInfoReq : req.getAddDauConfigInfos()) {
//                if (!addDauConfigInfoReq.getDspSlotId().equals(webDauSlotDsp.getDspSlotId()) && (addDauConfigInfoReq.getDauProportion() == null || addDauConfigInfoReq.getDauProportion() == 0)) {
//                    delete.add(webDauSlotDsp.getDspSlotId());
//                } else if (addDauConfigInfoReq.getDauProportion() == null || addDauConfigInfoReq.getDauProportion() == 0){
//                    webDauSlotDspService.update(new UpdateWrapper<WebDauSlotDsp>().lambda().set(WebDauSlotDsp::getDauProportion, addDauConfigInfoReq.getDauProportion())
//                            .eq(WebDauSlotDsp::getDauId, webDauSlotDsp.getDauId()).eq(WebDauSlotDsp::getDspSlotId, webDauSlotDsp.getDspSlotId()).eq(WebDauSlotDsp::getStatus, 0));
//                }
//            }

            Integer dauProportion = addDauConfigMap.get(webDauSlotDsp.getDspSlotId());
            //共享比例不等于null时，执行修改。
            if (!ObjectUtils.isEmpty(dauProportion)) {
                webDauSlotDspService.update(new UpdateWrapper<WebDauSlotDsp>().lambda().set(WebDauSlotDsp::getDauProportion, dauProportion).set(WebDauSlotDsp::getDauProportionNum,
                                new BigDecimal(String.valueOf(dauProportion)).divide(new BigDecimal("100"))
                                        .multiply(new BigDecimal(req.getDauNum())).setScale(0, RoundingMode.DOWN).toBigInteger()).set(WebDauSlotDsp::getDauProportionSet, dauProportion > 0 ? 1 : 0)
                        .eq(WebDauSlotDsp::getDauId, webDauSlotDsp.getDauId()).eq(WebDauSlotDsp::getDspSlotId, webDauSlotDsp.getDspSlotId()).eq(WebDauSlotDsp::getStatus, 0));
            }
            if (!dspSlotIds.contains(webDauSlotDsp.getDspSlotId())) {
                delete.add(webDauSlotDsp.getDspSlotId());
            }
        }
        // 需要新增加的 (请求里有 -> 但是数据库中没有)  数据库中不包含的一定是新增。
        for (Integer dspSlotId : dspSlotIds) {
            if (!oldList.contains(dspSlotId)) {
                add.add(dspSlotId);
            }
        }


        // 判断一个广告位只能绑定一个dau。  查询待绑定广告位有没有绑定别的DAU
        List<WebDauSlotDsp> dauSlotDspList = webDauSlotDspService.list(new QueryWrapper<WebDauSlotDsp>()
                .lambda().in(!CollectionUtils.isEmpty(dspSlotIds), WebDauSlotDsp::getDspSlotId, dspSlotIds)
                .eq(WebDauSlotDsp::getStatus, 0)
                .ne(WebDauSlotDsp::getDauId, req.getDauId())
                .groupBy(WebDauSlotDsp::getDauId));

        if (!CollectionUtils.isEmpty(dauSlotDspList)) { // 表示此广告位之前绑定过一个DAU。
            throw new ServiceException("DSP广告位ID=" + dauSlotDspList.get(0).getDspSlotId() + " 已绑定过别的DAU");
        }


        // 修改DAU信息
        update(new UpdateWrapper<WebDauConfig>()
                .lambda().set(WebDauConfig::getDauNum, req.getDauNum()).set(WebDauConfig::getDauName, req.getDauName()).eq(WebDauConfig::getDauId, req.getDauId()));
        // 删除旧DAU关联配置 (假删除)
        if (!CollectionUtils.isEmpty(delete)) {
            webDauSlotDspService.update(new UpdateWrapper<WebDauSlotDsp>().lambda()
                    .set(WebDauSlotDsp::getStatus, 1).eq(WebDauSlotDsp::getDauId, req.getDauId())
                    .in(WebDauSlotDsp::getDspSlotId, delete));
        }


        // 添加新的DAU关联配置
        ArrayList<WebDauSlotDsp> list = new ArrayList<>();
        for (Integer dspSlotId : add) {
            WebDauSlotDsp webDauSlotDsp = new WebDauSlotDsp();
            webDauSlotDsp.setDauId(req.getDauId());
            webDauSlotDsp.setDspSlotId(dspSlotId);
            webDauSlotDsp.setDspId(dspMap.get(dspSlotId));
            webDauSlotDsp.setStatus(0);
            webDauSlotDsp.setDauProportion(addDauConfigMap.get(dspSlotId));
            if (webDauSlotDsp.getDauProportion() != null && webDauSlotDsp.getDauProportion() > 0){
                webDauSlotDsp.setDauProportionNum(new BigDecimal(String.valueOf(webDauSlotDsp.getDauProportion())).divide(new BigDecimal("100"))
                        .multiply(new BigDecimal(req.getDauNum())).setScale(0, RoundingMode.DOWN).longValue());
                webDauSlotDsp.setDauProportionSet(1);
            }
            list.add(webDauSlotDsp);
        }
        webDauSlotDspService.saveBatch(list);
        calcAllDauDspNum(req.getDauId());
        redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getDauId().toString());
    }


    // 广告位占用状态  0 未被占用(可以配置)  1 当前DAU占用(回显)  2 其他DAU占用(不可配置)
    @Override
    public GetOneDauConfigRes getOneDauConfig(GetOneDauConfigReq req) {
        // 封装响应结果。
        GetOneDauConfigRes res = new GetOneDauConfigRes();
        List<GetOneDauConfigSlotNameRes> dspNameList = new ArrayList<>();
        res.setDspNameList(dspNameList);


        // 查询所有 dsp 信息广告位。
        List<DspNameRes> dspName = userDspService.getDspName(null);
        // 查询所有 dspSlot 信息。             k = dspId  v = dspSlotNameMap
        Map<Integer, List<DspSlotNameRes>> dspSlotNameMap = userDspService.getDspSlotName()
                .stream().collect(Collectors.groupingBy(DspSlotNameRes::getDspId));


        // 查询被占用的广告位信息。查询当前已经配置dau的广告位。   k = dspSlotId     v = webDauSlotDsp
        Map<Integer, WebDauSlotDsp> occupySlotMap = webDauSlotDspService.list(new QueryWrapper<WebDauSlotDsp>().lambda()
                .eq(WebDauSlotDsp::getStatus, 0)).stream().collect(Collectors.toMap(WebDauSlotDsp::getDspSlotId, v -> v));

        // 修改还是新增
        boolean isAdd = req.getDauId() == null;


        // 遍历封装每一个DSP的信息。
        for (DspNameRes dspNameRes : dspName) {
            GetOneDauConfigSlotNameRes nameRes = new GetOneDauConfigSlotNameRes();
            // 当前DSP的所有广告位。
            List<DspSlotNameRes> dspSlotNameList = dspSlotNameMap.get(dspNameRes.getDspId());
            if (CollectionUtils.isEmpty(dspSlotNameList)) continue;
            // 判断广告位状态。
            for (DspSlotNameRes dspSlotName : dspSlotNameList) {
                // 被占用 或 未被占用
                if (occupySlotMap.get(dspSlotName.getDspSlotId()) != null) {
                    WebDauSlotDsp webDauSlotDsp = occupySlotMap.get(dspSlotName.getDspSlotId());
                    if (isAdd) {
                        // 被他人占用。
                        dspSlotName.setStatus(2);
                    } else if (!req.getDauId().equals(webDauSlotDsp.getDauId())) {
                        // 被他人占用。
                        dspSlotName.setStatus(2);
                    } else if (req.getDauId().equals(webDauSlotDsp.getDauId())) {
                        // 被自己占用。
                        dspSlotName.setStatus(1);
                    }
                    dspSlotName.setDauProportion(ObjectUtils.isEmpty(webDauSlotDsp.getDauProportion()) ? 0 : webDauSlotDsp.getDauProportion());
                } else {
                    // 未被占用
                    dspSlotName.setStatus(0);
                }
            }
            nameRes.setDspId(dspNameRes.getDspId()).setDspName(dspNameRes.getDspName())
                    .setDpsSlotNameResList(dspSlotNameList);
            dspNameList.add(nameRes);
        }

        // 新增配置时
        if (isAdd) {
            return res;
        }

        // 修改配置时。
        WebDauConfig one = getById(req.getDauId());
        res.setDauId(one.getDauId());
        res.setDauName(one.getDauName());
        res.setDauNum(one.getDauNum());
        return res;
    }


    @Override
    public List<GetDauDetailListRes> getDauDetailList(GetDauDetailListReq req) {
        List<GetDauDetailListRes> list = webDauConfigMapper.selectDauDetailList(req);
        return list;
    }

    @Override
    @Transactional
    public void disableDauConfig(DisableDauConfigReq req) {
        log.info("是否禁用DAU配置请求{}", JSONObject.toJSONString(req));
        update(new UpdateWrapper<WebDauConfig>().lambda().set(WebDauConfig::getStatus, req.getStatus()).eq(WebDauConfig::getDauId, req.getDauId()));
        redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getDauId().toString());
    }

    @Override
    public void updateDauUniformPutStatus(DisableDauUniformPutConfigReq req) {
        log.info("updateDauUniformPutStatus req：{}", JSONObject.toJSONString(req));
        update(new UpdateWrapper<WebDauConfig>().lambda().set(WebDauConfig::getUniformPut, req.getUniformPutStatus()).eq(WebDauConfig::getDauId, req.getDauId()));
        redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getDauId().toString());
    }

    @Override
    public void updateIgnoreQpsStatus(DisableDauIgnoreQpsConfigReq req) {
        log.info("updateIgnoreQpsStatus req：{}", JSONObject.toJSONString(req));
        update(new UpdateWrapper<WebDauConfig>().lambda().set(WebDauConfig::getIgnoreQps, req.getIgnoreQpsStatus()).eq(WebDauConfig::getDauId, req.getDauId()));
        redis.convertAndSend(RedisConstants.DATA_UPDATE, req.getDauId().toString());
    }


}

