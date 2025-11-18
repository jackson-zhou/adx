package com.dezhong.adx.rtb.dao.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 *
 *
 * @author by cjf on 2021/08/24.
 */
@Data
@Builder
@TableName("web_taobao_material")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TaobaoMaterial extends Model<TaobaoMaterial> {
    /** 主键 */
    @TableId
    private Integer id;
    /** dsp广告位编号 */
    private Integer dspSlotId;
    /** 任务编号 */
    private Integer taskId;
    /** 素材编号 */
    private String materialId;
    /** 淘宝广告位编号 */
    private Integer taobaoSlotId;
    /** 标题 */
    private String title;
    /** 描述 */
    private String textDesc;
    /** 淘宝广告位名称 */
    private String taobaoSlotName;
    /** app 编号 1：淘宝；2：天猫；3：闲  ⻥；4：⽀付宝；5：钉钉；6：躺平；7：淘宝特价版8：考拉海购9：直播读客(点淘)10：饿了么14：⻜猪28：盒⻢ */
    private Integer app;
    /** 图片地址，多个逗号分割 */
    private String imageUrls;
    /** 落地页 */
    private String landingPage;
    /** deeplink */
    private String deepLink;
    /** universal link */
    private String universalLink;
    /** 开始投放时间 */
    private String startTime;
    /** 结束投放时间 */
    private String endTime;
    /** 创建时间 */
    private String createTime;
    /** 修改时间 */
    private String updateTime;



}
