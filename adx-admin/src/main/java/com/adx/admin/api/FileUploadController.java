package com.adx.admin.api;

import com.adx.admin.service.StorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文件上传控制器
 */
@RestController
@RequestMapping("/common/upload")
@Tag(name = "文件上传", description = "文件上传接口")
@RequiredArgsConstructor
public class FileUploadController {

    private final StorageService storageService;

    @PostMapping("/image")
    @Operation(summary = "上传图片", description = "上传一个或多个图片文件到OSS")
    public ResponseEntity<Map<String, Object>> uploadImage(@RequestParam("file") MultipartFile[] files) {
        try {
            List<String> paths = storageService.uploadImages(files);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "上传成功");
            result.put("data", paths);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "上传失败: " + e.getMessage());
            return ResponseEntity.ok(result);
        }
    }

    @PostMapping("/file")
    @Operation(summary = "上传文件", description = "上传一个或多个文件到OSS")
    public ResponseEntity<Map<String, Object>> uploadFile(@RequestParam("file") MultipartFile[] files) {
        try {
            List<String> paths = storageService.uploadFiles(files);
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "上传成功");
            result.put("data", paths);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "上传失败: " + e.getMessage());
            return ResponseEntity.ok(result);
        }
    }
}

