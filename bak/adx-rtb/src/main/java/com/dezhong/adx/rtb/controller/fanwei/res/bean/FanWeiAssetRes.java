package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 12:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiAssetRes {
    /**
     * 资源类型，见2.2.1.3定义，指定类型后所对应的资源字段必须填充
     */
    private Integer type;
    /**
     * 见Image对象定义
     */
    private FanWeiImageRes image;
    /**
     * 见Video对象定义
     */
    private FanWeiVideoRes video;
    /**
     * 标题，type类型为标题时必须提供
     */
    private String title;
    /**
     * 描述，type类型为描述时必须提供
     */
    private String desc;
    /**
     * 见Image对象定义，type为图标类型时必须提供
     */
    private FanWeiImageRes icon;
}
