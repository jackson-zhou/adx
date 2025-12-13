package com.dezhong.adx.rtb.constant.enums;

import com.dezhong.adx.rtb.manager.RequestService;
import com.dezhong.adx.rtb.manager.baixun.BaiXunRequestServiceImpl;
import com.dezhong.adx.rtb.manager.dayima.DaYiMaRequestServiceImpl;
import com.dezhong.adx.rtb.manager.didi.DidiServiceImpl;
import com.dezhong.adx.rtb.manager.duomeng.DuoMengRequestServiceImpl;
import com.dezhong.adx.rtb.manager.fengfei.FengFeiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.guangdiantong.GuangDianTongRequestServiceImpl;
import com.dezhong.adx.rtb.manager.hongtudongli.HongTuDongLiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.jfzy.JfzyRequestServiceImpl;
import com.dezhong.adx.rtb.manager.jinyimu.JinYiMuRequestServiceImpl;
import com.dezhong.adx.rtb.manager.jugao.JuGaoRequestServiceImpl;
import com.dezhong.adx.rtb.manager.jumai.JuMaiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.kuaishou.KuaiShouRequestServiceImpl;
import com.dezhong.adx.rtb.manager.leyi.LeYiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.liuyi.LiuYiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.ltmb.LtmbRequestServiceImpl;
import com.dezhong.adx.rtb.manager.luoying.LuoYingRequestServiceImpl;
import com.dezhong.adx.rtb.manager.maihan.MaiHanRequestImpl;
import com.dezhong.adx.rtb.manager.meitu.MeiTuRequestServiceImpl;
import com.dezhong.adx.rtb.manager.microengine.MicroEngineRequestServiceImpl;
import com.dezhong.adx.rtb.manager.meiyue.MeiYueRequestServiceImpl;
import com.dezhong.adx.rtb.manager.mitu.MiTuRequestServiceImpl;
import com.dezhong.adx.rtb.manager.paijin.PaiJinRequestServiceImpl;
import com.dezhong.adx.rtb.manager.pdd.PddRequestServiceImpl;
import com.dezhong.adx.rtb.manager.puxing.PuXingRequestServiceImpl;
import com.dezhong.adx.rtb.manager.ruidifuer.RuiDiFuErRequestServiceImpl;
import com.dezhong.adx.rtb.manager.sanliuling.SanliulingRequestServiceImpl;
import com.dezhong.adx.rtb.manager.senle.SenLeRequestServiceImpl;
import com.dezhong.adx.rtb.manager.szyd.SZYDRequestServiceImpl;
import com.dezhong.adx.rtb.manager.tianzao.TianZaoRequestServiceImpl;
import com.dezhong.adx.rtb.manager.tongcheng.TongChengRequestServiceImpl;
import com.dezhong.adx.rtb.manager.tuia.TuiARequestServiceImpl;
import com.dezhong.adx.rtb.manager.unite.UniteRequestServiceImpl;
import com.dezhong.adx.rtb.manager.wangxiang.WangXiangRequestServiceImpl;
import com.dezhong.adx.rtb.manager.woke.WoKeRequestServiceImpl;
import com.dezhong.adx.rtb.manager.xiantui.XianTuiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.XiGuaWuXianNewRequestServiceImpl;
import com.dezhong.adx.rtb.manager.xingyunnew.XingYunNewRequestServiceImpl;
import com.dezhong.adx.rtb.manager.xzwx.XzwxRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yangyang.YangYangRequestServiceImp;
import com.dezhong.adx.rtb.manager.yidianzixun.YiDianZiXunRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yien.YiEnRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yiguang.YiGuangRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yimeng.YiMengRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yixin.YiXinRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yongqi.YongQiRequestServiceImpl;
import com.dezhong.adx.rtb.manager.youdao.YouDaoRequestServiceImpl;
import com.dezhong.adx.rtb.manager.youliangda.YouLiangDaRequestServiceImpl;
import com.dezhong.adx.rtb.manager.youxuan.YouXuanRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yuanjie.YuanJieRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yueke.YueKeRequestImpl;
import com.dezhong.adx.rtb.manager.yuesong.YueSongRequestServiceImp;
import com.dezhong.adx.rtb.manager.yunda.YunDaRequestServiceImpl;
import com.dezhong.adx.rtb.manager.yunxi.YunXiRequestServiceImp;
import com.dezhong.adx.rtb.manager.zhongmeng.ZhongMengRequestServiceImpl;
import com.dezhong.adx.rtb.manager.zixuan.ZiXuanRequestServiceImpl;
import com.dezhong.adx.rtb.manager.zuiyou.ZuiYouRequestServiceImpl;
import com.dezhong.adx.rtb.manager.zyyd.ZyydRequestServiceImpl;
import com.dezhong.adx.rtb.util.ApplicationUtil;

/**
 * @author by cjf on 2021/08/30.
 */
public enum SdDspEnum {

    DIDI(2001, "滴滴", ApplicationUtil.getBean(DidiServiceImpl.class)),
    YIDIANZIXUN(2002, "一点咨询", ApplicationUtil.getBean(YiDianZiXunRequestServiceImpl.class)),
    ZIXUAN(2003, "自旋", ApplicationUtil.getBean(ZiXuanRequestServiceImpl.class)),
    ZUIYOU(2004, "北京最右", ApplicationUtil.getBean(ZuiYouRequestServiceImpl.class)),
    YOUDAO(2005, "网易有道", ApplicationUtil.getBean(YouDaoRequestServiceImpl.class)),
    JUMAI(2006, "俱脉", ApplicationUtil.getBean(JuMaiRequestServiceImpl.class)),
    YIXIN(2007, "翼信", ApplicationUtil.getBean(YiXinRequestServiceImpl.class)),
    DAYIMA(2008, "大姨妈", ApplicationUtil.getBean(DaYiMaRequestServiceImpl.class)),
    KUAISHOU(2009, "快手", ApplicationUtil.getBean(KuaiShouRequestServiceImpl.class)),
    TENXUNLIANMENG(2010, "广点通", ApplicationUtil.getBean(GuangDianTongRequestServiceImpl.class)),
    JINYIMU(2011, "金易木", ApplicationUtil.getBean(JinYiMuRequestServiceImpl.class)),
    YOUXUAN(2012, "优选", ApplicationUtil.getBean(YouXuanRequestServiceImpl.class)),
    TIANZAO(2013, "甜枣", ApplicationUtil.getBean(TianZaoRequestServiceImpl.class)),
    //因代克斯与壹恩是同一家公司的程序
    YINDAIKESI(2014, "因代克斯", ApplicationUtil.getBean(YiEnRequestServiceImpl.class)),
    TUIA(2015, "推啊", ApplicationUtil.getBean(TuiARequestServiceImpl.class)),
    SENLE(2016, "森乐", ApplicationUtil.getBean(SenLeRequestServiceImpl.class)),
    YANGYANG(2017, "洋扬", ApplicationUtil.getBean(YangYangRequestServiceImp.class)),
    XIGUAWUXIAN(2018, "西瓜无限", ApplicationUtil.getBean(XiGuaWuXianNewRequestServiceImpl.class)),
    JUGAO(2019, "聚告", ApplicationUtil.getBean(JuGaoRequestServiceImpl.class)),
    YUESONG(2020, "悦松", ApplicationUtil.getBean(YueSongRequestServiceImp.class)),
    MAIHAN(2021, "麦晗", ApplicationUtil.getBean(MaiHanRequestImpl.class)),
    RUIDIFUER(2022, "瑞迪赋尔", ApplicationUtil.getBean(RuiDiFuErRequestServiceImpl.class)),
    YUNXI(2023, "云袭", ApplicationUtil.getBean(YunXiRequestServiceImp.class)),
    WOKE(2024, "沃氪", ApplicationUtil.getBean(WoKeRequestServiceImpl.class)),
    YUEKE(2025, "阅客", ApplicationUtil.getBean(YueKeRequestImpl.class)),
    JIALIANG(2026, "佳量", ApplicationUtil.getBean(YangYangRequestServiceImp.class)),
    MITU(2027, "觅途", ApplicationUtil.getBean(MiTuRequestServiceImpl.class)),
    XIANTUI(2028, "先推(第四范式)", ApplicationUtil.getBean(XianTuiRequestServiceImpl.class)),
    BAIXUN(2029, "百寻", ApplicationUtil.getBean(BaiXunRequestServiceImpl.class)),
    YOULIANGDA(2030, "优量达（亨鑫）", ApplicationUtil.getBean(YouLiangDaRequestServiceImpl.class)),
    PDD(2031, "拼多多", ApplicationUtil.getBean(PddRequestServiceImpl.class)),
    FENGFEI(2032, "凤飞（凤凰网）", ApplicationUtil.getBean(FengFeiRequestServiceImpl.class)),
    HONGTUDONGLI(2033, "鸿途动力", ApplicationUtil.getBean(HongTuDongLiRequestServiceImpl.class)),
    XINGFUHUI(2034, "幸福汇", ApplicationUtil.getBean(UniteRequestServiceImpl.class)),
    ZHIXING(2035, "广泽之行", ApplicationUtil.getBean(UniteRequestServiceImpl.class)),
    ZHANYUYIDONG(2036, "章鱼移动", ApplicationUtil.getBean(ZyydRequestServiceImpl.class)),
    MEITU(2037, "美图", ApplicationUtil.getBean(MeiTuRequestServiceImpl.class)),
    MICROENGINE(2000, "MicroEngine", ApplicationUtil.getBean(MicroEngineRequestServiceImpl.class)),
    TONGCHENG(2038, "同程", ApplicationUtil.getBean(TongChengRequestServiceImpl.class)),
    DUOMENG(2039, "多盟", ApplicationUtil.getBean(DuoMengRequestServiceImpl.class)),
    LEYI(2040, "乐奕", ApplicationUtil.getBean(LeYiRequestServiceImpl.class)),
    YUANJIE(2041, "原界", ApplicationUtil.getBean(YuanJieRequestServiceImpl.class)),
    PDDGF(2042, "拼多多", ApplicationUtil.getBean(PddRequestServiceImpl.class)),
    PUXING(2043, "普星", ApplicationUtil.getBean(PuXingRequestServiceImpl.class)),
    MEIYUE(2044, "美约", ApplicationUtil.getBean(MeiYueRequestServiceImpl.class)),
    LIUYI(2045, "六一", ApplicationUtil.getBean(LiuYiRequestServiceImpl.class)),
    YIMENG(2046, "邑盟", ApplicationUtil.getBean(YiMengRequestServiceImpl.class)),
    JFZY(2047, "金帆致远", ApplicationUtil.getBean(JfzyRequestServiceImpl.class)),
    YHUNDA(2048, "云达", ApplicationUtil.getBean(YunDaRequestServiceImpl.class)),
    MANXING(2049, "漫星", ApplicationUtil.getBean(XingYunNewRequestServiceImpl.class)),
    YIGUANG(2050, "忆广", ApplicationUtil.getBean(YiGuangRequestServiceImpl.class)),
    PAIJIN(2051, "派金", ApplicationUtil.getBean(PaiJinRequestServiceImpl.class)),
    XZWX(2052, "心智无限", ApplicationUtil.getBean(XzwxRequestServiceImpl.class)),
    LIANDAO(2053, "联道", ApplicationUtil.getBean(UniteRequestServiceImpl.class)),
    SZYD(2054, "数字悦动", ApplicationUtil.getBean(SZYDRequestServiceImpl.class)),
    WANGXIANG(2055, "旺翔", ApplicationUtil.getBean(WangXiangRequestServiceImpl.class)),
    ZHANQING(2056, "展晴", ApplicationUtil.getBean(JuMaiRequestServiceImpl.class)),
    YONGQI(2057, "甬祺", ApplicationUtil.getBean(YongQiRequestServiceImpl.class)),
    DONGMENG(2058, "众盟", ApplicationUtil.getBean(ZhongMengRequestServiceImpl.class)),
    LUOYING(2059, "落英", ApplicationUtil.getBean(LuoYingRequestServiceImpl.class)),
    LAITEMOBO(2060, "莱特魔比", ApplicationUtil.getBean(LtmbRequestServiceImpl.class)),
    SANLIULING(2061, "360", ApplicationUtil.getBean(SanliulingRequestServiceImpl.class)),
    ;

    private final Integer code;
    private final String desc;
    private final RequestService realize;

    SdDspEnum(Integer code, String desc, RequestService realize) {
        this.code = code;
        this.desc = desc;
        this.realize = realize;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public RequestService getRealize() {
        return realize;
    }

    public static RequestService match(Integer dspId) {
        SdDspEnum[] values = SdDspEnum.values();
        for (SdDspEnum value : values) {
            if (value.code.equals(dspId)) {
                return value.realize;
            }
        }
        return null;
    }

}
