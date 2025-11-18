package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/07/04.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Header {
    private String key;
    private String value;
}
