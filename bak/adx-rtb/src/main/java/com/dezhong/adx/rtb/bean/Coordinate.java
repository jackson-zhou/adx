package com.dezhong.adx.rtb.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/02/06.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coordinate {

    private int x;
    private int y;
    private int z;
}
