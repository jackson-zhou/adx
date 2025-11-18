package com.dezhong.adx.rtb.manager.microengine.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * MicroEngine PMP
 *
 * @author jackson
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MicroEnginePmp {
    private List<MicroEngineDeal> deal;
}

