package com.dezhong.adx.admin.controller.module.log;



import com.dezhong.adx.admin.service.wrapper.ontheorder.log.LogBidService;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;


/**
 * RTB 数据宽表(LogBid)表控制层
 *
 * @author Szl
 * @since 2022-02-14 18:43:51
 */
@RestController
@RequestMapping("logBid")
public class LogBidController {
    /**
     * 服务对象
     */
    @Resource
    private LogBidService logBidService;


}

