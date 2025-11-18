package com.dezhong.adx.admin.service.helper;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.img.ImgUtil;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.dezhong.adx.admin.constant.enums.error.SystemErrorEnum;
import com.dezhong.adx.admin.properties.OssProperties;
import com.dezhong.adx.admin.support.exception.ServiceException;
import com.dezhong.adx.admin.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.awt.*;
import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author by cjf on 2021/09/27.
 */
@Slf4j
@Service
public class StorageHelper {

    @Resource
    private OssProperties ossProperties;

    /**
     * 上传单个图片路径
     *
     * @param multipartFile MultipartFile
     * @return String
     */
    public String uploadSingleImage(MultipartFile multipartFile) {
        List<String> path = uploadImagesHandler(new MultipartFile[]{multipartFile});
        if (CollectionUtils.isEmpty(path)) {
            return null;
        } else {
            return path.get(0);
        }
    }

    /**
     * 上传图片
     *
     * @param multipartFiles MultipartFile
     * @return List<String>
     */
    public List<String> uploadImagesHandler(MultipartFile[] multipartFiles) {
        OSS client = new OSSClientBuilder().build(ossProperties.getEndpoint(),
                ossProperties.getAccessKeyId(), ossProperties.getAccessKeySecret());
        try {
            String realPath = ossProperties.getImgSavePath() + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
            List<String> resultPath = new ArrayList<>(multipartFiles.length);
            for (MultipartFile multipartFile : multipartFiles) {
                String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
                String original = getFileExtensionName(multipartFile.getOriginalFilename());
                newFileName = !StringUtils.hasText(original) ? "/" + newFileName + ".jpg" : "/" + newFileName + "." + original;
                client.putObject(ossProperties.getBucket(), realPath + newFileName, multipartFile.getInputStream());
                resultPath.add(realPath + newFileName);
            }
            return resultPath;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.FILE_UPLOAD_ERROR, e);
        } finally {
            client.shutdown();
        }
    }


    /**
     * 上传文件
     *
     * @param multipartFiles uploadFile
     * @return List<String>
     */
    public List<String> uploadFile(MultipartFile[] multipartFiles) {
        OSS client = new OSSClientBuilder().build(ossProperties.getEndpoint(),
                ossProperties.getAccessKeyId(), ossProperties.getAccessKeySecret());
        try {
            String realPath = "file/" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
            List<String> resultPath = new ArrayList<>(multipartFiles.length);
            for (MultipartFile multipartFile : multipartFiles) {
                String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
                String original = getFileExtensionName(multipartFile.getOriginalFilename());
                newFileName = !StringUtils.hasText(original) ? "/" + newFileName + ".zip" : "/" + newFileName + "." + original;
                client.putObject(ossProperties.getBucket(), realPath + newFileName, multipartFile.getInputStream());
                resultPath.add(realPath + newFileName);
            }
            return resultPath;
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.FILE_UPLOAD_ERROR, e);
        } finally {
            client.shutdown();
        }
    }


    /**
     * 获取文件扩展名(不包含".")
     *
     * @param fileName 文件名
     * @return String
     */
    private static String getFileExtensionName(String fileName) {
        if ((fileName != null) && (fileName.length() > 0)) {
            int dot = fileName.lastIndexOf('.');
            if ((dot > -1) && (dot < (fileName.length() - 1))) {
                return fileName.substring(dot + 1);
            }
        }
        return fileName;
    }

    /**
     * 缩放图片
     *
     * @param imageUrl 图片路径
     * @param format   图片格式
     * @param w        缩放宽
     * @param h        缩放高
     * @return 路径
     * @throws IOException IOException
     */
    public String zoomImage(String imageUrl, String format, Integer w, Integer h) throws IOException {
        URL url = new URL(imageUrl);
        Image img = ImgUtil.scale(ImgUtil.getImage(url), w, h);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImgUtil.write(ImgUtil.toBufferedImage(img, format), format, ImgUtil.getImageOutputStream(os));
        InputStream is = new ByteArrayInputStream(os.toByteArray());
        String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
        return uploadSingleImage(new MockMultipartFile(newFileName + "." + format, is));
    }

    /**
     * 缩放图片
     *
     * @param imageUrl 图片路径
     * @param format   图片格式
     * @param quality  质量，数字为0~1（不包括0和1）表示质量压缩比，除此数字外设置表示不压缩
     * @return 路径
     * @throws IOException IOException
     */
    public String compressionImage(String imageUrl, String format, float quality) throws IOException {
        URL url = new URL(imageUrl);
        Image img = ImgUtil.getImage(url);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        ImgUtil.write(ImgUtil.toBufferedImage(img, format), format, ImgUtil.getImageOutputStream(os), quality);
        InputStream is = new ByteArrayInputStream(os.toByteArray());
        String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
        return uploadSingleImage(new MockMultipartFile(newFileName + "." + format, is));
    }

    /**
     * 下载素材
     *
     * @param url 链接
     * @return MultipartFile
     * @throws IOException IOException
     */
    public MultipartFile downloadMaterial(String url) throws IOException {
        String imageName = UUID.randomUUID().toString().replaceAll("-", "");
        URL uri = new URL(url);
        InputStream in = uri.openStream();
        return new MockMultipartFile(imageName, in);
    }


    /**
     * 将字符串生成 html
     *
     * @param content 内容
     * @param title   title
     * @return 路径
     */
    public String generateHtmlHandler(String content, String title) {
        String data = "<html> <head> <meta charset=\"utf-8\"> <title>" + title + "</title> </head> <body>" + content + "</body></html>";
        OSS client = new OSSClientBuilder().build(ossProperties.getEndpoint(),
                ossProperties.getAccessKeyId(), ossProperties.getAccessKeySecret());
        try {
            String realPath = "html/" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
            String newFileName = UUID.randomUUID().toString().replaceAll("-", "");
            newFileName = "/" + newFileName + ".html";
            client.putObject(ossProperties.getBucket(), realPath + newFileName, new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8)));
            return (realPath + newFileName);
        } catch (Exception e) {
            throw new ServiceException(SystemErrorEnum.FILE_UPLOAD_ERROR, e);
        } finally {
            client.shutdown();
        }
    }
}
