package com.dezhong.adx.rtb.bean.bid;

import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/06.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Track {
    private EventTypeEnum event;
    private List<String> urls;
}
