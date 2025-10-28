package com.dezhong.adx.rtb.manager.yien.enums;

/**
 * @author by Szl on 2022/01/24.
 */
public class YiEnMatchObject {
    public static String matchTrack(Integer track) {
        switch (track) {
            case 1:
                return "IMP";
            case 2:
                return "CLICK";
            case 3:
                return "DOWN_START";
            case 4:
                return "DOWN_END";
            case 5:
                return "INSTALL_START";
            case 6:
                return "INSTALL_END";
            case 8:
                return "CLOSE";
            case 16:
                return "DP_SUCC";
            case 17:
                return "DP_FAIL";
            case 31:
                return "VIDEO_START";
            case 32:
                return "VIDEO_ONE_QUARTER";
            case 33:
                return "VIDEO_HALF";
            case 34:
                return "VIDEO_THREE_QUARTER";
            case 35:
                return "VIDEO_END";
            case 36:
                return "VIDEO_SKIP";
            case 37:
                return "VIDEO_FULL";
            case 38:
                return "VIDEO_UNFULL";
            case 39:
                return "VIDEO_LOAD_SUCCESS";
            case 40:
                return "VIDEO_LOAD_FAIL";
            case 41:
                return "VIDEO_MUTE";
            case 42:
                return "VIDEO_UNMUTE";
            case 43:
                return "VIDEO_PAUSE";
            case 44:
                return "VIDEO_REPLAY";
            case 49:
                return "VIDEO_CLOSE";
            case 50:
                return "VIDEO_CLICK";
            default:
                return "";
        }
    }

    public static Integer position(Integer position){
        switch (position){
            case 1:
                return 1;
            case 2:
                return 5;
            case 4:
                return 3;
            default:
                return 4;
        }
    }

    public static Integer adSlotType(Integer slotTypeId) {
        switch (slotTypeId) {
            case 1:
                return 1;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 2;
            default:
                return 5;
        }
    }
}
