package com.dezhong.adx.rtb.controller;

import com.dezhong.adx.rtb.constant.RedisConstants;
import com.dezhong.adx.rtb.constant.SystemConstants;
import com.dezhong.adx.rtb.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Hex;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;

/**
 * 数据导入接口，比如定向包
 *
 * @author by cjf on 2023/01/12.
 */
@Slf4j
@RestController
@RequestMapping("import")
public class DataImportController {

    @Resource(name = "byteRedisTemplate")
    private RedisTemplate<String, byte[]> byteRedis;
    @Resource
    private StringRedisTemplate redis;


    /**
     * 广告主DPM数据导入
     *
     * @param key   文件名称
     * @param isMd5 是否是md5值
     * @param index 人群包下标 TagIndexConstants
     */
    @GetMapping("dmp")
    public void importDMPData(@RequestParam String key,
                              @RequestParam Boolean isMd5,
                              @RequestParam Integer index) {
        log.info("importDMPData start");
        try {
            int current = 0;
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                byte[] userByte;
                if (isMd5) {
                    userByte = Hex.decodeHex(str);
                } else {
                    userByte = DigestUtils.md5Digest(str.getBytes(StandardCharsets.UTF_8));
                }
                BitSet bitSet = new BitSet();
                String userIdMd5 = new String(StringUtil.encodeHex(userByte));
                String ikey = RedisConstants.USER_DMP + StringUtil.hashModulo(userIdMd5, SystemConstants.USER_DPM_BUCKET);
                Object indexData = byteRedis.opsForHash().get(ikey, userByte);
                if (indexData != null) {
                    bitSet = BitSet.valueOf((byte[]) indexData);
                }
                bitSet.set(index, true);
                byteRedis.opsForHash().put(ikey, userByte, bitSet.toByteArray());
                current++;
                if (current % 10000 == 0) {
                    log.info("importDMPData imp key:{},current:{}", key, current);
                }
            }
            inputStream.close();
            bufferedReader.close();
        } catch (Exception e) {
            log.error("importDMPData error:{}", e.getMessage(), e);
        }
        log.info("importDMPData end");
    }

    @GetMapping("black")
    public void importBlackData(@RequestParam String key) {
        log.info("importBlackData start");
        try {
            FileInputStream inputStream = new FileInputStream("/opt/logs/" + key);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            String str;
            while ((str = bufferedReader.readLine()) != null) {
                redis.opsForHash().increment(RedisConstants.USER_BLACK + StringUtil.hashModulo(str,
                        SystemConstants.USER_BLACK_BUCKET), str, 60);
            }
            inputStream.close();
            bufferedReader.close();
        } catch (Exception e) {
            log.error("importBlackData error:{}", e.getMessage(), e);
        }
        log.info("importBlackData end");
    }

}
