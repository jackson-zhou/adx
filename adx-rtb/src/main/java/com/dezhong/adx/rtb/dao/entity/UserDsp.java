package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (UserDsp)表实体类
 *
 * @author cjf
 * @since 2021-04-19 11:55:05
 */

@Data
@Builder
@TableName("web_user_dsp")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserDsp extends Model<UserDsp> {
    //dsp编号
    @TableId
    private Integer dspId;
    //账号编号
    private Integer accountId;
    //dsp名称
    private String dspName;
    private Integer dspType;
    //竞价地址
    private String bidUrl;
    //dsp加密密钥
    private String ekey;
    //dsp价格宏
    private String priceMacro;


    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    protected Serializable pkVal() {
        return this.dspId;
    }
    }
