package com.dezhong.adx.rtb.bean.bid;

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
public class HeaderUrl {
    private String url;
    private List<Header> headers;
}
