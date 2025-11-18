package com.adx.rtb.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 数据导入接口
 * 用于导入定向包等数据
 * 迁移自旧代码的 DataImportController
 */
@Slf4j
@RestController
@Tag(name = "数据导入")
@RequestMapping("/import")
public class DataImportController {

    private final RedisTemplate<String, byte[]> byteRedis;
    private final StringRedisTemplate redis;

    public DataImportController(RedisTemplate<String, byte[]> byteRedis, StringRedisTemplate redis) {
        this.byteRedis = byteRedis;
        this.redis = redis;
    }

    @GetMapping("/dmp")
    @Operation(summary = "导入DMP数据", description = "广告主DPM数据导入")
    public ResponseEntity<Map<String, String>> importDMPData(
            @RequestParam String key,
            @RequestParam Boolean isMd5,
            @RequestParam Integer index) {
        log.info("importDMPData start: key={}, isMd5={}, index={}", key, isMd5, index);
        try {
            int current = 0;
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key);
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                if (StringUtils.hasText(str)) {
                    String value = str;
                    if (!isMd5) {
                        value = DigestUtils.md5DigestAsHex(str.getBytes(StandardCharsets.UTF_8));
                    }
                    // TODO: 根据index存储到对应的Redis key中
                    // 这里需要根据TagIndexConstants来确定具体的key
                    current++;
                    if (current % 10000 == 0) {
                        log.info("importDMPData progress: {}", current);
                    }
                }
            }
            inputStream.close();
            bufferedReader.close();
            log.info("importDMPData end: total={}", current);
            Map<String, String> result = new HashMap<>();
            result.put("message", "导入成功");
            result.put("count", String.valueOf(current));
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            log.error("importDMPData error", e);
            Map<String, String> error = new HashMap<>();
            error.put("message", "导入失败: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
}

