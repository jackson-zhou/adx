package com.dezhong.adx.rtb.manager.yidianzixun;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dezhong.adx.rtb.ErrorJSONRes;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.BidRequest;
import com.dezhong.adx.rtb.bean.bid.BidResponse;
import com.dezhong.adx.rtb.bean.bid.Device;
import com.dezhong.adx.rtb.controller.req.RequestGeneratorReq;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.yidianzixun.protobuf.YizxRtb;
import com.dezhong.adx.rtb.util.NetUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import com.google.protobuf.util.JsonFormat;
import org.apache.http.entity.ByteArrayEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.Resource;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;


/**
 * @author by cjf on 2021/09/22.
 */
@Component
public class YiDianZiXunRequestServiceImpl extends RequestService {

    @Resource
    private YiDianZiXunParamAdapter yiDianZiXunParamAdapter;

    @Override
    @SentinelResource("YiDianZiXunRequestServiceImpl")
    public List<BidResponse> bidding(BidRequest bidRequest, Slot slot) {
        try {
            long startTime = System.currentTimeMillis();
            List<BidResponse> adxBidResponses = new ArrayList<>();
            BasicBidRequest requestDTO = yiDianZiXunParamAdapter.getRequest(bidRequest, slot);
            if (requestDTO == null) {
                return adxBidResponses;
            }
            YizxRtb.BidRequest.Builder req = (YizxRtb.BidRequest.Builder) requestDTO.getPdFormat();
            boolean flagLog = bidRequest.isFlagLog();
            if (flagLog) {
                log.info("ydzx slotId:{} req:{}", slot.getSlotId(), StringUtil.pdJsonPrint(req));
            }
            YizxRtb.BidResponse responseDTO;
            byte[] content = NetUtil.protobuf(slot.getDspName(), slot.getBidUrl(), new ByteArrayEntity(req.build().toByteArray()));
            if (content == null) {
                return adxBidResponses;
            }
            responseDTO = YizxRtb.BidResponse.parseFrom(content);
            //String reqjson = "{  \"id\": \"3207cc7d-9de3-4f52-ace4-6e2e49ad356d\",  \"seatBid\": [{    \"bid\": [{      \"id\": \"57d6f4dd-795f-4721-a6f2-7c5651f56eec\",      \"price\": 3243,      \"nurl\": \"https://lx-upload-log.yidianzixun.com/open/win_notice?ext\\u003dCIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAGwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d\\u0026macro\\u003dv2\\u0026price\\u003d%%WIN_PRICE%%\",      \"ctype\": 2,      \"templateid\": 4,      \"adid\": \"2021062332\",      \"crid\": \"1723612933764123\",      \"curl\": \"https://www.chengzijianzhan.com/tetris/page/7001410145108951071/?is_pangolin_dsp\\u003d1\",      \"durl\": \"https://z.douyin.com/YYvm\",      \"title\": \"经典老歌500首，这首歌你还记得吗？\",      \"source\": \"穿山甲\",      \"aurl\": [\"http://sf6-be-pack.pglstatp-toutiao.com/obj/tos-cn-p-0051/b664d885cb70420186064b4ff53ae505\"],      \"murl\": [\"https://www.pangolin-dsp-toutiao.com/api/common/ads/win?extra\\u003d_mWDZ87SXnDTJ7BXzsbuS6PnEC1ZepKICf_fHqF-cxzyIs1zQ7Z5Xj5Oi6ak9zJW6i0WPf3KG6Xx1ru_kr4Wk4S7NTFU3SuSaM4fqpjgbrF5HlrHS5PG6xjgG4Gd3taMinfcSrrQfBIILTr53IYK-fjY8_g5p0mei_UizdL6Fmu1FlACk_KJDYdE-Z8z7h8PD5QD9m8TCnLSs6Hk84V7zAXVMZPcYacL46iRHBHjAafdr5eDLtNYHzHtN7cF9epqg6FE4NGJni-iCFG-mpxk4r2mqDRueN_KP8UzWIlaHSauDJAWMFTuYbwB701tSB-8Cb4SGiP2wGbOyy6JHhiMqt_utUYYrr5Funxt_2XSBET27XgExs4X8NfdVkI9b5Os6PNjdN2J8RgrFHnGqMt6moa9N9weM9uU5gAkxLBAfVLH363TpFk3cWR0JZYcYw_lZhTZ87Ej_aUAgOA4PTTkeuYlecigAKwCwbUM0_rXWLXeOqxk7kKeKvu8hS2HXVHW4cETm-kt423SgOG2E7Xjl1q1-TSBPjEwcxzScLEeMo2uGG6tzagHH6RtYSZlpWH9NNIAOAELJV2NnONloewgiQ6li3lfGfbImftxtZxsjhwgjFPQ0A8Jt0wFhsCLdGTOE3LukfsquGTh6MPcBgPyknTA0e-KmW2GJs64zQGHmCzQ5IB9_j_xdOzLaTt4PIcrec4v2a4zdrMeh5TXsYByUXsXFO8N0F5fJc6yOwgZ3K3XXbXW1RLU-to9LY5PalqrIIMPbK_AJfFHYy7zUndUuyl9WCmWj97wX0OeMiMi34C6zSkdgZH0B_dZBbrF34ucPPnidJlBdx8U-mxW0xbcsGnVHww0BE4c-K9rqjy2PNP2wUT_IV5xzVNat3LRGAbxl8UJ5ozmVYvmVy9VNP_0NEysFLtWBC0-OMIZGo2pqdySCy0Rc2_AXKZCfbD01uaoNxr0g6e5r5qAKlepoSeMtNTrShostcKH-ktkmTYyA1U0LhFOzBm9YnpujXiPAybift1dArj0vOfQLJTQ3otopEPuxU6cKakLFMvyFioATiaaxvdPgAYKeO4Yuvtt6cPZKaf8jHoy9btu_7W9LOmAyOBLVkBHHtTY-tPVprA5nRE_OKkuJFLwB02AG51g9sXaO153091NAjcAHHUTPiV7bCfme4oCCc1wg8H11ed_7I5zjiGQ0h0s-Vhg3FDQSRk29meGhBIYIkcsPyW9gc-GiQ_NT81BOcjcVajW3CnVuKqLVXNzzeN-HCuJwuHcI_CWKFLemI8ajjjFH35lAEflATPly7C_78CtQOrO59dDGyTX9iTlIQth9nxbzzfD1cQeMoADdEIvAGFZfJfamTc-ES2hXgOS-OHNHWkRZfH5QrqAO14qq977-5DueumnT7GGkeIJiKY8na5trWMS_qpt2WjavqC-YlnpbH8rJdA5nbjzKTUNPzwyb4PLq3tb0uKXDqzp6aKgNusZk2rCm0Dci8oHzSJ_6SV0iA_LoExbWU9MZFez9pS4FTCKfuphGjzbNEfbD2I4colW1Yz8ANjO4raAYnybaj-aLu2xawpl0poHeixt1_JwI86eWgXNGGQiWiyvPgYriqA4sAuT10IWDYKxw9EoiZTb4BEHCVZXRReWOJbGPR4UuoqDKf1o_Vl0A3oNlkaV4iyGvWHsaCb3A6K46NOKedAGqYChIl73BKMV4VwTV-Nld3bmLOGsVBbSuj74Nn2eYnCHyw6foNkDn-_FlBiL_bKp65F1m3cXtzRAx9_DzGN1g7jlOra9Q0kbN0ihLYZxQelbPf3wlkjBQaZpa1HF1mi04l2GoKWD9NnEi9OdsxYsY-AZGlPqQHp_bf6_tqAXZentXG-be0UjmS26_noKH-Ory6R0SEBpjB69iibPqh4qYmIQaEZxcNk-gX21zH-ppBl3q0lwediobszeAaldR3o-uh33llMuDo_deApiHMBwXgYCLfItzfvGhLTIRw8O9VMlYMHeeyK5KYGAe4-suzoPh_PkoYiGTIKDaY5FwCj97DNzuls9yywFODnb1duk6sMfUpHd0xNuGEysEBusbV1vJpZERk3O3gYoWQGpMqCe3lmFnkvADoJCcczpwoKf91BAs7BtYb6NWphKUf3GgVyrAGZJmw9S4Dwr-_13yuZ5eAdhGSPoEypEheLRIWS_Z23bD7uecSbg0ZGHmwhV8I52ozTTT07IIX3QvqL33iVm_6UXBVQntfv1Ytc4HfSzQa7wCjrqKrwiIRTz4teugWJN7UwNECJMZItxykzfCmjbksWnm63Zpa8K7rDkSwRrYYSaaK3zlFUc4j4cvw0GeONDqNfn0YvzzvUp59X8yIvRbG3t_Jy46wUEFp6lnZ_aKZ30OjKp2l1VI8-66kCt75VJy9dm6ZDyRMnkCz9ZUy9VaeMnuF6jTPE5aZsnvyBXlF74sY262qnfalxdLGudC6y_90gDW6F8Dl8aNpLt6FAD3_naPrXtzuCFcuOGMzqatd3X6OR45MlblfEk7A4igkr-fMxHZUyswuMIik2s_QVdQ4WUUBWsrTEH-mBkXdClIDjQpjPMFxjIlvXpLpjWCOuwjbdtNjNhVH_7rXSPs1RYTBffgqAbFq2TqsMj31M-ylzBeA02kCjQfW_qPSX4VpSZxFdsd_OhAK-RvduxEi71_nLJ3Q1Z1swfd-ufZ8GNdDfrQlZDOK2vs2jRhUXGda9BzBWcrX8Ul5y4cL0pdqGoPSm4KaaZkGuFkSyCQrd2O2Siign_eLO9YoEdQO3Tzl1t3WGJKkuU44eCmVoUixObQ1UyPdxWfZeBzz294zX4Gj7wnXtFizZ5RPxx6F_B4yweEOZrHtS-1myQan7wogGo_lqAtYNMcwJK1s5AIWRwRw4SWQPrWeH2G6T-h6WDMeBZ8en0GaJEhIecK3Gt3s6KjXsio6ufS9AfQA_Xgmlmjzka86XUlQB-2noQedeb89GLPY4xRBG_AFDHaw2AyrWij2dIv7fTaVuk9v9Ly_Z7almfGiunulsAZHU2yM6wL1Zlxg2kflbXRfEd7sGx2Tg7G4XolTghNxvGhrlu_ACAhw7K6FPQRF_GfBiIrDPgcS1rLCI9fkwlyvuhJrS1a0PrqU44QubIyJWWVJU4FgVo2XP17aq0TjtsPt85Kp8_ikiOgUfmVE9J0yzyCzA-DG_HqWbA3ILQZoTr1N5oR6mQ5JfNZCGXNIB8vaPnxvGBxd-schDHnhSd6vZPvk0Vun8t87iqk9w5anatKa4zh3Wd8BLLwcXbc88pb2YkQwcgPzoanYlrRK7dr6R3M1nDJl0LeYUnO2Gq0MbzT260FRO9T45Nq6cBlU77ZLcaCtjsyDdT0zVfZBilEA0kdUWiOW3MgcC8IpfNyIyhoQCe75bVBncM0TZY5fe8J7XkkgVFJIRbhqmTEA9Y1YHiDDOBHTS0KfqV34UTHDLHNjjXPRC5mbLe7L1PZtk_KIHwvv_y6F2vH4cx7Goc-io6Zef6VEURgP6XKoybLQ_K5n9YWZcYn3zUKDvsp8iwXnnNhmc9iZHS7-LNwY49hQl1OybeOjrTiMeM8B3xxWZ4JuuQkV7mOV3loomzigFFbNUinTnL3Zkd9i5kIeXT0vucY2xiJohUCz4jfZH34s22tVWX0L7kjUoxtBFKvXtE80oV7wYZevMf98TKuyhwKkOn4FzQJhS7OvZTpXQPjUO-akm8awPjqAi-mjLpnVn8fRwcjrJr-gWcl_ppPYbg7OrLD6gKZykX6gtE6kmyyT4LVDGjyVIPfG0u1i-9b_RYl8sblHSNg7hCn6QcCTqe9lNt0khtPVjwHTHpM6KGOd3G4FyeVkahjSHQ61mDLCTtPbeTYNR6gtgRX9HZLcQDqp9TtLS7CREutKxni2R8DVWLSg8hgIapcs3ofY_xEk_K1aaVGCPq9kiPbfLDnuqg4-wdL8_iplCfhKQxW5n2TRbbpPgfryg6Cb99e8FTLw--5JSrYcbrCAy0c3qQtpnTFaY13cudlkZMQFft-d78fJ6Sv5wKVsbO0OEjSsgtzsEppR7_5DLwPWQXIQFh6nH8FNMFDs1U_X_OabVR7unLA7ICaV4tgDnHVnq5eYmU2p_On4HHpuabVXXx1d45TQqoXP0DQafB-WCfDHkIYkkW2tWQrWgeiNYSpvIe7wJlsYmDiXzy1e0Uj4MYI6dGh1nX4c9mkgzlUfDpwqaxv13K8lmWTIyZi1A0X4pMmtgiyXg5KWr7Acu0HI3UgS_D96n9-nnfQs5L1xdUddQEytEkOOQZSZuQevW3CrSi83wlX5vwangnMS7GIl1hz2mcloWHtPvQqtrqJRdq4gSi2wSQ9iWBDIyHw3FS0wj8_xSZXc5kVTk9LvarUysGFREzxEY7F6E1TInsnPSw8xk-OLd9sI4m242iAtjeaP1jMMWmGbfUkItMYeaQGQSWs6R5kpKZ8qHngsZ_-5aG3jos3IIXYzIxCWSWd8Zzy5CIuf1YJRMMsMDg96aVWX520SDHwk_WEuSXznpdOz-GHS5KkfngpUUOmJTmTO7PIQ12txGbpCfBkWzX12wE5j-A9HBiszG9JRA49tQbAPA_wO0Q69fBdtMbPcu_l_3B_zEXS_L_AOudYLdy7M7FQ-6oWMlKPUIxEZVTuuWN3k_Q_IQPOVHJ83DBIGv5x2Q9CKssv9L0c3_gFYpO\\u0026price\\u003dNTdkNmY0ZGQ3OTVmNDcyMaqNwgIZcTPQUO6yBQ\\u003d\\u003d\", \"https://www.pangolin-dsp-toutiao.com/api/common/ads/show?extra\\u003d_mWDZ87SXnDTJ7BXzsbuS6PnEC1ZepKICf_fHqF-cxzyIs1zQ7Z5Xj5Oi6ak9zJW6i0WPf3KG6Xx1ru_kr4Wk4S7NTFU3SuSaM4fqpjgbrF5HlrHS5PG6xjgG4Gd3taMinfcSrrQfBIILTr53IYK-fjY8_g5p0mei_UizdL6Fmu1FlACk_KJDYdE-Z8z7h8PD5QD9m8TCnLSs6Hk84V7zAXVMZPcYacL46iRHBHjAafdr5eDLtNYHzHtN7cF9epqg6FE4NGJni-iCFG-mpxk4r2mqDRueN_KP8UzWIlaHSauDJAWMFTuYbwB701tSB-8Cb4SGiP2wGbOyy6JHhiMqt_utUYYrr5Funxt_2XSBET27XgExs4X8NfdVkI9b5Os6PNjdN2J8RgrFHnGqMt6moa9N9weM9uU5gAkxLBAfVLH363TpFk3cWR0JZYcYw_lZhTZ87Ej_aUAgOA4PTTkeuYlecigAKwCwbUM0_rXWLXeOqxk7kKeKvu8hS2HXVHW4cETm-kt423SgOG2E7Xjl1q1-TSBPjEwcxzScLEeMo2uGG6tzagHH6RtYSZlpWH9NNIAOAELJV2NnONloewgiQ6li3lfGfbImftxtZxsjhwgjFPQ0A8Jt0wFhsCLdGTOE3LukfsquGTh6MPcBgPyknTA0e-KmW2GJs64zQGHmCzQ5IB9_j_xdOzLaTt4PIcrec4v2a4zdrMeh5TXsYByUXsXFO8N0F5fJc6yOwgZ3K3XXbXW1RLU-to9LY5PalqrIIMPbK_AJfFHYy7zUndUuyl9WCmWj97wX0OeMiMi34C6zSkdgZH0B_dZBbrF34ucPPnidJlBdx8U-mxW0xbcsGnVHww0BE4c-K9rqjy2PNP2wUT_IV5xzVNat3LRGAbxl8UJ5ozmVYvmVy9VNP_0NEysFLtWBC0-OMIZGo2pqdySCy0Rc2_AXKZCfbD01uaoNxr0g6e5r5qAKlepoSeMtNTrShostcKH-ktkmTYyA1U0LhFOzBm9YnpujXiPAybift1dArj0vOfQLJTQ3otopEPuxU6cKakLFMvyFioATiaaxvdPgAYKeO4Yuvtt6cPZKaf8jHoy9btu_7W9LOmAyOBLVkBHHtTY-tPVprA5nRE_OKkuJFLwB02AG51g9sXaO153091NAjcAHHUTPiV7bCfme4oCCc1wg8H11ed_7I5zjiGQ0h0s-Vhg3FDQSRk29meGhBIYIkcsPyW9gc-GiQ_NT81BOcjcVajW3CnVuKqLVXNzzeN-HCuJwuHcI_CWKFLemI8ajjjFH35lAEflATPly7C_78CtQOrO59dDGyTX9iTlIQth9nxbzzfD1cQeMoADdEIvAGFZfJfamTc-ES2hXgOS-OHNHWkRZfH5QrqAO14qq977-5DueumnT7GGkeIJiKY8na5trWMS_qpt2WjavqC-YlnpbH8rJdA5nbjzKTUNPzwyb4PLq3tb0uKXDqzp6aKgNusZk2rCm0Dci8oHzSJ_6SV0iA_LoExbWU9MZFez9pS4FTCKfuphGjzbNEfbD2I4colW1Yz8ANjO4raAYnybaj-aLu2xawpl0poHeixt1_JwI86eWgXNGGQiWiyvPgYriqA4sAuT10IWDYKxw9EoiZTb4BEHCVZXRReWOJbGPR4UuoqDKf1o_Vl0A3oNlkaV4iyGvWHsaCb3A6K46NOKedAGqYChIl73BKMV4VwTV-Nld3bmLOGsVBbSuj74Nn2eYnCHyw6foNkDn-_FlBiL_bKp65F1m3cXtzRAx9_DzGN1g7jlOra9Q0kbN0ihLYZxQelbPf3wlkjBQaZpa1HF1mi04l2GoKWD9NnEi9OdsxYsY-AZGlPqQHp_bf6_tqAXZentXG-be0UjmS26_noKH-Ory6R0SEBpjB69iibPqh4qYmIQaEZxcNk-gX21zH-ppBl3q0lwediobszeAaldR3o-uh33llMuDo_deApiHMBwXgYCLfItzfvGhLTIRw8O9VMlYMHeeyK5KYGAe4-suzoPh_PkoYiGTIKDaY5FwCj97DNzuls9yywFODnb1duk6sMfUpHd0xNuGEysEBusbV1vJpZERk3O3gYoWQGpMqCe3lmFnkvADoJCcczpwoKf91BAs7BtYb6NWphKUf3GgVyrAGZJmw9S4Dwr-_13yuZ5eAdhGSPoEypEheLRIWS_Z23bD7uecSbg0ZGHmwhV8I52ozTTT07IIX3QvqL33iVm_6UXBVQntfv1Ytc4HfSzQa7wCjrqKrwiIRTz4teugWJN7UwNECJMZItxykzfCmjbksWnm63Zpa8K7rDkSwRrYYSaaK3zlFUc4j4cvw0GeONDqNfn0YvzzvUp59X8yIvRbG3t_Jy46wUEFp6lnZ_aKZ30OjKp2l1VI8-66kCt75VJy9dm6ZDyRMnkCz9ZUy9VaeMnuF6jTPE5aZsnvyBXlF74sY262qnfalxdLGudC6y_90gDW6F8Dl8aNpLt6FAD3_naPrXtzuCFcuOGMzqatd3X6OR45MlblfEk7A4igkr-fMxHZUyswuMIik2s_QVdQ4WUUBWsrTEH-mBkXdClIDjQpjPMFxjIlvXpLpjWCOuwjbdtNjNhVH_7rXSPs1RYTBffgqAbFq2TqsMj31M-ylzBeA02kCjQfW_qPSX4VpSZxFdsd_OhAK-RvduxEi71_nLJ3Q1Z1swfd-ufZ8GNdDfrQlZDOK2vs2jRhUXGda9BzBWcrX8Ul5y4cL0pdqGoPSm4KaaZkGuFkSyCQrd2O2Siign_eLO9YoEdQO3Tzl1t3WGJKkuU44eCmVoUixObQ1UyPdxWfZeBzz294zX4Gj7wnXtFizZ5RPxx6F_B4yweEOZrHtS-1myQan7wogGo_lqAtYNMcwJK1s5AIWRwRw4SWQPrWeH2G6T-h6WDMeBZ8en0GaJEhIecK3Gt3s6KjXsio6ufS9AfQA_Xgmlmjzka86XUlQB-2noQedeb89GLPY4xRBG_AFDHaw2AyrWij2dIv7fTaVuk9v9Ly_Z7almfGiunulsAZHU2yM6wL1Zlxg2kflbXRfEd7sGx2Tg7G4XolTghNxvGhrlu_ACAhw7K6FPQRF_GfBiIrDPgcS1rLCI9fkwlyvuhJrS1a0PrqU44QubIyJWWVJU4FgVo2XP17aq0TjtsPt85Kp8_ikiOgUfmVE9J0yzyCzA-DG_HqWbA3ILQZoTr1N5oR6mQ5JfNZCGXNIB8vaPnxvGBxd-schDHnhSd6vZPvk0Vun8t87iqk9w5anatKa4zh3Wd8BLLwcXbc88pb2YkQwcgPzoanYlrRK7dr6R3M1nDJl0LeYUnO2Gq0MbzT260FRO9T45Nq6cBlU77ZLcaCtjsyDdT0zVfZBilEA0kdUWiOW3MgcC8IpfNyIyhoQCe75bVBncM0TZY5fe8J7XkkgVFJIRbhqmTEA9Y1YHiDDOBHTS0KfqV34UTHDLHNjjXPRC5mbLe7L1PZtk_KIHwvv_y6F2vH4cx7Goc-io6Zef6VEURgP6XKoybLQ_K5n9YWZcYn3zUKDvsp8iwXnnNhmc9iZHS7-LNwY49hQl1OybeOjrTiMeM8B3xxWZ4JuuQkV7mOV3loomzigFFbNUinTnL3Zkd9i5kIeXT0vucY2xiJohUCz4jfZH34s22tVWX0L7kjUoxtBFKvXtE80oV7wYZevMf98TKuyhwKkOn4FzQJhS7OvZTpXQPjUO-akm8awPjqAi-mjLpnVn8fRwcjrJr-gWcl_ppPYbg7OrLD6gKZykX6gtE6kmyyT4LVDGjyVIPfG0u1i-9b_RYl8sblHSNg7hCn6QcCTqe9lNt0khtPVjwHTHpM6KGOd3G4FyeVkahjSHQ61mDLCTtPbeTYNR6gtgRX9HZLcQDqp9TtLS7CREutKxni2R8DVWLSg8hgIapcs3ofY_xEk_K1aaVGCPq9kiPbfLDnuqg4-wdL8_iplCfhKQxW5n2TRbbpPgfryg6Cb99e8FTLw--5JSrYcbrCAy0c3qQtpnTFaY13cudlkZMQFft-d78fJ6Sv5wKVsbO0OEjSsgtzsEppR7_5DLwPWQXIQFh6nH8FNMFDs1U_X_OabVR7unLA7ICaV4tgDnHVnq5eYmU2p_On4HHpuabVXXx1d45TQqoXP0DQafB-WCfDHkIYkkW2tWQrWgeiNYSpvIe7wJlsYmDiXzy1e0Uj4MYI6dGh1nX4c9mkgzlUfDpwqaxv13K8lmWTIyZi1A0X4pMmtgiyXg5KWr7Acu0HI3UgS_D96n9-nnfQs5L1xdUddQEytEkOOQZSZuQevW3CrSi83wlX5vwangnMS7GIl1hz2mcloWHtPvQqtrqJRdq4gSi2wSQ9iWBDIyHw3FS0wj8_xSZXc5kVTk9LvarUysGFREzxEY7F6E1TInsnPSw8xk-OLd9sI4m242iAtjeaP1jMMWmGbfUkItMYeaQGQSWs6R5kpKZ8qHngsZ_-5aG3jos3IIXYzIxCWSWd8Zzy5CIuf1YJRMMsMDg96aVWX520SDHwk_WEuSXznpdOz-GHS5KkfngpUUOmJTmTO7PIQ12txGbpCfBkWzX12wE5j-A9HBiszG9JRA49tQbAPA_wO0Q69fBdtMbPcu_l_3B_zEXS_L_AOudYLdy7M7FQ-6oWMlKPUIxEZVTuuWN3k_Q_IQPOVHJ83DBIGv5x2Q9CKssv9L0c3_gFYpO\\u0026price\\u003dNTdkNmY0ZGQ3OTVmNDcyMaqNwgIZcTPQUO6yBQ\\u003d\\u003d\", \"https://g.cn.miaozhen.com/x/k\\u003d2292551\\u0026p\\u003d88bLl\\u0026dx\\u003d__IPDX__\\u0026rt\\u003d2\\u0026pro\\u003ds\\u0026ns\\u003d__IP__\\u0026ni\\u003d__IESID__\\u0026v\\u003d__LOC__\\u0026xa\\u003d__ADPLATFORM__\\u0026tr\\u003d__REQUESTID__\\u0026vg\\u003d__AUTOPLAY__\\u0026nh\\u003d__AUTOREFRESH__\\u0026mo\\u003d__OS__\\u0026m0\\u003d__OPENUDID__\\u0026m0a\\u003d__DUID__\\u0026m1\\u003d__ANDROIDID1__\\u0026m1a\\u003d__ANDROIDID__\\u0026m2\\u003d__IMEI__\\u0026m4\\u003d__AAID__\\u0026m5\\u003d__IDFA__\\u0026m6\\u003d__MAC1__\\u0026m6a\\u003d__MAC__\\u0026m11\\u003d__OAID__\\u0026m14\\u003d__CAID__\\u0026m5a\\u003d__IDFV__\\u0026mn\\u003d__ANAME__\\u0026m5b\\u003d__IDFA1__\\u0026m11a\\u003d__OAID1__\\u0026m14a\\u003d__CAID1__\\u0026o\\u003d\", \"https://lx-upload-log.yidianzixun.com/monitor/v/CIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAGwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d?macro\\u003d0a1,f117.140.111.224,t1648549794657,f117.140.111.224,r1,v2\\u0026price\\u003d%%WIN_PRICE%%\"],      \"cmurl\": [\"https://www.pangolin-dsp-toutiao.com/api/common/ads/click?extra\\u003d_mWDZ87SXnDTJ7BXzsbuS6PnEC1ZepKICf_fHqF-cxzyIs1zQ7Z5Xj5Oi6ak9zJW6i0WPf3KG6Xx1ru_kr4Wk4S7NTFU3SuSaM4fqpjgbrF5HlrHS5PG6xjgG4Gd3taMinfcSrrQfBIILTr53IYK-fjY8_g5p0mei_UizdL6Fmu1FlACk_KJDYdE-Z8z7h8PD5QD9m8TCnLSs6Hk84V7zAXVMZPcYacL46iRHBHjAafdr5eDLtNYHzHtN7cF9epqg6FE4NGJni-iCFG-mpxk4r2mqDRueN_KP8UzWIlaHSauDJAWMFTuYbwB701tSB-8Cb4SGiP2wGbOyy6JHhiMqt_utUYYrr5Funxt_2XSBET27XgExs4X8NfdVkI9b5Os6PNjdN2J8RgrFHnGqMt6moa9N9weM9uU5gAkxLBAfVLH363TpFk3cWR0JZYcYw_lZhTZ87Ej_aUAgOA4PTTkeuYlecigAKwCwbUM0_rXWLXeOqxk7kKeKvu8hS2HXVHW4cETm-kt423SgOG2E7Xjl1q1-TSBPjEwcxzScLEeMo2uGG6tzagHH6RtYSZlpWH9NNIAOAELJV2NnONloewgiQ6li3lfGfbImftxtZxsjhwgjFPQ0A8Jt0wFhsCLdGTOE3LukfsquGTh6MPcBgPyknTA0e-KmW2GJs64zQGHmCzQ5IB9_j_xdOzLaTt4PIcrec4v2a4zdrMeh5TXsYByUXsXFO8N0F5fJc6yOwgZ3K3XXbXW1RLU-to9LY5PalqrIIMPbK_AJfFHYy7zUndUuyl9WCmWj97wX0OeMiMi34C6zSkdgZH0B_dZBbrF34ucPPnidJlBdx8U-mxW0xbcsGnVHww0BE4c-K9rqjy2PNP2wUT_IV5xzVNat3LRGAbxl8UJ5ozmVYvmVy9VNP_0NEysFLtWBC0-OMIZGo2pqdySCy0Rc2_AXKZCfbD01uaoNxr0g6e5r5qAKlepoSeMtNTrShostcKH-ktkmTYyA1U0LhFOzBm9YnpujXiPAybift1dArj0vOfQLJTQ3otopEPuxU6cKakLFMvyFioATiaaxvdPgAYKeO4Yuvtt6cPZKaf8jHoy9btu_7W9LOmAyOBLVkBHHtTY-tPVprA5nRE_OKkuJFLwB02AG51g9sXaO153091NAjcAHHUTPiV7bCfme4oCCc1wg8H11ed_7I5zjiGQ0h0s-Vhg3FDQSRk29meGhBIYIkcsPyW9gc-GiQ_NT81BOcjcVajW3CnVuKqLVXNzzeN-HCuJwuHcI_CWKFLemI8ajjjFH35lAEflATPly7C_78CtQOrO59dDGyTX9iTlIQth9nxbzzfD1cQeMoADdEIvAGFZfJfamTc-ES2hXgOS-OHNHWkRZfH5QrqAO14qq977-5DueumnT7GGkeIJiKY8na5trWMS_qpt2WjavqC-YlnpbH8rJdA5nbjzKTUNPzwyb4PLq3tb0uKXDqzp6aKgNusZk2rCm0Dci8oHzSJ_6SV0iA_LoExbWU9MZFez9pS4FTCKfuphGjzbNEfbD2I4colW1Yz8ANjO4raAYnybaj-aLu2xawpl0poHeixt1_JwI86eWgXNGGQiWiyvPgYriqA4sAuT10IWDYKxw9EoiZTb4BEHCVZXRReWOJbGPR4UuoqDKf1o_Vl0A3oNlkaV4iyGvWHsaCb3A6K46NOKedAGqYChIl73BKMV4VwTV-Nld3bmLOGsVBbSuj74Nn2eYnCHyw6foNkDn-_FlBiL_bKp65F1m3cXtzRAx9_DzGN1g7jlOra9Q0kbN0ihLYZxQelbPf3wlkjBQaZpa1HF1mi04l2GoKWD9NnEi9OdsxYsY-AZGlPqQHp_bf6_tqAXZentXG-be0UjmS26_noKH-Ory6R0SEBpjB69iibPqh4qYmIQaEZxcNk-gX21zH-ppBl3q0lwediobszeAaldR3o-uh33llMuDo_deApiHMBwXgYCLfItzfvGhLTIRw8O9VMlYMHeeyK5KYGAe4-suzoPh_PkoYiGTIKDaY5FwCj97DNzuls9yywFODnb1duk6sMfUpHd0xNuGEysEBusbV1vJpZERk3O3gYoWQGpMqCe3lmFnkvADoJCcczpwoKf91BAs7BtYb6NWphKUf3GgVyrAGZJmw9S4Dwr-_13yuZ5eAdhGSPoEypEheLRIWS_Z23bD7uecSbg0ZGHmwhV8I52ozTTT07IIX3QvqL33iVm_6UXBVQntfv1Ytc4HfSzQa7wCjrqKrwiIRTz4teugWJN7UwNECJMZItxykzfCmjbksWnm63Zpa8K7rDkSwRrYYSaaK3zlFUc4j4cvw0GeONDqNfn0YvzzvUp59X8yIvRbG3t_Jy46wUEFp6lnZ_aKZ30OjKp2l1VI8-66kCt75VJy9dm6ZDyRMnkCz9ZUy9VaeMnuF6jTPE5aZsnvyBXlF74sY262qnfalxdLGudC6y_90gDW6F8Dl8aNpLt6FAD3_naPrXtzuCFcuOGMzqatd3X6OR45MlblfEk7A4igkr-fMxHZUyswuMIik2s_QVdQ4WUUBWsrTEH-mBkXdClIDjQpjPMFxjIlvXpLpjWCOuwjbdtNjNhVH_7rXSPs1RYTBffgqAbFq2TqsMj31M-ylzBeA02kCjQfW_qPSX4VpSZxFdsd_OhAK-RvduxEi71_nLJ3Q1Z1swfd-ufZ8GNdDfrQlZDOK2vs2jRhUXGda9BzBWcrX8Ul5y4cL0pdqGoPSm4KaaZkGuFkSyCQrd2O2Siign_eLO9YoEdQO3Tzl1t3WGJKkuU44eCmVoUixObQ1UyPdxWfZeBzz294zX4Gj7wnXtFizZ5RPxx6F_B4yweEOZrHtS-1myQan7wogGo_lqAtYNMcwJK1s5AIWRwRw4SWQPrWeH2G6T-h6WDMeBZ8en0GaJEhIecK3Gt3s6KjXsio6ufS9AfQA_Xgmlmjzka86XUlQB-2noQedeb89GLPY4xRBG_AFDHaw2AyrWij2dIv7fTaVuk9v9Ly_Z7almfGiunulsAZHU2yM6wL1Zlxg2kflbXRfEd7sGx2Tg7G4XolTghNxvGhrlu_ACAhw7K6FPQRF_GfBiIrDPgcS1rLCI9fkwlyvuhJrS1a0PrqU44QubIyJWWVJU4FgVo2XP17aq0TjtsPt85Kp8_ikiOgUfmVE9J0yzyCzA-DG_HqWbA3ILQZoTr1N5oR6mQ5JfNZCGXNIB8vaPnxvGBxd-schDHnhSd6vZPvk0Vun8t87iqk9w5anatKa4zh3Wd8BLLwcXbc88pb2YkQwcgPzoanYlrRK7dr6R3M1nDJl0LeYUnO2Gq0MbzT260FRO9T45Nq6cBlU77ZLcaCtjsyDdT0zVfZBilEA0kdUWiOW3MgcC8IpfNyIyhoQCe75bVBncM0TZY5fe8J7XkkgVFJIRbhqmTEA9Y1YHiDDOBHTS0KfqV34UTHDLHNjjXPRC5mbLe7L1PZtk_KIHwvv_y6F2vH4cx7Goc-io6Zef6VEURgP6XKoybLQ_K5n9YWZcYn3zUKDvsp8iwXnnNhmc9iZHS7-LNwY49hQl1OybeOjrTiMeM8B3xxWZ4JuuQkV7mOV3loomzigFFbNUinTnL3Zkd9i5kIeXT0vucY2xiJohUCz4jfZH34s22tVWX0L7kjUoxtBFKvXtE80oV7wYZevMf98TKuyhwKkOn4FzQJhS7OvZTpXQPjUO-akm8awPjqAi-mjLpnVn8fRwcjrJr-gWcl_ppPYbg7OrLD6gKZykX6gtE6kmyyT4LVDGjyVIPfG0u1i-9b_RYl8sblHSNg7hCn6QcCTqe9lNt0khtPVjwHTHpM6KGOd3G4FyeVkahjSHQ61mDLCTtPbeTYNR6gtgRX9HZLcQDqp9TtLS7CREutKxni2R8DVWLSg8hgIapcs3ofY_xEk_K1aaVGCPq9kiPbfLDnuqg4-wdL8_iplCfhKQxW5n2TRbbpPgfryg6Cb99e8FTLw--5JSrYcbrCAy0c3qQtpnTFaY13cudlkZMQFft-d78fJ6Sv5wKVsbO0OEjSsgtzsEppR7_5DLwPWQXIQFh6nH8FNMFDs1U_X_OabVR7unLA7ICaV4tgDnHVnq5eYmU2p_On4HHpuabVXXx1d45TQqoXP0DQafB-WCfDHkIYkkW2tWQrWgeiNYSpvIe7wJlsYmDiXzy1e0Uj4MYI6dGh1nX4c9mkgzlUfDpwqaxv13K8lmWTIyZi1A0X4pMmtgiyXg5KWr7Acu0HI3UgS_D96n9-nnfQs5L1xdUddQEytEkOOQZSZuQevW3CrSi83wlX5vwangnMS7GIl1hz2mcloWHtPvQqtrqJRdq4gSi2wSQ9iWBDIyHw3FS0wj8_xSZXc5kVTk9LvarUysGFREzxEY7F6E1TInsnPSw8xk-OLd9sI4m242iAtjeaP1jMMWmGbfUkItMYeaQGQSWs6R5kpKZ8qHngsZ_-5aG3jos3IIXYzIxCWSWd8Zzy5CIuf1YJRMMsMDg96aVWX520SDHwk_WEuSXznpdOz-GHS5KkfngpUUOmJTmTO7PIQ12txGbpCfBkWzX12wE5j-A9HBiszG9JRA49tQbAPA_wO0Q69fBdtMbPcu_l_3B_zEXS_L_AOudYLdy7M7FQ-6oWMlKPUIxEZVTuuWN3k_Q_IQPOVHJ83DBIGv5x2Q9CKssv9L0c3_gFYpO\", \"https://e.cn.miaozhen.com/r/k\\u003d2292551\\u0026p\\u003d88bLl\\u0026dx\\u003d__IPDX__\\u0026rt\\u003d2\\u0026pro\\u003ds\\u0026ns\\u003d__IP__\\u0026ni\\u003d__IESID__\\u0026v\\u003d__LOC__\\u0026xa\\u003d__ADPLATFORM__\\u0026tr\\u003d__REQUESTID__\\u0026mo\\u003d__OS__\\u0026m0\\u003d__OPENUDID__\\u0026m0a\\u003d__DUID__\\u0026m1\\u003d__ANDROIDID1__\\u0026m1a\\u003d__ANDROIDID__\\u0026m2\\u003d__IMEI__\\u0026m4\\u003d__AAID__\\u0026m5\\u003d__IDFA__\\u0026m6\\u003d__MAC1__\\u0026m6a\\u003d__MAC__\\u0026m11\\u003d__OAID__\\u0026m14\\u003d__CAID__\\u0026m5a\\u003d__IDFV__\\u0026mn\\u003d__ANAME__\\u0026m5b\\u003d__IDFA1__\\u0026m11a\\u003d__OAID1__\\u0026m14a\\u003d__CAID1__\\u0026o\\u003d\", \"https://l.yidianzixun.com/r/CIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAKwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d?macro\\u003d0a1,f117.140.111.224,t1648549794657,f117.140.111.224,r1,v2\\u0026clickCoordX\\u003d__X__\\u0026clickCoordY\\u003d__Y__\"],      \"downsuccessurl\": [\"https://lx-upload-log.yidianzixun.com/monitor/download_success/CIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAGwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d?macro\\u003d0a1,f117.140.111.224,t1648549794657,f117.140.111.224,r1,v2\"],      \"playvideomurl\": [\"https://lx-upload-log.yidianzixun.com/ad_monitor/video_start/CIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAGwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d?macro\\u003d0a1,f117.140.111.224,t1648549794657,f117.140.111.224,r1,v2\"],      \"finishvideomurl\": [\"https://lx-upload-log.yidianzixun.com/ad_monitor/video_finish/CIkIEiQ1N2Q2ZjRkZC03OTVmLTQ3MjEtYTZmMi03YzU2NTFmNTZlZWMgASgBMOGm5qn9Lzi87dvDB0Cb6JbF3vOHA0hyUP___________wFYAmC_qNa5B2jQ8tkBcAF40PLZAYgB-PfFAZgBAqABAqoBEDlmOTA0MzRhOTQ2MzE5MGKyAVJodHRwczovL3d3dy5jaGVuZ3ppamlhbnpoYW4uY29tL3RldHJpcy9wYWdlLzcwMDE0MTAxNDUxMDg5NTEwNzEvP2lzX3BhbmdvbGluX2RzcD0xugEQc2hpZGFpemhpZGFfMTAzM8IBPHByb3ZpbmNlPTEyOyBwcm92aW5jZU5hbWU95bm_6KW_OyBjaXR5PTk5OyBjaXR5TmFtZT3ljZflroE7IMoBB3Vua25vd27SAQd1bmtub3du8gESGhAwM2JiN2YyOGMxYWEwM2U4-gEEd2lmaYoCOwoPMTE3LjE0MC4xMTEuMjI0SgZYaWFvbWlaIDA2OWJlNTI5ZDdiMjgyNDM5Y2NiMzA5MmQ3NmM1ZmMykAIBoAL498UBsgIVCgd1bmtub3duEgd1bmtub3duGgExwgKcAU1vemlsbGEvNS4wIChMaW51eDsgQW5kcm9pZCAxMDsgTUkgOCBCdWlsZC9RS1ExLjE5MDgyOC4wMDI7IHd2KSBBcHBsZVdlYktpdC81MzcuMzYgKEtIVE1MICBsaWtlIEdlY2tvKSBWZXJzaW9uLzQuMCBDaHJvbWUvODMuMC40MTAzLjEwMSBNb2JpbGUgU2FmYXJpLzUzNy4zNsoCCGV4Y2hhbmdl0gIPQ2h1YW5zaGFuamlhQXBp2gIIZXhjaGFuZ2XiAhJhcHBfbGF1bmNoX3N1Y2Nlc3PIAwGQBPj3xQGYBNDy2QGgBAGwBALIBPj3xQHQBAHYBALoBAHxBJqZmZmZmek_-QQAAAAAAADwP4IFCjIwMjEwNjIzMzI\\u003d?macro\\u003d0a1,f117.140.111.224,t1648549794657,f117.140.111.224,r1,v2\"],      \"video\": {        \"videoduration\": \"17\",        \"videourl\": \"http://v9-default.ixigua.com/fc2128fb7cf8df5e1cbe4e8be2db96f7/624429e1/video/tos/cn/tos-cn-ve-51-alinc2/f2c2d153ce19458994f0130eb7a12926/?a\\u003d297753\\u0026br\\u003d1883\\u0026bt\\u003d1883\\u0026cd\\u003d0%7C0%7C0%7C0\\u0026ch\\u003d0\\u0026cr\\u003d0\\u0026cs\\u003d0\\u0026cv\\u003d1\\u0026dr\\u003d3\\u0026ds\\u003d3\\u0026er\\u003d\\u0026ft\\u003dw.Vd.FFckag3-I\\u0026l\\u003d02164854792039500000000000000000000ffff0a9c2b1475d698\\u0026lr\\u003d\\u0026mime_type\\u003dvideo_mp4\\u0026net\\u003d0\\u0026pl\\u003d0\\u0026qs\\u003d0\\u0026rc\\u003dMzp0azs6ZjVqOTMzNDYzM0ApO2VlNjQ0NDtpNzU2PGg8PGdqbWVqcjRvZ2tgLS1kMDBzczIxNC1eNWFiLWIwYDM1MTY6Yw%3D%3D\\u0026vl\\u003d\\u0026vr\\u003d\",        \"logourl\": \"http://sf3-be-pack.pglstatp-toutiao.com/obj/ad-app-package/e2d90f70813ff0c247c8c754c7bd06cc\"      }    }]  }],  \"processtime\": \"169\"}";
            //YizxRtb.BidResponse.Builder builder = YizxRtb.BidResponse.newBuilder();
            //JsonFormat.parser().merge(reqjson, builder);
            //responseDTO = builder.build();
            if (CollectionUtil.isNotEmpty(responseDTO.getSeatBidList())) {
                if (flagLog){
                    log.info("ydzx,slot:{},bu:{} content:{}", slot.getDspSlotCode(), req.getApp().getBundle(), StringUtil.pdJsonPrint(responseDTO));
                }
                adxBidResponses.add(yiDianZiXunParamAdapter.getResponse(requestDTO, responseDTO.getSeatBid(0), bidRequest, slot));
            } else if (flagLog){
                log.info("ydzx,slot:{},content:{}", slot.getDspSlotCode(), StringUtil.pdJsonPrint(responseDTO));
            }
            long endTime = System.currentTimeMillis() - startTime;
            if (endTime > 300) {
                log.info("执行[ydzx：{}] 花费时间(单位：毫秒)：{}", slot.getDspId(), endTime);
            }
            return adxBidResponses;
        } catch (Exception e) {
            elog.error("执行 [ydzx：{}] 异常 message:{}", slot.getDspId(), e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }


    /**
     * 价格的加密机制 ：
     * A)生成"id={}&adid={}&crid={}&price={}&t={} "；{}为占位符需替换成具体值， 其 中 id 是检索 ID (BidRequest.id) ， adid 为广告 id
     * (BidResponse.SeatBid.Bid.adid)，crid 为创意 id (BidResponse.SeatBid.Bid.crid)，
     * price 为获胜价格，t 是毫秒时间戳
     * b) 把 a 步结果用星河 DSP 分配的私钥 secretKey 经 HmacSha1 编码，追加到 a
     * 步结果的后面，示例："id={}&adid={}&crid={}&price={}&t={}&ck={} "
     * c) 把 b 步结果使用分配的私钥 base64 经过 Base64 加密得到宏，
     * d) 加密方法和 demo 请参考附录-测试接入说明中的【3.win notice 上报】
     *
     * @param bidResponse BidResponse
     * @param slot        Slot
     * @return 字符串
     */

    @Override
    public String cryptoPrice(BidResponse bidResponse, Slot slot) {
        String secretKey = "jlxdRDzI0w7YYkSs3YI0fwaDalFUGPf5";
        String base64 = "9qEMOKphlFuni7RX3sLYez0ImfaZb61rCvBNGw8jd5JA2VPTtcS-WQDoH4ykUg_x";
        StringBuilder price = new StringBuilder();
        price.append("id=").append(bidResponse.getId());
        price.append("&adid=").append(bidResponse.getAdid());
        price.append("&crid=").append(bidResponse.getCrid());
        price.append("&price=").append(bidResponse.getWinPrice().toString());
        price.append("&t=").append(System.currentTimeMillis());
        String hMac = testHmacSha1(price.toString(), secretKey);
        price.append("&ck=").append(hMac);
        return testBase64(price.toString(), base64);
    }



    public static String testHmacSha1(String encryptText, String encryptKey) {
        try {
            //根据给定的字节数组构造一个密钥,第二参数指定一个密钥算法的名称
            SecretKey secretKey = new SecretKeySpec(encryptKey.getBytes(), "HmacSHA1");
            //生成一个指定 Mac 算法 的 Mac 对象
            Mac mac = Mac.getInstance("HmacSHA1");
            //用给定密钥初始化 Mac 对象
            mac.init(secretKey);

            byte[] text = encryptText.getBytes();
            //完成 Mac 操作
            byte[] bytes = mac.doFinal(text);
            return byte2String(bytes);
        } catch (Exception e) {
            System.out.println("error is " + e);
            return null;
        }
    }

    private static String byte2String(byte[] bytes) {
        StringBuilder sb = new StringBuilder(40);
        for (byte x : bytes) {
            if ((x & 0xff) >> 4 == 0) {
                sb.append("0").append(Integer.toHexString(x & 0xff));
            } else {
                sb.append(Integer.toHexString(x & 0xff));
            }
        }
        return sb.toString();
    }


    public static String testBase64(String text, String key) {

        String encodedText = null;
        try {
            final byte[] textByte = text.getBytes("UTF8");
            char[] toBase64 = key.toCharArray();
            encodedText = new String(encode(textByte, toBase64), "UTF8");

        } catch (Exception e) {
            System.out.println("error is " + e);
        }
        return encodedText;
    }

    public static byte[] encode(byte[] src, char[] toBase64) {
        int len = outLength(src.length);          // dst array size
        byte[] dst = new byte[len];
        int ret = encode0(src, 0, src.length, dst, toBase64);
        if (ret != dst.length) {
            return Arrays.copyOf(dst, ret);
        }
        return dst;
    }

    private static final int outLength(int srclen) {
        int len = 0;

        int n = srclen % 3;
        len = 4 * (srclen / 3) + (n == 0 ? 0 : n + 1);
        return len;
    }

    private static int encode0(byte[] src, int off, int end, byte[] dst, char[] toBase64) {
        char[] base64 = toBase64;
        int sp = off;
        int slen = (end - off) / 3 * 3;
        int sl = off + slen;
        int dp = 0;
        while (sp < sl) {
            int sl0 = Math.min(sp + slen, sl);
            for (int sp0 = sp, dp0 = dp; sp0 < sl0; ) {
                int bits = (src[sp0++] & 0xff) << 16 |
                        (src[sp0++] & 0xff) << 8 |
                        (src[sp0++] & 0xff);
                dst[dp0++] = (byte) base64[(bits >>> 18) & 0x3f];
                dst[dp0++] = (byte) base64[(bits >>> 12) & 0x3f];
                dst[dp0++] = (byte) base64[(bits >>> 6) & 0x3f];
                dst[dp0++] = (byte) base64[bits & 0x3f];
            }
            int dlen = (sl0 - sp) / 3 * 4;
            dp += dlen;
            sp = sl0;

        }
        if (sp < end) {               // 1 or 2 leftover bytes
            int b0 = src[sp++] & 0xff;
            dst[dp++] = (byte) base64[b0 >> 2];
            if (sp == end) {
                dst[dp++] = (byte) base64[(b0 << 4) & 0x3f];
            } else {
                int b1 = src[sp++] & 0xff;
                dst[dp++] = (byte) base64[(b0 << 4) & 0x3f | (b1 >> 4)];
                dst[dp++] = (byte) base64[(b1 << 2) & 0x3f];

            }
        }
        return dp;
    }

    @Override
    public JSONObject testBidding(RequestGeneratorReq req) throws Exception {

        YizxRtb.BidRequest.Builder dspReq = YizxRtb.BidRequest.newBuilder();
        try {
            JsonFormat.parser().merge(req.getJson(), dspReq);
        } catch (Exception e) {
            elog.error("JSON解析错误:{}", e.getMessage(), e);
            String errorInfo = com.dezhong.adx.rtb.util.StringUtil.getErrorInfo(e);
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("JSON解析错误！大概率是JSON字符串有问题！后面是具体错误信息",errorInfo)));
        }

        byte[] content = NetUtil.protobuf(req.getUserDsp().getDspName(), req.getUserDsp().getBidUrl(), new ByteArrayEntity(dspReq.build().toByteArray()));
        if (content == null) {
            return JSONObject.parseObject(JSON.toJSONString(new ErrorJSONRes("响应信息为空！请求有问题")));
        }
        YizxRtb.BidResponse res = YizxRtb.BidResponse.parseFrom(content);
        String print = JsonFormat.printer().preservingProtoFieldNames().print(res);
        return JSONObject.parseObject(StringUtil.pdJsonPrint(print));
    }
}
