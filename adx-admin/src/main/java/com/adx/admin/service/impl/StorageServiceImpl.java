package com.adx.admin.service.impl;

import com.adx.admin.config.OssProperties;
import com.adx.admin.service.StorageService;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 文件存储服务实现（阿里云OSS）
 */
@Slf4j
@Service
public class StorageServiceImpl implements StorageService {

    private final OssProperties ossProperties;

    public StorageServiceImpl(OssProperties ossProperties) {
        this.ossProperties = ossProperties;
    }

    @Override
    public String uploadSingleImage(MultipartFile multipartFile) {
        List<String> paths = uploadImages(new MultipartFile[]{multipartFile});
        if (CollectionUtils.isEmpty(paths)) {
            return null;
        }
        return paths.get(0);
    }

    @Override
    public List<String> uploadImages(MultipartFile[] multipartFiles) {
        OSS client = new OSSClientBuilder().build(
            ossProperties.getEndpoint(),
            ossProperties.getAccessKeyId(),
            ossProperties.getAccessKeySecret()
        );
        try {
            String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String realPath = ossProperties.getImgSavePath() + datePath;
            List<String> resultPaths = new ArrayList<>(multipartFiles.length);
            
            for (MultipartFile multipartFile : multipartFiles) {
                String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
                String original = getFileExtensionName(multipartFile.getOriginalFilename());
                newFileName = !StringUtils.hasText(original) 
                    ? "/" + newFileName + ".jpg" 
                    : "/" + newFileName + "." + original;
                
                try (InputStream inputStream = multipartFile.getInputStream()) {
                    client.putObject(ossProperties.getBucket(), realPath + newFileName, inputStream);
                    resultPaths.add(realPath + newFileName);
                }
            }
            return resultPaths;
        } catch (Exception e) {
            log.error("上传图片失败", e);
            throw new RuntimeException("上传图片失败: " + e.getMessage(), e);
        } finally {
            client.shutdown();
        }
    }

    @Override
    public List<String> uploadFiles(MultipartFile[] multipartFiles) {
        OSS client = new OSSClientBuilder().build(
            ossProperties.getEndpoint(),
            ossProperties.getAccessKeyId(),
            ossProperties.getAccessKeySecret()
        );
        try {
            String datePath = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String realPath = "file/" + datePath;
            List<String> resultPaths = new ArrayList<>(multipartFiles.length);
            
            for (MultipartFile multipartFile : multipartFiles) {
                String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
                String original = getFileExtensionName(multipartFile.getOriginalFilename());
                newFileName = !StringUtils.hasText(original) 
                    ? "/" + newFileName + ".zip" 
                    : "/" + newFileName + "." + original;
                
                try (InputStream inputStream = multipartFile.getInputStream()) {
                    client.putObject(ossProperties.getBucket(), realPath + newFileName, inputStream);
                    resultPaths.add(realPath + newFileName);
                }
            }
            return resultPaths;
        } catch (Exception e) {
            log.error("上传文件失败", e);
            throw new RuntimeException("上传文件失败: " + e.getMessage(), e);
        } finally {
            client.shutdown();
        }
    }

    private static String getFileExtensionName(String fileName) {
        if (fileName != null && fileName.length() > 0) {
            int dot = fileName.lastIndexOf('.');
            if (dot > -1 && dot < (fileName.length() - 1)) {
                return fileName.substring(dot + 1);
            }
        }
        return "";
    }
}

