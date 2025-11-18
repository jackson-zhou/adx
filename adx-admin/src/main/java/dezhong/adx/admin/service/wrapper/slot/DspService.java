package com.dezhong.adx.admin.service.wrapper.slot;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.dezhong.adx.admin.controller.bean.req.slot.*;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspSlotInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.GetOneDspInfoRes;
import com.dezhong.adx.admin.controller.bean.res.slot.SingleDspRes;
import com.dezhong.adx.admin.support.R;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * Created by Szl on 2021/10/9 16:08
 */
public interface DspService {
    /**
     * 添加Dsp信息
     * @param addDspReq
     */
    R<Object> addDspInfo(AddDspReq addDspReq);

    /**
     * 查询Dsp列表信息
     * @param getDspInfoReq
     * @return
     */
    Page<GetDspInfoRes> getDspInfoList(GetDspInfoReq getDspInfoReq);

    /**
     * 查询Dsp单条信息
     * @param DspId
     * @return
     */
    SingleDspRes getDspInfo(Integer DspId);

    /**
     * 修改Dsp信息
     * @param updateDspReq
     */
    R<Object> updateDspInfo(UpdateDspReq updateDspReq);


    /**
     * 查询DSP广告位列表
     * @param getDspSlotInfoReq
     * @return
     */
    Page<GetDspSlotInfoRes> getDspSlotList(GetDspSlotInfoReq getDspSlotInfoReq);

    /**
     * 获取单个id的dsp信息
     * @return
     */
    GetOneDspInfoRes getOneDspInfo(Integer dspSlotId);

    /**
     * 创建DSP广告位
     * @param addDspSlotInfoReq
     * @return
     */
    R<Object> addDspSlotInfo(AddDspSlotInfoReq addDspSlotInfoReq);

    /**
     * 修改DSP广告位
     * @param updateDspSlotInfoReq
     * @return
     */
    R<Object> updateDspSlotInfo(UpdateDspSlotInfoReq updateDspSlotInfoReq);

    /**
     * 删除多个或者单哥 已匹配的媒体
     */
    void deleteDspFlowInfo( DeleteFlowsReq deleteFlowsReq);

    /**
     * 修改dsp 广告状态
     */
    void  reviseDspState(ReviseDspState reviseDspState);

    void importDspSlot(MultipartFile file);

    /**
     * 批量创建DSP广告位模板
     * @param response
     */
    void downBatchTemplate(HttpServletResponse response);

    /**
     * 查询DSP广告位标签集合。
     * @return
     */
    List<String> getDspSlotTagList(GetTagReq req);
}
