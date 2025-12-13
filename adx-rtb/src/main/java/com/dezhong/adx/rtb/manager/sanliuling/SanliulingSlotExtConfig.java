package com.dezhong.adx.rtb.manager.sanliuling;

import lombok.Data;

/**
 * @author Binny
 */
@Data
public class SanliulingSlotExtConfig {
    /*	必填	string	url版本*/
    private String ver;
    /*	必填	string	应用 ID*/
    private String appId;
    /*	必填	广告位 ID*/
    private Integer adspaceId;
}
