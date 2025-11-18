package com.dezhong.adx.rtb.bean.bid;

import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2024/07/04.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrackingHeader {
    private EventTypeEnum event;
    private List<HeaderUrl> header_urls;
}
