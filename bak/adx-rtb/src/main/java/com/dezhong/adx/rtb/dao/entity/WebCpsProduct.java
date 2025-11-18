package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (WebCpsProduct)表实体类
 *
 * @author makejava
 * @since 2024-01-09 15:13:25
 */
@Data
@Builder
@TableName("web_cps_product")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WebCpsProduct extends Model<WebCpsProduct> {

   @TableId(type = IdType.AUTO)
   private Long id;
   /**
    * 商品ID
    */
   private Long productId;
   /**
    * 商品标题
    */
   private String title;
   /**
    * 商铺ID
    */
   private Long shopId;
   /**
    * 商铺名称
    */
   private String shopName;
   /**
    * 投放状态默认 0 未投放 1 投放
    */
   private Integer advertisingStatus;
   /**
    * 应用ID
    */
   private Integer appId;
   /**
    * 商品图片可更换
    */
   private String cover;
   /**
    * 投放单价
    */
   private Long advertisingPrice;
   /**
    * 抖音deeplink
    */
   private String dyDeeplink;

   private String createTime;

   private String updateTime;

   private Integer isDeleted;
   /**
    * 商品价格
    */
   private Long price;
   /**
    * 有无库存  0 表示没有 1 表示有
    */
   private Integer inStock;
   /**
    * 商品链接
    */
   private String detailUrl;
   /**
    * 商品历史销量
    */
   private Integer sales;
   /**
    * 分佣比例
    */
   private Integer cosRatio;
   /**
    * 分佣金额
    */
   private Integer cosFee;
   /**
    * 是否有达人特殊佣金 0 表示没有 1表示有
    */
   private Integer isKolProduct;
   /**
    * 活动状态 0 表示未活动 1 表示在活动
    */
   private Integer activeStatus;
}

