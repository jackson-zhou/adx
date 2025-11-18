package com.dezhong.adx.admin.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;


/**
 * web_dsp_link
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("web_dsp_link")
@EqualsAndHashCode(callSuper = true)
public class DspLink extends Model<DspLink> {
    /**
     * 投放链接编号
     */@TableId
    private Integer linkId;

    /**
     * dsp编号
     */
    private Integer dspId;

    /**
     * 平台：1-Android，2-IOS，3-Android+IOS，4-快应用
     */
    private Integer linkPlatform;

    /**
     * 链接名称
     */
    private String linkName;

    /**
     * 链接渠道号
     */
    private String linkChannel;

    /**
     * 投放链接
     */
    private String linkUrl;

    /**
     * 唤起链接
     */
    private String deeplink;

    /**
     * 备注
     */
    private String linkRemark;

    /**
     * 上报链接
     */
    private String reportUrl;

    /**
     * 扩展字段
     */
    private String linkExt;

    private Integer isDelete;


    /**
     * 创建时间
     */
    private String createTime;


    /**
     * 修改时间
     */
    private String updateTime;

    private static final long serialVersionUID = 1L;
}
