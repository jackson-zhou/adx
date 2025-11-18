package com.dezhong.adx.rtb.controller.meitu.enums;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.rtb.bean.Slot;
import com.dezhong.adx.rtb.bean.bid.Creative;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MeiTuAdaptationObject {
    public static String adapterStyle(Slot slot, List<String> adStyles, Creative creative){
        if (CollectionUtil.isEmpty(adStyles)){
            return "0";
        }
        List<String> adStyleTempList = new ArrayList<>();
        if (slot.getSlotTypeId() == 1){
            if (creative.getImgUrl().size() > 1 && StringUtils.hasText(creative.getTitle())){
                return "38";
            }else if (creative.getImgUrl().size() > 1 && !StringUtils.hasText(creative.getTitle()) && !StringUtils.hasText(creative.getTextDesc())){
                return "39";
            }else if (creative.getImgUrl().size() == 1 && StringUtils.hasText(creative.getTitle()) && StringUtils.hasText(creative.getTextDesc())){
                if (adStyles.contains("43")){
                    adStyleTempList.add("43");
                }
                if (adStyles.contains("90")){
                    adStyleTempList.add("90");
                }
                if (adStyles.contains("44")){
                    adStyleTempList.add("44");
                }
                Collections.shuffle(adStyleTempList);
                return adStyleTempList.get(0);
            }else if (creative.getImgUrl().size() == 1 && !StringUtils.hasText(creative.getTitle()) && !StringUtils.hasText(creative.getTextDesc())){
                if (adStyles.contains("57")){
                    adStyleTempList.add("57");
                }
                if (adStyles.contains("60")){
                    adStyleTempList.add("60");
                }
                if (adStyles.contains("56")){
                    adStyleTempList.add("56");
                }
                if (adStyles.contains("83")){
                    adStyleTempList.add("83");
                }
                Collections.shuffle(adStyleTempList);
                return adStyleTempList.get(0);
            }
        }else if (slot.getSlotTypeId() == 4 || StringUtils.hasText(creative.getVideoUrl())){
            if (StringUtils.hasText(creative.getVideoUrl())){
                if (adStyles.contains("22")){
                    adStyleTempList.add("22");
                }
                if (adStyles.contains("23")){
                    adStyleTempList.add("23");
                }
                Collections.shuffle(adStyleTempList);
                return adStyleTempList.get(0);
            }else if (CollectionUtil.isNotEmpty(creative.getImgUrl()) && !StringUtils.hasText(creative.getVideoUrl())){
                if (adStyles.contains("18")){
                    adStyleTempList.add("18");
                }
                if (adStyles.contains("97")){
                    adStyleTempList.add("97");
                }
                if (adStyles.contains("91")){
                    adStyleTempList.add("91");
                }
                if (adStyles.contains("92")){
                    adStyleTempList.add("92");
                }
                Collections.shuffle(adStyleTempList);
                return adStyleTempList.get(0);
            }
        }else if (slot.getSlotTypeId() == 3){
            if (CollectionUtil.isNotEmpty(creative.getImgUrl())){
                if (adStyles.contains("50")){
                    adStyleTempList.add("50");
                }
                if (adStyles.contains("82")){
                    adStyleTempList.add("82");
                }
            }
        }
        return "51";
    }


    public static void main(String[] args) {
        List<String> ad = new ArrayList<>();
        ad.add("aa");
        ad.add("ab");
        ad.add("ac");
        System.out.println(ad.contains("ab"));
    }
}
