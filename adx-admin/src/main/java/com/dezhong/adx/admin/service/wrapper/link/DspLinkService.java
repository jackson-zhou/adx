package com.dezhong.adx.admin.service.wrapper.link;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.link.AddDspLinkReq;
import com.dezhong.adx.admin.controller.bean.req.link.GetDspLinkInfoReq;
import com.dezhong.adx.admin.controller.bean.req.link.UpdateDspLinkReq;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkNameRes;
import com.dezhong.adx.admin.controller.bean.res.link.GetDspLinkRes;

import java.util.List;

/**
 * @author by cjf on 2024/04/22.
 */
public interface DspLinkService {
    void addLink(AddDspLinkReq addLinkReq);

    void updateLink(UpdateDspLinkReq updateLinkReq);

    Page<GetDspLinkRes> getLinkList(GetDspLinkInfoReq getLinkInfoReq);

    List<GetDspLinkNameRes> getLinkName(Integer getLinkInfoReq);

    void deleteLink(Integer linkId);
}
