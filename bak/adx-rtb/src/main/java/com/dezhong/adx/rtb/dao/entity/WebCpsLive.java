package com.dezhong.adx.rtb.dao.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * (WebCpsLive)表实体类
 *
 * @author makejava
 * @since 2024-01-09 15:13:25
 */
@Data
@Builder
@TableName("web_cps_live")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WebCpsLive extends Model<WebCpsLive> {

   @TableId(type = IdType.AUTO)
   private Long id;
   /**
    * 直播间ID
    */     
   private String roomId;
   /**
    * 直播间名称昵称
    */     
   private String authorName;
   /**
    * 投放单价
    */
   private Long advertisingPrice;
   /**
    * 投放状态默认 0 未投放 1 投放
    */     
   private Integer advertisingStatus;
   /**
    * 应用ID
    */     
   private Integer appId;
   /**
    * 直播间主播open_id
    */
   private String authorOpenid;
   /**
    * 商品类别
    */
   private String productCategory;
   /**
    * 抖音deeplink
    */
   private String dyDeeplink;
   /**
    * 平均佣金率
    */
   private String averageCommissionRate;
   /**
    * 场均gmv
    */
   private String averageGmv;
   /**
    * 粉丝数量
    */
   private Integer fansNum;
   /**
    * 主播头像
    */
   private String authorPic;
   /**
    * 性别 male/ female/ 未知
    */
   private String gender;
   /**
    * 在线人数
    */
   private Integer onlineNum;
   /**
    * 开播时间戳
    */
   private Long startTime;
   /**
    * 活动状态 0 表示未活动 1 表示在活动
    */
   private Integer activeStatus;

   private String createTime;

   private String updateTime;

   private Integer isDeleted;
}

