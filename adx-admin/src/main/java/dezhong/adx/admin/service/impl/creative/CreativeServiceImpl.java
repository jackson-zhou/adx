package com.dezhong.adx.admin.service.impl.creative;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.bean.ImageMetaInfo;
import com.dezhong.adx.admin.bean.NotVerifyCreative;
import com.dezhong.adx.admin.bean.VideoMetaInfo;
import com.dezhong.adx.admin.constant.RedisConstants;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.CreativeStatusRes;
import com.dezhong.adx.admin.controller.bean.res.slot.DownCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetCreativeListRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetNoeCreativeRes;
import com.dezhong.adx.admin.dao.entity.Creative;
import com.dezhong.adx.admin.dao.entity.CreativeVerify;
import com.dezhong.adx.admin.dao.entity.SlotTemplate;
import com.dezhong.adx.admin.dao.mapper.CreativeMapper;
import com.dezhong.adx.admin.service.helper.StorageHelper;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeService;
import com.dezhong.adx.admin.service.wrapper.creative.CreativeVerifyService;
import com.dezhong.adx.admin.service.wrapper.slot.SlotTemplateService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 创意信息表(Creative)表服务实现类
 *
 * @author cjf
 * @since 2021-10-18 14:11:54
 */
@Slf4j
@Service
public class CreativeServiceImpl extends ServiceImpl<CreativeMapper, Creative> implements CreativeService {

    @Resource
    private StringRedisTemplate redis;
    @Resource
    private SlotTemplateService slotTemplateService;
    @Resource
    private CreativeVerifyService creativeVerifyService;
    @Resource
    private StorageHelper storageHelper;
    @Resource
    private CreativeService creativeService;
    @Value("${domain.static}")
    private String staticDomain;

    @Resource
    private CreativeMapper creativeMapper;

    @Override
    public void pushDspCreative() {
        Map<Object, Object> creatives = null;
        try {
            creatives = redis.opsForHash().entries(RedisConstants.CREATIVE_PUSH);
            if (CollectionUtils.isEmpty(creatives)) {
                return;
            }
            // 1. 判断创意是否存在
            log.info("pushDspCreative creatives:{}", JSON.toJSONString(creatives));
            List<Creative> addData = new ArrayList<>();
            creatives.forEach((crmd5, val) -> {
                Creative creative = JSON.parseObject(val.toString(), Creative.class);
                Integer count = this.getBaseMapper().checkCreativeExists(String.valueOf(crmd5), creative.getSlotId(), creative.getDspSlotId());
                if (count == 0) {
                    addData.add(creative);
                }
            });
            if (CollectionUtil.isEmpty(addData)) {
                return;
            }
            //2. 判断创意规格并缩放创意对应规格尺寸
            addData.forEach(item -> {
                try {
                    SlotTemplate template = slotTemplateService.getOne(new LambdaQueryWrapper<SlotTemplate>()
                            .eq(SlotTemplate::getSlotId, item.getSlotId()));
                    checkText(item, template);
                    checkImage(item, template);
                    //checkVideo(item, template);
                    item.setTpid(template.getTpid());
                    item.setStartTime(DateUtil.today());
                    item.setEndTime(DateUtil.offsetDay(new Date(), 89).toString(DatePattern.NORM_DATE_PATTERN));
                    this.save(item);
                    creativeVerifyService.save(CreativeVerify.builder()
                            .creativeId(item.getCreativeId())
                            .channelId(template.getChannelId())
                            .channelVerifyStatus(3)
                            .build());
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                }
            });
        } catch (Exception e) {
            log.error("pushDspCreative error:{}", e.getMessage(), e);
        } finally {
            if (creatives != null) {
                creatives.keySet().forEach(key -> redis.opsForHash().delete(RedisConstants.CREATIVE_PUSH, key));
            }
        }
    }

    @Override
    public void checkCreativePush() {
        List<CreativeVerify> verifies = creativeVerifyService.list(
                new LambdaQueryWrapper<>(CreativeVerify.builder().channelVerifyStatus(3).build()));
        log.info("checkCreativePush push:{}", JSON.toJSONString(verifies));

    }

    @Override
    public void checkCreativeStatus() {
        List<NotVerifyCreative> verifies = creativeVerifyService.notVerifyCreative();
        log.info("checkCreativeStatus push:{}", JSON.toJSONString(verifies));
        if (CollectionUtil.isNotEmpty(verifies)) {
        }
    }


    /**
     * 检查文案文字限制
     *
     * @param creative 素材信息
     * @param imp      广告位信息
     */
    private void checkText(Creative creative, SlotTemplate imp) {
        if (!StringUtil.hasText(imp.getTextType())) {
            return;
        }

        Map<String, Integer> checkText = new HashMap<>();
        String[] textType = imp.getTextType().split(",");
        String[] textNum = imp.getTextSize().split(",");
        for (int i = 0; i < textType.length; i++) {
            checkText.put(textType[i], Integer.valueOf(textNum[i]));
        }

        //{"title", "brand", "desc"};
        for (Map.Entry<String, Integer> entry : checkText.entrySet()) {
            if (entry.getKey().equals("title") && StringUtil.hasText(creative.getTitle()) && creative.getTitle().length() <= entry.getValue()) {
                continue;
            } else if (entry.getKey().equals("brand") && StringUtil.hasText(creative.getBrand()) && creative.getBrand().length() <= entry.getValue()) {
                continue;
            } else if (entry.getKey().equals("desc") && StringUtil.hasText(creative.getTextDesc()) && creative.getTextDesc().length() <= entry.getValue()) {
                continue;
            } else if (entry.getKey().equals("button") && StringUtil.hasText(creative.getButton()) && creative.getButton().length() <= entry.getValue()) {
                continue;
            }

            // 自己补参数
            if ("title".equals(entry.getKey())) {
                String title;
                if (StringUtil.hasText(creative.getTitle())) {
                    title = creative.getTitle().substring(entry.getValue());
                } else {
                    title = "广告";
                }
                creative.setTitle(title);
            }
            if ("brand".equals(entry.getKey())) {
                String brand;
                if (StringUtil.hasText(creative.getBrand())) {
                    brand = creative.getBrand().substring(entry.getValue());
                } else {
                    brand = "广告";
                }
                creative.setBrand(brand);
            }
            if ("desc".equals(entry.getKey())) {
                String desc;
                if (StringUtil.hasText(creative.getTextDesc())) {
                    desc = creative.getTextDesc().substring(entry.getValue());
                } else {
                    desc = "广告";
                }
                creative.setBrand(desc);
            }
            if ("button".equals(entry.getKey())) {
                String button;
                if (StringUtil.hasText(creative.getButton())) {
                    button = creative.getButton().substring(entry.getValue());
                } else {
                    button = "跳转";
                }
                creative.setButton(button);
            }
        }
    }


    /**
     * 检查图片限制
     *
     * @param creative 素材信息
     * @param imp      广告位信息
     */
    private void checkImage(Creative creative, SlotTemplate imp) throws IOException {
        if (ObjectUtil.isEmpty(imp.getImgNum()) || imp.getImgNum() == 0 || !StringUtil.hasText(creative.getImgUrl())) {
            return;
        }

        List<String> images = new ArrayList<>();
        for (String url : creative.getImgUrl().split(",")){
            images.add(url.replace(".webp", ""));
        }
        if (CollectionUtil.isEmpty(images) || images.size() != imp.getImgNum()) {
            throw new ServiceException("不支持的素材格式,请看下广告位规格");
        }

        List<String> imgUrls = new ArrayList<>();
        StringJoiner widthJoiner = new StringJoiner(",");
        StringJoiner heightJoiner = new StringJoiner(",");
        StringJoiner sizeJoiner = new StringJoiner(",");
        for (int i = 0; i < images.size(); i++) {
            String item = images.get(i);
            String target = item;
            ImageMetaInfo metaInfo = MediaUtil.getImageInfo(item);
            if (metaInfo == null) {
                throw new ServiceException("不支持的素材格式,请看下广告位规格");
            }
            if (StringUtil.hasText(imp.getImgStandard())) {
                String standard = metaInfo.getWidth() + "x" + metaInfo.getHeight();
                String imgStandard = imp.getImgStandard();
                // 如果尺寸不符合，则缩放指定尺寸
                if (!imgStandard.equals(standard)) {
                    Integer w = Integer.valueOf(imgStandard.split("x")[0]);
                    Integer h = Integer.valueOf(imgStandard.split("x")[1]);
                    String imgurl = storageHelper.zoomImage(item, metaInfo.getFormat(), w, h);
                    widthJoiner.add(w + "");
                    heightJoiner.add(h + "");
                    target = staticDomain + imgurl;
                } else {
                    widthJoiner.add(metaInfo.getWidth().toString());
                    heightJoiner.add(metaInfo.getHeight().toString());
                }
            }
            if (StringUtil.hasText(imp.getImgSize())) {
                int size = Integer.parseInt(imp.getImgSize().split(",")[i]);
                if (size < metaInfo.getSize()) {
                    BigDecimal quality = new BigDecimal(metaInfo.getSize().toString())
                            .subtract(new BigDecimal(Integer.toString(size))).divide(new BigDecimal(Integer.toString(size)), 2, RoundingMode.HALF_EVEN);
                    target = storageHelper.compressionImage(target, metaInfo.getFormat(), quality.floatValue());
                    sizeJoiner.add(Integer.toString(size));
                } else {
                    sizeJoiner.add(metaInfo.getSize().toString());
                }
            }
            imgUrls.add(target);
        }
        creative.setImgSize(sizeJoiner.toString());
        creative.setWidth(widthJoiner.toString());
        creative.setHeight(heightJoiner.toString());
        creative.setImgUrl(String.join(",", imgUrls));
    }

    /**
     * 检查图片限制
     *
     * @param creative 素材信息
     * @param imp      广告位信息
     */
    private void checkVideo(Creative creative, SlotTemplate imp) {
        if (ObjectUtil.isEmpty(imp.getVideoDuration()) || imp.getVideoDuration() == 0) {
            return;
        }

        VideoMetaInfo metaInfo = MediaUtil.getVideoMetaInfo(creative.getVideoUrl());
        if (metaInfo == null) {
            throw new ServiceException("不支持的素材格式,请看下广告位规格");
        }
        String standard = metaInfo.getWidth() + "x" + metaInfo.getHeight();
        if ((StringUtil.hasText(imp.getVideoStandard()) && !imp.getVideoStandard().contains(standard)) ||
                (StringUtil.hasText(imp.getVideoProportion()) && !imp.getVideoProportion().contains(metaInfo.getScale())) ||
                imp.getVideoDuration() < metaInfo.getDuration() || !imp.getVideoSuffix().contains(metaInfo.getFormat()) ||
                // TODO 目前图片大小只有一个，不排除多个情况
                Long.parseLong(imp.getVideoSize()) < metaInfo.getSize()) {
            throw new ServiceException("不支持的素材格式,请看下广告位规格");
        }
        creative.setDuration(metaInfo.getDuration());
        creative.setVideoSize(metaInfo.getSize());
        creative.setVideoType(metaInfo.getFormat());
    }


    /**
     * 添加创意广告
     *
     * @param reqs List<AddCreativeReq>
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addCreative(List<AddCreativeReq> reqs) {
        try {
            //创建一个  Creative  实体的集合对象
            List<Creative> creativeList = new ArrayList<>();

            Date date = new Date();
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");

            //遍历循环
            for (AddCreativeReq acr : reqs) {
                //进行转型与映射 将 reqs 的 内容与 Creative 实体相同的字段进行映射
//                System.out.println(BeanUtil.copyProperties(acr, Creative.class));
                Creative creative = BeanUtil.copyProperties(acr, Creative.class);
                creative.setTimeHour(Integer.parseInt(formatter.format(date)));
                creativeList.add(creative);
            }
            //批量添加
            creativeService.saveBatch(creativeList);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.ADD_CREATIVE, e);
        }
        /*try {
            //首先创建 CreativeOn 的集合  用于后面存储遍历出来要被添加 的广告创意模型
            List<CreativeOn> creativeOnList = new ArrayList<>();
            //将统一的 数据 添加给 父表
            Creative creative = Creative.builder()
                    .planId(reqs.getPlanId())
                    .creativeType(reqs.getCreativeType())
                    .tpid(reqs.getTpid())
                    .build();
            //执行添加
            creativeMapper.insert(creative);

            //遍历 广告创意 模型
            for (AddCreativeOnListReq aclr : reqs.getAddCreativeListReqOnList()){
                //映射属性值
                CreativeOn creativeOn = CreativeOn.builder()
                        .creativeId(creative.getCreativeId())
                        .moduleId(aclr.getModuleId())
                        .imgUrl(aclr.getImgUrl())
                        .title(aclr.getTitle())
                        .textDesc(aclr.getTextDesc())
                        .landingPage(aclr.getLandingPage())
                        .dpAddress(aclr.getDpAddress())
                        .build();
                //添加给集合
                creativeOnList.add(creativeOn);
            }

            //批量添加创意模块模型
            creativeOnService.saveBatch(creativeOnList);
//            creativeService.saveBatch(BeanUtil.copyProperties(reqs, Creative.class));
        }catch (Exception e){
            //捕获异常
            throw new ServiceException(SystemErrorEnum.ADD_CREATIVE,e);
        }*/
    }

    /**
     * 获取创意广告列表
     *
     * @param req GetCreativeListReq
     * @return GetCreativeListRes
     */
    @Override
    public Page<GetCreativeListRes> getCreativeList(GetCreativeListReq req) {
        try {
            //使用 myBatisPlus 的分页插件 进行拦截分页，并且使用表中 creative_id 字段进行倒序
            Page<GetCreativeListRes> page = req.getPage(new Page<>(), "creative_id");
            //使用 setRecords 方法进行 转型映射
            return page.setRecords(creativeMapper.getCreativeList(page, req));
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.GET_CREATIVE_LIST, e);
        }
    }

    /**
     * 下载广告创意报表
     *
     * @param req      DownCreativeListReq
     * @param response downSlotCreativeList
     */
    @Override
    public void downSlotCreativeList(DownCreativeListReq req, HttpServletResponse response) {
        try {
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownCreativeListRes.class)
                    //设置样式
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();
            //打开流
            writer.write(creativeMapper.downSlotCreativeList(req), sheet);
            //关闭流
            writer.finish();
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.DOWN_SLOT_CREATIVE_LIST, e);
        }
    }

    /**
     * 根据创意编号查询单条数据
     *
     * @param req GetCreativeListReq
     * @return GetNoeCreativeRes
     */
    @Override
    public GetNoeCreativeRes getOneCreative(GetNoeCreativeReq req) {
        try {
            return BeanUtil.copyProperties(creativeMapper.getOneCreative(req), GetNoeCreativeRes.class);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.GET_ONE_CREATIVE, e);
        }
    }

    /**
     * 根据创意编号修改数据
     *
     * @param req ReviseCreativeReq
     */
    @Override
    public void reviseCreative(ReviseCreativeReq req) {
        try {
            //使用 BeanUtil.copyProperties 映射数据给 Creative 实体
            Creative creative = BeanUtil.copyProperties(req, Creative.class);
            //修改过数据之后默认值更变为 未审核
            creative.setCreativeStatus(0);
            //修改过数据之后默认值更变为 未审核
            creative.setCert(0);
            //将 Creative 实体 提供给 updateById 的主键去修改
            creativeMapper.updateById(creative);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.REVISE_CREATIVE, e);
        }
    }

    /**
     * 根据编号修改 创意状态
     *
     * @param req ReviseCreativeStateReq
     */
    @Override
    public void reviseCreativeState(ReviseCreativeStateReq req) {
        try {
            //使用 BeanUtil.copyProperties 将 req请求的参数映射给 Creative 实体
            Creative creative = BeanUtil.copyProperties(req, Creative.class);
            //执行 修改 根据相对应的编号执行修改
            creativeMapper.updateById(creative);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.REVISE_CREATIVE_STATE, e);
        }
    }

    /**
     * 获取创意审核列表
     *
     * @param req CreativeStatusReq
     * @return CreativeStatusRes
     */
    @Override
    public Page<CreativeStatusRes> creativeStatusList(CreativeStatusReq req) {
        try {
            //通过 page 插件进行分页 查询 使用 last_update_time 进行倒序排序
            Page<CreativeStatusRes> page = req.getPage(new Page<>(), "temp.last_update_time");
            //将查询并且分页出来的数据集合 给 creativeStatusResList
            List<CreativeStatusRes> creativeStatusResList = creativeMapper.creativeStatusList(page, req);
            //再创建一个 List<CreativeStatusRes> 的集合 来存储 creativeStatusResList 更新完后的数据
            List<CreativeStatusRes> creativeStatusReq = new ArrayList<>();

            //开始执行 遍历
            for (CreativeStatusRes csr : creativeStatusResList) {
                //判断 图片存储路径 不等空 也不等于空白的时候执行
                if (csr.getImgUrl() != null && !"".equals(csr.getImgUrl())) {
                    //根据 逗号 切割路径 不跟中英文逗号
                    String[] imageLists = csr.getImgUrl().split("[,，]");
                    //将切割完的 路径 存储给 images 的集合
                    List<String> images = new ArrayList<>(Arrays.asList(imageLists));
                    //再将存储完后的集合 设置给 CreativeStatusRes 实体中的 Images 集合
                    csr.setImgUrls(images);
                }
                //添加被跟新完后的 CreativeStatusRes 对象
                creativeStatusReq.add(csr);
            }
            //全部执行完毕 返回实体集合
            return page.setRecords(creativeStatusReq);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.CREATIVE_STATUS_LIST, e);
        }
    }

    /**
     * 修改管理员的审核状态
     *
     * @param req ReviseCreativeReviewReq
     */
    @Override
    public void reviseCreativeReview(ReviseCreativeReviewReq req) {
        try {
            //通过 BeanUtil.copyProperties 将 请求对象 req 与 Creative 同名属性映射 值
            Creative creative = BeanUtil.copyProperties(req, Creative.class);
            //执行修改
            creativeMapper.updateById(creative);
        } catch (Exception e) {
            //捕获异常
            throw new ServiceException(SystemErrorEnum.REVISE_CREATIVE_REVIEW, e);
        }
    }


}
