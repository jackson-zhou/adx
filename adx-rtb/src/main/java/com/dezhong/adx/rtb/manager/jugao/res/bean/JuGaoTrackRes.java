package com.dezhong.adx.rtb.manager.jugao.res.bean;


import com.dezhong.adx.rtb.manager.jugao.enums.JuGaoTrackerTyepResEnum;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/03/18.
 */
@Data
public class JuGaoTrackRes {
    private JuGaoTrackerTyepResEnum tracktype;
    private List<String> urls;
}
