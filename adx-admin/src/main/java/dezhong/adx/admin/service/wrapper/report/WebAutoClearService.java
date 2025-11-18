package com.dezhong.adx.admin.service.wrapper.report;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dezhong.adx.admin.controller.bean.req.report.AddAutoClearReq;
import com.dezhong.adx.admin.controller.bean.req.report.GetAutoClearListReq;
import com.dezhong.adx.admin.controller.bean.req.report.ImportFielReq;
import com.dezhong.adx.admin.controller.bean.req.report.UpdateAutoClearReq;
import com.dezhong.adx.admin.controller.bean.res.report.GetAutoClearListRes;
import com.dezhong.adx.admin.dao.entity.WebAutoClear;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。
注意： income 为真实金额乘以1000万。(WebAutoClear)
 *
 * @author makejava
 * @since 2022-06-23 16:47:43
 */
public interface WebAutoClearService extends IService<WebAutoClear> {

    /**
     * 分页查询结算列表
     * @param req
     * @return
     */
    Page<GetAutoClearListRes> listPage(GetAutoClearListReq req);

    /**
     * 添加自动结算信息
     * @param req
     */
    void add(AddAutoClearReq req);

    /**
     * 更新自动结算信息
     * @param req
     */
    void update(UpdateAutoClearReq req);

    /**
     * 导入数据
     * @param req
     */
     String importData(MultipartFile req);

    /**
     * 数据自动结算
     * @param webAutoClear
     */
    void autoClear(WebAutoClear webAutoClear);

    /**
     * 下载批量导入模板
     * @param response
     */
    void downBatchTemplate(HttpServletResponse response);
}

