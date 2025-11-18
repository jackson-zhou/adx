package com.dezhong.adx.rtb.bean.util;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IPZone {
    private String ip;
    private String mainInfo;
    private String subInfo;
    private String province;
    private String city;

    public IPZone(final String ip) {
        this.ip = ip;
    }
}
