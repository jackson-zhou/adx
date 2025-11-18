package com.dezhong.adx.admin.service.impl.idea;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.controller.bean.req.idea.AddIdeaReq;
import com.dezhong.adx.admin.controller.bean.req.idea.GetIdeaListReq;
import com.dezhong.adx.admin.controller.bean.req.idea.IdeaStatusReq;
import com.dezhong.adx.admin.controller.bean.req.idea.ReviseIdeaReq;
import com.dezhong.adx.admin.controller.bean.res.idea.DownIdeaListRes;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaListRes;
import com.dezhong.adx.admin.controller.bean.res.idea.GetIdeaOneRes;
import com.dezhong.adx.admin.dao.entity.WebIdea;
import com.dezhong.adx.admin.dao.mapper.WebIdeaMapper;
import com.dezhong.adx.admin.service.wrapper.idea.WebIdeaService;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.BeanUtil;
import com.dezhong.adx.admin.util.StyleStrategyUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

;

/**
 * @author makejava
 * @since 2022-05-26 19:03:48
 */
@Service
@Slf4j
public class WebIdeaServiceImpl extends ServiceImpl<WebIdeaMapper, WebIdea> implements WebIdeaService {

    @Resource
    private WebIdeaMapper webIdeaMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addIdea(AddIdeaReq req) {
        List<WebIdea> webIdeas = new ArrayList<>();
        for (AddIdeaReq.IdeaGroup ideaGroup : req.getIdeaGroupList()) {
            WebIdea webIdea = new WebIdea();
            BeanUtils.copyProperties(ideaGroup,webIdea);
            BeanUtils.copyProperties(req,webIdea);

            if (ideaGroup.getLinkUrls() != null && ideaGroup.getLinkUrls().size()>0 ){
                String linkUrl = ideaGroup.getLinkUrls().toString();
                webIdea.setLinkUrl(linkUrl.substring(1, linkUrl.length() - 1));
            } else if (ideaGroup.getImgUrls() != null && ideaGroup.getImgUrls().size()>0){
                String imgUrl = ideaGroup.getImgUrls().toString();
                webIdea.setImgUrl(imgUrl.substring(1,imgUrl.length()-1).replaceAll(" ",""));
            }
            webIdeas.add(webIdea);
        }
        saveBatch(webIdeas);
    }

    @Override
    public Page<GetIdeaListRes> getIdeaList(GetIdeaListReq req) {
        try {
            Page<GetIdeaListRes> page = req.getPage(new Page<>() , "last_update_time");
            List<GetIdeaListRes> ideaList = webIdeaMapper.getIdeaList(page, req);
            for (GetIdeaListRes res : ideaList) {
                if (res.getImgUrl() != null && !"".equals(res.getImgUrl())){
                    List<String> imgUrls = Arrays.asList(res.getImgUrl().split(","));
                    res.setImgUrls(imgUrls);
                }else if (res.getLinkUrl() != null && !"".equals(res.getLinkUrl())){
                    List<String> linkUrls = Arrays.asList(res.getLinkUrl().split(","));
                    res.setLinkUrls(linkUrls);
                }
            }
            return page.setRecords(ideaList);
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_IDEA_LIST,e);
        }
    }

    @Override
    public void reviseIdeaState(IdeaStatusReq req) {
        try {
            WebIdea webIdea = BeanUtil.copyProperties(req, WebIdea.class);
            webIdeaMapper.updateById(webIdea);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.REVISE_IDEA_REVIEW , e);
        }
    }

    @Override
    public void reviseIdea(ReviseIdeaReq req) {
        try {
            WebIdea  webIdea = BeanUtil.copyProperties(req , WebIdea.class);
            if (req.getLinkUrls() != null && req.getLinkUrls().size() > 0){
                String linkUrl = req.getLinkUrls().toString();
                webIdea.setLinkUrl(linkUrl.substring(1, linkUrl.length() - 1).replaceAll(" ",""));
            } else if (req.getImgUrls() != null && req.getImgUrls().size() > 0){
                String imgUrls = req.getImgUrls().toString();
                webIdea.setImgUrl(imgUrls.substring(1,imgUrls.length()-1).replaceAll(" ",""));
            }

            webIdeaMapper.updateById(webIdea);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.REVISE_IDEA_REVIEW,e);
        }
    }

    @Override
    public void downIdeaList(HttpServletResponse response, GetIdeaListReq req) {
        try {
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            WriteSheet sheet = EasyExcel.writerSheet(0, "sheet").head(DownIdeaListRes.class)
                    .registerWriteHandler(StyleStrategyUtil.getStyleStrategy())
                    .build();

            Page<DownIdeaListRes> page = req.getPage(new Page<>() , "last_update_time");
            List<DownIdeaListRes> ideaList = webIdeaMapper.downIdeaList(page, req);


            Workbook workbook = writer.writeContext().writeWorkbookHolder().getWorkbook();
            workbook.setForceFormulaRecalculation(true);
            writer.write(ideaList, sheet);
            writer.finish();
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.DOWN_LEDGER_LIST, e);
        }
    }

    @Override
    public GetIdeaOneRes getByIdOne(Integer ideaId) {
        try {
            WebIdea webIdea = webIdeaMapper.selectById(ideaId);
            GetIdeaOneRes getIdeaOneRes = new GetIdeaOneRes();
            if (webIdea != null){
                BeanUtils.copyProperties(webIdea,getIdeaOneRes);
                if (webIdea.getImgUrl() != null && !"".equals(webIdea.getImgUrl())){
                    List<String> imgUrls = Arrays.asList(webIdea.getImgUrl().split(","));
                    getIdeaOneRes.setImgUrls(imgUrls);
                }else if (webIdea.getLinkUrl() != null && !"".equals(webIdea.getLinkUrl())){
                    List<String> linkUrls = Arrays.asList(webIdea.getLinkUrl().split(","));
                    getIdeaOneRes.setLinkUrls(linkUrls);
                }
            }
            return getIdeaOneRes;
        }catch (Exception e){
            throw new ServiceException(SystemErrorEnum.GET_IDEA_ONE,e);
        }
    }
}

