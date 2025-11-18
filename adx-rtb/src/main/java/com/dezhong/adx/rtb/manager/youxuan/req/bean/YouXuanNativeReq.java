package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:43
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanNativeReq {
    /**
     * native广告所需物料资产信息
     */
    private List<YouXuanAssetReq> assets;
    /**
     * 物料类型说明：
     *
     * 501：Native splash（也就是开屏和插屏广告）；必填： img主图。选填：desc描述，cta。开屏和插屏广告可填写该值。示例如下：
     * {
     * "layout": 501,
     * "assets" : [{
     * "id": 1,
     * "isrequired": 1, "img": {
     * "type": 3,
     * "win": 1080,
     * "hmin": 1920
     * }
     * }]
     * }
     *
     * 502：Banner（横幅广告）；必填： img主图，示例如下：
     * {
     * "layout": 502,
     * "assets" : [{
     * "id": 1,
     * "isrequired": 1, "img": {
     * "type": 3,
     * "win": 1080,
     * "hmin": 1920
     * }
     * }]
     *
     * }
     *
     * 1：Content Wall内容墙; 必填：title标题，icon图标， img主图。选填：desc描述，cta。
     *
     * 3：News Feed；必填：title标题，icon图标。选填：desc描述，cta。
     *
     * 6：Content Stream；必填：title标题，icon图标， img主
     * 图。选填：desc描述，cta。
     *
     * Layout为1.3.6时，优选广告平台会按照传入的asset对象进行广告返回。如需要两图一文的原生广告时，按如下传入即可，目前信息流广告统一填写 3 即可：
     * {
     *
     * "layout": 3,
     *
     * "assets" : [{
     *
     * "id": 1,
     *
     * "isrequired": 1, "img": {
     * "type": 3,
     *
     * "win": 640,
     *
     * "hmin": 360
     *
     * }
     *
     * },{
     *
     * "id": 2,
     *
     * "isrequired": 1, "img": {
     * "type": 3,
     *
     * "win": 640,
     *
     * "hmin": 640
     *
     * }
     *
     * },{
     *
     * "id": 3,
     *
     * "isrequired": 1, "title": {
     * "len": 24
     *
     * }
     *
     * },{
     *
     * "id": 4,
     *
     * 属性 "isrequired": 0, //icon图标，媒体可根据自身广告位
     * ，选择是否必须
     *
     * "img": {
     *
     * "type": 1,
     * "win": 320,
     *
     * "hmin": 320
     *
     * }
     *
     * }]
     *
     * }
     *
     * 503：信息流视频；必填： img图（主要为视频封面要求），video视频
     */
    private Integer layout;
}
