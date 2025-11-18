package com.dezhong.adx.rtb.manager.meitu;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.meitu.req.MeiTuReq;
import com.dezhong.adx.rtb.manager.meitu.res.MeiTuRes;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @author Szl
 * @date 2022/1/4 17:55
 */
@Component
public class MeiTuRequestServiceImpl extends RequestService {
    @Resource
    private MeiTuParamAdapter meiTuParamAdapter;

    @Override
    @SentinelResource("MeiTuRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            MeiTuReq requestDTO = meiTuParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return new ArrayList<>();
            }
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("meitu_dsp slotId:{} req:{}", slot.getSlotId(), JSON.toJSONString(requestDTO));
            }
            Map<String, String> header = new HashMap<>();
            header.put("Content-Type", "application/json;charset=utf-8");
            header.put("Accept", "application/json;charset=utf-8");
            String content = NetUtil.httpPost(slot.getDspName(), slot.getBidUrl(), requestDTO, header);
//            String content = "{ \"request_id\": \"a9027b94-332e-4d67-acf9-aee55d7cc3cc\", \"status_code\": 2000, \"expiration_time\": 1656320322, \"impression\": { \"ad_id\": \"CgQxNzIyEgQ2NjU0\", \"ad_type\": \"44\", \"ad_target\": 1, \"creative\": { \"title\": \"这是素材标题\", \"description\": \"这是广告素材文字描述\", \"source\": \"\", \"button_text\": \"\", \"phone_num\": \"\", \"icon\": null, \"image\": { \"url\": \"https://img1.360buyimg.com/pop/jfs/t1/111228/18/7442/85819/5ec26adaEa9f65a0d/5d04a77f64c42f9f.jpg\", \"size\": 0, \"width\": 1080, \"height\": 1920 }, \"image_list\": [], \"video\": null, \"app\": null, \"landing_url\": \"https://ccc-x.jd.com/dsp/nc?ext=aHR0cHM6Ly9oNS5tLmpkLmNvbS9ybi8zTG1lTnVRRGZUMW5OOHFaUzRqWm9aUU1GZVY3L2luZGV4Lmh0bWw_UFRBRz0xNzA1MS45LjEmYWRfb2Q9MQ&log=nn8FBlUHazbihPO6Nav1a9GMZPRWa4TrU9fYGpCpumU9Bg2WYOnQH17yXUMv7nqhN68n0Mtq4EHvJ_hHMvwofiimtQpwqF37248tJAD0nQtsTjgqE7DPbMVO2Rs8urT8l8_nE2lcjtdQt8nP_eqkP--bXiyDlj4gj9OY-Bu94uryV_taZ4C2MSHFjrY-piM8tKc-AivkxxDwzfZJMbvynQgOqdM4fSqhk8s0-RcMLTUpzjQ2JJLYn_H5d0LbtLePgNh-IK8xeVL2VWwxt1AkE43cD0ipAWzrwJ5GN5mAZKqh8qdyav9_OFabJ7i6XeIUD3BWwhqpv24uneIL_WKzvGsXKI-o4_0SjLa08z8MV9ENRlHtT1qAbBkavqSvL5ggIUW8NItCve2S3dzP7eal00qDHtuhD-L3aRorn-QXHntb_t1I5JbvuRNbHkbTdA5GQnn15tzK905aC7iBa1cMavZ0oIv-cnNZy-d8DAx3jYK4Db5D1CjQeSja8cTThKKHXjCTx0LJ6684ApAXcQx1U6WGFhl1plNBX4mPrg56lTIzVA1js5MnvU0J1o63RbgC&v=404&kms_v=775_a1&ssp_test=\", \"deeplink_url\": \"openapp.jdmobile://virtual?params=%7B%22SE%22%3A%22ADC_RUkIEW8uJtbbvAn4bgYMLBVik7t%2FdZ4xt3vKc%2BNvLdxKvmD9X69tukWBS%2Byk1hY4RflV2aZVjv4E6%2BmIx08tU4R0lIOWYk3q2%2BiIqs2uG9kFDZAEYGkkZSMp12Od%2F%2BlVEgFhgoog7D6bBhUuu7uKY9%2BwqJXTH8ZZY29o03lzx4w%3D%22%2C%22action%22%3A%22to%22%2C%22category%22%3A%22jump%22%2C%22des%22%3A%22getCoupon%22%2C%22ext%22%3A%22%7B%5C%22ad%5C%22%3A%5C%22%5C%22%2C%5C%22ch%5C%22%3A%5C%22%5C%22%2C%5C%22shop%5C%22%3A%5C%22%5C%22%2C%5C%22sku%5C%22%3A%5C%22%5C%22%2C%5C%22ts%5C%22%3A%5C%22%5C%22%2C%5C%22uniqid%5C%22%3A%5C%22%7B%5C%5C%5C%22material_id%5C%5C%5C%22%3A%5C%5C%5C%222129521276%5C%5C%5C%22%2C%5C%5C%5C%22pos_id%5C%5C%5C%22%3A%5C%5C%5C%225521%5C%5C%5C%22%2C%5C%5C%5C%22sid%5C%5C%5C%22%3A%5C%5C%5C%22281_879ba3028d254954934979f47173e3cc_1%5C%5C%5C%22%7D%5C%22%7D%22%2C%22kepler_param%22%3A%7B%22channel%22%3A%222e3b9ecfb3a1465badbbbeb48df4140c%22%2C%22source%22%3A%22kepler-open%22%7D%2C%22m_param%22%3A%7B%22jdv%22%3A%22238571484%7Cmeituxiuxiu%7Ct_1001802371_2129521276_5521%7Cadrealizable%7C_2_app_0_34c0f7f17cbf4ff88a779c7923fa6781-p_5521%22%7D%2C%22sourceType%22%3A%22adx%22%2C%22sourceValue%22%3A%22meituxiuxiu_281%22%2C%22url%22%3A%22https%3A%2F%2Fccc-x.jd.com%2Fdsp%2Fnc%3Fext%3DaHR0cHM6Ly9oNS5tLmpkLmNvbS9ybi8zTG1lTnVRRGZUMW5OOHFaUzRqWm9aUU1GZVY3L2luZGV4Lmh0bWw_UFRBRz0xNzA1MS45LjEmYWRfb2Q9MQ%26log%3Dnn8FBlUHazbihPO6Nav1a9GMZPRWa4TrU9fYGpCpumU9Bg2WYOnQH17yXUMv7nqhN68n0Mtq4EHvJ_hHMvwofiimtQpwqF37248tJAD0nQtsTjgqE7DPbMVO2Rs8urT8l8_nE2lcjtdQt8nP_eqkP1XTtAAnGx_-4VVjcoc97ZUXvzmNG3mRIKMX2854NCcAL5nV9QwWXx5UERXdJ2YhKYlcHG3DvTQGXGTxFbV_3uhnmdRLcAUNldKu2Jc7oqKPTUoirvj_XsEMkcZRFjmycrBfeoiH-Lb9-Gyarr9jxjDW28L2QA4MmkidgXdyzG6TqGphjBNO1iNwln4y7TRdolhY3QdgurrnV2qnp0IwUDYRSltxuJB0Ayf7xiHiq_BpTv_77_nNt2v-q6qP-530PlbwX4UiYEEHqvHHpq3Rrx0VN3FkE1nY2ob3f1t-bJ4ipongPkL6203-GjgVID0Uzlu6qiXmVOJAz6Rn_iQXHB6NrSedspS0XjzzVIWPll5YHRSdoGZsTJAHupF0oJQuqz-RZoTsH9PRLQLd10TdSfEmCUeY4HfH_g1t1Z53YVmW9TWKMxcsXiL1ZNNkPYkw1CAqde9GjsLm4QTUkRGazBQ%26v%3D404%26kms_v%3D775_a1%26ssp_test%3D1%26SE%3D1%22%7D%0A\", \"monitor\": { \"show_url\": [ \"https://im-x.jd.com/dsp/np??ad_id=1722&creative_id=6654&ad_group_id=471&ts=__TIMESTAMP__&mt_link_source=exposure\", \"https://pre-api.ad.meitu.com/report/show?q=CiQ3MGMyODk4MC0zN2JhLTQzNzctOTQxZC05MjljNzQ5ODJjN2QSJGE5MDI3Yjk0LTMzMmUtNGQ2Ny1hY2Y5LWFlZTU1ZDdjYzNjYxobChlodHRwczovL3d3dy5nYWl0dWJhby5jb20vIhIIwuLllQYQutTllQYYutTllQYqPAoNMjAyLjEwNS45Ni45OBIG5Lit5Zu9GgUxMDE4NCIG5bm_5LicKgUxMDI0MDIG5rex5ZyzOgUxMDM1NTKaAgoFTWVpdHUSBk1QMTUwMxoRYzA6OWE6NzE6MmE6MmE6ZWQyDzg2MDI3MzAzMDAwNzM0MDoQOWNjZWVlMTQ2NmNlZDg1MUC4CEiAD1ABWAFiAzYuMGoCemhylgFNb3ppbGxhLzUuMCAoTGludXg7IEFuZHJvaWQgNi4wOyBNUDE1MDMgQnVpbGQvTVJBNThLOyB3dikgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgVmVyc2lvbi80LjAgQ2hyb21lLzQ0LjAuMjQwMy4xMTkgTW9iaWxlIFNhZmFyaS81MzcuMzaSAQwxOTIuMTY4LjIwLjKaAQgKBlVua25vd6ABAaoBCUdNVCswODowMDo4CghMTUExMjA5OBIP576O5Zu-5rWP6KeI5ZmoGhNjb20uYW5kcm9pZC5icm93c2VyIgY5LjEwLjBCBAgBEAJKDQjIARIIMTAwMDAwMDBS4wEKBm10X2RzcBIkNzBjMjg5ODAtMzdiYS00Mzc3LTk0MWQtOTI5Yzc0OTgyYzdkGgI1MSIEMTcyMioENjY1NDIDNjA1QghyZWFsdGltZUj0A1IBNloDcGljYghMTVAxMjMwNWpyNzcwOzcyODs3MzQ7NzM1OzcyNTs3OTA7MjMzX2Q7MjMyX2Q7MTk0X2Q7MjMwX2Q7MjI5X2Q7MjI0X2Q7MjIzX2Q7MjIyX2Q7MjE1X2Q7MjE0X2Q7MjA4X2Q7MjEwX2Q7MjIwX2Q7MjE5X2Q7MjIxX2Q7cgZtdC1kc3B6A0NQTVoEL2Fkc2IJTE1BQzEyMTM0ggESCg1haWxsYW5jZV9tb2RlEgEx\" ], \"click_url\": [ \"https://ccc-x.jd.com/dsp/nc?ext=nn8FBlUHazbihPO6Nav1a9GMZPRWa4TrU9fYGpCpumU9Bg2wqF37248tJAD0nQtsTjgqE7DPbMVO2Rs8urT8l8_nE2lcjtdQt8nP_eqkP--bXiyDlj4gj9OY-Bu94uryV_taZ4C2MSHFjrY-piM8tKc-AivkxxDwzfxeVL2VWwxt1AkE43cD9lZ-FAqqZz5hPkl3zfI_udIOpbr5eHAqrf11Oa-RyK2G-uLRT4IZBFjaKtwT-OgZQMhFDPJBxNS4mR-ToZbMkmXR8Kuj1_wzViG1cI_YSdx4yBudTRPu8VaCf2CaI1jOk2e0f48DrBIpde_7_qyGeIre4qo5CBNwcG_7odAUyJFPUrBNTQaegozkY6eBelRLrzZlRs60k0&v=404&kms_v=775_a1&ssp_test=1\", \"https://pre-api.ad.meitu.com/report/click?q=CiQ3MGMyODk4MC0zN2JhLTQzNzctOTQxZC05MjljNzQ5ODJjN2QSJGE5MDI3Yjk0LTMzMmUtNGQ2Ny1hY2Y5LWFlZTU1ZDdjYzNjYxobChlodHRwczovL3d3dy5nYWl0dWJhby5jb20vIhIIwuLllQYQutTllQYYutTllQYqPAoNMjAyLjEwNS45Ni45OBIG5Lit5Zu9GgUxMDE4NCIG5bm_5LicKgUxMDI0MDIG5rex5ZyzOgUxMDM1NTKaAgoFTWVpdHUSBk1QMTUwMxoRYzA6OWE6NzE6MmE6MmE6ZWQyDzg2MDI3MzAzMDAwNzM0MDoQOWNjZWVlMTQ2NmNlZDg1MUC4CEiAD1ABWAFiAzYuMGoCemhylgFNb3ppbGxhLzUuMCAoTGludXg7IEFuZHJvaWQgNi4wOyBNUDE1MDMgQnVpbGQvTVJBNThLOyB3dikgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgVmVyc2lvbi80LjAgQ2hyb21lLzQ0LjAuMjQwMy4xMTkgTW9iaWxlIFNhZmFyaS81MzcuMzaSAQwxOTIuMTY4LjIwLjKaAQgKBlVua25vd6ABAaoBCUdNVCswODowMDo4CghMTUExMjA5OBIP576O5Zu-5rWP6KeI5ZmoGhNjb20uYW5kcm9pZC5icm93c2VyIgY5LjEwLjBCBAgBEAJKDQjIARIIMTAwMDAwMDBS4wEKBm10X2RzcBIkNzBjMjg5ODAtMzdiYS00Mzc3LTk0MWQtOTI5Yzc0OTgyYzdkGgI1MSIEMTcyMioENjY1NDIDNjA1QghyZWFsdGltZUj0A1IBNloDcGljYghMTVAxMjMwNWpyNzcwOzcyODs3MzQ7NzM1OzcyNTs3OTA7MjMzX2Q7MjMyX2Q7MTk0X2Q7MjMwX2Q7MjI5X2Q7MjI0X2Q7MjIzX2Q7MjIyX2Q7MjE1X2Q7MjE0X2Q7MjA4X2Q7MjEwX2Q7MjIwX2Q7MjE5X2Q7MjIxX2Q7cgZtdC1kc3B6A0NQTVoEL2Fkc2IJTE1BQzEyMTM0ggESCg1haWxsYW5jZV9tb2RlEgEx\" ], \"download_begin_url\": [], \"download_succ_url\": [], \"install_begin_url\": [], \"install_succ_url\": [], \"deeplink_open_url\": [ \"https://im-x.jd.com/dsp/np?log=DAIhM4CxehvirQPRxuYuMGjDlfSgnBaW7NVHrbNuGj9PsSQXG9R8UOLL7gJsfFUgAhtg58SmHgCgCQDm0ObrpnTPTp8A8kguk0ncdcrmu22qSbB6z4bgDTIXbG-8CeB7XzYaNEApOdNtDkw_zfvBf4qTOywQe0J0AkPKUGe7gUeu3W0vURbUipGZ2JzNqfzESgmClb8YyKQpAS-CdyT6d8mzvlc5k2ZGuIbuvvLDuIItL6hUDwEw0Uno3zSuWuWIo6JarJ6ZElxFAzURu5i6PogKhKpcF8D0BSfjVMejBhRcB60cmGPXpLwkgalD9fPSG3_LImWizPrD5YL7vX4w4jmQ-ZPEdQbRh_lWUc5S-m9ytEd0Zkl1fHFNthIazOMJj-5BaITpJvziqy0FuG-FJUOc3LGsV8KQhW_Q-e2bgDxQjGEfQ36fbMlz3NtJce8wYN8imCXGKTtsqIXbRsudB0yWzwbJk9HIQeAh69uRIZ3tLbcX-dywo0N5kRjZ9dSOZbLiMZHdXqVxYxtvJYgSMoxXtyASy-lyzc1bbnmdKg_bJNL3eyYAvOFzchJBpgoSEKS_bPPWEq_vvm6ZIjKE3Q&v=404&kms_v=775_a1&seq=1&ssp_test=1&info=Kt8BCiYyODFfODc5YmEzMDI4ZDI1NDk1NDkzNDk3OWY0NzE3M2UzY2NfMRCaCSCZAiiaCTJIZjE4N2I2OTYtZGQ2MS00ZGNmLTk5NjAtMTVkZGYzY2I4NjIyZjE4N2I2OTYtZGQ2MS00ZGNmLTk5NjAtMTVkZGYzY2I4NjIyOKj9vsb0AkCAAkiRK1ABaPzUt_cHcAB6IGI1NjVkMDE5ZDI3OTUyOWNmZmQyOGJkOTdkMTQ5MWFmgAGAgAKKARJjb20ubWVpdHUubWVpcGFpbXaQAfzUt_cHgAIXigIEbjE0MA\", \"https://pre-api.ad.meitu.com/report/deeplinkopen?dpres=__DP_RESULT__&q=CiQ3MGMyODk4MC0zN2JhLTQzNzctOTQxZC05MjljNzQ5ODJjN2QSJGE5MDI3Yjk0LTMzMmUtNGQ2Ny1hY2Y5LWFlZTU1ZDdjYzNjYxobChlodHRwczovL3d3dy5nYWl0dWJhby5jb20vIhIIwuLllQYQutTllQYYutTllQYqPAoNMjAyLjEwNS45Ni45OBIG5Lit5Zu9GgUxMDE4NCIG5bm_5LicKgUxMDI0MDIG5rex5ZyzOgUxMDM1NTKaAgoFTWVpdHUSBk1QMTUwMxoRYzA6OWE6NzE6MmE6MmE6ZWQyDzg2MDI3MzAzMDAwNzM0MDoQOWNjZWVlMTQ2NmNlZDg1MUC4CEiAD1ABWAFiAzYuMGoCemhylgFNb3ppbGxhLzUuMCAoTGludXg7IEFuZHJvaWQgNi4wOyBNUDE1MDMgQnVpbGQvTVJBNThLOyB3dikgQXBwbGVXZWJLaXQvNTM3LjM2IChLSFRNTCwgbGlrZSBHZWNrbykgVmVyc2lvbi80LjAgQ2hyb21lLzQ0LjAuMjQwMy4xMTkgTW9iaWxlIFNhZmFyaS81MzcuMzaSAQwxOTIuMTY4LjIwLjKaAQgKBlVua25vd6ABAaoBCUdNVCswODowMDo4CghMTUExMjA5OBIP576O5Zu-5rWP6KeI5ZmoGhNjb20uYW5kcm9pZC5icm93c2VyIgY5LjEwLjBCBAgBEAJKDQjIARIIMTAwMDAwMDBS4wEKBm10X2RzcBIkNzBjMjg5ODAtMzdiYS00Mzc3LTk0MWQtOTI5Yzc0OTgyYzdkGgI1MSIEMTcyMioENjY1NDIDNjA1QghyZWFsdGltZUj0A1IBNloDcGljYghMTVAxMjMwNWpyNzcwOzcyODs3MzQ7NzM1OzcyNTs3OTA7MjMzX2Q7MjMyX2Q7MTk0X2Q7MjMwX2Q7MjI5X2Q7MjI0X2Q7MjIzX2Q7MjIyX2Q7MjE1X2Q7MjE0X2Q7MjA4X2Q7MjEwX2Q7MjIwX2Q7MjE5X2Q7MjIxX2Q7cgZtdC1kc3B6A0NQTVoEL2Fkc2IJTE1BQzEyMTM0ggESCg1haWxsYW5jZV9tb2RlEgEx\" ] } }, \"ecpm\": 500 }, \"pass_through_param\": \"\" }";
            if (StringUtil.isEmpty(content)) {
                return new ArrayList<>();
            } else if (flagLog){
                log.info("meitu_dsp,slot:{},res:{}", slot.getDspSlotCode(), content);
            }
            List<BidResponse> adxBidResponses = new ArrayList<>();
            MeiTuRes reponseDTO = JSON.parseObject(content, MeiTuRes.class);
            if (ObjectUtil.isNotEmpty(reponseDTO) && reponseDTO.getStatus_code().equals(2000) && ObjectUtil.isNotEmpty(reponseDTO.getImpression()) &&
                    ObjectUtil.isNotEmpty(reponseDTO.getImpression().getCreative()) && ObjectUtil.isNotEmpty(reponseDTO.getImpression().getCreative().getMonitor()) &&
                    CollectionUtil.isNotEmpty(reponseDTO.getImpression().getCreative().getMonitor().getShow_url())){
                adxBidResponses.add(meiTuParamAdapter.getResponse(requestDTO, reponseDTO, bidRequest, slot));
            }

            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[meitu_dsp] 花费时间(单位：毫秒)：" + endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行[meitu_dsp] 异常 message:{}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        return ObjectUtil.isNotEmpty(bidResponse.getWinPrice()) ? bidResponse.getWinPrice().toString() : "0";
    }
}
