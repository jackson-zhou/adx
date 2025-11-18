package com.adx.admin.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件存储服务接口
 */
public interface StorageService {
    /**
     * 上传单个图片
     */
    String uploadSingleImage(MultipartFile multipartFile);

    /**
     * 上传多个图片
     */
    List<String> uploadImages(MultipartFile[] multipartFiles);

    /**
     * 上传文件
     */
    List<String> uploadFiles(MultipartFile[] multipartFiles);
}

