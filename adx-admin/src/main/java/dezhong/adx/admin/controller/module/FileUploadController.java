package com.dezhong.adx.admin.controller.module;


import com.dezhong.adx.admin.service.helper.StorageHelper;
import com.dezhong.adx.admin.support.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@Api(value = "文件上传控制器", tags = "文件上传控制器")
public class FileUploadController {

    @Resource
    private StorageHelper storageService;

    @PostMapping(value = "/common/upload/image")
    @ApiOperation(value = "上传图片接口", httpMethod = "POST")
    public R<List<String>> uploadAppHandler(@RequestParam("file") MultipartFile[] multipartFiles) {
        return R.ok(storageService.uploadImagesHandler(multipartFiles));
    }


    @PostMapping(value = "/common/upload/file")
    @ApiOperation(value = "上传文件接口", httpMethod = "POST")
    public R<List<String>> uploadFile(@RequestParam("file") MultipartFile[] multipartFiles) {
        return R.ok(storageService.uploadFile(multipartFiles));
    }
}
