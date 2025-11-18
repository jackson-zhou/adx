package com.dezhong.adx.rtb.manager.yunxi.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public enum YunXiMacroEnum {
    PNT_DOWN_X(".SCRN_DOWN_X.", MacroEnum.PNT_DOWN_X, "相对与屏幕的（0,0)点坐标的点击实际位置(x,y); 代表点击触发 x 坐标的实际值  218"),
    PNT_DOWN_Y(".SCRN_DOWN_Y.", MacroEnum.PNT_DOWN_Y, "相对与屏幕的（0,0)点坐标的点击实际位置(x,y); 代表点击触发 y 坐标的实际值  388"),
    PNT_UP_X(".SCRN_UP_X.", MacroEnum.PNT_UP_X, "相对与屏幕的（0,0)点坐标的点击实际位置(x,y); 代表点击结束 x 坐标的实际值  218"),
    PNT_UP_Y(".SCRN_UP_Y.", MacroEnum.PNT_UP_Y, "相对与屏幕的（0,0)点坐标的点击实际位置(x,y); 代表点击结束 y 坐标的实际值  388"),
    DOWN_X(".AD_DOWN_X.", MacroEnum.DOWN_X, "相对与广告的（0,0)点坐标实际位置(x,y); 代表点击触发 x 坐标的实际值  183"),
    DOWN_Y(".AD_DOWN_Y.", MacroEnum.DOWN_Y, "相对与广告的（0,0)点坐标实际位置(x,y); 代表点击触发 y 坐标的实际值  164"),
    UP_X(".AD_UP_X.", MacroEnum.UP_X, "相对与广告的（0,0)点坐标实际位置(x,y); 代表点击结束 x 坐标的实际值  183"),
    UP_Y(".AD_UP_Y.", MacroEnum.UP_Y, "相对与广告的（0,0)点坐标实际位置(x,y); 代表点击结束 y 坐标的实际值  164"),
    TS(".UTC_TS.", MacroEnum.TS, "事件触发的ＵＴＣ时间（毫秒）  1495450162214"),
    TS_S(".UTC_TSS.", MacroEnum.TS_S, "事件触发的ＵＴＣ时间（秒）  1627955322"),
    AD_RE_DOWN_X(".AD_RE_DOWN_X.", null, "相对与广告的（0,0)点坐标相对位置(x,y); 代表点击触发 x 坐标的相对值（.SCRN_DOWN_X.除以广告位的实际宽度乘以1000，结果取整）  123"),
    AD_RE_DOWN_Y(".AD_RE_DOWN_Y.", null, "相对与广告的（0,0)点坐标相对位置(x,y); 代表点击触发 y 坐标的相对值（.SCRN_DOWN_Y.除以广告位的实际高度乘以1000，结果取整）  124"),
    AD_RE_UP_X(".AD_RE_UP_X.", null, " 相对与广告的（0,0)点坐标相对位置(x,y); 代表点击结束 x 坐标的相对值（.SCRN_UP_X.除以广告位的实际宽度乘以1000，结果取整）  125"),
    AD_RE_UP_Y(".AD_RE_UP_Y.", null, " 相对与广告的（0,0)点坐标相对位置(x,y); 代表点击结束 y 坐标的相对值（.SCRN_UP_Y.除以广告位的实际高度乘以1000，结果取整）  126"),
    MA_DOWN_X(".MA_DOWN_X.", null, "相对与素材的（0,0)点坐标实际位置(x,y); 代表点击触发 x 坐标的实际值  183"),
    MA_DOWN_Y(".MA_DOWN_Y.", null, "相对与素材的（0,0)点坐标实际位置(x,y); 代表点击触发 y 坐标的实际值  164"),
    MA_UP_X(".MA_UP_X.", null, " 相对与素材的（0,0)点坐标实际位置(x,y); 代表点击结束 x 坐标的实际值  183"),
    MA_UP_Y(".MA_UP_Y.", null, " 相对与素材的（0,0)点坐标实际位置(x,y); 代表点击结束 y 坐标的实际值  164"),
    UA(".UA.", null, "系统webview的user-agent"),
    DAPPNAME(".DAPPNAME.", null, "下载应用的包名"),
    LATITUDE(".LATITUDE.", MacroEnum.LATITUDE, "地理位置信息的纬度"),
    LONGITUDE(".LONGITUD.", MacroEnum.LONGITUDE, "地理位置信息的经度"),
    STARTTIME(".STARTTIME.", null, "视频开始播放时候的进度（秒），从头开始则为0"),
    ENDTIME(".ENDTIME.", null, " 视频结束播放时候的进度（秒），播放到结尾，则为总时长"),
    EVENTTIME(".EVENTTIME.", null, "视频监播事件(包括并不限于，视频点击、视频跳过)触发时的视频进度，秒"),
    CLICKAREA(".CLICKAREA.", null, "点击区域：1-广告素材；2-按钮 vivo 必须替换"),
    DLD_PHASE(".DLD_PHASE.", null, "下载阶段：1-开始下载，2-下载完成，3-开始安装，4-安装完成 vivo 必须替换"),
    CLICK_ID(".CLICK_ID.", null, "当act = 3 时需要替换请求 lp 链接中解析的 clickid 字段"),
    STAY_DURATION(".STAY_DURATION.", null, "视频页面停留时长，毫秒"),
    RATE(".RATE.", null, "视频监播事件发生时播放的百分比");
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YunXiMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (YunXiMacroEnum value : YunXiMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
