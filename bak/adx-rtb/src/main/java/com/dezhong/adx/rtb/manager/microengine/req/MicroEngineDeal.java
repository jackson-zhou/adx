package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MicroEngine Deal
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineDeal {
    private String deal;
    private Integer price;
}

