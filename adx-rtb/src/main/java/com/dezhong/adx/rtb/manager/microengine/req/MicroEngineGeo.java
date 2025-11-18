package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * MicroEngine Geo
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEngineGeo {
    private Float lat;
    private Float lon;
    private Integer geotype;
    private String city;
}

