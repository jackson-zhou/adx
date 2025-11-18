package com.dezhong.adx.rtb.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.alibaba.fastjson.JSON;
import com.dezhong.adx.rtb.bean.SlotDspRule;
import com.dezhong.adx.rtb.bean.bid.*;
import com.dezhong.adx.rtb.config.properties.ReportUrl;
import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import com.dezhong.adx.rtb.index.impl.SlotDspIndex;
import com.dezhong.adx.rtb.util.AesUtil;
import com.dezhong.adx.rtb.util.ApplicationUtil;
import com.dezhong.adx.rtb.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @author by cjf on 2021/04/04.
 */
public class BaseBidAdapter {

    private static final List<String> blacklist = Arrays.asList("七猫", "免费小说", "小说", "阅读", "天天读书", "全本免费小说", "洋葱免费小说", "番茄", "阿里巴巴文学", "速看免费小说", "掌阅", "阅读器", "追书神器", "书旗小说", "天天阅读", "米读", "疯读", "淘小说", "读书", "追书", "看书", "得间", "听书", "连尚", "有声", "饭团探书", "动漫", "上错花轿", "重生");
    private static final List<String> BLACK_FINANCE_LIST = Arrays.asList("金融", "理财", "借贷", "分期", "基金", "白条", "贷款", "额度", "利率", "轻贷", "贷", "期货", "资金", "投资", "借款", "还款", "股票");
    private static final List<String> blacklistPkg = Arrays.asList("com.zhulang.reader", "com.mianfeia.book", "com.shuqi.controllerpad", "com.zhangyue.read.iReader", "com.wifi.reader.free", "com.zsmfxssc", "com.shuqi.controller", "com.immomo.mread", "com.ushaqi.zhuishushenqi.adfree", "com.ifeng.android", "com.ushaqi.zhuishushenqi", "com.wifi.reader", "com.aikan", "com.chaozh.iReaderFree15", "com.qq.reader", "com.lechuan.midunovel", "com.chaozh.iReaderFree", "com.nd.android.pandareader", "com.mianfeim.book", "com.duokan.reader", "com.mianfeizs.book", "com.linksure.tt", "com.exceed.novel", "com.kmxs.reader", "com.qidian.QDReader", "com.example.reader.main", "com.amazon.kindlefc", "com.esbook.reader", "com.yibasan.lizhifm", "com.netease.pris", "com.ximalaya.ting.android", "bubei.tingshu", "com.sogou.qudu", "com.android.comicsisland.activity", "com.tencent.weread", "com.dangdang.reader", "com.fantuantanshujbk", "com.sogou.novel", "com.baidu.yuedu", "com.book2345.reader", "com.anysoft.tyyd", "com.weibo.comic", "com.ophone.reader.ui", "com.wbxm.icartoon", "com.qq.ac.android", "com.kuaikan.comic", "com.luojilab.player", "com.douban.book.reader", "com.chineseall.reader", "com.remennovel", "com.bujiadian.txtnovel", "com.green.ibook", "com.tanran.txtfreenovelreader", "com.blue.ibook", "cc.lianzainove", "com.erdo.android.FJDXCartoon", "com.iqiyi.acg", "com.qiyi.video.reader", "com.comic.isaman", "com.comic.iyouman", "com.iyd.reader.ReadingJoy", "com.jiasoft.swreader", "com.biquge.book.noverls", "com.biquge.reader", "com.biqugexiaoshuoyueduqi.ebook.app", "com.lemeng.bikancartoon", "com.joyworks.boluofan", "cn.ibuka.manga.ui", "com.cliff", "com.changdu", "com.zhangchen.reader", "com.mallestudio.gugu.app", "com.infothinker.erciyuan", "cn.kidstone.cartoon", "com.huabenapp.danmei", "com.mengjun.Novel_Vest", "com.naver.linewebtoon.cn", "com.dmzj.manhua", "com.taptech.doufu", "com.faloo.BookReader4Android", "com.facetech.funvking", "com.kk.poem", "com.shuqi.contq3", "com.lianzainovel", "com.huabenapp", "com.cashcomic", "com.jjwxc.reader", "com.ihuayue.jingyu", "com.pcp", "com.kingreader.framework", "com.icomico.comi", "com.kuman.comic", "cn.kuwo.tingshu", "com.skyplatanus.crucio", "com.freereader.kankan", "com.kr_sdk.fiction", "cn.kdqbxs.reader", "com.ishugui", "com.mylafe.ttmh", "com.sina.book", "com.youwote.lishijie.acgfun", "com.wifi.reader.girl", "com.lqzw.ufn", "com.cn.maimeng", "com.ilike.cartoon", "com.comic.manhuatai", "com.wkbp.cartoon.mankan", "com.xmtj.mkz", "com.itcode.reader", "com.songheng.mopnovel", "com.dudiangushi.dudiangushi", "com.hisunflytone.android", "com.tadu.mitaoread", "com.mianfeia.book", "com.mfdzsc", "oppo.manhua4", "org.zyxymy.freeebook", "cc.kdqbxs.reader", "com.bluesky.novel", "com.shuqi.cont4", "com.lyb.c1", "com.huabenapp.free", "com.mfxskd", "com.tutuera.qbfree", "cn.mfxsqbyd.reader", "com.dz.mfxsqj", "op.xiaoshuotingshu1", "com.jrtd.mfydb", "com.qire.manhua", "com.qixiao.qrxs", "com.qidian.QDReader.cps", "com.cmyd.xuetang", "com.cmc.gentlyread", "com.haolan.comics", "cc.quanbennovel", "com.tataera.rtxtbook", "com.tataera.xiaoshuowang", "com.xueleme.qbread", "cc.quanben.novel", "com.ireadercity.xsmfdq", "com.lzj.shanyi", "com.comic.shenmanhua", "com.wyfc.writenovel", "com.mengjun.DanNovel", "com.ireadercity", "com.tadu.android", "com.itangyuan", "com.example.tiantang", "com.ttmfxs", "com.lectek.android.sfreader", "com.dz.wbmfxs", "com.netease.cartoonreader", "com.netease.snailread", "cn.wejuan.reader", "com.infinite.comic", "com.tadu.xiangcunread", "com.xyxs", "com.xxsyread", "com.xsmfdq", "com.cf.xinmanhua", "com.reader.firebird", "com.book.novel", "com.student.yuwen.yimilan", "com.u17.comic.phone", "com.shuqi.contq4", "com.zhangzhongyun.inovel", "com.comic.zrmh.kr", "cn.zymk.comic", "com.chineseall.singlebook", "cc.mianfeinovel", "com.mandongkeji.comiclover", "com.android.dushiread", "com.mfqbxs.reader", "com.fread.interestingnovel", "com.qbzsxs", "com.wstl.reader", "com.laikan.reader", "io.dushu.fandengreader", "cc.lianzainovel", "com.yuewen.yqacg", "com.kuangxiangciweimao.novel", "com.motie.motiereader", "com.unicom.zworeader.ui", "com.gzlok.papa.show", "com.medapp", "com.huizheng.tcyyhz", "sogou.mobile.sreader", "com.hongxiu.app", "com.aiyue.txtread", "com.sogou.reader.free", "com.tataera.novelreader", "com.mfyueduqi.book", "com.nacai.taose", "com.popalm.duizhuang", "com.tiange.grape", "com.jj.shows", "com.mianfeinovel", "com.quanben.novel", "com.tiange.multiwater", "com.weishang.qwapp", "com.hongju.qucc", "com.kanshu.ksgb.fastread.doudou", "com.smile.gifmaker", "com.ss.android.ugc.aweme", "cn.txtqbmfyd.reader", "cn.szbl.tcya", "com.youyuan.yhb88", "com.futuredo.quickdate", "com.sean.friends", "com.huizheng.tcxax", "com.xunyun.lanren", "com.mlkj.fjmajy", "com.dahongdazi.biao", "com.dlyicheng.fjmy", "com.wiscomwis.jimo", "com.dlgy.cp2", "com.mfmhdq.comic", "cn.qbmfrmxs.reader", "com.jifen.qukan", "cc.remennovel", "com.ssf.re", "com.dragon.read", "com.readertt.ttaishangyuedu", "com.ssf.reader", "com.jd.app.reader", "com.lianzai.reader", "com.shang.app.avlightnovel", "com.nine.NovelReader", "com.bishang.bsread", "com.snda.lantern.wifilocating", "com.yfax.android.zznovel", "com.lechuan.mdwz", "com.ll.fishreader", "com.cootek.crazyreader", "com.yuewen.cooperate.reader.free", "com.fymfxs.reader", "com.duokan.freereader", "com.chaozh.iReader.dj", "com.duokan.free", "com.android.dushiread", "fm.qingting.qtradio", "com.lwby.breader.ad", "com.dotreader.dnovel", "com.cootek.literature", "com.tadu.read", "com.novel.qing.free.bang", "cn.weli.novel", "net.weli.book", "com.shuman.jymfxs", "com.yiyue.xiuxiu", "com.qiyi.video.reader", "com.duokan.freereader", "com.ireaderchunse", "com.duokan.free", "com.duokan.freereader", "com.yueyou.adreader", "com.qihoo.ftreade", "com.esbook.reader", "com.bikann.mfxssk", "com.chaozh.xincao.only.sk", "com.chaozh.xincao", "com.xiaoshuo.yueluread", "com.tutu.android.reader", "com.ximalaya.ting.lite,cn.weli.novel", "com.chaozh.xincao.only.sk", "com.chaozh.xincao.jinyue");

    protected final static Logger log = LoggerFactory.getLogger(BaseBidAdapter.class);

    private static final Map<String, Integer> osvChart = new HashMap<>();

    static {
        osvChart.put("13.0", 33);
        osvChart.put("13", 33);
        osvChart.put("12", 31);
        osvChart.put("12.0", 31);
        osvChart.put("11", 30);
        osvChart.put("11.0", 30);
        osvChart.put("10", 29);
        osvChart.put("10.0.0", 29);
        osvChart.put("10.0", 29);
        osvChart.put("9", 28);
        osvChart.put("9.0", 28);
        osvChart.put("8.1.0", 27);
        osvChart.put("8.1", 27);
        osvChart.put("8.0.0", 26);
        osvChart.put("8.0", 26);
        osvChart.put("7.1.0", 25);
        osvChart.put("7.1.1", 25);
        osvChart.put("7.1.2", 25);
        osvChart.put("7.1.3", 25);
        osvChart.put("7.1", 25);
        osvChart.put("7.0", 24);
        osvChart.put("7.0.5", 24);
        osvChart.put("7.0.0", 24);
        osvChart.put("6", 23);
        osvChart.put("6.0", 23);
        osvChart.put("6.0.1", 23);
        osvChart.put("6.0.0", 23);
        osvChart.put("6.0.2", 23);
        osvChart.put("6.0.3", 23);
        osvChart.put("5.1.0", 22);
        osvChart.put("5.1", 22);
        osvChart.put("5.0.0", 21);
        osvChart.put("5", 21);
    }

    protected static List<HeaderUrl> getTrackerHeaderUrlEncode(BidRequest bidRequest, BidResponse bidResponse, TrackingHeader track) {
        incomeAutomaticSettlement(bidResponse);
        List<HeaderUrl> callback = new ArrayList<>();
        // 添加 DSP 监测链接
        if (CollectionUtil.isNotEmpty(track.getHeader_urls())) {
            callback.addAll(track.getHeader_urls().stream().filter(headerUrl -> StringUtils.hasText(headerUrl.getUrl())).collect(Collectors.toList()));
        }
        String reportUrl;
        ReportUrl reportData = ApplicationUtil.getBean(ReportUrl.class);
        switch (track.getEvent()) {
            case WIN:
                reportUrl = reportData.getWin();
                break;
            case IMP:
                reportUrl = reportData.getImp();
                break;
            case CLICK:
                reportUrl = reportData.getClk();
                break;
            default:
                reportUrl = reportData.getOther();
        }
        // 添加我们自己的监测链接
        String url = reportUrl +
                "&s=" + bidResponse.getSlot().getSlotId() + "_" + bidResponse.getSlot().getDspSlotId() +
                "&event=" + track.getEvent().getKey() +
                "&ext=" + packageExtData(bidRequest, bidResponse, track.getEvent());
        callback.add(HeaderUrl.builder().url(url).build());
        return callback;
    }

    protected static List<String> getTrackerUrlEncode(BidRequest bidRequest, BidResponse bidResponse, Track track) {
        incomeAutomaticSettlement(bidResponse);
        List<String> callback = new ArrayList<>();
        // 添加 DSP 监测链接
        if (CollectionUtil.isNotEmpty(track.getUrls())) {
            callback.addAll(track.getUrls().stream().filter(StringUtils::hasText).collect(Collectors.toList()));
        }
        String reportUrl;
        ReportUrl reportData = ApplicationUtil.getBean(ReportUrl.class);
        switch (track.getEvent()) {
            case WIN:
                reportUrl = reportData.getWin();
                break;
            case IMP:
                reportUrl = reportData.getImp();
                break;
            case CLICK:
                reportUrl = reportData.getClk();
                break;
            default:
                reportUrl = reportData.getOther();
        }
        // 添加我们自己的监测链接
        String url = reportUrl +
                "&s=" + bidResponse.getSlot().getSlotId() + "_" + bidResponse.getSlot().getDspSlotId() +
                "&event=" + track.getEvent().getKey() +
                "&ext=" + packageExtData(bidRequest, bidResponse, track.getEvent());
        if (EventTypeEnum.WIN.equals(track.getEvent()) && CollectionUtil.isNotEmpty(track.getUrls())) {
            try {
                callback.clear();
                url = url + "&redirect=" + URLEncoder.encode(track.getUrls().get(0), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        callback.add(url);
        return callback;
    }

    public static boolean matchBlackList(Object res, Creative creative) {
        String data = JSON.toJSONString(res);
        for (String item : blacklist) {
            if (data.contains(item)) {
                return true;
            }
        }
        if (StringUtils.hasText(creative.getAppPkg())) {
            for (String item : blacklistPkg) {
                if (creative.getAppPkg().contains(item)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean matchFinanceBlackList(Object res, Creative creative) {
        String data = JSON.toJSONString(res);
        for (String item : BLACK_FINANCE_LIST) {
            if (data.contains(item)) {
                return true;
            }
        }
        return false;
    }

    protected static List<String> macroSubstitution(List<String> callback, Map<String, MacroEnum> mappingResult) {
        if (CollectionUtils.isEmpty(callback)) {
            return null;
        } else if (CollectionUtil.isEmpty(mappingResult)) {
            return callback;
        }

        List<String> target = new ArrayList<>();
        for (String url : callback) {
            String data = url;
            for (String key : mappingResult.keySet()) {
                MacroEnum macro = mappingResult.get(key);
                if (ObjectUtils.isEmpty(macro)) {
                    continue;
                }
                data = data.replace(macro.getMarco(), key);
            }
            target.add(data);
        }
        return target;
    }

    /**
     * 封装回调信息 <p>
     * 封装顺序 {@link com.dezhong.adx.rtb.bean.LogData}
     *
     * @param bidRequest  BidRequest
     * @param bidResponse BidResponse
     * @param event       EventTypeEnum
     * @return 加密信息
     */
    private static String packageExtData(BidRequest bidRequest, BidResponse bidResponse, EventTypeEnum event) {
        Device device = bidRequest.getDevice();
        String date = LocalDateTimeUtil.format(LocalDateTime.now(), DatePattern.PURE_DATETIME_PATTERN);

        String dpClkSmt = "0";  //   1 表示有DP链接填充。
        String appPkg = " ";
        String dspAppName = " ";
        String keyword = " ";
        String oppoChannel = " ";
        String md5 = " ";
        if (!ObjectUtils.isEmpty(bidResponse.getCreative())) {
            if (StringUtils.hasText(bidResponse.getCreative().getDeeplink()) && EventTypeEnum.CLICK.equals(event)) {
                dpClkSmt = "1";  // 有DP填充。
            }
        }

        // 请求扩展字段有携带关键字。 获取创意中的应用信息。
        if (bidRequest.getImp().get(0).getExt() != null &&
                StringUtils.hasText(bidRequest.getImp().get(0).getExt().getQueryWord())) {
            keyword = bidRequest.getImp().get(0).getExt().getQueryWord();
            if (bidResponse.getCreative() != null) {
                appPkg = StringUtils.hasText(bidResponse.getCreative().getAppPkg()) ? bidResponse.getCreative().getAppPkg() : " ";
                dspAppName = StringUtils.hasText(bidResponse.getCreative().getAppName()) ? bidResponse.getCreative().getAppName() : " ";
                oppoChannel = StringUtils.hasText(bidResponse.getCreative().getOppoChannel()) ? bidResponse.getCreative().getOppoChannel() : " ";
                md5 = StringUtils.hasText(bidResponse.getCreative().getMd5()) ? bidResponse.getCreative().getMd5() : " ";
            }
        }

        StringJoiner extDataJoiner = new StringJoiner("_#_");
        // =============== 竞价信息 ===============
        extDataJoiner.add(bidResponse.getImpid())
                .add(bidResponse.getBidid())
                // =============== 应用信息 ===============
                .add(bidResponse.getSlot().getAppId() + "")
                .add(bidRequest.getApp().getName())
                .add(bidRequest.getApp().getBundle())
                .add(bidRequest.getApp().getVer())
                .add(device.getGeo() == null ? "" : StringUtil.checkNull(device.getGeo().getLat()))
                .add(device.getGeo() == null ? "" : StringUtil.checkNull(device.getGeo().getLon()))
                .add(device.getGeo() == null ? "" : StringUtil.checkNull(device.getGeo().getRegion()))
                .add(device.getGeo() == null ? "" : StringUtil.checkNull(device.getGeo().getCity()))
                // =============== 设备信息 ===============
                .add(device.getUa())
                .add(device.getIp())
                .add(device.getDevicetype().getIndex() + "")
                .add(device.getMake())
                .add(device.getModel())
                .add(device.getOs().getIndex())
                .add(device.getOsv())
                .add(device.getH() + "")
                .add(device.getW() + "")
                .add(bidResponse.getSw() + "")
                .add(bidResponse.getSh() + "")
                .add(device.getPpi() + "")
                .add(device.getDip() + "")
                .add(device.getCarrier() != null ? device.getCarrier().getIndex() + "" : "")
                .add(device.getConnectiontype() != null ? device.getConnectiontype().getIndex() + "" : "")
                .add(device.getDid())
                .add(device.getDidmd5())
                .add(device.getOaid())
                .add(device.getOaidmd5())
                .add(device.getMac())
                .add(device.getMacmd5())
                .add(device.getDpid())
                .add(device.getDpidmd5())
                .add(device.getIdfa())
                .add(device.getIdfamd5())
                .add(device.getCaid())
                .add(device.getOpenudid())
                .add(device.getIdfv())
                .add(device.getImsi())
                .add(device.getOrientation() != null ? device.getOrientation().getId() + "" : "")
                .add(device.getSsid())
                .add(device.getBssid())
                .add(device.getReferer())
                .add(device.getSerialno())
                .add(device.getSyst())
                .add(device.getRomv())
                // =============== 内部信息 ===============
                .add(bidResponse.getSlot().getChannelId() + "")
                .add(bidResponse.getSlot().getDspId() + "")
                .add(bidResponse.getSlot().getSlotId() + "")
                .add(bidResponse.getSlot().getDspSlotId() + "")
                .add(bidRequest.getUserId())
                .add(EventTypeEnum.IMP.equals(event) ? bidResponse.getBidPrice() + "" : "0")
                .add(EventTypeEnum.IMP.equals(event) ? bidResponse.getBasePrice() + "" : "0")
                .add(EventTypeEnum.IMP.equals(event) ? bidResponse.getRealBidPrice() + "" : "0")
                .add(date)
                .add(EventTypeEnum.IMP.equals(event) ? bidResponse.getWinPrice() + "" : "0")
                .add(EventTypeEnum.IMP.equals(event) ? bidResponse.getBidDspPrice() + "" : "0")
                // =============== 创意信息 ===============
                .add(bidResponse.getCreativeId() + "")
                .add(appPkg)
                .add(keyword)
                .add(dspAppName)
                .add(dpClkSmt)  // dp点击次数。 默认0  有DP响应就是1
                .add(oppoChannel)
                .add(md5)
                // =============== DAU配置标记 ===============
                .add(bidResponse.getDauConfId() + "");
        return AesUtil.encryptBase64(extDataJoiner.toString(), AesUtil.KEY);
    }

    /**
     * 生成创意唯一id
     *
     * @param creative
     * @return 唯一id
     */
    public static String getCreativeMd5(Creative creative) {
        StringJoiner target = new StringJoiner(",");
        if (CollectionUtil.isNotEmpty(creative.getImgUrl())) {
            for (String img : creative.getImgUrl()) {
                int finishIndex = !img.contains("?") ? img.length() : img.indexOf("?");
                target.add(img.substring(0, finishIndex));
            }
        }
        return DigestUtils.md5DigestAsHex(target.toString().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 获取竞价响应ID
     *
     * @return 竞价响应ID
     */
    protected static String getBidId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 计算 win_price (收入自动计算)
     */
    public static void incomeAutomaticSettlement(BidResponse bidResponse) {
        SlotDspIndex slotDspIndex = ApplicationUtil.getBean(SlotDspIndex.class);
        SlotDspRule slotDspRule = slotDspIndex.get(bidResponse.getSlot().getDspSlotId());
        if (bidResponse.getWinPrice() == null && bidResponse.getSlot().getDspSettlementType() == 0) {
            bidResponse.setWinPrice(slotDspRule.getCpmPrice());
        }
    }

    public static int matchOsl(String osv) {
        if (StringUtils.hasText(osv)) {
            return osvChart.getOrDefault(osv, 0);
        }
        return 0;
    }
}
