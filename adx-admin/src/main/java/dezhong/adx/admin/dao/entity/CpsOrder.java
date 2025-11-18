package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (CpsOrder)表实体类
 *
 * @author szl
 * @since 2024-01-24 15:47:49
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_cps_order")
@EqualsAndHashCode(callSuper = true)
public class CpsOrder extends Model<CpsOrder> {
    /** 主键id */
    @TableId
    private Integer id;
    /** 订单id */
    private String orderId;
    /** 应用id */
    private Long appId;
    /** 商品id */
    private String productId;
    /** 商品名称 */
    private String productName;
    /** 直播间达人昵称，仅直播间分销订单才会有该字段 */
    private String authorAccount;
    /** 结算方式, intersect为跨播，directIn为直推 */
    private String adsAttribution;
    /** 商品图片url */
    private String productImg;
    /** 总付款金额，单位分 */
    private Integer totalPayAmount;
    /** 支付成功时间 */
    private String paySuccessTime;
    /** 退款时间 */
    private String refundTime;
    /** 预估结算金额，单位分。如果有支付优惠，pay_goods_amount会略大于total_pay_amount */
    private Integer payGoodsAmount;
    /** 预估佣金收入，单位分 */
    private Float estimatedCommission;
    /** 推广费率，单位万分之一，10代表推广费率为0.10% */
    private Float splitRate;
    /** 售后状态，1-空，2-产生退款 */
    private Integer afterSalesStatus;
    /** PAY_SUCC:支付完成 REFUND:退款 SETTLE:结算。此状态代表商家确定会结算佣金 CONFIRM: 确认收货 */
    private String flowPoint;
    /** 结算时间 */
    private String settleTime;
    /** 确认收货时间 */
    private String confirmTime;
    /** 订单状态更新时间 */
    private String updateTime;
    /** 预估技术服务费，为pay_goods_amount*split_rate*0.1。 */
    private Integer estimatedTechServiceFee;
    /** 开发者在转链时自己上传的external_info */
    private String externalInfo;
    /** 分销类型名称：Live-直播间，ProductDetail-商品详情 */
    private String mediaTypeName;
    /** 额外添加的字段 分销类型 1-商品分销订单，2-直播间分销订单，3-活动类型订单 */
    private Integer orderType;
}

