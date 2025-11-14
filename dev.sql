/*
 Navicat Premium Data Transfer

 Source Server         : dev
 Source Server Type    : MySQL
 Source Server Version : 80028 (8.0.28)
 Source Host           : rm-2zed2a68127b6026hno.mysql.rds.aliyuncs.com:3306
 Source Schema         : foreign2

 Target Server Type    : MySQL
 Target Server Version : 80028 (8.0.28)
 File Encoding         : 65001

 Date: 14/08/2024 18:34:59
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for exet_app_info
-- ----------------------------
DROP TABLE IF EXISTS `exet_app_info`;
CREATE TABLE `exet_app_info`  (
  `app_id` int NOT NULL AUTO_INCREMENT COMMENT '应用编号 ',
  `wdj_id` int NULL DEFAULT NULL COMMENT '豌豆荚对应应用编号 ',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用名',
  `package_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包名',
  `app_type` int NULL DEFAULT 0 COMMENT '0 软件，1 应用',
  `catid` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用的一级分类 编号',
  `sub_catid` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用的二级分类 编号',
  `cat` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用的一级分类',
  `sub_cat` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用的二级分类',
  `tag` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签',
  `description` varchar(6000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用描述',
  `change_log` varchar(3000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新日志',
  `icon` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用图标地址',
  `screenshots` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用截图地址',
  `download` bigint NULL DEFAULT NULL COMMENT '应用下载总数',
  `deve_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开发者名称',
  `permissions` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '需要的权限',
  `permissions_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限url',
  `privacy_policy_url` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '隐私政策url',
  `version_code` int NULL DEFAULT NULL COMMENT '版本号',
  `version_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本名称',
  `size` int NULL DEFAULT NULL COMMENT '包大小，单位：字节',
  `url` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源 APK 的 URL',
  `md5` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源 APK 的 URL',
  `last_update_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最后修改时间',
  `info_update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '内容更新数据',
  PRIMARY KEY (`app_id`) USING BTREE,
  UNIQUE INDEX `un_adm_app_info_1`(`package_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '豌豆荚应用信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of exet_app_info
-- ----------------------------

-- ----------------------------
-- Table structure for log_bid
-- ----------------------------
DROP TABLE IF EXISTS `log_bid`;
CREATE TABLE `log_bid`  (
  `time_key_req` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的竞价请求时间(分钟)',
  `time_key_res` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的上报请求时间(分钟)',
  `time_hour_res` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `date_res` date NULL DEFAULT NULL COMMENT '数据对应的上报请求时间(天)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `app_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用名称',
  `app_bundle` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用包名',
  `app_ver` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用版本号',
  `imp_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '版位id',
  `bid_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'adx参与竞价id',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '广告受众id(优先device_did)',
  `lat` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '纬度',
  `lon` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '经度',
  `region` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地区',
  `city` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '城市',
  `ua` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'ua',
  `ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'IP地址',
  `rep_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报 header ip',
  `device_type` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '设备类型：0-未知，1-手机，2-平板',
  `device_make` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备制造商，例如 \"Apple\"',
  `device_model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备型号，例如 \"iphone\"',
  `device_os` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统(Android/IOS)',
  `device_osv` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统版本',
  `device_osl` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '安卓系统版本系统级别',
  `device_h` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕宽度, 像素',
  `device_w` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕高度, 像素',
  `device_ppi` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕尺寸, 像素',
  `device_dip` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '移动设备屏幕物理像素密度',
  `carrier` smallint UNSIGNED NULL DEFAULT 0 COMMENT '运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong）',
  `connectiontype` tinyint NULL DEFAULT 0 COMMENT '网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7',
  `orientation` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '横竖屏 0-未知，1-竖屏，2-横屏',
  `device_did` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '硬件设备ID(例如 IMEI)',
  `device_didmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imei md5 值，安卓设备',
  `device_oaid` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid',
  `device_oaidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid md5 值，安卓设备',
  `device_dpid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备平台ID(例如 Android ID)',
  `device_dpidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'Android ID MD5',
  `device_mac` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址',
  `device_macmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址 MD5',
  `device_idfa` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa',
  `device_idfamd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa MD5',
  `device_openudid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'openudid，iOS 设备',
  `device_idfv` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfv，iOS 设备',
  `device_imsi` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imsi，安卓设备',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `win_smt` tinyint NULL DEFAULT 0 COMMENT '竞价量',
  `uni_win_smt` tinyint NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` tinyint NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` tinyint NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` tinyint NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` tinyint NULL DEFAULT 0 COMMENT '有效点击量',
  `close_smt` tinyint NULL DEFAULT 0 COMMENT '广告关闭',
  `dpst_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 开始调起',
  `dpsu_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起成功',
  `dpfa_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起失败',
  `ads_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始下载',
  `ade_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始完成',
  `ais_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始安装',
  `aie_smt` tinyint NULL DEFAULT 0 COMMENT '应用安装完成',
  `vst_smt` tinyint NULL DEFAULT 0 COMMENT '视频开始播放',
  `ven_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放结束',
  `vclk_smt` tinyint NULL DEFAULT 0 COMMENT '视频点击',
  `vcls_smt` tinyint NULL DEFAULT 0 COMMENT '视频关闭',
  `vsk_smt` tinyint NULL DEFAULT 0 COMMENT '视频跳过播放',
  `vmu_smt` tinyint NULL DEFAULT 0 COMMENT '视频静音播放',
  `vunm_smt` tinyint NULL DEFAULT 0 COMMENT '视频取消静音播放',
  `vpa_smt` tinyint NULL DEFAULT 0 COMMENT '视频暂停播放',
  `vre_smt` tinyint NULL DEFAULT 0 COMMENT '视频取消暂停继续播放',
  `vfu_smt` tinyint NULL DEFAULT 0 COMMENT '视频全屏播放',
  `vunf_smt` tinyint NULL DEFAULT 0 COMMENT '视频退出全屏播放',
  `vls_smt` tinyint NULL DEFAULT 0 COMMENT '视频加载成功',
  `vlf_smt` tinyint NULL DEFAULT 0 COMMENT '视频加载失败',
  `voq_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 1/4',
  `vha_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 1/2',
  `vtq_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 3/4',
  `bid_price` int NULL DEFAULT 0 COMMENT '媒体竞价出价,单位0.0000001rmb',
  `bid_dsp_price` int NULL DEFAULT 0 COMMENT 'ADX竞价出价,单位0.0000001rmb',
  `base_price` int NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` int NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `win_price` int NULL DEFAULT 0 COMMENT 'dsp最终拍卖价格,单位0.0000001rmb',
  `auction_price` int NULL DEFAULT 0 COMMENT '最终拍卖价格,单位0.0000001rmb',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `ts` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位秒（Unix时间戳）',
  `tss` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位毫秒（Unix时间戳13位）',
  `sw` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `sh` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `dx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的X坐标，广告位左上角为坐标原点',
  `dy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的Y坐标，广告位左上角为坐标原点',
  `ux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)',
  `uy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `puy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值)',
  `extra_1` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段1',
  `extra_2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段2',
  `extra_3` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段3',
  INDEX `nm_log_imp_time_hour_res_2`(`time_hour_res` ASC) USING BTREE,
  INDEX `nm_log_imp_date_res_1`(`date_res` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'RTB 数据宽表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_bid
-- ----------------------------

-- ----------------------------
-- Table structure for log_bid_clk
-- ----------------------------
DROP TABLE IF EXISTS `log_bid_clk`;
CREATE TABLE `log_bid_clk`  (
  `time_key_req` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的竞价请求时间(分钟)',
  `time_key_res` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的上报请求时间(分钟)',
  `time_hour_res` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `date_res` date NULL DEFAULT NULL COMMENT '数据对应的上报请求时间(天)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `app_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用名称',
  `app_bundle` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用包名',
  `app_ver` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用版本号',
  `imp_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '版位id',
  `bid_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'adx参与竞价id',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '广告受众id(优先device_did)',
  `lat` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '纬度',
  `lon` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '经度',
  `region` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地区',
  `city` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '城市',
  `ua` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'ua',
  `ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'IP地址',
  `rep_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报 header ip',
  `device_type` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '设备类型：0-未知，1-手机，2-平板',
  `device_make` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备制造商，例如 \"Apple\"',
  `device_model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备型号，例如 \"iphone\"',
  `device_os` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统(Android/IOS)',
  `device_osv` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统版本',
  `device_osl` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '安卓系统版本系统级别',
  `device_h` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕宽度, 像素',
  `device_w` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕高度, 像素',
  `device_ppi` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕尺寸, 像素',
  `device_dip` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '移动设备屏幕物理像素密度',
  `carrier` smallint UNSIGNED NULL DEFAULT 0 COMMENT '运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong）',
  `connectiontype` tinyint NULL DEFAULT 0 COMMENT '网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7',
  `orientation` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '横竖屏 0-未知，1-竖屏，2-横屏',
  `device_did` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '硬件设备ID(例如 IMEI)',
  `device_didmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imei md5 值，安卓设备',
  `device_oaid` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid',
  `device_oaidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid md5 值，安卓设备',
  `device_dpid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备平台ID(例如 Android ID)',
  `device_dpidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'Android ID MD5',
  `device_mac` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址',
  `device_macmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址 MD5',
  `device_idfa` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa',
  `device_idfamd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa MD5',
  `device_openudid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'openudid，iOS 设备',
  `device_idfv` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfv，iOS 设备',
  `device_imsi` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imsi，安卓设备',
  `clk_smt` tinyint NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` tinyint NULL DEFAULT 0 COMMENT '有效点击量',
  `ts` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位秒（Unix时间戳）',
  `tss` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位毫秒（Unix时间戳13位）',
  `sw` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `sh` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `dx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的X坐标，广告位左上角为坐标原点',
  `dy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的Y坐标，广告位左上角为坐标原点',
  `ux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)',
  `uy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `puy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值)',
  `extra_1` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段1,SLD',
  `extra_2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段2',
  `extra_3` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段3',
  INDEX `nm_log_bid_clk_date_res_1`(`date_res` ASC) USING BTREE,
  INDEX `nm_log_bid_clk_time_hour_res_2`(`time_hour_res` ASC) USING BTREE,
  INDEX `nm_log_bid_clk_slot_id_3`(`slot_id` ASC) USING BTREE,
  INDEX `nm_log_bid_clk_dsp_slot_id_4`(`dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'CLK RTB 数据宽表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_bid_clk
-- ----------------------------

-- ----------------------------
-- Table structure for log_bid_req_info
-- ----------------------------
DROP TABLE IF EXISTS `log_bid_req_info`;
CREATE TABLE `log_bid_req_info`  (
  `time_hour` int NOT NULL COMMENT '时间',
  `channel_id` int NOT NULL COMMENT '渠道编号',
  `dsp_id` int NOT NULL COMMENT 'DSP编号',
  `slot_id` int NOT NULL COMMENT '广告位编号',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP广告位编号',
  `reason` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '缺少参数原因',
  `req_body` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求数据',
  `dsp_req_body` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT 'DSP请求数据',
  INDEX `no_log_bid_req_info_1`(`time_hour` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_bid_req_info
-- ----------------------------

-- ----------------------------
-- Table structure for log_bid_res_info
-- ----------------------------
DROP TABLE IF EXISTS `log_bid_res_info`;
CREATE TABLE `log_bid_res_info`  (
  `time_hour` int NOT NULL COMMENT '时间',
  `channel_id` int NOT NULL COMMENT '渠道编号',
  `dsp_id` int NOT NULL COMMENT 'DSP编号',
  `slot_id` int NOT NULL COMMENT '广告位编号',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP广告位编号',
  `reason` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '缺少参数原因',
  `res_body` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '渠道响应数据',
  `dsp_res_body` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT 'DSP响应数据',
  INDEX `log_bid_res_info_1`(`time_hour` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_bid_res_info
-- ----------------------------

-- ----------------------------
-- Table structure for log_bid_temp
-- ----------------------------
DROP TABLE IF EXISTS `log_bid_temp`;
CREATE TABLE `log_bid_temp`  (
  `time_key_req` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的竞价请求时间(分钟)',
  `time_key_res` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的上报请求时间(分钟)',
  `time_hour_res` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `date_res` date NULL DEFAULT NULL COMMENT '数据对应的上报请求时间(天)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `app_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用名称',
  `app_bundle` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用包名',
  `app_ver` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用版本号',
  `imp_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '版位id',
  `bid_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'adx参与竞价id',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '广告受众id(优先device_did)',
  `lat` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '纬度',
  `lon` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '经度',
  `region` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地区',
  `city` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '城市',
  `ua` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'ua',
  `ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'IP地址',
  `rep_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报 header ip',
  `device_type` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '设备类型：0-未知，1-手机，2-平板',
  `device_make` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备制造商，例如 \"Apple\"',
  `device_model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备型号，例如 \"iphone\"',
  `device_os` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统(Android/IOS)',
  `device_osv` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统版本',
  `device_osl` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '安卓系统版本系统级别',
  `device_h` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕宽度, 像素',
  `device_w` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕高度, 像素',
  `device_ppi` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕尺寸, 像素',
  `device_dip` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '移动设备屏幕物理像素密度',
  `carrier` smallint UNSIGNED NULL DEFAULT 0 COMMENT '运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong）',
  `connectiontype` tinyint NULL DEFAULT 0 COMMENT '网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7',
  `orientation` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '横竖屏 0-未知，1-竖屏，2-横屏',
  `device_did` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '硬件设备ID(例如 IMEI)',
  `device_didmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imei md5 值，安卓设备',
  `device_oaid` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid',
  `device_oaidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid md5 值，安卓设备',
  `device_dpid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备平台ID(例如 Android ID)',
  `device_dpidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'Android ID MD5',
  `device_mac` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址',
  `device_macmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址 MD5',
  `device_idfa` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa',
  `device_idfamd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa MD5',
  `device_openudid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'openudid，iOS 设备',
  `device_idfv` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfv，iOS 设备',
  `device_imsi` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imsi，安卓设备',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `win_smt` tinyint NULL DEFAULT 0 COMMENT '竞价量',
  `uni_win_smt` tinyint NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` tinyint NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` tinyint NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` tinyint NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` tinyint NULL DEFAULT 0 COMMENT '有效点击量',
  `close_smt` tinyint NULL DEFAULT 0 COMMENT '广告关闭',
  `dpst_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 开始调起',
  `dpsu_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起成功',
  `dpfa_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起失败',
  `ads_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始下载',
  `ade_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始完成',
  `ais_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始安装',
  `aie_smt` tinyint NULL DEFAULT 0 COMMENT '应用安装完成',
  `vst_smt` tinyint NULL DEFAULT 0 COMMENT '视频开始播放',
  `ven_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放结束',
  `vclk_smt` tinyint NULL DEFAULT 0 COMMENT '视频点击',
  `vcls_smt` tinyint NULL DEFAULT 0 COMMENT '视频关闭',
  `vsk_smt` tinyint NULL DEFAULT 0 COMMENT '视频跳过播放',
  `vmu_smt` tinyint NULL DEFAULT 0 COMMENT '视频静音播放',
  `vunm_smt` tinyint NULL DEFAULT 0 COMMENT '视频取消静音播放',
  `vpa_smt` tinyint NULL DEFAULT 0 COMMENT '视频暂停播放',
  `vre_smt` tinyint NULL DEFAULT 0 COMMENT '视频取消暂停继续播放',
  `vfu_smt` tinyint NULL DEFAULT 0 COMMENT '视频全屏播放',
  `vunf_smt` tinyint NULL DEFAULT 0 COMMENT '视频退出全屏播放',
  `vls_smt` tinyint NULL DEFAULT 0 COMMENT '视频加载成功',
  `vlf_smt` tinyint NULL DEFAULT 0 COMMENT '视频加载失败',
  `voq_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 1/4',
  `vha_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 1/2',
  `vtq_smt` tinyint NULL DEFAULT 0 COMMENT '视频播放 3/4',
  `bid_price` int NULL DEFAULT 0 COMMENT '媒体竞价出价,单位0.0000001rmb',
  `bid_dsp_price` int NULL DEFAULT 0 COMMENT 'ADX竞价出价,单位0.0000001rmb',
  `base_price` int NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` int NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `win_price` int NULL DEFAULT 0 COMMENT 'dsp最终拍卖价格,单位0.0000001rmb',
  `auction_price` int NULL DEFAULT 0 COMMENT '最终拍卖价格,单位0.0000001rmb',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `ts` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位秒（Unix时间戳）',
  `tss` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位毫秒（Unix时间戳13位）',
  `sw` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `sh` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `dx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的X坐标，广告位左上角为坐标原点',
  `dy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的Y坐标，广告位左上角为坐标原点',
  `ux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)',
  `uy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdx` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pdy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `pux` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `puy` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值)',
  `extra_1` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段1',
  `extra_2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段2',
  `extra_3` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段3',
  INDEX `nm_log_imp_date_res_1`(`date_res` ASC) USING BTREE,
  INDEX `nm_log_imp_time_hour_res_2`(`time_hour_res` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'RTB 数据宽表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_bid_temp
-- ----------------------------

-- ----------------------------
-- Table structure for log_black_users
-- ----------------------------
DROP TABLE IF EXISTS `log_black_users`;
CREATE TABLE `log_black_users`  (
  `date_res` date NULL DEFAULT NULL COMMENT '日期',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户编号',
  `black_type` tinyint NULL DEFAULT NULL COMMENT '黑名单类型\r\n1.一分钟多个广告位曝光\r\n2.一个imei 对应不同ua，mac 型号',
  INDEX `no_log_black_users_1`(`date_res` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_black_users
-- ----------------------------

-- ----------------------------
-- Table structure for log_dist_bid
-- ----------------------------
DROP TABLE IF EXISTS `log_dist_bid`;
CREATE TABLE `log_dist_bid`  (
  `time_key_req` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的竞价请求时间(分钟)',
  `time_key_res` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的上报请求时间(分钟)',
  `time_hour_res` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `date_res` date NULL DEFAULT NULL COMMENT '数据对应的上报请求时间(天)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `app_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用名称',
  `app_bundle` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用包名',
  `app_ver` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '应用版本号',
  `apk_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放应用编号',
  `apk_bundle` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放应用包名',
  `apk_ver` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放版本号',
  `apk_md5` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放md5',
  `bid_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'adx参与竞价id',
  `user_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '广告受众id(优先device_did)',
  `lat` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '纬度',
  `lon` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '经度',
  `region` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '地区',
  `city` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '城市',
  `ua` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'ua',
  `ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'IP地址',
  `rep_ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报 header ip',
  `device_type` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '设备类型：0-未知，1-手机，2-平板',
  `device_make` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备制造商，例如 \"Apple\"',
  `device_model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备型号，例如 \"iphone\"',
  `device_os` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统(Android/IOS)',
  `device_osv` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备操作系统版本',
  `device_osl` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '安卓系统版本系统级别',
  `device_h` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕宽度, 像素',
  `device_w` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕高度, 像素',
  `device_ppi` smallint UNSIGNED NULL DEFAULT 0 COMMENT '屏幕尺寸, 像素',
  `device_dip` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '移动设备屏幕物理像素密度',
  `carrier` smallint UNSIGNED NULL DEFAULT 0 COMMENT '运营商代码,MCC(Mobile Country Code)和 MNC （Mobile Network Code）的组合，参考 http://en.wikipedia.org/wiki/Mobile_Network_Code。 具体描述为：0 未知, 46000：中国移动（China Mobile） 46001：中国联通（China Unicom） 46003：中国电信（China Telecom） 46020：中国铁通（China Tietong）',
  `connectiontype` tinyint NULL DEFAULT 0 COMMENT '网络连接类型 Unknown = 0, Ethernet  = 1  WIFI  = 2, Cellular Network – Unknown Generation = 3  2G = 4, 3G = 5  4G = 6, 5G = 7',
  `orientation` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '横竖屏 0-未知，1-竖屏，2-横屏',
  `device_did` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '硬件设备ID(例如 IMEI)',
  `device_didmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imei md5 值，安卓设备',
  `device_oaid` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid',
  `device_oaidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid md5 值，安卓设备',
  `device_dpid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备平台ID(例如 Android ID)',
  `device_dpidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'Android ID MD5',
  `device_mac` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址',
  `device_macmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'MAC地址 MD5',
  `device_idfa` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa',
  `device_idfamd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa MD5',
  `device_openudid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'openudid，iOS 设备',
  `device_idfv` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfv，iOS 设备',
  `device_imsi` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imsi，安卓设备',
  `cpc_req_smt` int NULL DEFAULT 0 COMMENT 'cpc 请求量',
  `cpc_res_smt` int NULL DEFAULT 0 COMMENT 'cpc 返回量',
  `app_req_smt` int NULL DEFAULT 0 COMMENT 'cpc 请求量',
  `app_res_smt` int NULL DEFAULT 0 COMMENT 'cpc 返回量',
  `req_duration` int NULL DEFAULT 0 COMMENT '请求时长',
  `show_smt` tinyint NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` tinyint NULL DEFAULT 0 COMMENT '有效展示量',
  `ads_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始下载',
  `uni_ads_smt` tinyint NULL DEFAULT 0 COMMENT '有效应用开始下载',
  `ade_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始完成',
  `uni_ade_smt` tinyint NULL DEFAULT 0 COMMENT '有效应用开始完成',
  `ais_smt` tinyint NULL DEFAULT 0 COMMENT '应用开始安装',
  `uni_ais_smt` tinyint NULL DEFAULT 0 COMMENT '有效应用开始安装',
  `aie_smt` tinyint NULL DEFAULT 0 COMMENT '应用安装完成',
  `uni_aie_smt` tinyint NULL DEFAULT 0 COMMENT '有效应用安装完成',
  `dpst_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 开始调起',
  `dpsu_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起成功',
  `dpfa_smt` tinyint NULL DEFAULT 0 COMMENT 'deeplink 调起失败',
  `base_price` int NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` int NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `ts` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位秒（Unix时间戳）',
  `tss` varchar(13) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '当前的时间戳,单位毫秒（Unix时间戳13位）',
  `sw` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `sh` smallint NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `extra_1` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段1',
  `extra_2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段2',
  `extra_3` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '扩展字段3',
  INDEX `nm_log_imp_date_res_1`(`date_res` ASC) USING BTREE,
  INDEX `nm_log_imp_time_hour_res_2`(`time_hour_res` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'CPD-RTB 数据宽表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_dist_bid
-- ----------------------------

-- ----------------------------
-- Table structure for log_err_ad_width_high
-- ----------------------------
DROP TABLE IF EXISTS `log_err_ad_width_high`;
CREATE TABLE `log_err_ad_width_high`  (
  `time_key_req` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的竞价请求时间(分钟)',
  `time_key_res` varchar(14) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '数据对应的上报请求时间(分钟)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `sw` int NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `sh` int NULL DEFAULT 0 COMMENT '实际⼴告位的宽，单位为像素',
  `dx` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的X坐标，广告位左上角为坐标原点',
  `dy` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指按下时的Y坐标，广告位左上角为坐标原点',
  `ux` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 x 相对坐标(以⼴告位左上角作为原点的相对值)',
  `uy` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)',
  `err_type` tinyint NULL DEFAULT 0 COMMENT '1未替换｜2值超出范围｜3非数字',
  `batch_rows` int NULL DEFAULT NULL COMMENT '每次录入总记录',
  `batch_num` bigint NULL DEFAULT NULL COMMENT '每次数据录入批次号',
  INDEX `idx_req_time`(`time_key_req` ASC) USING BTREE COMMENT '请求时间',
  INDEX `idx_batch_num`(`batch_num` ASC) USING BTREE COMMENT '记录批次号'
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_err_ad_width_high
-- ----------------------------

-- ----------------------------
-- Table structure for log_err_ad_width_high_alarm
-- ----------------------------
DROP TABLE IF EXISTS `log_err_ad_width_high_alarm`;
CREATE TABLE `log_err_ad_width_high_alarm`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '自增主键',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `send_time` datetime NULL DEFAULT NULL,
  `send_status` tinyint NULL DEFAULT 0 COMMENT '0未发送1发送',
  `slot_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '广告位名称',
  `slot_id` int NULL DEFAULT NULL COMMENT '广告位id',
  `percent` int NULL DEFAULT NULL COMMENT '百分比',
  `error_total` int NULL DEFAULT 0 COMMENT '异常数据总数',
  `alarm_percent` int NULL DEFAULT 0 COMMENT '告警比例',
  `time_range` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'req时间范围',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_err_ad_width_high_alarm
-- ----------------------------

-- ----------------------------
-- Table structure for log_err_warning_info
-- ----------------------------
DROP TABLE IF EXISTS `log_err_warning_info`;
CREATE TABLE `log_err_warning_info`  (
  `time_key` int NULL DEFAULT 0 COMMENT '数据对应的竞价请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `event_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事件行为，对应rtb#EventTypeEnum',
  `data` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '源数据',
  `err_data` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '错误数据',
  `count` tinyint NULL DEFAULT 1 COMMENT '默认计数器',
  `err_type` tinyint NULL DEFAULT 0 COMMENT '1 ua异常',
  INDEX `idx_req_time`(`time_key` ASC) USING BTREE COMMENT '请求时间',
  INDEX `log_err_warning_info_002`(`slot_id` ASC) USING BTREE,
  INDEX `log_err_warning_info_003`(`channel_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_err_warning_info
-- ----------------------------

-- ----------------------------
-- Table structure for log_user_info
-- ----------------------------
DROP TABLE IF EXISTS `log_user_info`;
CREATE TABLE `log_user_info`  (
  `date` int NULL DEFAULT NULL COMMENT '数据对应的上报请求时间(天)',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `os` tinyint NULL DEFAULT 0 COMMENT '1 安卓，2 IOS',
  `make` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备制造商，例如 \"Apple\"',
  `model` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '设备型号，例如 \"iphone\"',
  `userid` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户编号，imei、oaid、idfa',
  `imei` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '硬件设备ID(例如 IMEI)',
  `imeimd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'imei md5 值，安卓设备',
  `oaid` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid',
  `oaidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'oaid md5 值，安卓设备',
  `idfa` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa',
  `idfamd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'idfa MD5',
  `caid` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'caid',
  `caidmd5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'caid MD5',
  `caid_ver` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'caid 版本号',
  `ip` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'ip 地址',
  `device_start_sec` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备启动时间（秒）',
  `country` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '国家',
  `language` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '语言',
  `device_name_md5` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设备名称的MD5值',
  `physical_memory_byte` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物理内存',
  `harddisk_size_byte` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '硬盘大小',
  `system_update_sec` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统更新时间',
  `time_zone` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时区',
  `caids` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'caid，多个逗号分割',
  `caid_vers` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'caid 版本号，多个逗号分割',
  UNIQUE INDEX `nm_log_user_info_2`(`userid` ASC) USING BTREE,
  INDEX `nm_log_user_info_1`(`date` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of log_user_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_app_info
-- ----------------------------
DROP TABLE IF EXISTS `web_app_info`;
CREATE TABLE `web_app_info`  (
  `app_id` int NOT NULL AUTO_INCREMENT COMMENT 'app 编号',
  `channel_id` int NOT NULL COMMENT '渠道编号',
  `app_type` tinyint NOT NULL COMMENT '应用类型/设备类型：  1 - Android    2 - ios    3 - 鸿蒙  4 - 其他',
  `app_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'Android apk 包下载地址或 ios iTunes 链接',
  `app_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '应用名称',
  `app_bundle` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '应用包名',
  `app_desc` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用描述',
  `cat` int NULL DEFAULT NULL COMMENT '应用的一级分类',
  `second_cat` int NULL DEFAULT NULL COMMENT '应用的二级分类',
  `app_dau` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述app的活跃度',
  `is_enable` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT 'app 状态,0-启用，1-禁用, 2-未审核',
  `audit_desc` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核不通过的原因描述',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`app_id`) USING BTREE,
  INDEX `fk_web_app_info_web_user_channel_1`(`channel_id` ASC) USING BTREE,
  CONSTRAINT `web_app_info_ibfk_1` FOREIGN KEY (`channel_id`) REFERENCES `web_user_channel` (`channel_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '应用信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_app_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_auto_clear
-- ----------------------------
DROP TABLE IF EXISTS `web_auto_clear`;
CREATE TABLE `web_auto_clear`  (
  `report_date` int NOT NULL COMMENT '要计算自动计算支出的时间',
  `dsp_id` int NOT NULL COMMENT 'DSP ID',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP 广告位ID',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示数',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击数',
  `income` bigint NULL DEFAULT 0 COMMENT 'DSP广告位收入',
  `create_time` int NULL DEFAULT NULL COMMENT '创建时间',
  `handlers` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最后操作人',
  `update_time` int NULL DEFAULT NULL COMMENT '最后更新时间',
  UNIQUE INDEX `unique_index`(`report_date` ASC, `dsp_id` ASC, `dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '收入自动结算表。 表里的DSP广告位所对应的渠道广告位都会被自动结算。\r\n注意： income 为真实金额乘以1000万。' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_auto_clear
-- ----------------------------

-- ----------------------------
-- Table structure for web_base_area
-- ----------------------------
DROP TABLE IF EXISTS `web_base_area`;
CREATE TABLE `web_base_area`  (
  `city_code` int NOT NULL COMMENT '城市编码',
  `city_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市名称',
  `parent_id` int NULL DEFAULT NULL COMMENT '父节点',
  PRIMARY KEY (`city_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '基础城市表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_base_area
-- ----------------------------
INSERT INTO `web_base_area` VALUES (110000, '北京市', 0);
INSERT INTO `web_base_area` VALUES (110100, '东城区', 110000);
INSERT INTO `web_base_area` VALUES (110200, '西城区', 110000);
INSERT INTO `web_base_area` VALUES (110500, '朝阳区', 110000);
INSERT INTO `web_base_area` VALUES (110600, '丰台区', 110000);
INSERT INTO `web_base_area` VALUES (110700, '石景山区', 110000);
INSERT INTO `web_base_area` VALUES (110800, '海淀区', 110000);
INSERT INTO `web_base_area` VALUES (110900, '门头沟区', 110000);
INSERT INTO `web_base_area` VALUES (111100, '房山区', 110000);
INSERT INTO `web_base_area` VALUES (111200, '通州区', 110000);
INSERT INTO `web_base_area` VALUES (111300, '顺义区', 110000);
INSERT INTO `web_base_area` VALUES (111400, '昌平区', 110000);
INSERT INTO `web_base_area` VALUES (111500, '大兴区', 110000);
INSERT INTO `web_base_area` VALUES (111600, '怀柔区', 110000);
INSERT INTO `web_base_area` VALUES (111700, '平谷区', 110000);
INSERT INTO `web_base_area` VALUES (112800, '密云县', 110000);
INSERT INTO `web_base_area` VALUES (112900, '延庆县', 110000);
INSERT INTO `web_base_area` VALUES (120000, '天津市', 0);
INSERT INTO `web_base_area` VALUES (120100, '和平区', 120000);
INSERT INTO `web_base_area` VALUES (120200, '河东区', 120000);
INSERT INTO `web_base_area` VALUES (120300, '河西区', 120000);
INSERT INTO `web_base_area` VALUES (120400, '南开区', 120000);
INSERT INTO `web_base_area` VALUES (120500, '河北区', 120000);
INSERT INTO `web_base_area` VALUES (120600, '红桥区', 120000);
INSERT INTO `web_base_area` VALUES (120900, '滨海新区', 120000);
INSERT INTO `web_base_area` VALUES (121000, '东丽区', 120000);
INSERT INTO `web_base_area` VALUES (121100, '西青区', 120000);
INSERT INTO `web_base_area` VALUES (121200, '津南区', 120000);
INSERT INTO `web_base_area` VALUES (121300, '北辰区', 120000);
INSERT INTO `web_base_area` VALUES (121400, '武清区', 120000);
INSERT INTO `web_base_area` VALUES (121500, '宝坻区', 120000);
INSERT INTO `web_base_area` VALUES (122100, '宁河县', 120000);
INSERT INTO `web_base_area` VALUES (122300, '静海县', 120000);
INSERT INTO `web_base_area` VALUES (122500, '蓟县', 120000);
INSERT INTO `web_base_area` VALUES (130000, '河北省', 0);
INSERT INTO `web_base_area` VALUES (130100, '石家庄市', 130000);
INSERT INTO `web_base_area` VALUES (130101, '市辖区', 130100);
INSERT INTO `web_base_area` VALUES (130102, '长安区', 130101);
INSERT INTO `web_base_area` VALUES (130103, '桥东区', 130101);
INSERT INTO `web_base_area` VALUES (130104, '桥西区', 130101);
INSERT INTO `web_base_area` VALUES (130105, '新华区', 130101);
INSERT INTO `web_base_area` VALUES (130107, '井陉矿区', 130101);
INSERT INTO `web_base_area` VALUES (130108, '裕华区', 130101);
INSERT INTO `web_base_area` VALUES (130121, '井陉县', 130100);
INSERT INTO `web_base_area` VALUES (130123, '正定县', 130100);
INSERT INTO `web_base_area` VALUES (130124, '栾城县', 130100);
INSERT INTO `web_base_area` VALUES (130125, '行唐县', 130100);
INSERT INTO `web_base_area` VALUES (130126, '灵寿县', 130100);
INSERT INTO `web_base_area` VALUES (130127, '高邑县', 130100);
INSERT INTO `web_base_area` VALUES (130128, '深泽县', 130100);
INSERT INTO `web_base_area` VALUES (130129, '赞皇县', 130100);
INSERT INTO `web_base_area` VALUES (130130, '无极县', 130100);
INSERT INTO `web_base_area` VALUES (130131, '平山县', 130100);
INSERT INTO `web_base_area` VALUES (130132, '元氏县', 130100);
INSERT INTO `web_base_area` VALUES (130133, '赵县', 130100);
INSERT INTO `web_base_area` VALUES (130181, '辛集市', 130100);
INSERT INTO `web_base_area` VALUES (130182, '藁城市', 130100);
INSERT INTO `web_base_area` VALUES (130183, '晋州市', 130100);
INSERT INTO `web_base_area` VALUES (130184, '新乐市', 130100);
INSERT INTO `web_base_area` VALUES (130185, '鹿泉市', 130100);
INSERT INTO `web_base_area` VALUES (130200, '唐山市', 130000);
INSERT INTO `web_base_area` VALUES (130201, '市辖区', 130200);
INSERT INTO `web_base_area` VALUES (130202, '路南区', 130201);
INSERT INTO `web_base_area` VALUES (130203, '路北区', 130201);
INSERT INTO `web_base_area` VALUES (130204, '古冶区', 130201);
INSERT INTO `web_base_area` VALUES (130205, '开平区', 130201);
INSERT INTO `web_base_area` VALUES (130207, '丰南区', 130201);
INSERT INTO `web_base_area` VALUES (130208, '丰润区', 130201);
INSERT INTO `web_base_area` VALUES (130223, '滦县', 130200);
INSERT INTO `web_base_area` VALUES (130224, '滦南县', 130200);
INSERT INTO `web_base_area` VALUES (130225, '乐亭县', 130200);
INSERT INTO `web_base_area` VALUES (130227, '迁西县', 130200);
INSERT INTO `web_base_area` VALUES (130229, '玉田县', 130200);
INSERT INTO `web_base_area` VALUES (130230, '唐海县', 130200);
INSERT INTO `web_base_area` VALUES (130281, '遵化市', 130200);
INSERT INTO `web_base_area` VALUES (130283, '迁安市', 130200);
INSERT INTO `web_base_area` VALUES (130300, '秦皇岛市', 130000);
INSERT INTO `web_base_area` VALUES (130301, '海港区', 130300);
INSERT INTO `web_base_area` VALUES (130303, '山海关区', 130300);
INSERT INTO `web_base_area` VALUES (130304, '北戴河区', 130300);
INSERT INTO `web_base_area` VALUES (130321, '青龙满族自治县', 130300);
INSERT INTO `web_base_area` VALUES (130322, '昌黎县', 130300);
INSERT INTO `web_base_area` VALUES (130323, '抚宁县', 130300);
INSERT INTO `web_base_area` VALUES (130324, '卢龙县', 130300);
INSERT INTO `web_base_area` VALUES (130400, '邯郸市', 130000);
INSERT INTO `web_base_area` VALUES (130401, '市辖区', 130400);
INSERT INTO `web_base_area` VALUES (130402, '邯山区', 130401);
INSERT INTO `web_base_area` VALUES (130403, '丛台区', 130401);
INSERT INTO `web_base_area` VALUES (130404, '复兴区', 130401);
INSERT INTO `web_base_area` VALUES (130406, '峰峰矿区', 130401);
INSERT INTO `web_base_area` VALUES (130421, '邯郸县', 130400);
INSERT INTO `web_base_area` VALUES (130423, '临漳县', 130400);
INSERT INTO `web_base_area` VALUES (130424, '成安县', 130400);
INSERT INTO `web_base_area` VALUES (130425, '大名县', 130400);
INSERT INTO `web_base_area` VALUES (130426, '涉县', 130400);
INSERT INTO `web_base_area` VALUES (130427, '磁县', 130400);
INSERT INTO `web_base_area` VALUES (130428, '肥乡县', 130400);
INSERT INTO `web_base_area` VALUES (130429, '永年县', 130400);
INSERT INTO `web_base_area` VALUES (130430, '邱县', 130400);
INSERT INTO `web_base_area` VALUES (130431, '鸡泽县', 130400);
INSERT INTO `web_base_area` VALUES (130432, '广平县', 130400);
INSERT INTO `web_base_area` VALUES (130433, '馆陶县', 130400);
INSERT INTO `web_base_area` VALUES (130434, '魏县', 130400);
INSERT INTO `web_base_area` VALUES (130435, '曲周县', 130400);
INSERT INTO `web_base_area` VALUES (130481, '武安市', 130400);
INSERT INTO `web_base_area` VALUES (130500, '邢台市', 130000);
INSERT INTO `web_base_area` VALUES (130501, '市辖区', 130500);
INSERT INTO `web_base_area` VALUES (130502, '桥东区', 130501);
INSERT INTO `web_base_area` VALUES (130503, '桥西区', 130501);
INSERT INTO `web_base_area` VALUES (130521, '邢台县', 130500);
INSERT INTO `web_base_area` VALUES (130522, '临城县', 130500);
INSERT INTO `web_base_area` VALUES (130523, '内丘县', 130500);
INSERT INTO `web_base_area` VALUES (130524, '柏乡县', 130500);
INSERT INTO `web_base_area` VALUES (130525, '隆尧县', 130500);
INSERT INTO `web_base_area` VALUES (130526, '任县', 130500);
INSERT INTO `web_base_area` VALUES (130527, '南和县', 130500);
INSERT INTO `web_base_area` VALUES (130528, '宁晋县', 130500);
INSERT INTO `web_base_area` VALUES (130529, '巨鹿县', 130529);
INSERT INTO `web_base_area` VALUES (130530, '新河县', 130500);
INSERT INTO `web_base_area` VALUES (130531, '广宗县', 130500);
INSERT INTO `web_base_area` VALUES (130532, '平乡县', 130500);
INSERT INTO `web_base_area` VALUES (130533, '威县', 130500);
INSERT INTO `web_base_area` VALUES (130534, '清河县', 130500);
INSERT INTO `web_base_area` VALUES (130535, '临西县', 130500);
INSERT INTO `web_base_area` VALUES (130581, '南宫市', 130500);
INSERT INTO `web_base_area` VALUES (130582, '沙河市', 130500);
INSERT INTO `web_base_area` VALUES (130600, '保定市', 130000);
INSERT INTO `web_base_area` VALUES (130601, '新市区', 130600);
INSERT INTO `web_base_area` VALUES (130603, '北市区', 130600);
INSERT INTO `web_base_area` VALUES (130604, '南市区', 130600);
INSERT INTO `web_base_area` VALUES (130621, '满城县', 130600);
INSERT INTO `web_base_area` VALUES (130622, '清苑县', 130600);
INSERT INTO `web_base_area` VALUES (130623, '涞水县', 130600);
INSERT INTO `web_base_area` VALUES (130624, '阜平县', 130600);
INSERT INTO `web_base_area` VALUES (130625, '徐水县', 130600);
INSERT INTO `web_base_area` VALUES (130626, '定兴县', 130600);
INSERT INTO `web_base_area` VALUES (130627, '唐县', 130600);
INSERT INTO `web_base_area` VALUES (130628, '高阳县', 130600);
INSERT INTO `web_base_area` VALUES (130629, '容城县', 130600);
INSERT INTO `web_base_area` VALUES (130630, '涞源县', 130600);
INSERT INTO `web_base_area` VALUES (130631, '望都县', 130600);
INSERT INTO `web_base_area` VALUES (130632, '安新县', 130600);
INSERT INTO `web_base_area` VALUES (130633, '易县', 130600);
INSERT INTO `web_base_area` VALUES (130634, '曲阳县', 130600);
INSERT INTO `web_base_area` VALUES (130635, '蠡县', 130600);
INSERT INTO `web_base_area` VALUES (130636, '顺平县', 130600);
INSERT INTO `web_base_area` VALUES (130637, '博野县', 130600);
INSERT INTO `web_base_area` VALUES (130638, '雄县', 130600);
INSERT INTO `web_base_area` VALUES (130681, '涿州市', 130600);
INSERT INTO `web_base_area` VALUES (130682, '定州市', 130600);
INSERT INTO `web_base_area` VALUES (130683, '安国市', 130600);
INSERT INTO `web_base_area` VALUES (130684, '高碑店市', 130600);
INSERT INTO `web_base_area` VALUES (130685, '白沟新城县', 130600);
INSERT INTO `web_base_area` VALUES (130700, '张家口市', 130000);
INSERT INTO `web_base_area` VALUES (130701, '市辖区', 130700);
INSERT INTO `web_base_area` VALUES (130702, '桥东区', 130701);
INSERT INTO `web_base_area` VALUES (130703, '桥西区', 130701);
INSERT INTO `web_base_area` VALUES (130705, '宣化区', 130701);
INSERT INTO `web_base_area` VALUES (130706, '下花园区', 130701);
INSERT INTO `web_base_area` VALUES (130721, '宣化县', 130700);
INSERT INTO `web_base_area` VALUES (130722, '张北县', 130700);
INSERT INTO `web_base_area` VALUES (130723, '康保县', 130700);
INSERT INTO `web_base_area` VALUES (130724, '沽源县', 130700);
INSERT INTO `web_base_area` VALUES (130725, '尚义县', 130700);
INSERT INTO `web_base_area` VALUES (130726, '蔚县', 130700);
INSERT INTO `web_base_area` VALUES (130727, '阳原县', 130700);
INSERT INTO `web_base_area` VALUES (130728, '怀安县', 130700);
INSERT INTO `web_base_area` VALUES (130729, '万全县', 130700);
INSERT INTO `web_base_area` VALUES (130730, '怀来县', 130700);
INSERT INTO `web_base_area` VALUES (130731, '涿鹿县', 130700);
INSERT INTO `web_base_area` VALUES (130732, '赤城县', 130700);
INSERT INTO `web_base_area` VALUES (130733, '崇礼县', 130700);
INSERT INTO `web_base_area` VALUES (130800, '承德市', 130000);
INSERT INTO `web_base_area` VALUES (130801, '市辖区', 130800);
INSERT INTO `web_base_area` VALUES (130802, '双桥区', 130801);
INSERT INTO `web_base_area` VALUES (130803, '双滦区', 130801);
INSERT INTO `web_base_area` VALUES (130804, '鹰手营子矿区', 130801);
INSERT INTO `web_base_area` VALUES (130821, '承德县', 130800);
INSERT INTO `web_base_area` VALUES (130822, '兴隆县', 130800);
INSERT INTO `web_base_area` VALUES (130823, '平泉县', 130800);
INSERT INTO `web_base_area` VALUES (130824, '滦平县', 130800);
INSERT INTO `web_base_area` VALUES (130825, '隆化县', 130800);
INSERT INTO `web_base_area` VALUES (130826, '丰宁满族自治县', 130800);
INSERT INTO `web_base_area` VALUES (130827, '宽城满族自治县', 130800);
INSERT INTO `web_base_area` VALUES (130828, '围场满族蒙古族自治县', 130800);
INSERT INTO `web_base_area` VALUES (130900, '沧州市', 130000);
INSERT INTO `web_base_area` VALUES (130901, '市辖区', 130900);
INSERT INTO `web_base_area` VALUES (130902, '新华区', 130901);
INSERT INTO `web_base_area` VALUES (130903, '运河区', 130901);
INSERT INTO `web_base_area` VALUES (130921, '沧县', 130900);
INSERT INTO `web_base_area` VALUES (130922, '青县', 130900);
INSERT INTO `web_base_area` VALUES (130923, '东光县', 130900);
INSERT INTO `web_base_area` VALUES (130924, '海兴县', 130900);
INSERT INTO `web_base_area` VALUES (130925, '盐山县', 130900);
INSERT INTO `web_base_area` VALUES (130926, '肃宁县', 130900);
INSERT INTO `web_base_area` VALUES (130927, '南皮县', 130900);
INSERT INTO `web_base_area` VALUES (130928, '吴桥县', 130900);
INSERT INTO `web_base_area` VALUES (130929, '献县', 130900);
INSERT INTO `web_base_area` VALUES (130930, '孟村回族自治县', 130900);
INSERT INTO `web_base_area` VALUES (130981, '泊头市', 130900);
INSERT INTO `web_base_area` VALUES (130982, '任丘市', 130900);
INSERT INTO `web_base_area` VALUES (130983, '黄骅市', 130900);
INSERT INTO `web_base_area` VALUES (130984, '河间市', 130900);
INSERT INTO `web_base_area` VALUES (131000, '廊坊市', 130000);
INSERT INTO `web_base_area` VALUES (131001, '市辖区', 131000);
INSERT INTO `web_base_area` VALUES (131002, '安次区', 131001);
INSERT INTO `web_base_area` VALUES (131003, '广阳区', 131001);
INSERT INTO `web_base_area` VALUES (131022, '固安县', 131000);
INSERT INTO `web_base_area` VALUES (131023, '永清县', 131000);
INSERT INTO `web_base_area` VALUES (131024, '香河县', 131000);
INSERT INTO `web_base_area` VALUES (131025, '大城县', 131000);
INSERT INTO `web_base_area` VALUES (131026, '文安县', 131000);
INSERT INTO `web_base_area` VALUES (131028, '大厂回族自治县', 131000);
INSERT INTO `web_base_area` VALUES (131081, '霸州市', 131000);
INSERT INTO `web_base_area` VALUES (131082, '三河市', 131000);
INSERT INTO `web_base_area` VALUES (131100, '衡水市', 130000);
INSERT INTO `web_base_area` VALUES (131101, '市辖区', 131100);
INSERT INTO `web_base_area` VALUES (131102, '桃城区', 131101);
INSERT INTO `web_base_area` VALUES (131121, '枣强县', 131100);
INSERT INTO `web_base_area` VALUES (131122, '武邑县', 131100);
INSERT INTO `web_base_area` VALUES (131123, '武强县', 131100);
INSERT INTO `web_base_area` VALUES (131124, '饶阳县', 131100);
INSERT INTO `web_base_area` VALUES (131125, '安平县', 131100);
INSERT INTO `web_base_area` VALUES (131126, '故城县', 131100);
INSERT INTO `web_base_area` VALUES (131127, '景县', 131100);
INSERT INTO `web_base_area` VALUES (131128, '阜城县', 131100);
INSERT INTO `web_base_area` VALUES (131181, '冀州市', 131100);
INSERT INTO `web_base_area` VALUES (131182, '深州市', 131100);
INSERT INTO `web_base_area` VALUES (140000, '山西省', 0);
INSERT INTO `web_base_area` VALUES (140100, '太原市', 140000);
INSERT INTO `web_base_area` VALUES (140101, '市辖区', 140100);
INSERT INTO `web_base_area` VALUES (140105, '小店区', 140101);
INSERT INTO `web_base_area` VALUES (140106, '迎泽区', 140101);
INSERT INTO `web_base_area` VALUES (140107, '杏花岭区', 140101);
INSERT INTO `web_base_area` VALUES (140108, '尖草坪区', 140101);
INSERT INTO `web_base_area` VALUES (140109, '万柏林区', 140101);
INSERT INTO `web_base_area` VALUES (140110, '晋源区', 140101);
INSERT INTO `web_base_area` VALUES (140121, '清徐县', 140100);
INSERT INTO `web_base_area` VALUES (140122, '阳曲县', 140100);
INSERT INTO `web_base_area` VALUES (140123, '娄烦县', 140100);
INSERT INTO `web_base_area` VALUES (140181, '古交市', 140100);
INSERT INTO `web_base_area` VALUES (140200, '大同市', 140000);
INSERT INTO `web_base_area` VALUES (140201, '市辖区', 140200);
INSERT INTO `web_base_area` VALUES (140202, '城区', 140201);
INSERT INTO `web_base_area` VALUES (140203, '矿区', 140201);
INSERT INTO `web_base_area` VALUES (140211, '南郊区', 140201);
INSERT INTO `web_base_area` VALUES (140212, '新荣区', 140201);
INSERT INTO `web_base_area` VALUES (140221, '阳高县', 140200);
INSERT INTO `web_base_area` VALUES (140222, '天镇县', 140200);
INSERT INTO `web_base_area` VALUES (140223, '广灵县', 140200);
INSERT INTO `web_base_area` VALUES (140224, '灵丘县', 140200);
INSERT INTO `web_base_area` VALUES (140225, '浑源县', 140200);
INSERT INTO `web_base_area` VALUES (140226, '左云县', 140200);
INSERT INTO `web_base_area` VALUES (140227, '大同县', 140200);
INSERT INTO `web_base_area` VALUES (140300, '阳泉市', 140000);
INSERT INTO `web_base_area` VALUES (140301, '市辖区', 140300);
INSERT INTO `web_base_area` VALUES (140302, '城区', 140301);
INSERT INTO `web_base_area` VALUES (140303, '矿区', 140301);
INSERT INTO `web_base_area` VALUES (140311, '郊区', 140301);
INSERT INTO `web_base_area` VALUES (140321, '平定县', 140300);
INSERT INTO `web_base_area` VALUES (140322, '盂县', 140300);
INSERT INTO `web_base_area` VALUES (140400, '长治市', 140000);
INSERT INTO `web_base_area` VALUES (140401, '市辖区', 140400);
INSERT INTO `web_base_area` VALUES (140402, '城区', 140401);
INSERT INTO `web_base_area` VALUES (140411, '郊区', 140401);
INSERT INTO `web_base_area` VALUES (140421, '长治县', 140400);
INSERT INTO `web_base_area` VALUES (140423, '襄垣县', 140400);
INSERT INTO `web_base_area` VALUES (140424, '屯留县', 140400);
INSERT INTO `web_base_area` VALUES (140425, '平顺县', 140400);
INSERT INTO `web_base_area` VALUES (140426, '黎城县', 140400);
INSERT INTO `web_base_area` VALUES (140427, '壶关县', 140400);
INSERT INTO `web_base_area` VALUES (140428, '长子县', 140400);
INSERT INTO `web_base_area` VALUES (140429, '武乡县', 140400);
INSERT INTO `web_base_area` VALUES (140430, '沁县', 140400);
INSERT INTO `web_base_area` VALUES (140431, '沁源县', 140400);
INSERT INTO `web_base_area` VALUES (140481, '潞城市', 140400);
INSERT INTO `web_base_area` VALUES (140500, '晋城市', 140000);
INSERT INTO `web_base_area` VALUES (140501, '市辖区', 140500);
INSERT INTO `web_base_area` VALUES (140502, '城区', 140501);
INSERT INTO `web_base_area` VALUES (140521, '沁水县', 140500);
INSERT INTO `web_base_area` VALUES (140522, '阳城县', 140500);
INSERT INTO `web_base_area` VALUES (140524, '陵川县', 140500);
INSERT INTO `web_base_area` VALUES (140525, '泽州县', 140500);
INSERT INTO `web_base_area` VALUES (140581, '高平市', 140500);
INSERT INTO `web_base_area` VALUES (140600, '朔州市', 140000);
INSERT INTO `web_base_area` VALUES (140601, '市辖区', 140600);
INSERT INTO `web_base_area` VALUES (140602, '朔城区', 140601);
INSERT INTO `web_base_area` VALUES (140603, '平鲁区', 140601);
INSERT INTO `web_base_area` VALUES (140621, '山阴县', 140600);
INSERT INTO `web_base_area` VALUES (140622, '应县', 140600);
INSERT INTO `web_base_area` VALUES (140623, '右玉县', 140600);
INSERT INTO `web_base_area` VALUES (140624, '怀仁县', 140600);
INSERT INTO `web_base_area` VALUES (140700, '晋中市', 140000);
INSERT INTO `web_base_area` VALUES (140701, '市辖区', 140700);
INSERT INTO `web_base_area` VALUES (140702, '榆次区', 140701);
INSERT INTO `web_base_area` VALUES (140721, '榆社县', 140700);
INSERT INTO `web_base_area` VALUES (140722, '左权县', 140700);
INSERT INTO `web_base_area` VALUES (140723, '和顺县', 140700);
INSERT INTO `web_base_area` VALUES (140724, '昔阳县', 140700);
INSERT INTO `web_base_area` VALUES (140725, '寿阳县', 140700);
INSERT INTO `web_base_area` VALUES (140726, '太谷县', 140700);
INSERT INTO `web_base_area` VALUES (140727, '祁县', 140700);
INSERT INTO `web_base_area` VALUES (140728, '平遥县', 140700);
INSERT INTO `web_base_area` VALUES (140729, '灵石县', 140700);
INSERT INTO `web_base_area` VALUES (140781, '介休市', 140700);
INSERT INTO `web_base_area` VALUES (140800, '运城市', 140000);
INSERT INTO `web_base_area` VALUES (140801, '市辖区', 140800);
INSERT INTO `web_base_area` VALUES (140802, '盐湖区', 140801);
INSERT INTO `web_base_area` VALUES (140821, '临猗县', 140800);
INSERT INTO `web_base_area` VALUES (140822, '万荣县', 140800);
INSERT INTO `web_base_area` VALUES (140823, '闻喜县', 140800);
INSERT INTO `web_base_area` VALUES (140824, '稷山县', 140800);
INSERT INTO `web_base_area` VALUES (140825, '新绛县', 140800);
INSERT INTO `web_base_area` VALUES (140826, '绛县', 140800);
INSERT INTO `web_base_area` VALUES (140827, '垣曲县', 140800);
INSERT INTO `web_base_area` VALUES (140828, '夏县', 140800);
INSERT INTO `web_base_area` VALUES (140829, '平陆县', 140800);
INSERT INTO `web_base_area` VALUES (140830, '芮城县', 140800);
INSERT INTO `web_base_area` VALUES (140881, '永济市', 140800);
INSERT INTO `web_base_area` VALUES (140882, '河津市', 140800);
INSERT INTO `web_base_area` VALUES (140900, '忻州市', 140000);
INSERT INTO `web_base_area` VALUES (140901, '忻府区', 140900);
INSERT INTO `web_base_area` VALUES (140921, '定襄县', 140900);
INSERT INTO `web_base_area` VALUES (140922, '五台县', 140900);
INSERT INTO `web_base_area` VALUES (140923, '代县', 140900);
INSERT INTO `web_base_area` VALUES (140924, '繁峙县', 140900);
INSERT INTO `web_base_area` VALUES (140925, '宁武县', 140900);
INSERT INTO `web_base_area` VALUES (140926, '静乐县', 140900);
INSERT INTO `web_base_area` VALUES (140927, '神池县', 140900);
INSERT INTO `web_base_area` VALUES (140928, '五寨县', 140900);
INSERT INTO `web_base_area` VALUES (140929, '岢岚县', 140900);
INSERT INTO `web_base_area` VALUES (140930, '河曲县', 140900);
INSERT INTO `web_base_area` VALUES (140931, '保德县', 140900);
INSERT INTO `web_base_area` VALUES (140932, '偏关县', 140900);
INSERT INTO `web_base_area` VALUES (140981, '原平市', 140900);
INSERT INTO `web_base_area` VALUES (141000, '临汾市', 140000);
INSERT INTO `web_base_area` VALUES (141001, '市辖区', 141000);
INSERT INTO `web_base_area` VALUES (141002, '尧都区', 141000);
INSERT INTO `web_base_area` VALUES (141021, '曲沃县', 141000);
INSERT INTO `web_base_area` VALUES (141022, '翼城县', 141000);
INSERT INTO `web_base_area` VALUES (141023, '襄汾县', 141000);
INSERT INTO `web_base_area` VALUES (141024, '洪洞县', 141000);
INSERT INTO `web_base_area` VALUES (141025, '古县', 141000);
INSERT INTO `web_base_area` VALUES (141026, '安泽县', 141000);
INSERT INTO `web_base_area` VALUES (141027, '浮山县', 141000);
INSERT INTO `web_base_area` VALUES (141028, '吉县', 141000);
INSERT INTO `web_base_area` VALUES (141029, '乡宁县', 141000);
INSERT INTO `web_base_area` VALUES (141030, '大宁县', 141000);
INSERT INTO `web_base_area` VALUES (141031, '隰县', 141000);
INSERT INTO `web_base_area` VALUES (141032, '永和县', 141000);
INSERT INTO `web_base_area` VALUES (141033, '蒲县', 141000);
INSERT INTO `web_base_area` VALUES (141034, '汾西县', 141000);
INSERT INTO `web_base_area` VALUES (141081, '侯马市', 141000);
INSERT INTO `web_base_area` VALUES (141082, '霍州市', 141000);
INSERT INTO `web_base_area` VALUES (141100, '吕梁市', 140000);
INSERT INTO `web_base_area` VALUES (141101, '市辖区', 141100);
INSERT INTO `web_base_area` VALUES (141102, '离石区', 141101);
INSERT INTO `web_base_area` VALUES (141121, '文水县', 141100);
INSERT INTO `web_base_area` VALUES (141122, '交城县', 141100);
INSERT INTO `web_base_area` VALUES (141123, '兴县', 141100);
INSERT INTO `web_base_area` VALUES (141124, '临县', 141100);
INSERT INTO `web_base_area` VALUES (141125, '柳林县', 141100);
INSERT INTO `web_base_area` VALUES (141126, '石楼县', 141100);
INSERT INTO `web_base_area` VALUES (141127, '岚县', 141100);
INSERT INTO `web_base_area` VALUES (141128, '方山县', 141100);
INSERT INTO `web_base_area` VALUES (141129, '中阳县', 141100);
INSERT INTO `web_base_area` VALUES (141130, '交口县', 141100);
INSERT INTO `web_base_area` VALUES (141181, '孝义市', 141100);
INSERT INTO `web_base_area` VALUES (141182, '汾阳市', 141100);
INSERT INTO `web_base_area` VALUES (150000, '内蒙古自治区', 0);
INSERT INTO `web_base_area` VALUES (150100, '呼和浩特市', 150000);
INSERT INTO `web_base_area` VALUES (150101, '市辖区', 150100);
INSERT INTO `web_base_area` VALUES (150102, '新城区', 150101);
INSERT INTO `web_base_area` VALUES (150103, '回民区', 150101);
INSERT INTO `web_base_area` VALUES (150104, '玉泉区', 150101);
INSERT INTO `web_base_area` VALUES (150105, '赛罕区', 150101);
INSERT INTO `web_base_area` VALUES (150121, '土默特左旗', 150100);
INSERT INTO `web_base_area` VALUES (150122, '托克托县', 150100);
INSERT INTO `web_base_area` VALUES (150123, '和林格尔县', 150100);
INSERT INTO `web_base_area` VALUES (150124, '清水河县', 150100);
INSERT INTO `web_base_area` VALUES (150125, '武川县', 150100);
INSERT INTO `web_base_area` VALUES (150200, '包头市', 150000);
INSERT INTO `web_base_area` VALUES (150201, '市辖区', 150200);
INSERT INTO `web_base_area` VALUES (150202, '东河区', 150201);
INSERT INTO `web_base_area` VALUES (150203, '昆都仑区', 150201);
INSERT INTO `web_base_area` VALUES (150204, '青山区', 150201);
INSERT INTO `web_base_area` VALUES (150205, '石拐区', 150201);
INSERT INTO `web_base_area` VALUES (150206, '白云矿区', 150201);
INSERT INTO `web_base_area` VALUES (150207, '九原区', 150201);
INSERT INTO `web_base_area` VALUES (150221, '土默特右旗', 150200);
INSERT INTO `web_base_area` VALUES (150222, '固阳县', 150200);
INSERT INTO `web_base_area` VALUES (150223, '达尔罕茂明安联合旗', 150200);
INSERT INTO `web_base_area` VALUES (150300, '乌海市', 150000);
INSERT INTO `web_base_area` VALUES (150301, '市辖区', 150300);
INSERT INTO `web_base_area` VALUES (150302, '海勃湾区', 150301);
INSERT INTO `web_base_area` VALUES (150303, '海南区', 150301);
INSERT INTO `web_base_area` VALUES (150304, '乌达区', 150301);
INSERT INTO `web_base_area` VALUES (150400, '赤峰市', 150000);
INSERT INTO `web_base_area` VALUES (150401, '市辖区', 150400);
INSERT INTO `web_base_area` VALUES (150402, '红山区', 150401);
INSERT INTO `web_base_area` VALUES (150403, '元宝山区', 150401);
INSERT INTO `web_base_area` VALUES (150404, '松山区', 150401);
INSERT INTO `web_base_area` VALUES (150421, '阿鲁科尔沁旗', 150400);
INSERT INTO `web_base_area` VALUES (150422, '巴林左旗', 150400);
INSERT INTO `web_base_area` VALUES (150423, '巴林右旗', 150400);
INSERT INTO `web_base_area` VALUES (150424, '林西县', 150400);
INSERT INTO `web_base_area` VALUES (150425, '克什克腾旗', 150400);
INSERT INTO `web_base_area` VALUES (150426, '翁牛特旗', 150400);
INSERT INTO `web_base_area` VALUES (150428, '喀喇沁旗', 150400);
INSERT INTO `web_base_area` VALUES (150429, '宁城县', 150400);
INSERT INTO `web_base_area` VALUES (150430, '敖汉旗', 150400);
INSERT INTO `web_base_area` VALUES (150500, '通辽市', 150000);
INSERT INTO `web_base_area` VALUES (150501, '市辖区', 150500);
INSERT INTO `web_base_area` VALUES (150502, '科尔沁区', 150501);
INSERT INTO `web_base_area` VALUES (150521, '科尔沁左翼中旗', 150500);
INSERT INTO `web_base_area` VALUES (150522, '科尔沁左翼后旗', 150500);
INSERT INTO `web_base_area` VALUES (150523, '开鲁县', 150500);
INSERT INTO `web_base_area` VALUES (150524, '库伦旗', 150500);
INSERT INTO `web_base_area` VALUES (150525, '奈曼旗', 150500);
INSERT INTO `web_base_area` VALUES (150526, '扎鲁特旗', 150500);
INSERT INTO `web_base_area` VALUES (150581, '霍林郭勒市', 150500);
INSERT INTO `web_base_area` VALUES (150600, '鄂尔多斯市', 150000);
INSERT INTO `web_base_area` VALUES (150602, '东胜区', 150600);
INSERT INTO `web_base_area` VALUES (150621, '达拉特旗', 150600);
INSERT INTO `web_base_area` VALUES (150622, '准格尔旗', 150600);
INSERT INTO `web_base_area` VALUES (150623, '鄂托克前旗', 150600);
INSERT INTO `web_base_area` VALUES (150624, '鄂托克旗', 150600);
INSERT INTO `web_base_area` VALUES (150625, '杭锦旗', 150600);
INSERT INTO `web_base_area` VALUES (150626, '乌审旗', 150600);
INSERT INTO `web_base_area` VALUES (150627, '伊金霍洛旗', 150600);
INSERT INTO `web_base_area` VALUES (150700, '呼伦贝尔市', 150000);
INSERT INTO `web_base_area` VALUES (150701, '市辖区', 150700);
INSERT INTO `web_base_area` VALUES (150702, '海拉尔区', 150701);
INSERT INTO `web_base_area` VALUES (150721, '阿荣旗', 150700);
INSERT INTO `web_base_area` VALUES (150722, '莫力达瓦达斡尔族自治旗', 150700);
INSERT INTO `web_base_area` VALUES (150723, '鄂伦春自治旗', 150700);
INSERT INTO `web_base_area` VALUES (150724, '鄂温克族自治旗', 150700);
INSERT INTO `web_base_area` VALUES (150725, '陈巴尔虎旗', 150700);
INSERT INTO `web_base_area` VALUES (150726, '新巴尔虎左旗', 150700);
INSERT INTO `web_base_area` VALUES (150727, '新巴尔虎右旗', 150700);
INSERT INTO `web_base_area` VALUES (150781, '满洲里市', 150700);
INSERT INTO `web_base_area` VALUES (150782, '牙克石市', 150700);
INSERT INTO `web_base_area` VALUES (150783, '扎兰屯市', 150700);
INSERT INTO `web_base_area` VALUES (150784, '额尔古纳市', 150700);
INSERT INTO `web_base_area` VALUES (150785, '根河市', 150700);
INSERT INTO `web_base_area` VALUES (150800, '巴彦淖尔市', 150000);
INSERT INTO `web_base_area` VALUES (150801, '市辖区', 150800);
INSERT INTO `web_base_area` VALUES (150802, '临河区', 150800);
INSERT INTO `web_base_area` VALUES (150821, '五原县', 150800);
INSERT INTO `web_base_area` VALUES (150822, '磴口县', 150800);
INSERT INTO `web_base_area` VALUES (150823, '乌拉特前旗', 150800);
INSERT INTO `web_base_area` VALUES (150824, '乌拉特中旗', 150800);
INSERT INTO `web_base_area` VALUES (150825, '乌拉特后旗', 150800);
INSERT INTO `web_base_area` VALUES (150826, '杭锦后旗', 150800);
INSERT INTO `web_base_area` VALUES (150900, '乌兰察布市', 150000);
INSERT INTO `web_base_area` VALUES (150901, '市辖区', 150900);
INSERT INTO `web_base_area` VALUES (150902, '集宁区', 150901);
INSERT INTO `web_base_area` VALUES (150921, '卓资县', 150900);
INSERT INTO `web_base_area` VALUES (150922, '化德县', 150900);
INSERT INTO `web_base_area` VALUES (150923, '商都县', 150900);
INSERT INTO `web_base_area` VALUES (150924, '兴和县', 150900);
INSERT INTO `web_base_area` VALUES (150925, '凉城县', 150900);
INSERT INTO `web_base_area` VALUES (150926, '察哈尔右翼前旗', 150900);
INSERT INTO `web_base_area` VALUES (150927, '察哈尔右翼中旗', 150900);
INSERT INTO `web_base_area` VALUES (150928, '察哈尔右翼后旗', 150900);
INSERT INTO `web_base_area` VALUES (150929, '四子王旗', 150900);
INSERT INTO `web_base_area` VALUES (150981, '丰镇市', 150900);
INSERT INTO `web_base_area` VALUES (152200, '兴安盟', 150000);
INSERT INTO `web_base_area` VALUES (152201, '乌兰浩特市', 152200);
INSERT INTO `web_base_area` VALUES (152202, '阿尔山市', 152200);
INSERT INTO `web_base_area` VALUES (152221, '科尔沁右翼前旗', 152200);
INSERT INTO `web_base_area` VALUES (152222, '科尔沁右翼中旗', 152200);
INSERT INTO `web_base_area` VALUES (152223, '扎赉特旗', 152200);
INSERT INTO `web_base_area` VALUES (152224, '突泉县', 152200);
INSERT INTO `web_base_area` VALUES (152500, '锡林郭勒盟', 150000);
INSERT INTO `web_base_area` VALUES (152501, '二连浩特市', 152500);
INSERT INTO `web_base_area` VALUES (152502, '锡林浩特市', 152500);
INSERT INTO `web_base_area` VALUES (152522, '阿巴嘎旗', 152500);
INSERT INTO `web_base_area` VALUES (152523, '苏尼特左旗', 152500);
INSERT INTO `web_base_area` VALUES (152524, '苏尼特右旗', 152500);
INSERT INTO `web_base_area` VALUES (152525, '东乌珠穆沁旗', 152500);
INSERT INTO `web_base_area` VALUES (152526, '西乌珠穆沁旗', 152500);
INSERT INTO `web_base_area` VALUES (152527, '太仆寺旗', 152500);
INSERT INTO `web_base_area` VALUES (152528, '镶黄旗', 152500);
INSERT INTO `web_base_area` VALUES (152529, '正镶白旗', 152500);
INSERT INTO `web_base_area` VALUES (152530, '正蓝旗', 152500);
INSERT INTO `web_base_area` VALUES (152531, '多伦县', 152500);
INSERT INTO `web_base_area` VALUES (152900, '阿拉善盟', 150000);
INSERT INTO `web_base_area` VALUES (152921, '阿拉善左旗', 152900);
INSERT INTO `web_base_area` VALUES (152922, '阿拉善右旗', 152900);
INSERT INTO `web_base_area` VALUES (152923, '额济纳旗', 152900);
INSERT INTO `web_base_area` VALUES (210000, '辽宁省', 0);
INSERT INTO `web_base_area` VALUES (210100, '沈阳市', 210000);
INSERT INTO `web_base_area` VALUES (210101, '市辖区', 210100);
INSERT INTO `web_base_area` VALUES (210102, '和平区', 210101);
INSERT INTO `web_base_area` VALUES (210103, '沈河区', 210101);
INSERT INTO `web_base_area` VALUES (210104, '大东区', 210101);
INSERT INTO `web_base_area` VALUES (210105, '皇姑区', 210101);
INSERT INTO `web_base_area` VALUES (210106, '铁西区', 210101);
INSERT INTO `web_base_area` VALUES (210111, '苏家屯区', 210101);
INSERT INTO `web_base_area` VALUES (210112, '东陵区', 210101);
INSERT INTO `web_base_area` VALUES (210113, '新城子区', 210101);
INSERT INTO `web_base_area` VALUES (210114, '于洪区', 210101);
INSERT INTO `web_base_area` VALUES (210122, '辽中县', 210100);
INSERT INTO `web_base_area` VALUES (210123, '康平县', 210100);
INSERT INTO `web_base_area` VALUES (210124, '法库县', 210100);
INSERT INTO `web_base_area` VALUES (210181, '新民市', 210100);
INSERT INTO `web_base_area` VALUES (210182, '沈北新区', 210100);
INSERT INTO `web_base_area` VALUES (210200, '大连市', 210000);
INSERT INTO `web_base_area` VALUES (210201, '市辖区', 210200);
INSERT INTO `web_base_area` VALUES (210202, '中山区', 210201);
INSERT INTO `web_base_area` VALUES (210203, '西岗区', 210201);
INSERT INTO `web_base_area` VALUES (210204, '沙河口区', 210201);
INSERT INTO `web_base_area` VALUES (210211, '甘井子区', 210201);
INSERT INTO `web_base_area` VALUES (210212, '旅顺口区', 210201);
INSERT INTO `web_base_area` VALUES (210213, '金州区', 210201);
INSERT INTO `web_base_area` VALUES (210224, '长海县', 210200);
INSERT INTO `web_base_area` VALUES (210281, '瓦房店市', 210200);
INSERT INTO `web_base_area` VALUES (210282, '普兰店市', 210200);
INSERT INTO `web_base_area` VALUES (210283, '庄河市', 210200);
INSERT INTO `web_base_area` VALUES (210300, '鞍山市', 210000);
INSERT INTO `web_base_area` VALUES (210301, '市辖区', 210300);
INSERT INTO `web_base_area` VALUES (210302, '铁东区', 210301);
INSERT INTO `web_base_area` VALUES (210303, '铁西区', 210301);
INSERT INTO `web_base_area` VALUES (210304, '立山区', 210301);
INSERT INTO `web_base_area` VALUES (210311, '千山区', 210301);
INSERT INTO `web_base_area` VALUES (210321, '台安县', 210300);
INSERT INTO `web_base_area` VALUES (210323, '岫岩满族自治县', 210300);
INSERT INTO `web_base_area` VALUES (210381, '海城市', 210300);
INSERT INTO `web_base_area` VALUES (210400, '抚顺市', 210000);
INSERT INTO `web_base_area` VALUES (210401, '市辖区', 210400);
INSERT INTO `web_base_area` VALUES (210402, '新抚区', 210401);
INSERT INTO `web_base_area` VALUES (210403, '东洲区', 210401);
INSERT INTO `web_base_area` VALUES (210404, '望花区', 210401);
INSERT INTO `web_base_area` VALUES (210411, '顺城区', 210401);
INSERT INTO `web_base_area` VALUES (210421, '抚顺县', 210400);
INSERT INTO `web_base_area` VALUES (210422, '新宾满族自治县', 210400);
INSERT INTO `web_base_area` VALUES (210423, '清原满族自治县', 210400);
INSERT INTO `web_base_area` VALUES (210500, '本溪市', 210000);
INSERT INTO `web_base_area` VALUES (210501, '市辖区', 210500);
INSERT INTO `web_base_area` VALUES (210502, '平山区', 210501);
INSERT INTO `web_base_area` VALUES (210503, '溪湖??', 210501);
INSERT INTO `web_base_area` VALUES (210504, '明山区', 210501);
INSERT INTO `web_base_area` VALUES (210505, '南芬区', 210501);
INSERT INTO `web_base_area` VALUES (210521, '本溪满族自治县', 210500);
INSERT INTO `web_base_area` VALUES (210522, '桓仁满族自治县', 210500);
INSERT INTO `web_base_area` VALUES (210600, '丹东市', 210000);
INSERT INTO `web_base_area` VALUES (210601, '市辖区', 210600);
INSERT INTO `web_base_area` VALUES (210602, '元宝区', 210601);
INSERT INTO `web_base_area` VALUES (210603, '振兴区', 210601);
INSERT INTO `web_base_area` VALUES (210604, '振安区', 210601);
INSERT INTO `web_base_area` VALUES (210624, '宽甸满族自治县', 210600);
INSERT INTO `web_base_area` VALUES (210681, '东港市', 210600);
INSERT INTO `web_base_area` VALUES (210682, '凤城市', 210600);
INSERT INTO `web_base_area` VALUES (210700, '锦州市', 210000);
INSERT INTO `web_base_area` VALUES (210701, '市辖区', 210700);
INSERT INTO `web_base_area` VALUES (210702, '古塔区', 210701);
INSERT INTO `web_base_area` VALUES (210703, '凌河区', 210701);
INSERT INTO `web_base_area` VALUES (210711, '太和区', 210701);
INSERT INTO `web_base_area` VALUES (210726, '黑山县', 210700);
INSERT INTO `web_base_area` VALUES (210727, '义县', 210700);
INSERT INTO `web_base_area` VALUES (210781, '凌海市', 210700);
INSERT INTO `web_base_area` VALUES (210782, '北宁市', 210700);
INSERT INTO `web_base_area` VALUES (210800, '营口市', 210000);
INSERT INTO `web_base_area` VALUES (210801, '市辖区', 210800);
INSERT INTO `web_base_area` VALUES (210802, '站前区', 210801);
INSERT INTO `web_base_area` VALUES (210803, '西市区', 210801);
INSERT INTO `web_base_area` VALUES (210804, '鲅鱼圈区', 210801);
INSERT INTO `web_base_area` VALUES (210811, '老边区', 210801);
INSERT INTO `web_base_area` VALUES (210881, '盖州市', 210800);
INSERT INTO `web_base_area` VALUES (210882, '大石桥市', 210800);
INSERT INTO `web_base_area` VALUES (210900, '阜新市', 210000);
INSERT INTO `web_base_area` VALUES (210901, '市辖区', 210900);
INSERT INTO `web_base_area` VALUES (210902, '海州区', 210901);
INSERT INTO `web_base_area` VALUES (210903, '新邱区', 210901);
INSERT INTO `web_base_area` VALUES (210904, '太平区', 210901);
INSERT INTO `web_base_area` VALUES (210905, '清河门区', 210901);
INSERT INTO `web_base_area` VALUES (210911, '细河区', 210901);
INSERT INTO `web_base_area` VALUES (210921, '阜新蒙古族自治县', 210900);
INSERT INTO `web_base_area` VALUES (210922, '彰武县', 210900);
INSERT INTO `web_base_area` VALUES (211000, '辽阳市', 210000);
INSERT INTO `web_base_area` VALUES (211001, '市辖区', 211000);
INSERT INTO `web_base_area` VALUES (211002, '白塔区', 211001);
INSERT INTO `web_base_area` VALUES (211003, '文圣区', 211001);
INSERT INTO `web_base_area` VALUES (211004, '宏伟区', 211001);
INSERT INTO `web_base_area` VALUES (211005, '弓长岭区', 211001);
INSERT INTO `web_base_area` VALUES (211011, '太子河区', 211001);
INSERT INTO `web_base_area` VALUES (211021, '辽阳县', 211000);
INSERT INTO `web_base_area` VALUES (211081, '灯塔市', 211000);
INSERT INTO `web_base_area` VALUES (211100, '盘锦市', 210000);
INSERT INTO `web_base_area` VALUES (211101, '市辖区', 211100);
INSERT INTO `web_base_area` VALUES (211102, '双台子区', 211101);
INSERT INTO `web_base_area` VALUES (211103, '兴隆台区', 211101);
INSERT INTO `web_base_area` VALUES (211121, '大洼县', 211100);
INSERT INTO `web_base_area` VALUES (211122, '盘山县', 211100);
INSERT INTO `web_base_area` VALUES (211200, '铁岭市', 210000);
INSERT INTO `web_base_area` VALUES (211201, '市辖区', 211200);
INSERT INTO `web_base_area` VALUES (211202, '银州区', 211201);
INSERT INTO `web_base_area` VALUES (211204, '清河区', 211201);
INSERT INTO `web_base_area` VALUES (211221, '铁岭县', 211200);
INSERT INTO `web_base_area` VALUES (211223, '西丰县', 211200);
INSERT INTO `web_base_area` VALUES (211224, '昌图县', 211200);
INSERT INTO `web_base_area` VALUES (211281, '调兵山市', 211200);
INSERT INTO `web_base_area` VALUES (211282, '开原市', 211200);
INSERT INTO `web_base_area` VALUES (211300, '朝阳市', 210000);
INSERT INTO `web_base_area` VALUES (211301, '市辖区', 211300);
INSERT INTO `web_base_area` VALUES (211302, '双塔区', 211301);
INSERT INTO `web_base_area` VALUES (211303, '龙城区', 211301);
INSERT INTO `web_base_area` VALUES (211321, '朝阳县', 211300);
INSERT INTO `web_base_area` VALUES (211322, '建平县', 211300);
INSERT INTO `web_base_area` VALUES (211324, '喀喇沁左翼蒙古族自治县', 211300);
INSERT INTO `web_base_area` VALUES (211381, '北票市', 211300);
INSERT INTO `web_base_area` VALUES (211382, '凌源市', 211300);
INSERT INTO `web_base_area` VALUES (211400, '葫芦岛市', 210000);
INSERT INTO `web_base_area` VALUES (211401, '市辖区', 211400);
INSERT INTO `web_base_area` VALUES (211402, '连山区', 211401);
INSERT INTO `web_base_area` VALUES (211403, '龙港区', 211401);
INSERT INTO `web_base_area` VALUES (211404, '南票区', 211401);
INSERT INTO `web_base_area` VALUES (211421, '绥中县', 211400);
INSERT INTO `web_base_area` VALUES (211422, '建昌县', 211400);
INSERT INTO `web_base_area` VALUES (211481, '兴城市', 211400);
INSERT INTO `web_base_area` VALUES (220000, '吉林省', 0);
INSERT INTO `web_base_area` VALUES (220100, '长春市', 220000);
INSERT INTO `web_base_area` VALUES (220101, '市辖区', 220100);
INSERT INTO `web_base_area` VALUES (220102, '南关区', 220101);
INSERT INTO `web_base_area` VALUES (220103, '宽城区', 220101);
INSERT INTO `web_base_area` VALUES (220104, '朝阳区', 220101);
INSERT INTO `web_base_area` VALUES (220105, '二道区', 220101);
INSERT INTO `web_base_area` VALUES (220106, '绿园区', 220101);
INSERT INTO `web_base_area` VALUES (220112, '双阳区', 220101);
INSERT INTO `web_base_area` VALUES (220122, '农安县', 220100);
INSERT INTO `web_base_area` VALUES (220181, '九台市', 220100);
INSERT INTO `web_base_area` VALUES (220182, '榆树市', 220100);
INSERT INTO `web_base_area` VALUES (220183, '德惠市', 220100);
INSERT INTO `web_base_area` VALUES (220200, '吉林市', 220000);
INSERT INTO `web_base_area` VALUES (220201, '市辖区', 220200);
INSERT INTO `web_base_area` VALUES (220202, '昌邑区', 220201);
INSERT INTO `web_base_area` VALUES (220203, '龙潭区', 220201);
INSERT INTO `web_base_area` VALUES (220204, '船营区', 220201);
INSERT INTO `web_base_area` VALUES (220211, '丰满区', 220201);
INSERT INTO `web_base_area` VALUES (220221, '永吉县', 220200);
INSERT INTO `web_base_area` VALUES (220281, '蛟河市', 220200);
INSERT INTO `web_base_area` VALUES (220282, '桦甸市', 220200);
INSERT INTO `web_base_area` VALUES (220283, '舒兰市', 220200);
INSERT INTO `web_base_area` VALUES (220284, '磐石市', 220200);
INSERT INTO `web_base_area` VALUES (220300, '四平市', 220000);
INSERT INTO `web_base_area` VALUES (220301, '市辖区', 220300);
INSERT INTO `web_base_area` VALUES (220302, '铁西区', 220301);
INSERT INTO `web_base_area` VALUES (220303, '铁东区', 220301);
INSERT INTO `web_base_area` VALUES (220322, '梨树县', 220300);
INSERT INTO `web_base_area` VALUES (220323, '伊通满族自治县', 220300);
INSERT INTO `web_base_area` VALUES (220381, '公主岭市', 220300);
INSERT INTO `web_base_area` VALUES (220382, '双辽市', 220300);
INSERT INTO `web_base_area` VALUES (220400, '辽源市', 220000);
INSERT INTO `web_base_area` VALUES (220401, '市辖区', 220400);
INSERT INTO `web_base_area` VALUES (220402, '龙山区', 220401);
INSERT INTO `web_base_area` VALUES (220403, '西安区', 220401);
INSERT INTO `web_base_area` VALUES (220421, '东丰县', 220400);
INSERT INTO `web_base_area` VALUES (220422, '东辽县', 220400);
INSERT INTO `web_base_area` VALUES (220500, '通化市', 220000);
INSERT INTO `web_base_area` VALUES (220501, '市辖区', 220500);
INSERT INTO `web_base_area` VALUES (220502, '东昌区', 220501);
INSERT INTO `web_base_area` VALUES (220503, '二道江区', 220501);
INSERT INTO `web_base_area` VALUES (220521, '通化县', 220500);
INSERT INTO `web_base_area` VALUES (220523, '辉南县', 220500);
INSERT INTO `web_base_area` VALUES (220524, '柳河县', 220500);
INSERT INTO `web_base_area` VALUES (220581, '梅河口市', 220500);
INSERT INTO `web_base_area` VALUES (220582, '集安市', 220500);
INSERT INTO `web_base_area` VALUES (220600, '白山市', 220000);
INSERT INTO `web_base_area` VALUES (220601, '市辖区', 220600);
INSERT INTO `web_base_area` VALUES (220602, '八道江区', 220601);
INSERT INTO `web_base_area` VALUES (220621, '抚松县', 220600);
INSERT INTO `web_base_area` VALUES (220622, '靖宇县', 220600);
INSERT INTO `web_base_area` VALUES (220623, '长白朝鲜族自治县', 220600);
INSERT INTO `web_base_area` VALUES (220625, '江源区', 220600);
INSERT INTO `web_base_area` VALUES (220681, '临江市', 220600);
INSERT INTO `web_base_area` VALUES (220700, '松原市', 220000);
INSERT INTO `web_base_area` VALUES (220701, '市辖区', 220700);
INSERT INTO `web_base_area` VALUES (220702, '宁江区', 220701);
INSERT INTO `web_base_area` VALUES (220721, '前郭尔罗斯蒙古族自治县', 220700);
INSERT INTO `web_base_area` VALUES (220722, '长岭县', 220700);
INSERT INTO `web_base_area` VALUES (220723, '乾安县', 220700);
INSERT INTO `web_base_area` VALUES (220724, '扶余市', 220700);
INSERT INTO `web_base_area` VALUES (220800, '白城市', 220000);
INSERT INTO `web_base_area` VALUES (220801, '市辖区', 220800);
INSERT INTO `web_base_area` VALUES (220802, '洮北区', 220800);
INSERT INTO `web_base_area` VALUES (220821, '镇赉县', 220800);
INSERT INTO `web_base_area` VALUES (220822, '通榆县', 220800);
INSERT INTO `web_base_area` VALUES (220881, '洮南市', 220800);
INSERT INTO `web_base_area` VALUES (220882, '大安市', 220800);
INSERT INTO `web_base_area` VALUES (222400, '延边朝鲜族自治州', 220000);
INSERT INTO `web_base_area` VALUES (222401, '延吉市', 222400);
INSERT INTO `web_base_area` VALUES (222402, '图们市', 222400);
INSERT INTO `web_base_area` VALUES (222403, '敦化市', 222400);
INSERT INTO `web_base_area` VALUES (222404, '珲春市', 222400);
INSERT INTO `web_base_area` VALUES (222405, '龙井市', 222400);
INSERT INTO `web_base_area` VALUES (222406, '和龙市', 222400);
INSERT INTO `web_base_area` VALUES (222424, '汪清县', 222400);
INSERT INTO `web_base_area` VALUES (222426, '安图县', 222400);
INSERT INTO `web_base_area` VALUES (230000, '黑龙江省', 0);
INSERT INTO `web_base_area` VALUES (230100, '哈尔滨市', 230000);
INSERT INTO `web_base_area` VALUES (230101, '市辖区', 230100);
INSERT INTO `web_base_area` VALUES (230102, '道里区', 230101);
INSERT INTO `web_base_area` VALUES (230103, '南岗区', 230101);
INSERT INTO `web_base_area` VALUES (230104, '道外区', 230101);
INSERT INTO `web_base_area` VALUES (230106, '香坊区', 230101);
INSERT INTO `web_base_area` VALUES (230107, '动力区', 230101);
INSERT INTO `web_base_area` VALUES (230108, '平房区', 230101);
INSERT INTO `web_base_area` VALUES (230109, '松北区', 230101);
INSERT INTO `web_base_area` VALUES (230111, '呼兰区', 230101);
INSERT INTO `web_base_area` VALUES (230123, '依兰县', 230100);
INSERT INTO `web_base_area` VALUES (230124, '方正县', 230100);
INSERT INTO `web_base_area` VALUES (230125, '宾县', 230100);
INSERT INTO `web_base_area` VALUES (230126, '巴彦县', 230100);
INSERT INTO `web_base_area` VALUES (230127, '木兰县', 230100);
INSERT INTO `web_base_area` VALUES (230128, '通河县', 230100);
INSERT INTO `web_base_area` VALUES (230129, '延寿县', 230100);
INSERT INTO `web_base_area` VALUES (230181, '阿城市', 230100);
INSERT INTO `web_base_area` VALUES (230182, '双城市', 230100);
INSERT INTO `web_base_area` VALUES (230183, '尚志市', 230100);
INSERT INTO `web_base_area` VALUES (230184, '五常市', 230100);
INSERT INTO `web_base_area` VALUES (230200, '齐齐哈尔市', 230000);
INSERT INTO `web_base_area` VALUES (230201, '市辖区', 230200);
INSERT INTO `web_base_area` VALUES (230202, '龙沙区', 230201);
INSERT INTO `web_base_area` VALUES (230203, '建华区', 230201);
INSERT INTO `web_base_area` VALUES (230204, '铁锋区', 230201);
INSERT INTO `web_base_area` VALUES (230205, '昂昂溪区', 230201);
INSERT INTO `web_base_area` VALUES (230206, '富拉尔基区', 230201);
INSERT INTO `web_base_area` VALUES (230207, '碾子山区', 230201);
INSERT INTO `web_base_area` VALUES (230208, '梅里斯达斡尔族区', 230201);
INSERT INTO `web_base_area` VALUES (230221, '龙江县', 230200);
INSERT INTO `web_base_area` VALUES (230223, '依安县', 230200);
INSERT INTO `web_base_area` VALUES (230224, '泰来县', 230200);
INSERT INTO `web_base_area` VALUES (230225, '甘南县', 230200);
INSERT INTO `web_base_area` VALUES (230227, '富裕县', 230200);
INSERT INTO `web_base_area` VALUES (230229, '克山县', 230200);
INSERT INTO `web_base_area` VALUES (230230, '克东县', 230200);
INSERT INTO `web_base_area` VALUES (230231, '拜泉县', 230200);
INSERT INTO `web_base_area` VALUES (230281, '讷河市', 230200);
INSERT INTO `web_base_area` VALUES (230300, '鸡西市', 230000);
INSERT INTO `web_base_area` VALUES (230301, '市辖区', 230300);
INSERT INTO `web_base_area` VALUES (230302, '鸡冠区', 230301);
INSERT INTO `web_base_area` VALUES (230303, '恒山区', 230301);
INSERT INTO `web_base_area` VALUES (230304, '滴道区', 230301);
INSERT INTO `web_base_area` VALUES (230305, '梨树区', 230301);
INSERT INTO `web_base_area` VALUES (230306, '城子河区', 230301);
INSERT INTO `web_base_area` VALUES (230307, '麻山区', 230301);
INSERT INTO `web_base_area` VALUES (230321, '鸡东县', 230300);
INSERT INTO `web_base_area` VALUES (230381, '虎林市', 230300);
INSERT INTO `web_base_area` VALUES (230382, '密山市', 230300);
INSERT INTO `web_base_area` VALUES (230400, '鹤岗市', 230000);
INSERT INTO `web_base_area` VALUES (230401, '市辖区', 230400);
INSERT INTO `web_base_area` VALUES (230402, '向阳区', 230401);
INSERT INTO `web_base_area` VALUES (230403, '工农区', 230401);
INSERT INTO `web_base_area` VALUES (230404, '南山区', 230401);
INSERT INTO `web_base_area` VALUES (230405, '兴安区', 230401);
INSERT INTO `web_base_area` VALUES (230406, '东山区', 230401);
INSERT INTO `web_base_area` VALUES (230407, '兴山区', 230401);
INSERT INTO `web_base_area` VALUES (230421, '萝北县', 230400);
INSERT INTO `web_base_area` VALUES (230422, '绥滨县', 230400);
INSERT INTO `web_base_area` VALUES (230500, '双鸭山市', 230000);
INSERT INTO `web_base_area` VALUES (230501, '市辖区', 230500);
INSERT INTO `web_base_area` VALUES (230502, '尖山区', 230501);
INSERT INTO `web_base_area` VALUES (230503, '岭东区', 230501);
INSERT INTO `web_base_area` VALUES (230505, '四方台区', 230501);
INSERT INTO `web_base_area` VALUES (230506, '宝山区', 230501);
INSERT INTO `web_base_area` VALUES (230521, '集贤县', 230500);
INSERT INTO `web_base_area` VALUES (230522, '友谊县', 230500);
INSERT INTO `web_base_area` VALUES (230523, '宝清县', 230500);
INSERT INTO `web_base_area` VALUES (230524, '饶河县', 230500);
INSERT INTO `web_base_area` VALUES (230600, '大庆市', 230000);
INSERT INTO `web_base_area` VALUES (230601, '市辖区', 230600);
INSERT INTO `web_base_area` VALUES (230602, '萨尔图区', 230601);
INSERT INTO `web_base_area` VALUES (230603, '龙凤区', 230601);
INSERT INTO `web_base_area` VALUES (230604, '让胡路区', 230601);
INSERT INTO `web_base_area` VALUES (230605, '红岗区', 230601);
INSERT INTO `web_base_area` VALUES (230606, '大同区', 230601);
INSERT INTO `web_base_area` VALUES (230621, '肇州县', 230600);
INSERT INTO `web_base_area` VALUES (230622, '肇源县', 230600);
INSERT INTO `web_base_area` VALUES (230623, '林甸县', 230600);
INSERT INTO `web_base_area` VALUES (230624, '杜尔伯特蒙古族自治县', 230600);
INSERT INTO `web_base_area` VALUES (230700, '伊春市', 230000);
INSERT INTO `web_base_area` VALUES (230701, '市辖区', 230700);
INSERT INTO `web_base_area` VALUES (230702, '伊春区', 230701);
INSERT INTO `web_base_area` VALUES (230703, '南岔区', 230701);
INSERT INTO `web_base_area` VALUES (230704, '友好区', 230701);
INSERT INTO `web_base_area` VALUES (230705, '西林区', 230701);
INSERT INTO `web_base_area` VALUES (230706, '翠峦区', 230701);
INSERT INTO `web_base_area` VALUES (230707, '新青区', 230701);
INSERT INTO `web_base_area` VALUES (230708, '美溪区', 230701);
INSERT INTO `web_base_area` VALUES (230709, '金山屯区', 230701);
INSERT INTO `web_base_area` VALUES (230710, '五营区', 230701);
INSERT INTO `web_base_area` VALUES (230711, '乌马河区', 230701);
INSERT INTO `web_base_area` VALUES (230712, '汤旺河区', 230701);
INSERT INTO `web_base_area` VALUES (230713, '带岭区', 230701);
INSERT INTO `web_base_area` VALUES (230714, '乌伊岭区', 230701);
INSERT INTO `web_base_area` VALUES (230715, '红星区', 230701);
INSERT INTO `web_base_area` VALUES (230716, '上甘岭区', 230701);
INSERT INTO `web_base_area` VALUES (230722, '嘉荫县', 230700);
INSERT INTO `web_base_area` VALUES (230781, '铁力市', 230700);
INSERT INTO `web_base_area` VALUES (230800, '佳木斯市', 230000);
INSERT INTO `web_base_area` VALUES (230801, '市辖区', 230800);
INSERT INTO `web_base_area` VALUES (230803, '向阳区', 230801);
INSERT INTO `web_base_area` VALUES (230804, '前进区', 230801);
INSERT INTO `web_base_area` VALUES (230805, '东风区', 230801);
INSERT INTO `web_base_area` VALUES (230811, '郊区', 230801);
INSERT INTO `web_base_area` VALUES (230822, '桦南县', 230800);
INSERT INTO `web_base_area` VALUES (230826, '桦川县', 230800);
INSERT INTO `web_base_area` VALUES (230828, '汤原县', 230800);
INSERT INTO `web_base_area` VALUES (230833, '抚远县', 230800);
INSERT INTO `web_base_area` VALUES (230881, '同江市', 230800);
INSERT INTO `web_base_area` VALUES (230882, '富锦市', 230800);
INSERT INTO `web_base_area` VALUES (230900, '七台河市', 230000);
INSERT INTO `web_base_area` VALUES (230901, '市辖区', 230900);
INSERT INTO `web_base_area` VALUES (230902, '新兴区', 230901);
INSERT INTO `web_base_area` VALUES (230903, '桃山区', 230901);
INSERT INTO `web_base_area` VALUES (230904, '茄子河区', 230901);
INSERT INTO `web_base_area` VALUES (230921, '勃利县', 230900);
INSERT INTO `web_base_area` VALUES (231000, '牡丹江市', 230000);
INSERT INTO `web_base_area` VALUES (231001, '市辖区', 231000);
INSERT INTO `web_base_area` VALUES (231002, '东安区', 231001);
INSERT INTO `web_base_area` VALUES (231003, '阳明区', 231001);
INSERT INTO `web_base_area` VALUES (231004, '爱民区', 231001);
INSERT INTO `web_base_area` VALUES (231005, '西安区', 231001);
INSERT INTO `web_base_area` VALUES (231024, '东宁县', 231000);
INSERT INTO `web_base_area` VALUES (231025, '林口县', 231000);
INSERT INTO `web_base_area` VALUES (231081, '绥芬河市', 231000);
INSERT INTO `web_base_area` VALUES (231083, '海林市', 231000);
INSERT INTO `web_base_area` VALUES (231084, '宁安市', 231000);
INSERT INTO `web_base_area` VALUES (231085, '穆棱市', 231000);
INSERT INTO `web_base_area` VALUES (231100, '黑河市', 230000);
INSERT INTO `web_base_area` VALUES (231101, '市辖区', 231100);
INSERT INTO `web_base_area` VALUES (231102, '爱辉区', 231101);
INSERT INTO `web_base_area` VALUES (231121, '嫩江县', 231100);
INSERT INTO `web_base_area` VALUES (231123, '逊克县', 231100);
INSERT INTO `web_base_area` VALUES (231124, '孙吴县', 231100);
INSERT INTO `web_base_area` VALUES (231181, '北安市', 231100);
INSERT INTO `web_base_area` VALUES (231182, '五大连池市', 231100);
INSERT INTO `web_base_area` VALUES (231200, '绥化市', 230000);
INSERT INTO `web_base_area` VALUES (231201, '北林区', 231200);
INSERT INTO `web_base_area` VALUES (231221, '望奎县', 231200);
INSERT INTO `web_base_area` VALUES (231222, '兰西县', 231200);
INSERT INTO `web_base_area` VALUES (231223, '青冈县', 231200);
INSERT INTO `web_base_area` VALUES (231224, '庆安县', 231200);
INSERT INTO `web_base_area` VALUES (231225, '明水县', 231200);
INSERT INTO `web_base_area` VALUES (231226, '绥棱县', 231200);
INSERT INTO `web_base_area` VALUES (231281, '安达市', 231200);
INSERT INTO `web_base_area` VALUES (231282, '肇东市', 231200);
INSERT INTO `web_base_area` VALUES (231283, '海伦市', 231200);
INSERT INTO `web_base_area` VALUES (232700, '大兴安岭地区', 230000);
INSERT INTO `web_base_area` VALUES (232701, '加格达奇区', 232700);
INSERT INTO `web_base_area` VALUES (232702, '松岭区', 232700);
INSERT INTO `web_base_area` VALUES (232703, '新林区', 232700);
INSERT INTO `web_base_area` VALUES (232704, '呼中区', 232700);
INSERT INTO `web_base_area` VALUES (232721, '呼玛县', 232700);
INSERT INTO `web_base_area` VALUES (232722, '塔河县', 232700);
INSERT INTO `web_base_area` VALUES (232723, '漠河县', 232700);
INSERT INTO `web_base_area` VALUES (310000, '上海市', 0);
INSERT INTO `web_base_area` VALUES (310100, '黄浦区', 310000);
INSERT INTO `web_base_area` VALUES (310300, '卢湾区', 310000);
INSERT INTO `web_base_area` VALUES (310400, '徐汇区', 310000);
INSERT INTO `web_base_area` VALUES (310500, '长宁区', 310000);
INSERT INTO `web_base_area` VALUES (310600, '静安区', 310000);
INSERT INTO `web_base_area` VALUES (310700, '普陀区', 310000);
INSERT INTO `web_base_area` VALUES (310800, '闸北区', 310000);
INSERT INTO `web_base_area` VALUES (310900, '虹口区', 310000);
INSERT INTO `web_base_area` VALUES (311000, '杨浦区', 310000);
INSERT INTO `web_base_area` VALUES (311200, '闵行区', 310000);
INSERT INTO `web_base_area` VALUES (311300, '宝山区', 310000);
INSERT INTO `web_base_area` VALUES (311400, '嘉定区', 310000);
INSERT INTO `web_base_area` VALUES (311500, '浦东新区', 310000);
INSERT INTO `web_base_area` VALUES (311600, '金山区', 310000);
INSERT INTO `web_base_area` VALUES (311700, '松江区', 310000);
INSERT INTO `web_base_area` VALUES (311800, '青浦区', 310000);
INSERT INTO `web_base_area` VALUES (311900, '南汇区', 310000);
INSERT INTO `web_base_area` VALUES (312000, '奉贤区', 310000);
INSERT INTO `web_base_area` VALUES (313000, '崇明县', 310000);
INSERT INTO `web_base_area` VALUES (320000, '江苏省', 0);
INSERT INTO `web_base_area` VALUES (320100, '南京市', 320000);
INSERT INTO `web_base_area` VALUES (320101, '市辖区', 320100);
INSERT INTO `web_base_area` VALUES (320102, '玄武区', 320101);
INSERT INTO `web_base_area` VALUES (320103, '白下区', 320101);
INSERT INTO `web_base_area` VALUES (320104, '秦淮区', 320101);
INSERT INTO `web_base_area` VALUES (320105, '建邺区', 320101);
INSERT INTO `web_base_area` VALUES (320106, '鼓楼区', 320101);
INSERT INTO `web_base_area` VALUES (320107, '下关区', 320101);
INSERT INTO `web_base_area` VALUES (320111, '浦口区', 320101);
INSERT INTO `web_base_area` VALUES (320113, '栖霞区', 320101);
INSERT INTO `web_base_area` VALUES (320114, '雨花台区', 320101);
INSERT INTO `web_base_area` VALUES (320115, '江宁区', 320101);
INSERT INTO `web_base_area` VALUES (320116, '六合区', 320101);
INSERT INTO `web_base_area` VALUES (320124, '溧水区', 320100);
INSERT INTO `web_base_area` VALUES (320125, '高淳区', 320100);
INSERT INTO `web_base_area` VALUES (320200, '无锡市', 320000);
INSERT INTO `web_base_area` VALUES (320201, '市辖区', 320200);
INSERT INTO `web_base_area` VALUES (320202, '崇安区', 320201);
INSERT INTO `web_base_area` VALUES (320203, '南长区', 320201);
INSERT INTO `web_base_area` VALUES (320204, '北塘区', 320201);
INSERT INTO `web_base_area` VALUES (320205, '锡山区', 320201);
INSERT INTO `web_base_area` VALUES (320206, '惠山区', 320201);
INSERT INTO `web_base_area` VALUES (320211, '滨湖区', 320201);
INSERT INTO `web_base_area` VALUES (320281, '江阴市', 320200);
INSERT INTO `web_base_area` VALUES (320282, '宜兴市', 320200);
INSERT INTO `web_base_area` VALUES (320300, '徐州市', 320000);
INSERT INTO `web_base_area` VALUES (320301, '泉山区', 320300);
INSERT INTO `web_base_area` VALUES (320302, '鼓楼区', 320300);
INSERT INTO `web_base_area` VALUES (320303, '云龙区', 320300);
INSERT INTO `web_base_area` VALUES (320304, '九里区', 320301);
INSERT INTO `web_base_area` VALUES (320305, '贾汪区', 320300);
INSERT INTO `web_base_area` VALUES (320321, '丰县', 320300);
INSERT INTO `web_base_area` VALUES (320322, '沛县', 320300);
INSERT INTO `web_base_area` VALUES (320323, '铜山县', 320300);
INSERT INTO `web_base_area` VALUES (320324, '睢宁县', 320300);
INSERT INTO `web_base_area` VALUES (320381, '新沂市', 320300);
INSERT INTO `web_base_area` VALUES (320382, '邳州市', 320300);
INSERT INTO `web_base_area` VALUES (320400, '常州市', 320000);
INSERT INTO `web_base_area` VALUES (320401, '市辖区', 320400);
INSERT INTO `web_base_area` VALUES (320402, '天宁区', 320401);
INSERT INTO `web_base_area` VALUES (320404, '钟楼区', 320401);
INSERT INTO `web_base_area` VALUES (320405, '戚墅堰区', 320401);
INSERT INTO `web_base_area` VALUES (320411, '新北区', 320401);
INSERT INTO `web_base_area` VALUES (320412, '武进区', 320401);
INSERT INTO `web_base_area` VALUES (320481, '溧阳市', 320400);
INSERT INTO `web_base_area` VALUES (320482, '金坛市', 320400);
INSERT INTO `web_base_area` VALUES (320500, '苏州市', 320000);
INSERT INTO `web_base_area` VALUES (320501, '市辖区', 320500);
INSERT INTO `web_base_area` VALUES (320502, '沧浪区', 320501);
INSERT INTO `web_base_area` VALUES (320503, '平江区', 320501);
INSERT INTO `web_base_area` VALUES (320504, '金阊区', 320501);
INSERT INTO `web_base_area` VALUES (320505, '虎丘区', 320501);
INSERT INTO `web_base_area` VALUES (320506, '吴中区', 320501);
INSERT INTO `web_base_area` VALUES (320507, '相城区', 320501);
INSERT INTO `web_base_area` VALUES (320581, '常熟市', 320500);
INSERT INTO `web_base_area` VALUES (320582, '张家港市', 320500);
INSERT INTO `web_base_area` VALUES (320583, '昆山市', 320500);
INSERT INTO `web_base_area` VALUES (320584, '吴江市', 320500);
INSERT INTO `web_base_area` VALUES (320585, '太仓市', 320500);
INSERT INTO `web_base_area` VALUES (320600, '南通市', 320000);
INSERT INTO `web_base_area` VALUES (320601, '市辖区', 320600);
INSERT INTO `web_base_area` VALUES (320602, '崇川区', 320601);
INSERT INTO `web_base_area` VALUES (320611, '港闸区', 320601);
INSERT INTO `web_base_area` VALUES (320621, '海安县', 320600);
INSERT INTO `web_base_area` VALUES (320623, '如东县', 320600);
INSERT INTO `web_base_area` VALUES (320681, '启东市', 320600);
INSERT INTO `web_base_area` VALUES (320682, '如皋市', 320600);
INSERT INTO `web_base_area` VALUES (320683, '通州市', 320600);
INSERT INTO `web_base_area` VALUES (320684, '海门市', 320600);
INSERT INTO `web_base_area` VALUES (320700, '连云港市', 320000);
INSERT INTO `web_base_area` VALUES (320701, '市辖区', 320700);
INSERT INTO `web_base_area` VALUES (320703, '连云区', 320701);
INSERT INTO `web_base_area` VALUES (320705, '新浦区', 320701);
INSERT INTO `web_base_area` VALUES (320706, '海州区', 320701);
INSERT INTO `web_base_area` VALUES (320721, '赣榆县', 320700);
INSERT INTO `web_base_area` VALUES (320722, '东海县', 320700);
INSERT INTO `web_base_area` VALUES (320723, '灌云县', 320700);
INSERT INTO `web_base_area` VALUES (320724, '灌南县', 320700);
INSERT INTO `web_base_area` VALUES (320800, '淮安市', 320000);
INSERT INTO `web_base_area` VALUES (320801, '市辖区', 320800);
INSERT INTO `web_base_area` VALUES (320802, '清河区', 320801);
INSERT INTO `web_base_area` VALUES (320803, '楚州区', 320801);
INSERT INTO `web_base_area` VALUES (320804, '淮阴区', 320801);
INSERT INTO `web_base_area` VALUES (320811, '清浦区', 320801);
INSERT INTO `web_base_area` VALUES (320826, '涟水县', 320800);
INSERT INTO `web_base_area` VALUES (320829, '洪泽县', 320800);
INSERT INTO `web_base_area` VALUES (320830, '盱眙县', 320800);
INSERT INTO `web_base_area` VALUES (320831, '金湖县', 320800);
INSERT INTO `web_base_area` VALUES (320900, '盐城市', 320000);
INSERT INTO `web_base_area` VALUES (320901, '市辖区', 320900);
INSERT INTO `web_base_area` VALUES (320902, '亭湖区', 320901);
INSERT INTO `web_base_area` VALUES (320903, '盐都区', 320901);
INSERT INTO `web_base_area` VALUES (320921, '响水县', 320900);
INSERT INTO `web_base_area` VALUES (320922, '滨海县', 320900);
INSERT INTO `web_base_area` VALUES (320923, '阜宁县', 320900);
INSERT INTO `web_base_area` VALUES (320924, '射阳县', 320900);
INSERT INTO `web_base_area` VALUES (320925, '建湖县', 320900);
INSERT INTO `web_base_area` VALUES (320981, '东台市', 320900);
INSERT INTO `web_base_area` VALUES (320982, '大丰市', 320900);
INSERT INTO `web_base_area` VALUES (321000, '扬州市', 320000);
INSERT INTO `web_base_area` VALUES (321001, '市辖区', 321000);
INSERT INTO `web_base_area` VALUES (321002, '广陵区', 321001);
INSERT INTO `web_base_area` VALUES (321003, '邗江区', 321001);
INSERT INTO `web_base_area` VALUES (321011, '维扬区', 321001);
INSERT INTO `web_base_area` VALUES (321023, '宝应县', 321000);
INSERT INTO `web_base_area` VALUES (321081, '仪征市', 321000);
INSERT INTO `web_base_area` VALUES (321084, '高邮市', 321000);
INSERT INTO `web_base_area` VALUES (321088, '江都市', 321000);
INSERT INTO `web_base_area` VALUES (321100, '镇江市', 320000);
INSERT INTO `web_base_area` VALUES (321101, '市辖区', 321100);
INSERT INTO `web_base_area` VALUES (321102, '京口区', 321101);
INSERT INTO `web_base_area` VALUES (321111, '润州区', 321101);
INSERT INTO `web_base_area` VALUES (321112, '丹徒区', 321101);
INSERT INTO `web_base_area` VALUES (321181, '丹阳市', 321100);
INSERT INTO `web_base_area` VALUES (321182, '扬中市', 321100);
INSERT INTO `web_base_area` VALUES (321183, '句容市', 321100);
INSERT INTO `web_base_area` VALUES (321200, '泰州市', 320000);
INSERT INTO `web_base_area` VALUES (321201, '市辖区', 321200);
INSERT INTO `web_base_area` VALUES (321202, '海陵区', 321201);
INSERT INTO `web_base_area` VALUES (321203, '高港区', 321201);
INSERT INTO `web_base_area` VALUES (321281, '兴化市', 321200);
INSERT INTO `web_base_area` VALUES (321282, '靖江市', 321200);
INSERT INTO `web_base_area` VALUES (321283, '泰兴市', 321200);
INSERT INTO `web_base_area` VALUES (321284, '姜堰市', 321200);
INSERT INTO `web_base_area` VALUES (321300, '宿迁市', 320000);
INSERT INTO `web_base_area` VALUES (321301, '市辖区', 321300);
INSERT INTO `web_base_area` VALUES (321302, '宿城区', 321301);
INSERT INTO `web_base_area` VALUES (321311, '宿豫区', 321301);
INSERT INTO `web_base_area` VALUES (321322, '沭阳县', 321300);
INSERT INTO `web_base_area` VALUES (321323, '泗阳县', 321300);
INSERT INTO `web_base_area` VALUES (321324, '泗洪县', 321300);
INSERT INTO `web_base_area` VALUES (330000, '浙江省', 0);
INSERT INTO `web_base_area` VALUES (330100, '杭州市', 330000);
INSERT INTO `web_base_area` VALUES (330101, '市辖区', 330100);
INSERT INTO `web_base_area` VALUES (330102, '上城区', 330101);
INSERT INTO `web_base_area` VALUES (330103, '下城区', 330101);
INSERT INTO `web_base_area` VALUES (330104, '江干区', 330101);
INSERT INTO `web_base_area` VALUES (330105, '拱墅区', 330101);
INSERT INTO `web_base_area` VALUES (330106, '西湖区', 330101);
INSERT INTO `web_base_area` VALUES (330108, '滨江区', 330101);
INSERT INTO `web_base_area` VALUES (330109, '萧山区', 330101);
INSERT INTO `web_base_area` VALUES (330110, '余杭区', 330101);
INSERT INTO `web_base_area` VALUES (330122, '桐庐县', 330100);
INSERT INTO `web_base_area` VALUES (330127, '淳安县', 330100);
INSERT INTO `web_base_area` VALUES (330182, '建德市', 330100);
INSERT INTO `web_base_area` VALUES (330183, '富阳市', 330100);
INSERT INTO `web_base_area` VALUES (330185, '临安市', 330100);
INSERT INTO `web_base_area` VALUES (330200, '宁波市', 330000);
INSERT INTO `web_base_area` VALUES (330201, '市辖区', 330200);
INSERT INTO `web_base_area` VALUES (330203, '海曙区', 330201);
INSERT INTO `web_base_area` VALUES (330204, '江东区', 330201);
INSERT INTO `web_base_area` VALUES (330205, '江北区', 330201);
INSERT INTO `web_base_area` VALUES (330206, '北仑区', 330201);
INSERT INTO `web_base_area` VALUES (330211, '镇海区', 330201);
INSERT INTO `web_base_area` VALUES (330212, '鄞州区', 330201);
INSERT INTO `web_base_area` VALUES (330225, '象山县', 330200);
INSERT INTO `web_base_area` VALUES (330226, '宁海县', 330200);
INSERT INTO `web_base_area` VALUES (330281, '余姚市', 330200);
INSERT INTO `web_base_area` VALUES (330282, '慈溪市', 330200);
INSERT INTO `web_base_area` VALUES (330283, '奉化市', 330200);
INSERT INTO `web_base_area` VALUES (330300, '温州市', 330000);
INSERT INTO `web_base_area` VALUES (330301, '市辖区', 330300);
INSERT INTO `web_base_area` VALUES (330302, '鹿城区', 330301);
INSERT INTO `web_base_area` VALUES (330303, '龙湾区', 330301);
INSERT INTO `web_base_area` VALUES (330304, '瓯海区', 330301);
INSERT INTO `web_base_area` VALUES (330322, '洞头县', 330300);
INSERT INTO `web_base_area` VALUES (330324, '永嘉县', 330300);
INSERT INTO `web_base_area` VALUES (330326, '平阳县', 330300);
INSERT INTO `web_base_area` VALUES (330327, '苍南县', 330300);
INSERT INTO `web_base_area` VALUES (330328, '文成县', 330300);
INSERT INTO `web_base_area` VALUES (330329, '泰顺县', 330300);
INSERT INTO `web_base_area` VALUES (330381, '瑞安市', 330300);
INSERT INTO `web_base_area` VALUES (330382, '乐清市', 330300);
INSERT INTO `web_base_area` VALUES (330400, '嘉兴市', 330000);
INSERT INTO `web_base_area` VALUES (330401, '市辖区', 330400);
INSERT INTO `web_base_area` VALUES (330402, '南湖区', 330401);
INSERT INTO `web_base_area` VALUES (330411, '秀洲区', 330401);
INSERT INTO `web_base_area` VALUES (330421, '嘉善县', 330400);
INSERT INTO `web_base_area` VALUES (330424, '海盐县', 330400);
INSERT INTO `web_base_area` VALUES (330481, '海宁市', 330400);
INSERT INTO `web_base_area` VALUES (330482, '平湖市', 330400);
INSERT INTO `web_base_area` VALUES (330483, '桐乡市', 330400);
INSERT INTO `web_base_area` VALUES (330500, '湖州市', 330000);
INSERT INTO `web_base_area` VALUES (330501, '市辖区', 330500);
INSERT INTO `web_base_area` VALUES (330502, '吴兴区', 330501);
INSERT INTO `web_base_area` VALUES (330503, '南浔区', 330501);
INSERT INTO `web_base_area` VALUES (330521, '德清县', 330500);
INSERT INTO `web_base_area` VALUES (330522, '长兴县', 330500);
INSERT INTO `web_base_area` VALUES (330523, '安吉县', 330500);
INSERT INTO `web_base_area` VALUES (330600, '绍兴市', 330000);
INSERT INTO `web_base_area` VALUES (330601, '市辖区', 330600);
INSERT INTO `web_base_area` VALUES (330602, '越城区', 330601);
INSERT INTO `web_base_area` VALUES (330621, '绍兴县', 330600);
INSERT INTO `web_base_area` VALUES (330624, '新昌县', 330600);
INSERT INTO `web_base_area` VALUES (330681, '诸暨市', 330600);
INSERT INTO `web_base_area` VALUES (330682, '上虞市', 330600);
INSERT INTO `web_base_area` VALUES (330683, '嵊州市', 330600);
INSERT INTO `web_base_area` VALUES (330700, '金华市', 330000);
INSERT INTO `web_base_area` VALUES (330701, '市辖区', 330700);
INSERT INTO `web_base_area` VALUES (330702, '婺城区', 330701);
INSERT INTO `web_base_area` VALUES (330703, '金东区', 330701);
INSERT INTO `web_base_area` VALUES (330723, '武义县', 330700);
INSERT INTO `web_base_area` VALUES (330726, '浦江县', 330700);
INSERT INTO `web_base_area` VALUES (330727, '磐安县', 330700);
INSERT INTO `web_base_area` VALUES (330781, '兰溪市', 330700);
INSERT INTO `web_base_area` VALUES (330782, '义乌市', 330700);
INSERT INTO `web_base_area` VALUES (330783, '东阳市', 330700);
INSERT INTO `web_base_area` VALUES (330784, '永康市', 330700);
INSERT INTO `web_base_area` VALUES (330800, '衢州市', 330000);
INSERT INTO `web_base_area` VALUES (330801, '市辖区', 330800);
INSERT INTO `web_base_area` VALUES (330802, '柯城区', 330801);
INSERT INTO `web_base_area` VALUES (330803, '衢江区', 330801);
INSERT INTO `web_base_area` VALUES (330822, '常山县', 330800);
INSERT INTO `web_base_area` VALUES (330824, '开化县', 330800);
INSERT INTO `web_base_area` VALUES (330825, '龙游县', 330800);
INSERT INTO `web_base_area` VALUES (330881, '江山市', 330800);
INSERT INTO `web_base_area` VALUES (330900, '舟山市', 330000);
INSERT INTO `web_base_area` VALUES (330901, '市辖区', 330900);
INSERT INTO `web_base_area` VALUES (330902, '定海区', 330901);
INSERT INTO `web_base_area` VALUES (330903, '普陀区', 330901);
INSERT INTO `web_base_area` VALUES (330921, '岱山县', 330900);
INSERT INTO `web_base_area` VALUES (330922, '嵊泗县', 330900);
INSERT INTO `web_base_area` VALUES (331000, '台州市', 330000);
INSERT INTO `web_base_area` VALUES (331001, '市辖区', 331000);
INSERT INTO `web_base_area` VALUES (331002, '椒江区', 331001);
INSERT INTO `web_base_area` VALUES (331003, '黄岩区', 331001);
INSERT INTO `web_base_area` VALUES (331004, '路桥区', 331001);
INSERT INTO `web_base_area` VALUES (331021, '玉环县', 331000);
INSERT INTO `web_base_area` VALUES (331022, '三门县', 331000);
INSERT INTO `web_base_area` VALUES (331023, '天台县', 331000);
INSERT INTO `web_base_area` VALUES (331024, '仙居县', 331000);
INSERT INTO `web_base_area` VALUES (331081, '温岭市', 331000);
INSERT INTO `web_base_area` VALUES (331082, '临海市', 331000);
INSERT INTO `web_base_area` VALUES (331100, '丽水市', 330000);
INSERT INTO `web_base_area` VALUES (331101, '市辖区', 331100);
INSERT INTO `web_base_area` VALUES (331102, '莲都区', 331101);
INSERT INTO `web_base_area` VALUES (331121, '青田县', 331100);
INSERT INTO `web_base_area` VALUES (331122, '缙云县', 331100);
INSERT INTO `web_base_area` VALUES (331123, '遂昌县', 331100);
INSERT INTO `web_base_area` VALUES (331124, '松阳县', 331100);
INSERT INTO `web_base_area` VALUES (331125, '云和县', 331100);
INSERT INTO `web_base_area` VALUES (331126, '庆元县', 331100);
INSERT INTO `web_base_area` VALUES (331127, '景宁畲族自治县', 331100);
INSERT INTO `web_base_area` VALUES (331181, '龙泉市', 331100);
INSERT INTO `web_base_area` VALUES (340000, '安徽省', 0);
INSERT INTO `web_base_area` VALUES (340100, '合肥市', 340000);
INSERT INTO `web_base_area` VALUES (340101, '市辖区', 340100);
INSERT INTO `web_base_area` VALUES (340102, '瑶海区', 340101);
INSERT INTO `web_base_area` VALUES (340103, '庐阳区', 340101);
INSERT INTO `web_base_area` VALUES (340104, '蜀山区', 340101);
INSERT INTO `web_base_area` VALUES (340111, '包河区', 340101);
INSERT INTO `web_base_area` VALUES (340121, '长丰县', 340100);
INSERT INTO `web_base_area` VALUES (340122, '肥东县', 340100);
INSERT INTO `web_base_area` VALUES (340123, '肥西县', 340100);
INSERT INTO `web_base_area` VALUES (340124, '庐江县', 340100);
INSERT INTO `web_base_area` VALUES (340181, '巢湖市', 340100);
INSERT INTO `web_base_area` VALUES (340200, '芜湖市', 340000);
INSERT INTO `web_base_area` VALUES (340201, '市辖区', 340200);
INSERT INTO `web_base_area` VALUES (340202, '镜湖区', 340201);
INSERT INTO `web_base_area` VALUES (340203, '马塘区', 340201);
INSERT INTO `web_base_area` VALUES (340207, '鸠江区', 340201);
INSERT INTO `web_base_area` VALUES (340221, '芜湖县', 340200);
INSERT INTO `web_base_area` VALUES (340222, '繁昌县', 340200);
INSERT INTO `web_base_area` VALUES (340223, '南陵县', 340200);
INSERT INTO `web_base_area` VALUES (340225, '无为县', 340200);
INSERT INTO `web_base_area` VALUES (340300, '蚌埠市', 340000);
INSERT INTO `web_base_area` VALUES (340301, '市辖区', 340300);
INSERT INTO `web_base_area` VALUES (340302, '龙子湖区', 340301);
INSERT INTO `web_base_area` VALUES (340303, '蚌山区', 340301);
INSERT INTO `web_base_area` VALUES (340304, '禹会区', 340301);
INSERT INTO `web_base_area` VALUES (340311, '淮上区', 340301);
INSERT INTO `web_base_area` VALUES (340321, '怀远县', 340300);
INSERT INTO `web_base_area` VALUES (340322, '五河县', 340300);
INSERT INTO `web_base_area` VALUES (340323, '固镇县', 340300);
INSERT INTO `web_base_area` VALUES (340400, '淮南市', 340000);
INSERT INTO `web_base_area` VALUES (340401, '市辖区', 340400);
INSERT INTO `web_base_area` VALUES (340402, '大通区', 340401);
INSERT INTO `web_base_area` VALUES (340403, '田家庵区', 340401);
INSERT INTO `web_base_area` VALUES (340404, '谢家集区', 340401);
INSERT INTO `web_base_area` VALUES (340405, '八公山区', 340401);
INSERT INTO `web_base_area` VALUES (340406, '潘集区', 340401);
INSERT INTO `web_base_area` VALUES (340421, '凤台县', 340400);
INSERT INTO `web_base_area` VALUES (340500, '马鞍山市', 340000);
INSERT INTO `web_base_area` VALUES (340501, '市辖区', 340500);
INSERT INTO `web_base_area` VALUES (340502, '金家庄区', 340501);
INSERT INTO `web_base_area` VALUES (340503, '花山区', 340501);
INSERT INTO `web_base_area` VALUES (340504, '雨山区', 340501);
INSERT INTO `web_base_area` VALUES (340521, '当涂县', 340500);
INSERT INTO `web_base_area` VALUES (340522, '含山县', 340500);
INSERT INTO `web_base_area` VALUES (340523, '和县', 340500);
INSERT INTO `web_base_area` VALUES (340600, '淮北市', 340000);
INSERT INTO `web_base_area` VALUES (340601, '市辖区', 340600);
INSERT INTO `web_base_area` VALUES (340602, '杜集区', 340601);
INSERT INTO `web_base_area` VALUES (340603, '相山区', 340601);
INSERT INTO `web_base_area` VALUES (340604, '烈山区', 340601);
INSERT INTO `web_base_area` VALUES (340621, '濉溪县', 340600);
INSERT INTO `web_base_area` VALUES (340700, '铜陵市', 340000);
INSERT INTO `web_base_area` VALUES (340701, '市辖区', 340700);
INSERT INTO `web_base_area` VALUES (340702, '铜官山区', 340701);
INSERT INTO `web_base_area` VALUES (340703, '狮子山区', 340701);
INSERT INTO `web_base_area` VALUES (340711, '郊区', 340701);
INSERT INTO `web_base_area` VALUES (340721, '铜陵县', 340700);
INSERT INTO `web_base_area` VALUES (340800, '安庆市', 340000);
INSERT INTO `web_base_area` VALUES (340801, '市辖区', 340800);
INSERT INTO `web_base_area` VALUES (340802, '迎江区', 340801);
INSERT INTO `web_base_area` VALUES (340803, '大观区', 340801);
INSERT INTO `web_base_area` VALUES (340811, '宜秀区', 340801);
INSERT INTO `web_base_area` VALUES (340822, '怀宁县', 340800);
INSERT INTO `web_base_area` VALUES (340823, '枞阳县', 340800);
INSERT INTO `web_base_area` VALUES (340824, '潜山县', 340800);
INSERT INTO `web_base_area` VALUES (340825, '太湖县', 340800);
INSERT INTO `web_base_area` VALUES (340826, '宿松县', 340800);
INSERT INTO `web_base_area` VALUES (340827, '望江县', 340800);
INSERT INTO `web_base_area` VALUES (340828, '岳西县', 340800);
INSERT INTO `web_base_area` VALUES (340881, '桐城市', 340800);
INSERT INTO `web_base_area` VALUES (341000, '黄山市', 340000);
INSERT INTO `web_base_area` VALUES (341001, '黄山区', 341000);
INSERT INTO `web_base_area` VALUES (341002, '屯溪区', 341000);
INSERT INTO `web_base_area` VALUES (341004, '徽州区', 341000);
INSERT INTO `web_base_area` VALUES (341021, '歙县', 341000);
INSERT INTO `web_base_area` VALUES (341022, '休宁县', 341000);
INSERT INTO `web_base_area` VALUES (341023, '黟县', 341000);
INSERT INTO `web_base_area` VALUES (341024, '祁门县', 341000);
INSERT INTO `web_base_area` VALUES (341091, '汤口镇', 341000);
INSERT INTO `web_base_area` VALUES (341100, '滁州市', 340000);
INSERT INTO `web_base_area` VALUES (341101, '市辖区', 341100);
INSERT INTO `web_base_area` VALUES (341102, '琅琊区', 341101);
INSERT INTO `web_base_area` VALUES (341103, '南谯区', 341101);
INSERT INTO `web_base_area` VALUES (341122, '来安县', 341100);
INSERT INTO `web_base_area` VALUES (341124, '全椒县', 341100);
INSERT INTO `web_base_area` VALUES (341125, '定远县', 341100);
INSERT INTO `web_base_area` VALUES (341126, '凤阳县', 341100);
INSERT INTO `web_base_area` VALUES (341181, '天长市', 341100);
INSERT INTO `web_base_area` VALUES (341182, '明光市', 341100);
INSERT INTO `web_base_area` VALUES (341200, '阜阳市', 340000);
INSERT INTO `web_base_area` VALUES (341201, '颍泉区', 341200);
INSERT INTO `web_base_area` VALUES (341202, '颍州区', 341200);
INSERT INTO `web_base_area` VALUES (341203, '颍东区', 341200);
INSERT INTO `web_base_area` VALUES (341221, '临泉县', 341200);
INSERT INTO `web_base_area` VALUES (341222, '太和县', 341200);
INSERT INTO `web_base_area` VALUES (341225, '阜南县', 341200);
INSERT INTO `web_base_area` VALUES (341226, '颍上县', 341200);
INSERT INTO `web_base_area` VALUES (341282, '界首市', 341200);
INSERT INTO `web_base_area` VALUES (341300, '宿州市', 340000);
INSERT INTO `web_base_area` VALUES (341301, '市辖区', 341300);
INSERT INTO `web_base_area` VALUES (341302, '埇桥区', 341301);
INSERT INTO `web_base_area` VALUES (341321, '砀山县', 341300);
INSERT INTO `web_base_area` VALUES (341322, '萧县', 341300);
INSERT INTO `web_base_area` VALUES (341323, '灵璧县', 341300);
INSERT INTO `web_base_area` VALUES (341324, '泗县', 341300);
INSERT INTO `web_base_area` VALUES (341500, '六安市', 340000);
INSERT INTO `web_base_area` VALUES (341501, '市辖区', 341500);
INSERT INTO `web_base_area` VALUES (341502, '金安区', 341501);
INSERT INTO `web_base_area` VALUES (341503, '裕安区', 341501);
INSERT INTO `web_base_area` VALUES (341521, '寿县', 341500);
INSERT INTO `web_base_area` VALUES (341522, '霍邱县', 341500);
INSERT INTO `web_base_area` VALUES (341523, '舒城县', 341500);
INSERT INTO `web_base_area` VALUES (341524, '金寨县', 341500);
INSERT INTO `web_base_area` VALUES (341525, '霍山县', 341500);
INSERT INTO `web_base_area` VALUES (341600, '亳州市', 340000);
INSERT INTO `web_base_area` VALUES (341601, '谯城区', 341600);
INSERT INTO `web_base_area` VALUES (341621, '涡阳县', 341600);
INSERT INTO `web_base_area` VALUES (341622, '蒙城县', 341600);
INSERT INTO `web_base_area` VALUES (341623, '利辛县', 341600);
INSERT INTO `web_base_area` VALUES (341700, '池州市', 340000);
INSERT INTO `web_base_area` VALUES (341701, '市辖区', 341700);
INSERT INTO `web_base_area` VALUES (341702, '贵池区', 341701);
INSERT INTO `web_base_area` VALUES (341721, '东至县', 341700);
INSERT INTO `web_base_area` VALUES (341722, '石台县', 341700);
INSERT INTO `web_base_area` VALUES (341723, '青阳县', 341700);
INSERT INTO `web_base_area` VALUES (341800, '宣城市', 340000);
INSERT INTO `web_base_area` VALUES (341801, '市辖区', 341800);
INSERT INTO `web_base_area` VALUES (341802, '宣州区', 341801);
INSERT INTO `web_base_area` VALUES (341821, '郎溪县', 341800);
INSERT INTO `web_base_area` VALUES (341822, '广德县', 341800);
INSERT INTO `web_base_area` VALUES (341823, '泾县', 341800);
INSERT INTO `web_base_area` VALUES (341824, '绩溪县', 341800);
INSERT INTO `web_base_area` VALUES (341825, '旌德县', 341800);
INSERT INTO `web_base_area` VALUES (341881, '宁国市', 341800);
INSERT INTO `web_base_area` VALUES (350000, '福建省', 0);
INSERT INTO `web_base_area` VALUES (350100, '福州市', 350000);
INSERT INTO `web_base_area` VALUES (350101, '市辖区', 350100);
INSERT INTO `web_base_area` VALUES (350102, '鼓楼区', 350101);
INSERT INTO `web_base_area` VALUES (350103, '台江区', 350101);
INSERT INTO `web_base_area` VALUES (350104, '仓山区', 350101);
INSERT INTO `web_base_area` VALUES (350105, '马尾区', 350101);
INSERT INTO `web_base_area` VALUES (350111, '晋安区', 350101);
INSERT INTO `web_base_area` VALUES (350121, '闽侯县', 350100);
INSERT INTO `web_base_area` VALUES (350122, '连江县', 350100);
INSERT INTO `web_base_area` VALUES (350123, '罗源县', 350100);
INSERT INTO `web_base_area` VALUES (350124, '闽清县', 350100);
INSERT INTO `web_base_area` VALUES (350125, '永泰县', 350100);
INSERT INTO `web_base_area` VALUES (350128, '平潭县', 350100);
INSERT INTO `web_base_area` VALUES (350181, '福清市', 350100);
INSERT INTO `web_base_area` VALUES (350182, '长乐市', 350100);
INSERT INTO `web_base_area` VALUES (350200, '厦门市', 350000);
INSERT INTO `web_base_area` VALUES (350201, '市辖区', 350200);
INSERT INTO `web_base_area` VALUES (350203, '思明区', 350201);
INSERT INTO `web_base_area` VALUES (350205, '海沧区', 350201);
INSERT INTO `web_base_area` VALUES (350206, '湖里区', 350201);
INSERT INTO `web_base_area` VALUES (350211, '集美区', 350201);
INSERT INTO `web_base_area` VALUES (350212, '同安区', 350201);
INSERT INTO `web_base_area` VALUES (350213, '翔安区', 350201);
INSERT INTO `web_base_area` VALUES (350300, '莆田市', 350000);
INSERT INTO `web_base_area` VALUES (350301, '市辖区', 350300);
INSERT INTO `web_base_area` VALUES (350302, '城厢区', 350301);
INSERT INTO `web_base_area` VALUES (350303, '涵江区', 350301);
INSERT INTO `web_base_area` VALUES (350304, '荔城区', 350301);
INSERT INTO `web_base_area` VALUES (350305, '秀屿区', 350301);
INSERT INTO `web_base_area` VALUES (350322, '仙游县', 350300);
INSERT INTO `web_base_area` VALUES (350400, '三明市', 350000);
INSERT INTO `web_base_area` VALUES (350401, '市辖区', 350400);
INSERT INTO `web_base_area` VALUES (350402, '梅列区', 350401);
INSERT INTO `web_base_area` VALUES (350403, '三元区', 350401);
INSERT INTO `web_base_area` VALUES (350421, '明溪县', 350400);
INSERT INTO `web_base_area` VALUES (350423, '清流县', 350400);
INSERT INTO `web_base_area` VALUES (350424, '宁化县', 350400);
INSERT INTO `web_base_area` VALUES (350425, '大田县', 350400);
INSERT INTO `web_base_area` VALUES (350426, '尤溪县', 350400);
INSERT INTO `web_base_area` VALUES (350427, '沙县', 350400);
INSERT INTO `web_base_area` VALUES (350428, '将乐县', 350400);
INSERT INTO `web_base_area` VALUES (350429, '泰宁县', 350400);
INSERT INTO `web_base_area` VALUES (350430, '建宁县', 350400);
INSERT INTO `web_base_area` VALUES (350481, '永安市', 350400);
INSERT INTO `web_base_area` VALUES (350500, '泉州市', 350000);
INSERT INTO `web_base_area` VALUES (350501, '市辖区', 350500);
INSERT INTO `web_base_area` VALUES (350502, '鲤城区', 350501);
INSERT INTO `web_base_area` VALUES (350503, '丰泽区', 350501);
INSERT INTO `web_base_area` VALUES (350504, '洛江区', 350501);
INSERT INTO `web_base_area` VALUES (350505, '泉港区', 350501);
INSERT INTO `web_base_area` VALUES (350521, '惠安县', 350500);
INSERT INTO `web_base_area` VALUES (350524, '安溪县', 350500);
INSERT INTO `web_base_area` VALUES (350525, '永春县', 350500);
INSERT INTO `web_base_area` VALUES (350526, '德化县', 350500);
INSERT INTO `web_base_area` VALUES (350527, '金门县', 350500);
INSERT INTO `web_base_area` VALUES (350581, '石狮市', 350500);
INSERT INTO `web_base_area` VALUES (350582, '晋江市', 350500);
INSERT INTO `web_base_area` VALUES (350583, '南安市', 350500);
INSERT INTO `web_base_area` VALUES (350600, '漳州市', 350000);
INSERT INTO `web_base_area` VALUES (350601, '市辖区', 350600);
INSERT INTO `web_base_area` VALUES (350602, '芗城区', 350601);
INSERT INTO `web_base_area` VALUES (350603, '龙文区', 350601);
INSERT INTO `web_base_area` VALUES (350622, '云霄县', 350600);
INSERT INTO `web_base_area` VALUES (350623, '漳浦县', 350600);
INSERT INTO `web_base_area` VALUES (350624, '诏安县', 350600);
INSERT INTO `web_base_area` VALUES (350625, '长泰县', 350600);
INSERT INTO `web_base_area` VALUES (350626, '东山县', 350600);
INSERT INTO `web_base_area` VALUES (350627, '南靖县', 350600);
INSERT INTO `web_base_area` VALUES (350628, '平和县', 350600);
INSERT INTO `web_base_area` VALUES (350629, '华安县', 350600);
INSERT INTO `web_base_area` VALUES (350681, '龙海市', 350600);
INSERT INTO `web_base_area` VALUES (350700, '南平市', 350000);
INSERT INTO `web_base_area` VALUES (350701, '市辖区', 350700);
INSERT INTO `web_base_area` VALUES (350702, '延平区', 350701);
INSERT INTO `web_base_area` VALUES (350721, '顺昌县', 350700);
INSERT INTO `web_base_area` VALUES (350722, '浦城县', 350700);
INSERT INTO `web_base_area` VALUES (350723, '光泽县', 350700);
INSERT INTO `web_base_area` VALUES (350724, '松溪县', 350700);
INSERT INTO `web_base_area` VALUES (350725, '政和县', 350700);
INSERT INTO `web_base_area` VALUES (350781, '邵武市', 350700);
INSERT INTO `web_base_area` VALUES (350782, '武夷山市', 350700);
INSERT INTO `web_base_area` VALUES (350783, '建瓯市', 350700);
INSERT INTO `web_base_area` VALUES (350784, '建阳市', 350700);
INSERT INTO `web_base_area` VALUES (350800, '龙岩市', 350000);
INSERT INTO `web_base_area` VALUES (350801, '市辖区', 350800);
INSERT INTO `web_base_area` VALUES (350802, '新罗区', 350801);
INSERT INTO `web_base_area` VALUES (350821, '长汀县', 350800);
INSERT INTO `web_base_area` VALUES (350822, '永定县', 350800);
INSERT INTO `web_base_area` VALUES (350823, '上杭县', 350800);
INSERT INTO `web_base_area` VALUES (350824, '武平县', 350800);
INSERT INTO `web_base_area` VALUES (350825, '连城县', 350800);
INSERT INTO `web_base_area` VALUES (350881, '漳平市', 350800);
INSERT INTO `web_base_area` VALUES (350900, '宁德市', 350000);
INSERT INTO `web_base_area` VALUES (350901, '市辖区', 350900);
INSERT INTO `web_base_area` VALUES (350902, '蕉城区', 350901);
INSERT INTO `web_base_area` VALUES (350921, '霞浦县', 350900);
INSERT INTO `web_base_area` VALUES (350922, '古田县', 350900);
INSERT INTO `web_base_area` VALUES (350923, '屏南县', 350900);
INSERT INTO `web_base_area` VALUES (350924, '寿宁县', 350900);
INSERT INTO `web_base_area` VALUES (350925, '周宁县', 350900);
INSERT INTO `web_base_area` VALUES (350926, '柘荣县', 350900);
INSERT INTO `web_base_area` VALUES (350981, '福安市', 350900);
INSERT INTO `web_base_area` VALUES (350982, '福鼎市', 350900);
INSERT INTO `web_base_area` VALUES (360000, '江西省', 0);
INSERT INTO `web_base_area` VALUES (360100, '南昌市', 360000);
INSERT INTO `web_base_area` VALUES (360101, '市辖区', 360100);
INSERT INTO `web_base_area` VALUES (360102, '东湖区', 360101);
INSERT INTO `web_base_area` VALUES (360103, '西湖区', 360101);
INSERT INTO `web_base_area` VALUES (360104, '青云谱区', 360101);
INSERT INTO `web_base_area` VALUES (360105, '湾里区', 360101);
INSERT INTO `web_base_area` VALUES (360111, '青山湖区', 360101);
INSERT INTO `web_base_area` VALUES (360121, '南昌县', 360100);
INSERT INTO `web_base_area` VALUES (360122, '新建县', 360100);
INSERT INTO `web_base_area` VALUES (360123, '安义县', 360100);
INSERT INTO `web_base_area` VALUES (360124, '进贤县', 360100);
INSERT INTO `web_base_area` VALUES (360200, '景德镇市', 360000);
INSERT INTO `web_base_area` VALUES (360201, '市辖区', 360200);
INSERT INTO `web_base_area` VALUES (360202, '昌江区', 360201);
INSERT INTO `web_base_area` VALUES (360203, '珠山区', 360201);
INSERT INTO `web_base_area` VALUES (360222, '浮梁县', 360200);
INSERT INTO `web_base_area` VALUES (360281, '乐平市', 360200);
INSERT INTO `web_base_area` VALUES (360300, '萍乡市', 360000);
INSERT INTO `web_base_area` VALUES (360301, '市辖区', 360300);
INSERT INTO `web_base_area` VALUES (360302, '安源区', 360301);
INSERT INTO `web_base_area` VALUES (360313, '湘东区', 360301);
INSERT INTO `web_base_area` VALUES (360321, '莲花县', 360300);
INSERT INTO `web_base_area` VALUES (360322, '上栗县', 360300);
INSERT INTO `web_base_area` VALUES (360323, '芦溪县', 360300);
INSERT INTO `web_base_area` VALUES (360400, '九江市', 360000);
INSERT INTO `web_base_area` VALUES (360401, '市辖区', 360400);
INSERT INTO `web_base_area` VALUES (360402, '庐山区', 360401);
INSERT INTO `web_base_area` VALUES (360403, '浔阳区', 360401);
INSERT INTO `web_base_area` VALUES (360421, '九江县', 360400);
INSERT INTO `web_base_area` VALUES (360423, '武宁县', 360400);
INSERT INTO `web_base_area` VALUES (360424, '修水县', 360400);
INSERT INTO `web_base_area` VALUES (360425, '永修县', 360400);
INSERT INTO `web_base_area` VALUES (360426, '德安县', 360400);
INSERT INTO `web_base_area` VALUES (360427, '星子县', 360400);
INSERT INTO `web_base_area` VALUES (360428, '都昌县', 360400);
INSERT INTO `web_base_area` VALUES (360429, '湖口县', 360400);
INSERT INTO `web_base_area` VALUES (360430, '彭泽县', 360400);
INSERT INTO `web_base_area` VALUES (360481, '瑞昌市', 360400);
INSERT INTO `web_base_area` VALUES (360482, '共青城市', 360400);
INSERT INTO `web_base_area` VALUES (360500, '新余市', 360000);
INSERT INTO `web_base_area` VALUES (360501, '市辖区', 360500);
INSERT INTO `web_base_area` VALUES (360502, '渝水区', 360501);
INSERT INTO `web_base_area` VALUES (360521, '分宜县', 360500);
INSERT INTO `web_base_area` VALUES (360600, '鹰潭市', 360000);
INSERT INTO `web_base_area` VALUES (360601, '市辖区', 360600);
INSERT INTO `web_base_area` VALUES (360602, '月湖区', 360601);
INSERT INTO `web_base_area` VALUES (360622, '余江县', 360600);
INSERT INTO `web_base_area` VALUES (360681, '贵溪市', 360600);
INSERT INTO `web_base_area` VALUES (360700, '赣州市', 360000);
INSERT INTO `web_base_area` VALUES (360701, '市辖区', 360700);
INSERT INTO `web_base_area` VALUES (360702, '章贡区', 360701);
INSERT INTO `web_base_area` VALUES (360721, '赣县', 360700);
INSERT INTO `web_base_area` VALUES (360722, '信丰县', 360700);
INSERT INTO `web_base_area` VALUES (360723, '大余县', 360700);
INSERT INTO `web_base_area` VALUES (360724, '上犹县', 360700);
INSERT INTO `web_base_area` VALUES (360725, '崇义县', 360700);
INSERT INTO `web_base_area` VALUES (360726, '安远县', 360700);
INSERT INTO `web_base_area` VALUES (360727, '龙南县', 360700);
INSERT INTO `web_base_area` VALUES (360728, '定南县', 360700);
INSERT INTO `web_base_area` VALUES (360729, '全南县', 360700);
INSERT INTO `web_base_area` VALUES (360730, '宁都县', 360700);
INSERT INTO `web_base_area` VALUES (360731, '于都县', 360700);
INSERT INTO `web_base_area` VALUES (360732, '兴国县', 360700);
INSERT INTO `web_base_area` VALUES (360733, '会昌县', 360700);
INSERT INTO `web_base_area` VALUES (360734, '寻乌县', 360700);
INSERT INTO `web_base_area` VALUES (360735, '石城县', 360700);
INSERT INTO `web_base_area` VALUES (360781, '瑞金市', 360700);
INSERT INTO `web_base_area` VALUES (360782, '南康市', 360700);
INSERT INTO `web_base_area` VALUES (360800, '吉安市', 360000);
INSERT INTO `web_base_area` VALUES (360801, '市辖区', 360800);
INSERT INTO `web_base_area` VALUES (360802, '吉州区', 360801);
INSERT INTO `web_base_area` VALUES (360803, '青原区', 360801);
INSERT INTO `web_base_area` VALUES (360821, '吉安县', 360800);
INSERT INTO `web_base_area` VALUES (360822, '吉水县', 360800);
INSERT INTO `web_base_area` VALUES (360823, '峡江县', 360800);
INSERT INTO `web_base_area` VALUES (360824, '新干县', 360800);
INSERT INTO `web_base_area` VALUES (360825, '永丰县', 360800);
INSERT INTO `web_base_area` VALUES (360826, '泰和县', 360800);
INSERT INTO `web_base_area` VALUES (360827, '遂川县', 360800);
INSERT INTO `web_base_area` VALUES (360828, '万安县', 360800);
INSERT INTO `web_base_area` VALUES (360829, '安福县', 360800);
INSERT INTO `web_base_area` VALUES (360830, '永新县', 360800);
INSERT INTO `web_base_area` VALUES (360881, '井冈山市', 360800);
INSERT INTO `web_base_area` VALUES (360900, '宜春市', 360000);
INSERT INTO `web_base_area` VALUES (360901, '市辖区', 360900);
INSERT INTO `web_base_area` VALUES (360902, '袁州区', 360901);
INSERT INTO `web_base_area` VALUES (360921, '奉新县', 360900);
INSERT INTO `web_base_area` VALUES (360922, '万载县', 360900);
INSERT INTO `web_base_area` VALUES (360923, '上高县', 360900);
INSERT INTO `web_base_area` VALUES (360924, '宜丰县', 360900);
INSERT INTO `web_base_area` VALUES (360925, '靖安县', 360900);
INSERT INTO `web_base_area` VALUES (360926, '铜鼓县', 360900);
INSERT INTO `web_base_area` VALUES (360981, '丰城市', 360900);
INSERT INTO `web_base_area` VALUES (360982, '樟树市', 360900);
INSERT INTO `web_base_area` VALUES (360983, '高安市', 360900);
INSERT INTO `web_base_area` VALUES (361000, '抚州市', 360000);
INSERT INTO `web_base_area` VALUES (361001, '市辖区', 361000);
INSERT INTO `web_base_area` VALUES (361002, '临川区', 361001);
INSERT INTO `web_base_area` VALUES (361021, '南城县', 361000);
INSERT INTO `web_base_area` VALUES (361022, '黎川县', 361000);
INSERT INTO `web_base_area` VALUES (361023, '南丰县', 361000);
INSERT INTO `web_base_area` VALUES (361024, '崇仁县', 361000);
INSERT INTO `web_base_area` VALUES (361025, '乐安县', 361000);
INSERT INTO `web_base_area` VALUES (361026, '宜黄县', 361000);
INSERT INTO `web_base_area` VALUES (361027, '金溪县', 361000);
INSERT INTO `web_base_area` VALUES (361028, '资溪县', 361000);
INSERT INTO `web_base_area` VALUES (361029, '东乡县', 361000);
INSERT INTO `web_base_area` VALUES (361030, '广昌县', 361000);
INSERT INTO `web_base_area` VALUES (361100, '上饶市', 360000);
INSERT INTO `web_base_area` VALUES (361101, '市辖区', 361100);
INSERT INTO `web_base_area` VALUES (361102, '信州区', 361101);
INSERT INTO `web_base_area` VALUES (361121, '上饶县', 361100);
INSERT INTO `web_base_area` VALUES (361122, '广丰县', 361100);
INSERT INTO `web_base_area` VALUES (361123, '玉山县', 361100);
INSERT INTO `web_base_area` VALUES (361124, '铅山县', 361100);
INSERT INTO `web_base_area` VALUES (361125, '横峰县', 361100);
INSERT INTO `web_base_area` VALUES (361126, '弋阳县', 361100);
INSERT INTO `web_base_area` VALUES (361127, '余干县', 361100);
INSERT INTO `web_base_area` VALUES (361128, '鄱阳县', 361100);
INSERT INTO `web_base_area` VALUES (361129, '万年县', 361100);
INSERT INTO `web_base_area` VALUES (361130, '婺源县', 361100);
INSERT INTO `web_base_area` VALUES (361181, '德兴市', 361100);
INSERT INTO `web_base_area` VALUES (370000, '山东省', 0);
INSERT INTO `web_base_area` VALUES (370100, '济南市', 370000);
INSERT INTO `web_base_area` VALUES (370101, '市辖区', 370100);
INSERT INTO `web_base_area` VALUES (370102, '历下区', 370101);
INSERT INTO `web_base_area` VALUES (370103, '市中区', 370101);
INSERT INTO `web_base_area` VALUES (370104, '槐荫区', 370101);
INSERT INTO `web_base_area` VALUES (370105, '天桥区', 370101);
INSERT INTO `web_base_area` VALUES (370112, '历城区', 370101);
INSERT INTO `web_base_area` VALUES (370113, '长清区', 370101);
INSERT INTO `web_base_area` VALUES (370124, '平阴县', 370100);
INSERT INTO `web_base_area` VALUES (370125, '济阳县', 370100);
INSERT INTO `web_base_area` VALUES (370126, '商河县', 370100);
INSERT INTO `web_base_area` VALUES (370181, '章丘市', 370100);
INSERT INTO `web_base_area` VALUES (370200, '青岛市', 370000);
INSERT INTO `web_base_area` VALUES (370201, '市辖区', 370200);
INSERT INTO `web_base_area` VALUES (370202, '市南区', 370201);
INSERT INTO `web_base_area` VALUES (370203, '市北区', 370201);
INSERT INTO `web_base_area` VALUES (370205, '四方区', 370201);
INSERT INTO `web_base_area` VALUES (370211, '黄岛区', 370201);
INSERT INTO `web_base_area` VALUES (370212, '崂山区', 370201);
INSERT INTO `web_base_area` VALUES (370213, '李沧区', 370201);
INSERT INTO `web_base_area` VALUES (370214, '城阳区', 370201);
INSERT INTO `web_base_area` VALUES (370281, '胶州市', 370200);
INSERT INTO `web_base_area` VALUES (370282, '即墨市', 370200);
INSERT INTO `web_base_area` VALUES (370283, '平度市', 370200);
INSERT INTO `web_base_area` VALUES (370284, '胶南市', 370200);
INSERT INTO `web_base_area` VALUES (370285, '莱西市', 370200);
INSERT INTO `web_base_area` VALUES (370300, '淄博市', 370000);
INSERT INTO `web_base_area` VALUES (370301, '市辖区', 370300);
INSERT INTO `web_base_area` VALUES (370302, '淄川区', 370301);
INSERT INTO `web_base_area` VALUES (370303, '张店区', 370301);
INSERT INTO `web_base_area` VALUES (370304, '博山区', 370301);
INSERT INTO `web_base_area` VALUES (370305, '临淄区', 370301);
INSERT INTO `web_base_area` VALUES (370306, '周村区', 370301);
INSERT INTO `web_base_area` VALUES (370321, '桓台县', 370300);
INSERT INTO `web_base_area` VALUES (370322, '高青县', 370300);
INSERT INTO `web_base_area` VALUES (370323, '沂源县', 370300);
INSERT INTO `web_base_area` VALUES (370400, '枣庄市', 370000);
INSERT INTO `web_base_area` VALUES (370401, '市辖区', 370400);
INSERT INTO `web_base_area` VALUES (370402, '市中区', 370401);
INSERT INTO `web_base_area` VALUES (370403, '薛城区', 370401);
INSERT INTO `web_base_area` VALUES (370404, '峄城区', 370401);
INSERT INTO `web_base_area` VALUES (370405, '台儿庄区', 370401);
INSERT INTO `web_base_area` VALUES (370406, '山亭区', 370401);
INSERT INTO `web_base_area` VALUES (370481, '滕州市', 370400);
INSERT INTO `web_base_area` VALUES (370500, '东营市', 370000);
INSERT INTO `web_base_area` VALUES (370501, '市辖区', 370500);
INSERT INTO `web_base_area` VALUES (370502, '东营区', 370501);
INSERT INTO `web_base_area` VALUES (370503, '河口区', 370501);
INSERT INTO `web_base_area` VALUES (370521, '垦利县', 370500);
INSERT INTO `web_base_area` VALUES (370522, '利津县', 370500);
INSERT INTO `web_base_area` VALUES (370523, '广饶县', 370500);
INSERT INTO `web_base_area` VALUES (370600, '烟台市', 370000);
INSERT INTO `web_base_area` VALUES (370601, '市辖区', 370600);
INSERT INTO `web_base_area` VALUES (370602, '芝罘区', 370601);
INSERT INTO `web_base_area` VALUES (370611, '福山区', 370601);
INSERT INTO `web_base_area` VALUES (370612, '牟平区', 370601);
INSERT INTO `web_base_area` VALUES (370613, '莱山区', 370601);
INSERT INTO `web_base_area` VALUES (370634, '长岛县', 370600);
INSERT INTO `web_base_area` VALUES (370681, '龙口市', 370600);
INSERT INTO `web_base_area` VALUES (370682, '莱阳市', 370600);
INSERT INTO `web_base_area` VALUES (370683, '莱州市', 370600);
INSERT INTO `web_base_area` VALUES (370684, '蓬莱市', 370600);
INSERT INTO `web_base_area` VALUES (370685, '招远市', 370600);
INSERT INTO `web_base_area` VALUES (370686, '栖霞市', 370600);
INSERT INTO `web_base_area` VALUES (370687, '海阳市', 370600);
INSERT INTO `web_base_area` VALUES (370700, '潍坊市', 370000);
INSERT INTO `web_base_area` VALUES (370701, '市辖区', 370700);
INSERT INTO `web_base_area` VALUES (370702, '潍城区', 370701);
INSERT INTO `web_base_area` VALUES (370703, '寒亭区', 370701);
INSERT INTO `web_base_area` VALUES (370704, '坊子区', 370701);
INSERT INTO `web_base_area` VALUES (370705, '奎文区', 370701);
INSERT INTO `web_base_area` VALUES (370724, '临朐县', 370700);
INSERT INTO `web_base_area` VALUES (370725, '昌乐县', 370700);
INSERT INTO `web_base_area` VALUES (370781, '青州市', 370700);
INSERT INTO `web_base_area` VALUES (370782, '诸城市', 370700);
INSERT INTO `web_base_area` VALUES (370783, '寿光市', 370700);
INSERT INTO `web_base_area` VALUES (370784, '安丘市', 370700);
INSERT INTO `web_base_area` VALUES (370785, '高密市', 370700);
INSERT INTO `web_base_area` VALUES (370786, '昌邑市', 370700);
INSERT INTO `web_base_area` VALUES (370800, '济宁市', 370000);
INSERT INTO `web_base_area` VALUES (370801, '市辖区', 370800);
INSERT INTO `web_base_area` VALUES (370802, '市中区', 370801);
INSERT INTO `web_base_area` VALUES (370811, '任城区', 370801);
INSERT INTO `web_base_area` VALUES (370826, '微山县', 370800);
INSERT INTO `web_base_area` VALUES (370827, '鱼台县', 370800);
INSERT INTO `web_base_area` VALUES (370828, '金乡县', 370800);
INSERT INTO `web_base_area` VALUES (370829, '嘉祥县', 370800);
INSERT INTO `web_base_area` VALUES (370830, '汶上县', 370800);
INSERT INTO `web_base_area` VALUES (370831, '泗水县', 370800);
INSERT INTO `web_base_area` VALUES (370832, '梁山县', 370800);
INSERT INTO `web_base_area` VALUES (370881, '曲阜市', 370800);
INSERT INTO `web_base_area` VALUES (370882, '兖州市', 370800);
INSERT INTO `web_base_area` VALUES (370883, '邹城市', 370800);
INSERT INTO `web_base_area` VALUES (370900, '泰安市', 370000);
INSERT INTO `web_base_area` VALUES (370901, '岱岳区', 370900);
INSERT INTO `web_base_area` VALUES (370902, '泰山区', 370900);
INSERT INTO `web_base_area` VALUES (370921, '宁阳县', 370900);
INSERT INTO `web_base_area` VALUES (370923, '东平县', 370900);
INSERT INTO `web_base_area` VALUES (370982, '新泰市', 370900);
INSERT INTO `web_base_area` VALUES (370983, '肥城市', 370900);
INSERT INTO `web_base_area` VALUES (371000, '威海市', 370000);
INSERT INTO `web_base_area` VALUES (371001, '市辖区', 371000);
INSERT INTO `web_base_area` VALUES (371002, '环翠区', 371001);
INSERT INTO `web_base_area` VALUES (371081, '文登市', 371000);
INSERT INTO `web_base_area` VALUES (371082, '荣成市', 371000);
INSERT INTO `web_base_area` VALUES (371083, '乳山市', 371000);
INSERT INTO `web_base_area` VALUES (371100, '日照市', 370000);
INSERT INTO `web_base_area` VALUES (371101, '市辖区', 371100);
INSERT INTO `web_base_area` VALUES (371102, '东港区', 371101);
INSERT INTO `web_base_area` VALUES (371103, '岚山区', 371101);
INSERT INTO `web_base_area` VALUES (371121, '五莲县', 371100);
INSERT INTO `web_base_area` VALUES (371122, '莒县', 371100);
INSERT INTO `web_base_area` VALUES (371200, '莱芜市', 370000);
INSERT INTO `web_base_area` VALUES (371201, '市辖区', 371200);
INSERT INTO `web_base_area` VALUES (371202, '莱城区', 371201);
INSERT INTO `web_base_area` VALUES (371203, '钢城区', 371201);
INSERT INTO `web_base_area` VALUES (371300, '临沂市', 370000);
INSERT INTO `web_base_area` VALUES (371301, '市辖区', 371300);
INSERT INTO `web_base_area` VALUES (371302, '兰山区', 371301);
INSERT INTO `web_base_area` VALUES (371311, '罗庄区', 371301);
INSERT INTO `web_base_area` VALUES (371312, '河东区', 371301);
INSERT INTO `web_base_area` VALUES (371321, '沂南县', 371300);
INSERT INTO `web_base_area` VALUES (371322, '郯城县', 371300);
INSERT INTO `web_base_area` VALUES (371323, '沂水县', 371300);
INSERT INTO `web_base_area` VALUES (371324, '苍山县', 371300);
INSERT INTO `web_base_area` VALUES (371325, '费县', 371300);
INSERT INTO `web_base_area` VALUES (371326, '平邑县', 371300);
INSERT INTO `web_base_area` VALUES (371327, '莒南县', 371300);
INSERT INTO `web_base_area` VALUES (371328, '蒙阴县', 371300);
INSERT INTO `web_base_area` VALUES (371329, '临沭县', 371300);
INSERT INTO `web_base_area` VALUES (371400, '德州市', 370000);
INSERT INTO `web_base_area` VALUES (371401, '市辖区', 371400);
INSERT INTO `web_base_area` VALUES (371402, '德城区', 371401);
INSERT INTO `web_base_area` VALUES (371421, '陵县', 371400);
INSERT INTO `web_base_area` VALUES (371422, '宁津县', 371400);
INSERT INTO `web_base_area` VALUES (371423, '庆云县', 371400);
INSERT INTO `web_base_area` VALUES (371424, '临邑县', 371400);
INSERT INTO `web_base_area` VALUES (371425, '齐河县', 371400);
INSERT INTO `web_base_area` VALUES (371426, '平原县', 371400);
INSERT INTO `web_base_area` VALUES (371427, '夏津县', 371400);
INSERT INTO `web_base_area` VALUES (371428, '武城县', 371400);
INSERT INTO `web_base_area` VALUES (371481, '乐陵市', 371400);
INSERT INTO `web_base_area` VALUES (371482, '禹城市', 371400);
INSERT INTO `web_base_area` VALUES (371500, '聊城市', 370000);
INSERT INTO `web_base_area` VALUES (371501, '市辖区', 371500);
INSERT INTO `web_base_area` VALUES (371502, '东昌府区', 371501);
INSERT INTO `web_base_area` VALUES (371521, '阳谷县', 371500);
INSERT INTO `web_base_area` VALUES (371522, '莘县', 371500);
INSERT INTO `web_base_area` VALUES (371523, '茌平县', 371500);
INSERT INTO `web_base_area` VALUES (371524, '东阿县', 371500);
INSERT INTO `web_base_area` VALUES (371525, '冠县', 371500);
INSERT INTO `web_base_area` VALUES (371526, '高唐县', 371500);
INSERT INTO `web_base_area` VALUES (371581, '临清市', 371500);
INSERT INTO `web_base_area` VALUES (371600, '滨州市', 370000);
INSERT INTO `web_base_area` VALUES (371601, '市辖区', 371600);
INSERT INTO `web_base_area` VALUES (371602, '滨城区', 371601);
INSERT INTO `web_base_area` VALUES (371621, '惠民县', 371600);
INSERT INTO `web_base_area` VALUES (371622, '阳信县', 371600);
INSERT INTO `web_base_area` VALUES (371623, '无棣县', 371600);
INSERT INTO `web_base_area` VALUES (371624, '沾化县', 371600);
INSERT INTO `web_base_area` VALUES (371625, '博兴县', 371600);
INSERT INTO `web_base_area` VALUES (371626, '邹平县', 371600);
INSERT INTO `web_base_area` VALUES (371700, '菏泽市', 370000);
INSERT INTO `web_base_area` VALUES (371701, '市辖区', 371700);
INSERT INTO `web_base_area` VALUES (371702, '牡丹区', 371701);
INSERT INTO `web_base_area` VALUES (371721, '曹县', 371700);
INSERT INTO `web_base_area` VALUES (371722, '单县', 371700);
INSERT INTO `web_base_area` VALUES (371723, '成武县', 371700);
INSERT INTO `web_base_area` VALUES (371724, '巨野县', 371700);
INSERT INTO `web_base_area` VALUES (371725, '郓城县', 371700);
INSERT INTO `web_base_area` VALUES (371726, '鄄城县', 371700);
INSERT INTO `web_base_area` VALUES (371727, '定陶县', 371700);
INSERT INTO `web_base_area` VALUES (371728, '东明县', 371700);
INSERT INTO `web_base_area` VALUES (410000, '河南省', 0);
INSERT INTO `web_base_area` VALUES (410100, '郑州市', 410000);
INSERT INTO `web_base_area` VALUES (410101, '金水区', 410100);
INSERT INTO `web_base_area` VALUES (410102, '中原区', 410100);
INSERT INTO `web_base_area` VALUES (410103, '二七区', 410100);
INSERT INTO `web_base_area` VALUES (410104, '管城回族区', 410100);
INSERT INTO `web_base_area` VALUES (410106, '上街区', 410100);
INSERT INTO `web_base_area` VALUES (410108, '惠济区', 410100);
INSERT INTO `web_base_area` VALUES (410122, '中牟县', 410100);
INSERT INTO `web_base_area` VALUES (410181, '巩义市', 410100);
INSERT INTO `web_base_area` VALUES (410182, '荥阳市', 410100);
INSERT INTO `web_base_area` VALUES (410183, '新密市', 410100);
INSERT INTO `web_base_area` VALUES (410184, '新郑市', 410100);
INSERT INTO `web_base_area` VALUES (410185, '登封市', 410100);
INSERT INTO `web_base_area` VALUES (410200, '开封市', 410000);
INSERT INTO `web_base_area` VALUES (410201, '市辖区', 410200);
INSERT INTO `web_base_area` VALUES (410202, '龙亭区', 410201);
INSERT INTO `web_base_area` VALUES (410203, '顺河回族区', 410201);
INSERT INTO `web_base_area` VALUES (410204, '鼓楼区', 410201);
INSERT INTO `web_base_area` VALUES (410205, '禹王台区', 410201);
INSERT INTO `web_base_area` VALUES (410211, '金明区', 410201);
INSERT INTO `web_base_area` VALUES (410221, '杞县', 410200);
INSERT INTO `web_base_area` VALUES (410222, '通许县', 410200);
INSERT INTO `web_base_area` VALUES (410223, '尉氏县', 410200);
INSERT INTO `web_base_area` VALUES (410224, '开封县', 410200);
INSERT INTO `web_base_area` VALUES (410225, '兰考县', 410200);
INSERT INTO `web_base_area` VALUES (410300, '洛阳市', 410000);
INSERT INTO `web_base_area` VALUES (410301, '市辖区', 410300);
INSERT INTO `web_base_area` VALUES (410302, '老城区', 410301);
INSERT INTO `web_base_area` VALUES (410303, '西工区', 410301);
INSERT INTO `web_base_area` VALUES (410304, '廛河回族区', 410301);
INSERT INTO `web_base_area` VALUES (410305, '涧西区', 410301);
INSERT INTO `web_base_area` VALUES (410306, '吉利区', 410301);
INSERT INTO `web_base_area` VALUES (410307, '洛龙区', 410301);
INSERT INTO `web_base_area` VALUES (410322, '孟津县', 410300);
INSERT INTO `web_base_area` VALUES (410323, '新安县', 410300);
INSERT INTO `web_base_area` VALUES (410324, '栾川县', 410300);
INSERT INTO `web_base_area` VALUES (410325, '嵩县', 410300);
INSERT INTO `web_base_area` VALUES (410326, '汝阳县', 410300);
INSERT INTO `web_base_area` VALUES (410327, '宜阳县', 410300);
INSERT INTO `web_base_area` VALUES (410328, '洛宁县', 410300);
INSERT INTO `web_base_area` VALUES (410329, '伊川县', 410300);
INSERT INTO `web_base_area` VALUES (410381, '偃师市', 410300);
INSERT INTO `web_base_area` VALUES (410400, '平顶山市', 410000);
INSERT INTO `web_base_area` VALUES (410401, '市辖区', 410400);
INSERT INTO `web_base_area` VALUES (410402, '新华区', 410401);
INSERT INTO `web_base_area` VALUES (410403, '卫东区', 410401);
INSERT INTO `web_base_area` VALUES (410404, '石龙区', 410401);
INSERT INTO `web_base_area` VALUES (410411, '湛河区', 410401);
INSERT INTO `web_base_area` VALUES (410421, '宝丰县', 410400);
INSERT INTO `web_base_area` VALUES (410422, '叶县', 410400);
INSERT INTO `web_base_area` VALUES (410423, '鲁山县', 410400);
INSERT INTO `web_base_area` VALUES (410425, '郏县', 410400);
INSERT INTO `web_base_area` VALUES (410481, '舞钢市', 410400);
INSERT INTO `web_base_area` VALUES (410482, '汝州市', 410400);
INSERT INTO `web_base_area` VALUES (410500, '安阳市', 410000);
INSERT INTO `web_base_area` VALUES (410501, '市辖区', 410500);
INSERT INTO `web_base_area` VALUES (410502, '文峰区', 410501);
INSERT INTO `web_base_area` VALUES (410503, '北关区', 410501);
INSERT INTO `web_base_area` VALUES (410505, '殷都区', 410501);
INSERT INTO `web_base_area` VALUES (410506, '龙安区', 410501);
INSERT INTO `web_base_area` VALUES (410522, '安阳县', 410500);
INSERT INTO `web_base_area` VALUES (410523, '汤阴县', 410500);
INSERT INTO `web_base_area` VALUES (410526, '滑县', 410500);
INSERT INTO `web_base_area` VALUES (410527, '内黄县', 410500);
INSERT INTO `web_base_area` VALUES (410581, '林州市', 410500);
INSERT INTO `web_base_area` VALUES (410600, '鹤壁市', 410000);
INSERT INTO `web_base_area` VALUES (410601, '市辖区', 410600);
INSERT INTO `web_base_area` VALUES (410602, '鹤山区', 410601);
INSERT INTO `web_base_area` VALUES (410603, '山城区', 410601);
INSERT INTO `web_base_area` VALUES (410611, '淇滨区', 410601);
INSERT INTO `web_base_area` VALUES (410621, '浚县', 410600);
INSERT INTO `web_base_area` VALUES (410622, '淇县', 410600);
INSERT INTO `web_base_area` VALUES (410700, '新乡市', 410000);
INSERT INTO `web_base_area` VALUES (410701, '市辖区', 410700);
INSERT INTO `web_base_area` VALUES (410702, '红旗区', 410700);
INSERT INTO `web_base_area` VALUES (410703, '卫滨区', 410700);
INSERT INTO `web_base_area` VALUES (410704, '凤泉区', 410700);
INSERT INTO `web_base_area` VALUES (410711, '牧野区', 410700);
INSERT INTO `web_base_area` VALUES (410721, '新乡县', 410700);
INSERT INTO `web_base_area` VALUES (410724, '获嘉县', 410700);
INSERT INTO `web_base_area` VALUES (410725, '原阳县', 410700);
INSERT INTO `web_base_area` VALUES (410726, '延津县', 410700);
INSERT INTO `web_base_area` VALUES (410727, '封丘县', 410700);
INSERT INTO `web_base_area` VALUES (410728, '长垣县', 410700);
INSERT INTO `web_base_area` VALUES (410781, '卫辉市', 410700);
INSERT INTO `web_base_area` VALUES (410782, '辉县市', 410700);
INSERT INTO `web_base_area` VALUES (410800, '焦作市', 410000);
INSERT INTO `web_base_area` VALUES (410801, '市辖区', 410800);
INSERT INTO `web_base_area` VALUES (410802, '解放区', 410801);
INSERT INTO `web_base_area` VALUES (410803, '中站区', 410801);
INSERT INTO `web_base_area` VALUES (410804, '马村区', 410801);
INSERT INTO `web_base_area` VALUES (410811, '山阳区', 410801);
INSERT INTO `web_base_area` VALUES (410821, '修武县', 410800);
INSERT INTO `web_base_area` VALUES (410822, '博爱县', 410800);
INSERT INTO `web_base_area` VALUES (410823, '武陟县', 410800);
INSERT INTO `web_base_area` VALUES (410825, '温县', 410800);
INSERT INTO `web_base_area` VALUES (410882, '沁阳市', 410800);
INSERT INTO `web_base_area` VALUES (410883, '孟州市', 410800);
INSERT INTO `web_base_area` VALUES (410900, '濮阳市', 410000);
INSERT INTO `web_base_area` VALUES (410901, '市辖区', 410900);
INSERT INTO `web_base_area` VALUES (410902, '华龙区', 410901);
INSERT INTO `web_base_area` VALUES (410922, '清丰县', 410900);
INSERT INTO `web_base_area` VALUES (410923, '南乐县', 410900);
INSERT INTO `web_base_area` VALUES (410926, '范县', 410900);
INSERT INTO `web_base_area` VALUES (410927, '台前县', 410900);
INSERT INTO `web_base_area` VALUES (410928, '濮阳县', 410900);
INSERT INTO `web_base_area` VALUES (411000, '许昌市', 410000);
INSERT INTO `web_base_area` VALUES (411001, '市辖区', 411000);
INSERT INTO `web_base_area` VALUES (411002, '魏都区', 411001);
INSERT INTO `web_base_area` VALUES (411023, '许昌县', 411000);
INSERT INTO `web_base_area` VALUES (411024, '鄢陵县', 411000);
INSERT INTO `web_base_area` VALUES (411025, '襄城县', 411000);
INSERT INTO `web_base_area` VALUES (411081, '禹州市', 411000);
INSERT INTO `web_base_area` VALUES (411082, '长葛市', 411000);
INSERT INTO `web_base_area` VALUES (411100, '漯河市', 410000);
INSERT INTO `web_base_area` VALUES (411101, '召陵区', 411100);
INSERT INTO `web_base_area` VALUES (411102, '源汇区', 411100);
INSERT INTO `web_base_area` VALUES (411103, '郾城区', 411100);
INSERT INTO `web_base_area` VALUES (411121, '舞阳县', 411100);
INSERT INTO `web_base_area` VALUES (411122, '临颍县', 411100);
INSERT INTO `web_base_area` VALUES (411200, '三门峡市', 410000);
INSERT INTO `web_base_area` VALUES (411201, '市辖区', 411200);
INSERT INTO `web_base_area` VALUES (411202, '湖滨区', 411201);
INSERT INTO `web_base_area` VALUES (411221, '渑池县', 411200);
INSERT INTO `web_base_area` VALUES (411222, '陕县', 411200);
INSERT INTO `web_base_area` VALUES (411224, '卢氏县', 411200);
INSERT INTO `web_base_area` VALUES (411281, '义马市', 411200);
INSERT INTO `web_base_area` VALUES (411282, '灵宝市', 411200);
INSERT INTO `web_base_area` VALUES (411300, '南阳市', 410000);
INSERT INTO `web_base_area` VALUES (411301, '市辖区', 411300);
INSERT INTO `web_base_area` VALUES (411302, '宛城区', 411301);
INSERT INTO `web_base_area` VALUES (411303, '卧龙区', 411301);
INSERT INTO `web_base_area` VALUES (411321, '南召县', 411300);
INSERT INTO `web_base_area` VALUES (411322, '方城县', 411300);
INSERT INTO `web_base_area` VALUES (411323, '西峡县', 411300);
INSERT INTO `web_base_area` VALUES (411324, '镇平县', 411300);
INSERT INTO `web_base_area` VALUES (411325, '内乡县', 411300);
INSERT INTO `web_base_area` VALUES (411326, '淅川县', 411300);
INSERT INTO `web_base_area` VALUES (411327, '社旗县', 411300);
INSERT INTO `web_base_area` VALUES (411328, '唐河县', 411300);
INSERT INTO `web_base_area` VALUES (411329, '新野县', 411300);
INSERT INTO `web_base_area` VALUES (411330, '桐柏县', 411300);
INSERT INTO `web_base_area` VALUES (411381, '邓州市', 411300);
INSERT INTO `web_base_area` VALUES (411400, '商丘市', 410000);
INSERT INTO `web_base_area` VALUES (411401, '市辖区', 411400);
INSERT INTO `web_base_area` VALUES (411402, '梁园区', 411400);
INSERT INTO `web_base_area` VALUES (411403, '睢阳区', 411400);
INSERT INTO `web_base_area` VALUES (411421, '民权县', 411400);
INSERT INTO `web_base_area` VALUES (411422, '睢县', 411400);
INSERT INTO `web_base_area` VALUES (411423, '宁陵县', 411400);
INSERT INTO `web_base_area` VALUES (411424, '柘城县', 411400);
INSERT INTO `web_base_area` VALUES (411425, '虞城县', 411400);
INSERT INTO `web_base_area` VALUES (411426, '夏邑县', 411400);
INSERT INTO `web_base_area` VALUES (411481, '永城市', 411400);
INSERT INTO `web_base_area` VALUES (411482, '新区', 411400);
INSERT INTO `web_base_area` VALUES (411500, '信阳市', 410000);
INSERT INTO `web_base_area` VALUES (411501, '市辖区', 411500);
INSERT INTO `web_base_area` VALUES (411502, '浉河区', 411501);
INSERT INTO `web_base_area` VALUES (411503, '平桥区', 411501);
INSERT INTO `web_base_area` VALUES (411521, '罗山县', 411500);
INSERT INTO `web_base_area` VALUES (411522, '光山县', 411500);
INSERT INTO `web_base_area` VALUES (411523, '新县', 411500);
INSERT INTO `web_base_area` VALUES (411524, '商城县', 411500);
INSERT INTO `web_base_area` VALUES (411525, '固始县', 411500);
INSERT INTO `web_base_area` VALUES (411526, '潢川县', 411500);
INSERT INTO `web_base_area` VALUES (411527, '淮滨县', 411500);
INSERT INTO `web_base_area` VALUES (411528, '息县', 411500);
INSERT INTO `web_base_area` VALUES (411600, '周口市', 410000);
INSERT INTO `web_base_area` VALUES (411601, '市辖区', 411600);
INSERT INTO `web_base_area` VALUES (411602, '川汇区', 411601);
INSERT INTO `web_base_area` VALUES (411621, '扶沟县', 411600);
INSERT INTO `web_base_area` VALUES (411622, '西华县', 411600);
INSERT INTO `web_base_area` VALUES (411623, '商水县', 411600);
INSERT INTO `web_base_area` VALUES (411624, '沈丘县', 411600);
INSERT INTO `web_base_area` VALUES (411625, '郸城县', 411600);
INSERT INTO `web_base_area` VALUES (411626, '淮阳县', 411600);
INSERT INTO `web_base_area` VALUES (411627, '太康县', 411600);
INSERT INTO `web_base_area` VALUES (411628, '鹿邑县', 411600);
INSERT INTO `web_base_area` VALUES (411681, '项城市', 411600);
INSERT INTO `web_base_area` VALUES (411700, '驻马店市', 410000);
INSERT INTO `web_base_area` VALUES (411701, '市辖区', 411700);
INSERT INTO `web_base_area` VALUES (411702, '驿城区', 411701);
INSERT INTO `web_base_area` VALUES (411721, '西平县', 411700);
INSERT INTO `web_base_area` VALUES (411722, '上蔡县', 411700);
INSERT INTO `web_base_area` VALUES (411723, '平舆县', 411700);
INSERT INTO `web_base_area` VALUES (411724, '正阳县', 411700);
INSERT INTO `web_base_area` VALUES (411725, '确山县', 411700);
INSERT INTO `web_base_area` VALUES (411726, '泌阳县', 411700);
INSERT INTO `web_base_area` VALUES (411727, '汝南县', 411700);
INSERT INTO `web_base_area` VALUES (411728, '遂平县', 411700);
INSERT INTO `web_base_area` VALUES (411729, '新蔡县', 411700);
INSERT INTO `web_base_area` VALUES (411800, '济源市', 410000);
INSERT INTO `web_base_area` VALUES (411801, '市辖区', 411800);
INSERT INTO `web_base_area` VALUES (420000, '湖北省', 0);
INSERT INTO `web_base_area` VALUES (420100, '武汉市', 420000);
INSERT INTO `web_base_area` VALUES (420101, '市辖区', 420100);
INSERT INTO `web_base_area` VALUES (420102, '江岸区', 420101);
INSERT INTO `web_base_area` VALUES (420103, '江汉区', 420101);
INSERT INTO `web_base_area` VALUES (420104, '硚口区', 420101);
INSERT INTO `web_base_area` VALUES (420105, '汉阳区', 420101);
INSERT INTO `web_base_area` VALUES (420106, '武昌区', 420101);
INSERT INTO `web_base_area` VALUES (420107, '青山区', 420101);
INSERT INTO `web_base_area` VALUES (420111, '洪山区', 420101);
INSERT INTO `web_base_area` VALUES (420112, '东西湖区', 420101);
INSERT INTO `web_base_area` VALUES (420113, '汉南区', 420101);
INSERT INTO `web_base_area` VALUES (420114, '蔡甸区', 420101);
INSERT INTO `web_base_area` VALUES (420115, '江夏区', 420101);
INSERT INTO `web_base_area` VALUES (420116, '黄陂区', 420101);
INSERT INTO `web_base_area` VALUES (420117, '新洲区', 420100);
INSERT INTO `web_base_area` VALUES (420200, '黄石市', 420000);
INSERT INTO `web_base_area` VALUES (420201, '市辖区', 420200);
INSERT INTO `web_base_area` VALUES (420202, '黄石港区', 420201);
INSERT INTO `web_base_area` VALUES (420203, '西塞山区', 420201);
INSERT INTO `web_base_area` VALUES (420204, '下陆区', 420201);
INSERT INTO `web_base_area` VALUES (420205, '铁山区', 420201);
INSERT INTO `web_base_area` VALUES (420222, '阳新县', 420200);
INSERT INTO `web_base_area` VALUES (420281, '大冶市', 420200);
INSERT INTO `web_base_area` VALUES (420300, '十堰市', 420000);
INSERT INTO `web_base_area` VALUES (420301, '市辖区', 420300);
INSERT INTO `web_base_area` VALUES (420302, '茅箭区', 420301);
INSERT INTO `web_base_area` VALUES (420303, '张湾区', 420301);
INSERT INTO `web_base_area` VALUES (420321, '郧县', 420300);
INSERT INTO `web_base_area` VALUES (420322, '郧西县', 420300);
INSERT INTO `web_base_area` VALUES (420323, '竹山县', 420300);
INSERT INTO `web_base_area` VALUES (420324, '竹溪县', 420300);
INSERT INTO `web_base_area` VALUES (420325, '房县', 420300);
INSERT INTO `web_base_area` VALUES (420381, '丹江口市', 420300);
INSERT INTO `web_base_area` VALUES (420500, '宜昌市', 420000);
INSERT INTO `web_base_area` VALUES (420501, '市辖区', 420500);
INSERT INTO `web_base_area` VALUES (420502, '西陵区', 420501);
INSERT INTO `web_base_area` VALUES (420503, '伍家岗区', 420501);
INSERT INTO `web_base_area` VALUES (420504, '点军区', 420501);
INSERT INTO `web_base_area` VALUES (420505, '猇亭区', 420501);
INSERT INTO `web_base_area` VALUES (420506, '夷陵区', 420501);
INSERT INTO `web_base_area` VALUES (420525, '远安县', 420500);
INSERT INTO `web_base_area` VALUES (420526, '兴山县', 420500);
INSERT INTO `web_base_area` VALUES (420527, '秭归县', 420500);
INSERT INTO `web_base_area` VALUES (420528, '长阳土家族自治县', 420500);
INSERT INTO `web_base_area` VALUES (420529, '五峰土家族自治县', 420500);
INSERT INTO `web_base_area` VALUES (420581, '宜都市', 420500);
INSERT INTO `web_base_area` VALUES (420582, '当阳市', 420500);
INSERT INTO `web_base_area` VALUES (420583, '枝江市', 420500);
INSERT INTO `web_base_area` VALUES (420600, '襄阳市', 420000);
INSERT INTO `web_base_area` VALUES (420601, '市辖区', 420600);
INSERT INTO `web_base_area` VALUES (420602, '襄城区', 420601);
INSERT INTO `web_base_area` VALUES (420606, '樊城区', 420601);
INSERT INTO `web_base_area` VALUES (420607, '襄州区', 420601);
INSERT INTO `web_base_area` VALUES (420624, '南漳县', 420600);
INSERT INTO `web_base_area` VALUES (420625, '谷城县', 420600);
INSERT INTO `web_base_area` VALUES (420626, '保康县', 420600);
INSERT INTO `web_base_area` VALUES (420682, '老河口市', 420600);
INSERT INTO `web_base_area` VALUES (420683, '枣阳市', 420600);
INSERT INTO `web_base_area` VALUES (420684, '宜城市', 420600);
INSERT INTO `web_base_area` VALUES (420700, '鄂州市', 420000);
INSERT INTO `web_base_area` VALUES (420701, '市辖区', 420700);
INSERT INTO `web_base_area` VALUES (420702, '梁子湖区', 420701);
INSERT INTO `web_base_area` VALUES (420703, '华容区', 420701);
INSERT INTO `web_base_area` VALUES (420704, '鄂城区', 420701);
INSERT INTO `web_base_area` VALUES (420800, '荆门市', 420000);
INSERT INTO `web_base_area` VALUES (420801, '市辖区', 420800);
INSERT INTO `web_base_area` VALUES (420802, '东宝区', 420801);
INSERT INTO `web_base_area` VALUES (420804, '掇刀区', 420801);
INSERT INTO `web_base_area` VALUES (420821, '京山县', 420800);
INSERT INTO `web_base_area` VALUES (420822, '沙洋县', 420800);
INSERT INTO `web_base_area` VALUES (420881, '钟祥市', 420800);
INSERT INTO `web_base_area` VALUES (420900, '孝感市', 420000);
INSERT INTO `web_base_area` VALUES (420901, '市辖区', 420900);
INSERT INTO `web_base_area` VALUES (420902, '孝南区', 420901);
INSERT INTO `web_base_area` VALUES (420921, '孝昌县', 420900);
INSERT INTO `web_base_area` VALUES (420922, '大悟县', 420900);
INSERT INTO `web_base_area` VALUES (420923, '云梦县', 420900);
INSERT INTO `web_base_area` VALUES (420981, '应城市', 420900);
INSERT INTO `web_base_area` VALUES (420982, '安陆市', 420900);
INSERT INTO `web_base_area` VALUES (420984, '汉川市', 420900);
INSERT INTO `web_base_area` VALUES (421000, '荆州市', 420000);
INSERT INTO `web_base_area` VALUES (421001, '市辖区', 421000);
INSERT INTO `web_base_area` VALUES (421002, '沙市区', 421001);
INSERT INTO `web_base_area` VALUES (421003, '荆州区', 421001);
INSERT INTO `web_base_area` VALUES (421022, '公安县', 421000);
INSERT INTO `web_base_area` VALUES (421023, '监利县', 421000);
INSERT INTO `web_base_area` VALUES (421024, '江陵县', 421000);
INSERT INTO `web_base_area` VALUES (421081, '石首市', 421000);
INSERT INTO `web_base_area` VALUES (421083, '洪湖市', 421000);
INSERT INTO `web_base_area` VALUES (421087, '松滋市', 421000);
INSERT INTO `web_base_area` VALUES (421100, '黄冈市', 420000);
INSERT INTO `web_base_area` VALUES (421101, '市辖区', 421100);
INSERT INTO `web_base_area` VALUES (421102, '黄州区', 421101);
INSERT INTO `web_base_area` VALUES (421121, '团风县', 421100);
INSERT INTO `web_base_area` VALUES (421122, '红安县', 421100);
INSERT INTO `web_base_area` VALUES (421123, '罗田县', 421100);
INSERT INTO `web_base_area` VALUES (421124, '英山县', 421100);
INSERT INTO `web_base_area` VALUES (421125, '浠水县', 421100);
INSERT INTO `web_base_area` VALUES (421126, '蕲春县', 421100);
INSERT INTO `web_base_area` VALUES (421127, '黄梅县', 421100);
INSERT INTO `web_base_area` VALUES (421181, '麻城市', 421100);
INSERT INTO `web_base_area` VALUES (421182, '武穴市', 421100);
INSERT INTO `web_base_area` VALUES (421200, '咸宁市', 420000);
INSERT INTO `web_base_area` VALUES (421201, '市辖区', 421200);
INSERT INTO `web_base_area` VALUES (421202, '咸安区', 421201);
INSERT INTO `web_base_area` VALUES (421221, '嘉鱼县', 421200);
INSERT INTO `web_base_area` VALUES (421222, '通城县', 421200);
INSERT INTO `web_base_area` VALUES (421223, '崇阳县', 421200);
INSERT INTO `web_base_area` VALUES (421224, '通山县', 421200);
INSERT INTO `web_base_area` VALUES (421281, '赤壁市', 421200);
INSERT INTO `web_base_area` VALUES (421300, '随州市', 420000);
INSERT INTO `web_base_area` VALUES (421301, '市辖区', 421300);
INSERT INTO `web_base_area` VALUES (421302, '曾都区', 421301);
INSERT INTO `web_base_area` VALUES (421381, '广水市', 421300);
INSERT INTO `web_base_area` VALUES (422800, '恩施土家族苗族自治州', 420000);
INSERT INTO `web_base_area` VALUES (422801, '恩施市', 422800);
INSERT INTO `web_base_area` VALUES (422802, '利川市', 422800);
INSERT INTO `web_base_area` VALUES (422822, '建始县', 422800);
INSERT INTO `web_base_area` VALUES (422823, '巴东县', 422800);
INSERT INTO `web_base_area` VALUES (422825, '宣恩县', 422800);
INSERT INTO `web_base_area` VALUES (422826, '咸丰县', 422800);
INSERT INTO `web_base_area` VALUES (422827, '来凤县', 422800);
INSERT INTO `web_base_area` VALUES (422828, '鹤峰县', 422800);
INSERT INTO `web_base_area` VALUES (429000, '省直辖行政单位', 420000);
INSERT INTO `web_base_area` VALUES (429004, '仙桃市', 429000);
INSERT INTO `web_base_area` VALUES (429005, '潜江市', 429000);
INSERT INTO `web_base_area` VALUES (429006, '天门市', 429000);
INSERT INTO `web_base_area` VALUES (429021, '神农架林区', 429000);
INSERT INTO `web_base_area` VALUES (430000, '湖南省', 0);
INSERT INTO `web_base_area` VALUES (430100, '长沙市', 430000);
INSERT INTO `web_base_area` VALUES (430101, '市辖区', 430100);
INSERT INTO `web_base_area` VALUES (430102, '芙蓉区', 430101);
INSERT INTO `web_base_area` VALUES (430103, '天心区', 430101);
INSERT INTO `web_base_area` VALUES (430104, '岳麓区', 430101);
INSERT INTO `web_base_area` VALUES (430105, '开福区', 430101);
INSERT INTO `web_base_area` VALUES (430111, '雨花区', 430101);
INSERT INTO `web_base_area` VALUES (430121, '长沙县', 430100);
INSERT INTO `web_base_area` VALUES (430122, '望城县', 430100);
INSERT INTO `web_base_area` VALUES (430124, '宁乡县', 430100);
INSERT INTO `web_base_area` VALUES (430181, '浏阳市', 430100);
INSERT INTO `web_base_area` VALUES (430200, '株洲市', 430000);
INSERT INTO `web_base_area` VALUES (430201, '市辖区', 430200);
INSERT INTO `web_base_area` VALUES (430202, '荷塘区', 430201);
INSERT INTO `web_base_area` VALUES (430203, '芦淞区', 430201);
INSERT INTO `web_base_area` VALUES (430204, '石峰区', 430201);
INSERT INTO `web_base_area` VALUES (430211, '天元区', 430201);
INSERT INTO `web_base_area` VALUES (430221, '株洲县', 430200);
INSERT INTO `web_base_area` VALUES (430223, '攸县', 430200);
INSERT INTO `web_base_area` VALUES (430224, '茶陵县', 430200);
INSERT INTO `web_base_area` VALUES (430225, '炎陵县', 430200);
INSERT INTO `web_base_area` VALUES (430281, '醴陵市', 430200);
INSERT INTO `web_base_area` VALUES (430300, '湘潭市', 430000);
INSERT INTO `web_base_area` VALUES (430301, '市辖区', 430300);
INSERT INTO `web_base_area` VALUES (430302, '雨湖区', 430301);
INSERT INTO `web_base_area` VALUES (430304, '岳塘区', 430301);
INSERT INTO `web_base_area` VALUES (430321, '湘潭县', 430300);
INSERT INTO `web_base_area` VALUES (430381, '湘乡市', 430300);
INSERT INTO `web_base_area` VALUES (430382, '韶山市', 430300);
INSERT INTO `web_base_area` VALUES (430400, '衡阳市', 430000);
INSERT INTO `web_base_area` VALUES (430401, '市辖区', 430400);
INSERT INTO `web_base_area` VALUES (430405, '珠晖区', 430401);
INSERT INTO `web_base_area` VALUES (430406, '雁峰区', 430401);
INSERT INTO `web_base_area` VALUES (430407, '石鼓区', 430401);
INSERT INTO `web_base_area` VALUES (430408, '蒸湘区', 430401);
INSERT INTO `web_base_area` VALUES (430412, '南岳区', 430401);
INSERT INTO `web_base_area` VALUES (430421, '衡阳县', 430400);
INSERT INTO `web_base_area` VALUES (430422, '衡南县', 430400);
INSERT INTO `web_base_area` VALUES (430423, '衡山县', 430400);
INSERT INTO `web_base_area` VALUES (430424, '衡东县', 430400);
INSERT INTO `web_base_area` VALUES (430426, '祁东县', 430400);
INSERT INTO `web_base_area` VALUES (430481, '耒阳市', 430400);
INSERT INTO `web_base_area` VALUES (430482, '常宁市', 430400);
INSERT INTO `web_base_area` VALUES (430500, '邵阳市', 430000);
INSERT INTO `web_base_area` VALUES (430501, '市辖区', 430500);
INSERT INTO `web_base_area` VALUES (430502, '双清区', 430501);
INSERT INTO `web_base_area` VALUES (430503, '大祥区', 430501);
INSERT INTO `web_base_area` VALUES (430511, '北塔区', 430501);
INSERT INTO `web_base_area` VALUES (430521, '邵东县', 430500);
INSERT INTO `web_base_area` VALUES (430522, '新邵县', 430500);
INSERT INTO `web_base_area` VALUES (430523, '邵阳县', 430500);
INSERT INTO `web_base_area` VALUES (430524, '隆回县', 430500);
INSERT INTO `web_base_area` VALUES (430525, '洞口县', 430500);
INSERT INTO `web_base_area` VALUES (430527, '绥宁县', 430500);
INSERT INTO `web_base_area` VALUES (430528, '新宁县', 430500);
INSERT INTO `web_base_area` VALUES (430529, '城步苗族自治县', 430500);
INSERT INTO `web_base_area` VALUES (430581, '武冈市', 430500);
INSERT INTO `web_base_area` VALUES (430600, '岳阳市', 430000);
INSERT INTO `web_base_area` VALUES (430601, '市辖区', 430600);
INSERT INTO `web_base_area` VALUES (430602, '岳阳楼区', 430601);
INSERT INTO `web_base_area` VALUES (430603, '云溪区', 430601);
INSERT INTO `web_base_area` VALUES (430611, '君山区', 430601);
INSERT INTO `web_base_area` VALUES (430621, '岳阳县', 430600);
INSERT INTO `web_base_area` VALUES (430623, '华容县', 430600);
INSERT INTO `web_base_area` VALUES (430624, '湘阴县', 430600);
INSERT INTO `web_base_area` VALUES (430626, '平江县', 430600);
INSERT INTO `web_base_area` VALUES (430681, '汨罗市', 430600);
INSERT INTO `web_base_area` VALUES (430682, '临湘市', 430600);
INSERT INTO `web_base_area` VALUES (430700, '常德市', 430000);
INSERT INTO `web_base_area` VALUES (430701, '市辖区', 430700);
INSERT INTO `web_base_area` VALUES (430702, '武陵区', 430701);
INSERT INTO `web_base_area` VALUES (430703, '鼎城区', 430701);
INSERT INTO `web_base_area` VALUES (430721, '安乡县', 430700);
INSERT INTO `web_base_area` VALUES (430722, '汉寿县', 430700);
INSERT INTO `web_base_area` VALUES (430723, '澧县', 430700);
INSERT INTO `web_base_area` VALUES (430724, '临澧县', 430700);
INSERT INTO `web_base_area` VALUES (430725, '桃源县', 430700);
INSERT INTO `web_base_area` VALUES (430726, '石门县', 430700);
INSERT INTO `web_base_area` VALUES (430781, '津市市', 430700);
INSERT INTO `web_base_area` VALUES (430800, '张家界市', 430000);
INSERT INTO `web_base_area` VALUES (430801, '市辖区', 430800);
INSERT INTO `web_base_area` VALUES (430802, '永定区', 430801);
INSERT INTO `web_base_area` VALUES (430811, '武陵源区', 430801);
INSERT INTO `web_base_area` VALUES (430821, '慈利县', 430800);
INSERT INTO `web_base_area` VALUES (430822, '桑植县', 430800);
INSERT INTO `web_base_area` VALUES (430900, '益阳市', 430000);
INSERT INTO `web_base_area` VALUES (430901, '市辖区', 430900);
INSERT INTO `web_base_area` VALUES (430902, '资阳区', 430901);
INSERT INTO `web_base_area` VALUES (430903, '赫山区', 430901);
INSERT INTO `web_base_area` VALUES (430921, '南县', 430900);
INSERT INTO `web_base_area` VALUES (430922, '桃江县', 430900);
INSERT INTO `web_base_area` VALUES (430923, '安化县', 430900);
INSERT INTO `web_base_area` VALUES (430981, '沅江市', 430900);
INSERT INTO `web_base_area` VALUES (431000, '郴州市', 430000);
INSERT INTO `web_base_area` VALUES (431001, '市辖区', 431000);
INSERT INTO `web_base_area` VALUES (431002, '北湖区', 431001);
INSERT INTO `web_base_area` VALUES (431003, '苏仙区', 431001);
INSERT INTO `web_base_area` VALUES (431021, '桂阳县', 431000);
INSERT INTO `web_base_area` VALUES (431022, '宜章县', 431000);
INSERT INTO `web_base_area` VALUES (431023, '永兴县', 431000);
INSERT INTO `web_base_area` VALUES (431024, '嘉禾县', 431000);
INSERT INTO `web_base_area` VALUES (431025, '临武县', 431000);
INSERT INTO `web_base_area` VALUES (431026, '汝城县', 431000);
INSERT INTO `web_base_area` VALUES (431027, '桂东县', 431000);
INSERT INTO `web_base_area` VALUES (431028, '安仁县', 431000);
INSERT INTO `web_base_area` VALUES (431081, '资兴市', 431000);
INSERT INTO `web_base_area` VALUES (431100, '永州市', 430000);
INSERT INTO `web_base_area` VALUES (431101, '市辖区', 431100);
INSERT INTO `web_base_area` VALUES (431102, '零陵区', 431101);
INSERT INTO `web_base_area` VALUES (431103, '冷水滩区', 431101);
INSERT INTO `web_base_area` VALUES (431121, '祁阳县', 431100);
INSERT INTO `web_base_area` VALUES (431122, '东安县', 431100);
INSERT INTO `web_base_area` VALUES (431123, '双牌县', 431100);
INSERT INTO `web_base_area` VALUES (431124, '道县', 431100);
INSERT INTO `web_base_area` VALUES (431125, '江永县', 431100);
INSERT INTO `web_base_area` VALUES (431126, '宁远县', 431100);
INSERT INTO `web_base_area` VALUES (431127, '蓝山县', 431100);
INSERT INTO `web_base_area` VALUES (431128, '新田县', 431100);
INSERT INTO `web_base_area` VALUES (431129, '江华瑶族自治县', 431100);
INSERT INTO `web_base_area` VALUES (431200, '怀化市', 430000);
INSERT INTO `web_base_area` VALUES (431201, '市辖区', 431200);
INSERT INTO `web_base_area` VALUES (431202, '鹤城区', 431201);
INSERT INTO `web_base_area` VALUES (431221, '中方县', 431200);
INSERT INTO `web_base_area` VALUES (431222, '沅陵县', 431200);
INSERT INTO `web_base_area` VALUES (431223, '辰溪县', 431200);
INSERT INTO `web_base_area` VALUES (431224, '溆浦县', 431200);
INSERT INTO `web_base_area` VALUES (431225, '会同县', 431200);
INSERT INTO `web_base_area` VALUES (431226, '麻阳苗族自治县', 431200);
INSERT INTO `web_base_area` VALUES (431227, '新晃侗族自治县', 431200);
INSERT INTO `web_base_area` VALUES (431228, '芷江侗族自治县', 431200);
INSERT INTO `web_base_area` VALUES (431229, '靖州苗族侗族自治县', 431200);
INSERT INTO `web_base_area` VALUES (431230, '通道侗族自治县', 431200);
INSERT INTO `web_base_area` VALUES (431281, '洪江市', 431200);
INSERT INTO `web_base_area` VALUES (431300, '娄底市', 430000);
INSERT INTO `web_base_area` VALUES (431301, '市辖区', 431300);
INSERT INTO `web_base_area` VALUES (431302, '娄星区', 431301);
INSERT INTO `web_base_area` VALUES (431321, '双峰县', 431300);
INSERT INTO `web_base_area` VALUES (431322, '新化县', 431300);
INSERT INTO `web_base_area` VALUES (431381, '冷水江市', 431300);
INSERT INTO `web_base_area` VALUES (431382, '涟源市', 431300);
INSERT INTO `web_base_area` VALUES (433100, '湘西土家族苗族自治州', 430000);
INSERT INTO `web_base_area` VALUES (433101, '吉首市', 433100);
INSERT INTO `web_base_area` VALUES (433122, '泸溪县', 433100);
INSERT INTO `web_base_area` VALUES (433123, '凤凰县', 433100);
INSERT INTO `web_base_area` VALUES (433124, '花垣县', 433100);
INSERT INTO `web_base_area` VALUES (433125, '保靖县', 433100);
INSERT INTO `web_base_area` VALUES (433126, '古丈县', 433100);
INSERT INTO `web_base_area` VALUES (433127, '永顺县', 433100);
INSERT INTO `web_base_area` VALUES (433130, '龙山县', 433100);
INSERT INTO `web_base_area` VALUES (440000, '广东省', 0);
INSERT INTO `web_base_area` VALUES (440100, '广州市', 440000);
INSERT INTO `web_base_area` VALUES (440101, '市辖区', 440100);
INSERT INTO `web_base_area` VALUES (440103, '荔湾区', 440101);
INSERT INTO `web_base_area` VALUES (440104, '越秀区', 440101);
INSERT INTO `web_base_area` VALUES (440105, '海珠区', 440101);
INSERT INTO `web_base_area` VALUES (440106, '天河区', 440101);
INSERT INTO `web_base_area` VALUES (440111, '白云区', 440101);
INSERT INTO `web_base_area` VALUES (440112, '黄埔区', 440101);
INSERT INTO `web_base_area` VALUES (440113, '番禺区', 440101);
INSERT INTO `web_base_area` VALUES (440114, '花都区', 440101);
INSERT INTO `web_base_area` VALUES (440115, '南沙区', 440101);
INSERT INTO `web_base_area` VALUES (440116, '萝岗区', 440101);
INSERT INTO `web_base_area` VALUES (440183, '增城市', 440100);
INSERT INTO `web_base_area` VALUES (440184, '从化市', 440100);
INSERT INTO `web_base_area` VALUES (440200, '韶关市', 440000);
INSERT INTO `web_base_area` VALUES (440201, '市辖区', 440200);
INSERT INTO `web_base_area` VALUES (440203, '武江区', 440201);
INSERT INTO `web_base_area` VALUES (440204, '浈江区', 440201);
INSERT INTO `web_base_area` VALUES (440205, '曲江区', 440201);
INSERT INTO `web_base_area` VALUES (440222, '始兴县', 440200);
INSERT INTO `web_base_area` VALUES (440224, '仁化县', 440200);
INSERT INTO `web_base_area` VALUES (440229, '翁源县', 440200);
INSERT INTO `web_base_area` VALUES (440232, '乳源瑶族自治县', 440200);
INSERT INTO `web_base_area` VALUES (440233, '新丰县', 440200);
INSERT INTO `web_base_area` VALUES (440281, '乐昌市', 440200);
INSERT INTO `web_base_area` VALUES (440282, '南雄市', 440200);
INSERT INTO `web_base_area` VALUES (440300, '深圳市', 440000);
INSERT INTO `web_base_area` VALUES (440301, '市辖区', 440300);
INSERT INTO `web_base_area` VALUES (440303, '罗湖区', 440301);
INSERT INTO `web_base_area` VALUES (440304, '福田区', 440301);
INSERT INTO `web_base_area` VALUES (440305, '南山区', 440301);
INSERT INTO `web_base_area` VALUES (440306, '宝安区', 440301);
INSERT INTO `web_base_area` VALUES (440307, '龙岗区', 440301);
INSERT INTO `web_base_area` VALUES (440308, '盐田区', 440301);
INSERT INTO `web_base_area` VALUES (440400, '珠海市', 440000);
INSERT INTO `web_base_area` VALUES (440401, '市辖区', 440400);
INSERT INTO `web_base_area` VALUES (440402, '香洲区', 440401);
INSERT INTO `web_base_area` VALUES (440403, '斗门区', 440401);
INSERT INTO `web_base_area` VALUES (440404, '金湾区', 440401);
INSERT INTO `web_base_area` VALUES (440500, '汕头市', 440000);
INSERT INTO `web_base_area` VALUES (440501, '市辖区', 440500);
INSERT INTO `web_base_area` VALUES (440507, '龙湖区', 440501);
INSERT INTO `web_base_area` VALUES (440511, '金平区', 440501);
INSERT INTO `web_base_area` VALUES (440512, '濠江区', 440501);
INSERT INTO `web_base_area` VALUES (440513, '潮阳区', 440501);
INSERT INTO `web_base_area` VALUES (440514, '潮南区', 440501);
INSERT INTO `web_base_area` VALUES (440515, '澄海区', 440501);
INSERT INTO `web_base_area` VALUES (440523, '南澳县', 440500);
INSERT INTO `web_base_area` VALUES (440600, '佛山市', 440000);
INSERT INTO `web_base_area` VALUES (440601, '市辖区', 440600);
INSERT INTO `web_base_area` VALUES (440604, '禅城区', 440600);
INSERT INTO `web_base_area` VALUES (440605, '南海区', 440600);
INSERT INTO `web_base_area` VALUES (440606, '顺德区', 440600);
INSERT INTO `web_base_area` VALUES (440607, '三水区', 440600);
INSERT INTO `web_base_area` VALUES (440608, '高明区', 440600);
INSERT INTO `web_base_area` VALUES (440700, '江门市', 440000);
INSERT INTO `web_base_area` VALUES (440701, '市辖区', 440700);
INSERT INTO `web_base_area` VALUES (440703, '蓬江区', 440701);
INSERT INTO `web_base_area` VALUES (440704, '江海区', 440701);
INSERT INTO `web_base_area` VALUES (440705, '新会区', 440701);
INSERT INTO `web_base_area` VALUES (440781, '台山市', 440700);
INSERT INTO `web_base_area` VALUES (440783, '开平市', 440700);
INSERT INTO `web_base_area` VALUES (440784, '鹤山市', 440700);
INSERT INTO `web_base_area` VALUES (440785, '恩平市', 440700);
INSERT INTO `web_base_area` VALUES (440800, '湛江市', 440000);
INSERT INTO `web_base_area` VALUES (440801, '市辖区', 440800);
INSERT INTO `web_base_area` VALUES (440802, '赤坎区', 440801);
INSERT INTO `web_base_area` VALUES (440803, '霞山区', 440801);
INSERT INTO `web_base_area` VALUES (440804, '坡头区', 440801);
INSERT INTO `web_base_area` VALUES (440811, '麻章区', 440801);
INSERT INTO `web_base_area` VALUES (440823, '遂溪县', 440800);
INSERT INTO `web_base_area` VALUES (440825, '徐闻县', 440800);
INSERT INTO `web_base_area` VALUES (440881, '廉江市', 440800);
INSERT INTO `web_base_area` VALUES (440882, '雷州市', 440800);
INSERT INTO `web_base_area` VALUES (440883, '吴川市', 440800);
INSERT INTO `web_base_area` VALUES (440900, '茂名市', 440000);
INSERT INTO `web_base_area` VALUES (440901, '市辖区', 440900);
INSERT INTO `web_base_area` VALUES (440902, '茂南区', 440901);
INSERT INTO `web_base_area` VALUES (440903, '茂港区', 440901);
INSERT INTO `web_base_area` VALUES (440923, '电白县', 440900);
INSERT INTO `web_base_area` VALUES (440981, '高州市', 440900);
INSERT INTO `web_base_area` VALUES (440982, '化州市', 440900);
INSERT INTO `web_base_area` VALUES (440983, '信宜市', 440900);
INSERT INTO `web_base_area` VALUES (441200, '肇庆市', 440000);
INSERT INTO `web_base_area` VALUES (441201, '市辖区', 441200);
INSERT INTO `web_base_area` VALUES (441202, '端州区', 441201);
INSERT INTO `web_base_area` VALUES (441203, '鼎湖区', 441201);
INSERT INTO `web_base_area` VALUES (441223, '广宁县', 441200);
INSERT INTO `web_base_area` VALUES (441224, '怀集县', 441200);
INSERT INTO `web_base_area` VALUES (441225, '封开县', 441200);
INSERT INTO `web_base_area` VALUES (441226, '德庆县', 441200);
INSERT INTO `web_base_area` VALUES (441283, '高要市', 441200);
INSERT INTO `web_base_area` VALUES (441284, '四会市', 441200);
INSERT INTO `web_base_area` VALUES (441300, '惠州市', 440000);
INSERT INTO `web_base_area` VALUES (441301, '市辖区', 441300);
INSERT INTO `web_base_area` VALUES (441302, '惠城区', 441301);
INSERT INTO `web_base_area` VALUES (441303, '惠阳区', 441301);
INSERT INTO `web_base_area` VALUES (441322, '博罗县', 441300);
INSERT INTO `web_base_area` VALUES (441323, '惠东县', 441300);
INSERT INTO `web_base_area` VALUES (441324, '龙门县', 441300);
INSERT INTO `web_base_area` VALUES (441400, '梅州市', 440000);
INSERT INTO `web_base_area` VALUES (441401, '市辖区', 441400);
INSERT INTO `web_base_area` VALUES (441402, '梅江区', 441401);
INSERT INTO `web_base_area` VALUES (441421, '梅县', 441400);
INSERT INTO `web_base_area` VALUES (441422, '大埔县', 441400);
INSERT INTO `web_base_area` VALUES (441423, '丰顺县', 441400);
INSERT INTO `web_base_area` VALUES (441424, '五华县', 441400);
INSERT INTO `web_base_area` VALUES (441426, '平远县', 441400);
INSERT INTO `web_base_area` VALUES (441427, '蕉岭县', 441400);
INSERT INTO `web_base_area` VALUES (441481, '兴宁市', 441400);
INSERT INTO `web_base_area` VALUES (441500, '汕尾市', 440000);
INSERT INTO `web_base_area` VALUES (441501, '市辖区', 441500);
INSERT INTO `web_base_area` VALUES (441502, '城区', 441501);
INSERT INTO `web_base_area` VALUES (441521, '海丰县', 441500);
INSERT INTO `web_base_area` VALUES (441523, '陆河县', 441500);
INSERT INTO `web_base_area` VALUES (441581, '陆丰市', 441500);
INSERT INTO `web_base_area` VALUES (441600, '河源市', 440000);
INSERT INTO `web_base_area` VALUES (441601, '市辖区', 441600);
INSERT INTO `web_base_area` VALUES (441602, '源城区', 441601);
INSERT INTO `web_base_area` VALUES (441621, '紫金县', 441600);
INSERT INTO `web_base_area` VALUES (441622, '龙川县', 441600);
INSERT INTO `web_base_area` VALUES (441623, '连平县', 441600);
INSERT INTO `web_base_area` VALUES (441624, '和平县', 441600);
INSERT INTO `web_base_area` VALUES (441625, '东源县', 441600);
INSERT INTO `web_base_area` VALUES (441700, '阳江市', 440000);
INSERT INTO `web_base_area` VALUES (441701, '市辖区', 441700);
INSERT INTO `web_base_area` VALUES (441702, '江城区', 441701);
INSERT INTO `web_base_area` VALUES (441721, '阳西县', 441700);
INSERT INTO `web_base_area` VALUES (441723, '阳东县', 441700);
INSERT INTO `web_base_area` VALUES (441781, '阳春市', 441700);
INSERT INTO `web_base_area` VALUES (441800, '清远市', 440000);
INSERT INTO `web_base_area` VALUES (441801, '市辖区', 441800);
INSERT INTO `web_base_area` VALUES (441802, '清城区', 441801);
INSERT INTO `web_base_area` VALUES (441821, '佛冈县', 441800);
INSERT INTO `web_base_area` VALUES (441823, '阳山县', 441800);
INSERT INTO `web_base_area` VALUES (441825, '连山壮族瑶族自治县', 441800);
INSERT INTO `web_base_area` VALUES (441826, '连南瑶族自治县', 441800);
INSERT INTO `web_base_area` VALUES (441827, '清新县', 441800);
INSERT INTO `web_base_area` VALUES (441881, '英德市', 441800);
INSERT INTO `web_base_area` VALUES (441882, '连州市', 441800);
INSERT INTO `web_base_area` VALUES (441900, '东莞市', 440000);
INSERT INTO `web_base_area` VALUES (442000, '中山市', 440000);
INSERT INTO `web_base_area` VALUES (445100, '潮州市', 440000);
INSERT INTO `web_base_area` VALUES (445101, '市辖区', 445100);
INSERT INTO `web_base_area` VALUES (445102, '湘桥区', 445101);
INSERT INTO `web_base_area` VALUES (445121, '潮安区', 445100);
INSERT INTO `web_base_area` VALUES (445122, '饶平县', 445100);
INSERT INTO `web_base_area` VALUES (445200, '揭阳市', 440000);
INSERT INTO `web_base_area` VALUES (445201, '市辖区', 445200);
INSERT INTO `web_base_area` VALUES (445202, '榕城区', 445201);
INSERT INTO `web_base_area` VALUES (445221, '揭东县', 445200);
INSERT INTO `web_base_area` VALUES (445222, '揭西县', 445200);
INSERT INTO `web_base_area` VALUES (445224, '惠来县', 445200);
INSERT INTO `web_base_area` VALUES (445281, '普宁市', 445200);
INSERT INTO `web_base_area` VALUES (445300, '云浮市', 440000);
INSERT INTO `web_base_area` VALUES (445301, '市辖区', 445300);
INSERT INTO `web_base_area` VALUES (445302, '云城区', 445301);
INSERT INTO `web_base_area` VALUES (445321, '新兴县', 445300);
INSERT INTO `web_base_area` VALUES (445322, '郁南县', 445300);
INSERT INTO `web_base_area` VALUES (445323, '云安县', 445300);
INSERT INTO `web_base_area` VALUES (445381, '罗定市', 445300);
INSERT INTO `web_base_area` VALUES (450000, '广西壮族自治区', 0);
INSERT INTO `web_base_area` VALUES (450100, '南宁市', 450000);
INSERT INTO `web_base_area` VALUES (450101, '市辖区', 450100);
INSERT INTO `web_base_area` VALUES (450102, '兴宁区', 450101);
INSERT INTO `web_base_area` VALUES (450103, '青秀区', 450101);
INSERT INTO `web_base_area` VALUES (450105, '江南区', 450101);
INSERT INTO `web_base_area` VALUES (450107, '西乡塘区', 450101);
INSERT INTO `web_base_area` VALUES (450108, '良庆区', 450101);
INSERT INTO `web_base_area` VALUES (450109, '邕宁区', 450101);
INSERT INTO `web_base_area` VALUES (450122, '武鸣县', 450100);
INSERT INTO `web_base_area` VALUES (450123, '隆安县', 450100);
INSERT INTO `web_base_area` VALUES (450124, '马山县', 450100);
INSERT INTO `web_base_area` VALUES (450125, '上林县', 450100);
INSERT INTO `web_base_area` VALUES (450126, '宾阳县', 450100);
INSERT INTO `web_base_area` VALUES (450127, '横县', 450100);
INSERT INTO `web_base_area` VALUES (450200, '柳州市', 450000);
INSERT INTO `web_base_area` VALUES (450201, '市辖区', 450200);
INSERT INTO `web_base_area` VALUES (450202, '城中区', 450201);
INSERT INTO `web_base_area` VALUES (450203, '鱼峰区', 450201);
INSERT INTO `web_base_area` VALUES (450204, '柳南区', 450201);
INSERT INTO `web_base_area` VALUES (450205, '柳北区', 450201);
INSERT INTO `web_base_area` VALUES (450221, '柳江县', 450200);
INSERT INTO `web_base_area` VALUES (450222, '柳城县', 450200);
INSERT INTO `web_base_area` VALUES (450223, '鹿寨县', 450200);
INSERT INTO `web_base_area` VALUES (450224, '融安县', 450200);
INSERT INTO `web_base_area` VALUES (450225, '融水苗族自治县', 450200);
INSERT INTO `web_base_area` VALUES (450226, '三江侗族自治县', 450200);
INSERT INTO `web_base_area` VALUES (450300, '桂林市', 450000);
INSERT INTO `web_base_area` VALUES (450301, '市辖区', 450300);
INSERT INTO `web_base_area` VALUES (450302, '秀峰区', 450301);
INSERT INTO `web_base_area` VALUES (450303, '叠彩区', 450301);
INSERT INTO `web_base_area` VALUES (450304, '象山区', 450301);
INSERT INTO `web_base_area` VALUES (450305, '七星区', 450301);
INSERT INTO `web_base_area` VALUES (450311, '雁山区', 450301);
INSERT INTO `web_base_area` VALUES (450321, '阳朔县', 450300);
INSERT INTO `web_base_area` VALUES (450322, '临桂区', 450300);
INSERT INTO `web_base_area` VALUES (450323, '灵川县', 450300);
INSERT INTO `web_base_area` VALUES (450324, '全州县', 450300);
INSERT INTO `web_base_area` VALUES (450325, '兴安县', 450300);
INSERT INTO `web_base_area` VALUES (450326, '永福县', 450300);
INSERT INTO `web_base_area` VALUES (450327, '灌阳县', 450300);
INSERT INTO `web_base_area` VALUES (450328, '龙胜各族自治县', 450300);
INSERT INTO `web_base_area` VALUES (450329, '资源县', 450300);
INSERT INTO `web_base_area` VALUES (450330, '平乐县', 450300);
INSERT INTO `web_base_area` VALUES (450331, '荔浦县', 450300);
INSERT INTO `web_base_area` VALUES (450332, '恭城瑶族自治县', 450300);
INSERT INTO `web_base_area` VALUES (450400, '梧州市', 450000);
INSERT INTO `web_base_area` VALUES (450401, '市辖区', 450400);
INSERT INTO `web_base_area` VALUES (450403, '万秀区', 450401);
INSERT INTO `web_base_area` VALUES (450404, '蝶山区', 450401);
INSERT INTO `web_base_area` VALUES (450405, '长洲区', 450401);
INSERT INTO `web_base_area` VALUES (450421, '苍梧县', 450400);
INSERT INTO `web_base_area` VALUES (450422, '藤县', 450400);
INSERT INTO `web_base_area` VALUES (450423, '蒙山县', 450400);
INSERT INTO `web_base_area` VALUES (450481, '岑溪市', 450400);
INSERT INTO `web_base_area` VALUES (450500, '北海市', 450000);
INSERT INTO `web_base_area` VALUES (450501, '市辖区', 450500);
INSERT INTO `web_base_area` VALUES (450502, '海城区', 450501);
INSERT INTO `web_base_area` VALUES (450503, '银海区', 450501);
INSERT INTO `web_base_area` VALUES (450512, '铁山港区', 450501);
INSERT INTO `web_base_area` VALUES (450521, '合浦县', 450500);
INSERT INTO `web_base_area` VALUES (450600, '防城港市', 450000);
INSERT INTO `web_base_area` VALUES (450601, '市辖区', 450600);
INSERT INTO `web_base_area` VALUES (450602, '港口区', 450601);
INSERT INTO `web_base_area` VALUES (450603, '防城区', 450601);
INSERT INTO `web_base_area` VALUES (450621, '上思县', 450600);
INSERT INTO `web_base_area` VALUES (450681, '东兴市', 450600);
INSERT INTO `web_base_area` VALUES (450700, '钦州市', 450000);
INSERT INTO `web_base_area` VALUES (450701, '市辖区', 450700);
INSERT INTO `web_base_area` VALUES (450702, '钦南区', 450700);
INSERT INTO `web_base_area` VALUES (450703, '钦北区', 450700);
INSERT INTO `web_base_area` VALUES (450721, '灵山县', 450700);
INSERT INTO `web_base_area` VALUES (450722, '浦北县', 450700);
INSERT INTO `web_base_area` VALUES (450800, '贵港市', 450000);
INSERT INTO `web_base_area` VALUES (450801, '市辖区', 450800);
INSERT INTO `web_base_area` VALUES (450802, '港北区', 450801);
INSERT INTO `web_base_area` VALUES (450803, '港南区', 450801);
INSERT INTO `web_base_area` VALUES (450804, '覃塘区', 450801);
INSERT INTO `web_base_area` VALUES (450821, '平南县', 450800);
INSERT INTO `web_base_area` VALUES (450881, '桂平市', 450800);
INSERT INTO `web_base_area` VALUES (450900, '玉林市', 450000);
INSERT INTO `web_base_area` VALUES (450901, '市辖区', 450900);
INSERT INTO `web_base_area` VALUES (450902, '玉州区', 450901);
INSERT INTO `web_base_area` VALUES (450921, '容县', 450900);
INSERT INTO `web_base_area` VALUES (450922, '陆川县', 450900);
INSERT INTO `web_base_area` VALUES (450923, '博白县', 450900);
INSERT INTO `web_base_area` VALUES (450924, '兴业县', 450900);
INSERT INTO `web_base_area` VALUES (450981, '北流市', 450900);
INSERT INTO `web_base_area` VALUES (451000, '百色市', 450000);
INSERT INTO `web_base_area` VALUES (451001, '市辖区', 451000);
INSERT INTO `web_base_area` VALUES (451002, '右江区', 451001);
INSERT INTO `web_base_area` VALUES (451021, '田阳县', 451000);
INSERT INTO `web_base_area` VALUES (451022, '田东县', 451000);
INSERT INTO `web_base_area` VALUES (451023, '平果县', 451000);
INSERT INTO `web_base_area` VALUES (451024, '德保县', 451000);
INSERT INTO `web_base_area` VALUES (451025, '靖西县', 451000);
INSERT INTO `web_base_area` VALUES (451026, '那坡县', 451000);
INSERT INTO `web_base_area` VALUES (451027, '凌云县', 451000);
INSERT INTO `web_base_area` VALUES (451028, '乐业县', 451000);
INSERT INTO `web_base_area` VALUES (451029, '田林县', 451000);
INSERT INTO `web_base_area` VALUES (451030, '西林县', 451000);
INSERT INTO `web_base_area` VALUES (451031, '隆林各族自治县', 451000);
INSERT INTO `web_base_area` VALUES (451100, '贺州市', 450000);
INSERT INTO `web_base_area` VALUES (451101, '市辖区', 451100);
INSERT INTO `web_base_area` VALUES (451102, '八步区', 451101);
INSERT INTO `web_base_area` VALUES (451121, '昭平县', 451100);
INSERT INTO `web_base_area` VALUES (451122, '钟山县', 451100);
INSERT INTO `web_base_area` VALUES (451123, '富川瑶族自治县', 451100);
INSERT INTO `web_base_area` VALUES (451200, '河池市', 450000);
INSERT INTO `web_base_area` VALUES (451201, '市辖区', 451200);
INSERT INTO `web_base_area` VALUES (451202, '金城江区', 451201);
INSERT INTO `web_base_area` VALUES (451221, '南丹县', 451200);
INSERT INTO `web_base_area` VALUES (451222, '天峨县', 451200);
INSERT INTO `web_base_area` VALUES (451223, '凤山县', 451200);
INSERT INTO `web_base_area` VALUES (451224, '东兰县', 451200);
INSERT INTO `web_base_area` VALUES (451225, '罗城仫佬族自治县', 451200);
INSERT INTO `web_base_area` VALUES (451226, '环江毛南族自治县', 451200);
INSERT INTO `web_base_area` VALUES (451227, '巴马瑶族自治县', 451200);
INSERT INTO `web_base_area` VALUES (451228, '都安瑶族自治县', 451200);
INSERT INTO `web_base_area` VALUES (451229, '大化瑶族自治县', 451200);
INSERT INTO `web_base_area` VALUES (451281, '宜州市', 451200);
INSERT INTO `web_base_area` VALUES (451300, '来宾市', 450000);
INSERT INTO `web_base_area` VALUES (451301, '市辖区', 451300);
INSERT INTO `web_base_area` VALUES (451302, '兴宾区', 451301);
INSERT INTO `web_base_area` VALUES (451321, '忻城县', 451300);
INSERT INTO `web_base_area` VALUES (451322, '象州县', 451300);
INSERT INTO `web_base_area` VALUES (451323, '武宣县', 451300);
INSERT INTO `web_base_area` VALUES (451324, '金秀瑶族自治县', 451300);
INSERT INTO `web_base_area` VALUES (451381, '合山市', 451300);
INSERT INTO `web_base_area` VALUES (451400, '崇左市', 450000);
INSERT INTO `web_base_area` VALUES (451401, '市辖区', 451400);
INSERT INTO `web_base_area` VALUES (451402, '江洲区', 451401);
INSERT INTO `web_base_area` VALUES (451421, '扶绥县', 451400);
INSERT INTO `web_base_area` VALUES (451422, '宁明县', 451400);
INSERT INTO `web_base_area` VALUES (451423, '龙州县', 451400);
INSERT INTO `web_base_area` VALUES (451424, '大新县', 451400);
INSERT INTO `web_base_area` VALUES (451425, '天等县', 451400);
INSERT INTO `web_base_area` VALUES (451481, '凭祥市', 451400);
INSERT INTO `web_base_area` VALUES (460000, '海南省', 0);
INSERT INTO `web_base_area` VALUES (460100, '海口市', 460000);
INSERT INTO `web_base_area` VALUES (460101, '市辖区', 460100);
INSERT INTO `web_base_area` VALUES (460105, '秀英区', 460101);
INSERT INTO `web_base_area` VALUES (460106, '龙华区', 460101);
INSERT INTO `web_base_area` VALUES (460107, '琼山区', 460101);
INSERT INTO `web_base_area` VALUES (460108, '美兰区', 460101);
INSERT INTO `web_base_area` VALUES (460200, '三亚市', 460000);
INSERT INTO `web_base_area` VALUES (460201, '市辖区', 460200);
INSERT INTO `web_base_area` VALUES (469000, '省直辖县级行政单位', 460000);
INSERT INTO `web_base_area` VALUES (469001, '五指山市', 469000);
INSERT INTO `web_base_area` VALUES (469002, '琼海市', 469000);
INSERT INTO `web_base_area` VALUES (469003, '儋州市', 469000);
INSERT INTO `web_base_area` VALUES (469005, '文昌市', 469000);
INSERT INTO `web_base_area` VALUES (469006, '万宁市', 469000);
INSERT INTO `web_base_area` VALUES (469007, '东方市', 469000);
INSERT INTO `web_base_area` VALUES (469025, '定安县', 469000);
INSERT INTO `web_base_area` VALUES (469026, '屯昌县', 469000);
INSERT INTO `web_base_area` VALUES (469027, '澄迈县', 469000);
INSERT INTO `web_base_area` VALUES (469028, '临高县', 469000);
INSERT INTO `web_base_area` VALUES (469030, '白沙黎族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469031, '昌江黎族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469033, '乐东黎族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469034, '陵水黎族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469035, '保亭黎族苗族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469036, '琼中黎族苗族自治县', 469000);
INSERT INTO `web_base_area` VALUES (469037, '西沙群岛', 469000);
INSERT INTO `web_base_area` VALUES (469038, '南沙群岛', 469000);
INSERT INTO `web_base_area` VALUES (469039, '中沙群岛的岛礁及其海域', 469000);
INSERT INTO `web_base_area` VALUES (500000, '重庆市', 0);
INSERT INTO `web_base_area` VALUES (500100, '万州区', 500000);
INSERT INTO `web_base_area` VALUES (500101, '万州区', 500100);
INSERT INTO `web_base_area` VALUES (500200, '涪陵区', 500000);
INSERT INTO `web_base_area` VALUES (500201, '涪陵区', 500200);
INSERT INTO `web_base_area` VALUES (500300, '渝中区', 500000);
INSERT INTO `web_base_area` VALUES (500301, '渝中区', 500300);
INSERT INTO `web_base_area` VALUES (500400, '大渡口区', 500000);
INSERT INTO `web_base_area` VALUES (500401, '大渡口区', 500400);
INSERT INTO `web_base_area` VALUES (500500, '江北区', 500000);
INSERT INTO `web_base_area` VALUES (500501, '江北区', 500500);
INSERT INTO `web_base_area` VALUES (500600, '沙坪坝区', 500000);
INSERT INTO `web_base_area` VALUES (500601, '沙坪坝区', 500600);
INSERT INTO `web_base_area` VALUES (500700, '九龙坡区', 500000);
INSERT INTO `web_base_area` VALUES (500701, '九龙坡区', 500700);
INSERT INTO `web_base_area` VALUES (500800, '南岸区', 500000);
INSERT INTO `web_base_area` VALUES (500801, '南岸区', 500800);
INSERT INTO `web_base_area` VALUES (500900, '北碚区', 500000);
INSERT INTO `web_base_area` VALUES (500901, '北碚区', 500900);
INSERT INTO `web_base_area` VALUES (501000, '万盛区', 500000);
INSERT INTO `web_base_area` VALUES (501001, '万盛区', 501000);
INSERT INTO `web_base_area` VALUES (501100, '双桥区', 500000);
INSERT INTO `web_base_area` VALUES (501101, '双桥区', 501100);
INSERT INTO `web_base_area` VALUES (501200, '渝北区', 500000);
INSERT INTO `web_base_area` VALUES (501201, '渝北区', 501200);
INSERT INTO `web_base_area` VALUES (501300, '巴南区', 500000);
INSERT INTO `web_base_area` VALUES (501301, '巴南区', 501300);
INSERT INTO `web_base_area` VALUES (501400, '黔江区', 500000);
INSERT INTO `web_base_area` VALUES (501401, '黔江区', 501400);
INSERT INTO `web_base_area` VALUES (501500, '长寿区', 500000);
INSERT INTO `web_base_area` VALUES (501501, '长寿区', 501500);
INSERT INTO `web_base_area` VALUES (502200, '綦江区', 500000);
INSERT INTO `web_base_area` VALUES (502201, '綦江区', 502200);
INSERT INTO `web_base_area` VALUES (502300, '潼南县', 500000);
INSERT INTO `web_base_area` VALUES (502301, '潼南县', 502300);
INSERT INTO `web_base_area` VALUES (502400, '铜梁县', 500000);
INSERT INTO `web_base_area` VALUES (502401, '铜梁县', 502400);
INSERT INTO `web_base_area` VALUES (502500, '大足区', 500000);
INSERT INTO `web_base_area` VALUES (502501, '大足区', 502500);
INSERT INTO `web_base_area` VALUES (502600, '荣昌县', 500000);
INSERT INTO `web_base_area` VALUES (502601, '荣昌县', 502600);
INSERT INTO `web_base_area` VALUES (502700, '璧山县', 500000);
INSERT INTO `web_base_area` VALUES (502701, '璧山县', 502700);
INSERT INTO `web_base_area` VALUES (502800, '梁平县', 500000);
INSERT INTO `web_base_area` VALUES (502801, '梁平县', 502800);
INSERT INTO `web_base_area` VALUES (502900, '城口县', 500000);
INSERT INTO `web_base_area` VALUES (502901, '城口县', 502900);
INSERT INTO `web_base_area` VALUES (503000, '丰都县', 500000);
INSERT INTO `web_base_area` VALUES (503001, '丰都县', 503000);
INSERT INTO `web_base_area` VALUES (503100, '垫江县', 500000);
INSERT INTO `web_base_area` VALUES (503101, '垫江县', 503100);
INSERT INTO `web_base_area` VALUES (503200, '武隆县', 500000);
INSERT INTO `web_base_area` VALUES (503201, '武隆县', 503200);
INSERT INTO `web_base_area` VALUES (503300, '忠县', 500000);
INSERT INTO `web_base_area` VALUES (503301, '忠县', 503300);
INSERT INTO `web_base_area` VALUES (503400, '开县', 500000);
INSERT INTO `web_base_area` VALUES (503401, '开县', 503400);
INSERT INTO `web_base_area` VALUES (503500, '云阳县', 500000);
INSERT INTO `web_base_area` VALUES (503501, '云阳县', 503500);
INSERT INTO `web_base_area` VALUES (503600, '奉节县', 500000);
INSERT INTO `web_base_area` VALUES (503601, '奉节县', 503600);
INSERT INTO `web_base_area` VALUES (503700, '巫山县', 500000);
INSERT INTO `web_base_area` VALUES (503701, '巫山县', 503700);
INSERT INTO `web_base_area` VALUES (503800, '巫溪县', 500000);
INSERT INTO `web_base_area` VALUES (503801, '巫溪县', 503800);
INSERT INTO `web_base_area` VALUES (504000, '石柱县', 500000);
INSERT INTO `web_base_area` VALUES (504001, '石柱县', 504000);
INSERT INTO `web_base_area` VALUES (504100, '秀山县', 500000);
INSERT INTO `web_base_area` VALUES (504101, '秀山县', 504100);
INSERT INTO `web_base_area` VALUES (504200, '酉阳县', 500000);
INSERT INTO `web_base_area` VALUES (504201, '酉阳县', 504200);
INSERT INTO `web_base_area` VALUES (504300, '彭水县', 500000);
INSERT INTO `web_base_area` VALUES (504301, '彭水县', 504300);
INSERT INTO `web_base_area` VALUES (508100, '江津区', 500000);
INSERT INTO `web_base_area` VALUES (508101, '江津区', 508100);
INSERT INTO `web_base_area` VALUES (508200, '合川区', 500000);
INSERT INTO `web_base_area` VALUES (508201, '合川区', 508200);
INSERT INTO `web_base_area` VALUES (508300, '永川区', 500000);
INSERT INTO `web_base_area` VALUES (508301, '永川区', 508300);
INSERT INTO `web_base_area` VALUES (508400, '南川区', 500000);
INSERT INTO `web_base_area` VALUES (508401, '南川区', 508400);
INSERT INTO `web_base_area` VALUES (510000, '四川省', 0);
INSERT INTO `web_base_area` VALUES (510100, '成都市', 510000);
INSERT INTO `web_base_area` VALUES (510101, '市辖区', 510100);
INSERT INTO `web_base_area` VALUES (510104, '锦江区', 510101);
INSERT INTO `web_base_area` VALUES (510105, '青羊区', 510101);
INSERT INTO `web_base_area` VALUES (510106, '金牛区', 510101);
INSERT INTO `web_base_area` VALUES (510107, '武侯区', 510101);
INSERT INTO `web_base_area` VALUES (510108, '成华区', 510101);
INSERT INTO `web_base_area` VALUES (510112, '龙泉驿区', 510100);
INSERT INTO `web_base_area` VALUES (510113, '青白江区', 510101);
INSERT INTO `web_base_area` VALUES (510114, '新都区', 510101);
INSERT INTO `web_base_area` VALUES (510115, '温江区', 510101);
INSERT INTO `web_base_area` VALUES (510121, '金堂县', 510100);
INSERT INTO `web_base_area` VALUES (510122, '双流县', 510100);
INSERT INTO `web_base_area` VALUES (510124, '郫县', 510100);
INSERT INTO `web_base_area` VALUES (510129, '大邑县', 510100);
INSERT INTO `web_base_area` VALUES (510131, '蒲江县', 510100);
INSERT INTO `web_base_area` VALUES (510132, '新津县', 510100);
INSERT INTO `web_base_area` VALUES (510181, '都江堰市', 510100);
INSERT INTO `web_base_area` VALUES (510182, '彭州市', 510100);
INSERT INTO `web_base_area` VALUES (510183, '邛崃市', 510100);
INSERT INTO `web_base_area` VALUES (510184, '崇州市', 510100);
INSERT INTO `web_base_area` VALUES (510300, '自贡市', 510000);
INSERT INTO `web_base_area` VALUES (510301, '市辖区', 510300);
INSERT INTO `web_base_area` VALUES (510302, '自流井区', 510301);
INSERT INTO `web_base_area` VALUES (510303, '贡井区', 510301);
INSERT INTO `web_base_area` VALUES (510304, '大安区', 510301);
INSERT INTO `web_base_area` VALUES (510311, '沿滩区', 510301);
INSERT INTO `web_base_area` VALUES (510321, '荣县', 510300);
INSERT INTO `web_base_area` VALUES (510322, '富顺县', 510300);
INSERT INTO `web_base_area` VALUES (510400, '攀枝花市', 510000);
INSERT INTO `web_base_area` VALUES (510401, '市辖区', 510400);
INSERT INTO `web_base_area` VALUES (510402, '东区', 510401);
INSERT INTO `web_base_area` VALUES (510403, '西区', 510401);
INSERT INTO `web_base_area` VALUES (510411, '仁和区', 510401);
INSERT INTO `web_base_area` VALUES (510421, '米易县', 510400);
INSERT INTO `web_base_area` VALUES (510422, '盐边县', 510400);
INSERT INTO `web_base_area` VALUES (510500, '泸州市', 510000);
INSERT INTO `web_base_area` VALUES (510501, '市辖区', 510500);
INSERT INTO `web_base_area` VALUES (510502, '江阳区', 510501);
INSERT INTO `web_base_area` VALUES (510503, '纳溪区', 510501);
INSERT INTO `web_base_area` VALUES (510504, '龙马潭区', 510501);
INSERT INTO `web_base_area` VALUES (510521, '泸县', 510500);
INSERT INTO `web_base_area` VALUES (510522, '合江县', 510500);
INSERT INTO `web_base_area` VALUES (510524, '叙永县', 510500);
INSERT INTO `web_base_area` VALUES (510525, '古蔺县', 510500);
INSERT INTO `web_base_area` VALUES (510600, '德阳市', 510000);
INSERT INTO `web_base_area` VALUES (510601, '市辖区', 510600);
INSERT INTO `web_base_area` VALUES (510603, '旌阳区', 510601);
INSERT INTO `web_base_area` VALUES (510623, '中江县', 510600);
INSERT INTO `web_base_area` VALUES (510626, '罗江县', 510600);
INSERT INTO `web_base_area` VALUES (510681, '广汉市', 510600);
INSERT INTO `web_base_area` VALUES (510682, '什邡市', 510600);
INSERT INTO `web_base_area` VALUES (510683, '绵竹市', 510600);
INSERT INTO `web_base_area` VALUES (510700, '绵阳市', 510000);
INSERT INTO `web_base_area` VALUES (510701, '市辖区', 510700);
INSERT INTO `web_base_area` VALUES (510703, '涪城区', 510701);
INSERT INTO `web_base_area` VALUES (510704, '游仙区', 510701);
INSERT INTO `web_base_area` VALUES (510722, '三台县', 510700);
INSERT INTO `web_base_area` VALUES (510723, '盐亭县', 510700);
INSERT INTO `web_base_area` VALUES (510724, '安县', 510700);
INSERT INTO `web_base_area` VALUES (510725, '梓潼县', 510700);
INSERT INTO `web_base_area` VALUES (510726, '北川羌族自治县', 510700);
INSERT INTO `web_base_area` VALUES (510727, '平武县', 510700);
INSERT INTO `web_base_area` VALUES (510781, '江油市', 510700);
INSERT INTO `web_base_area` VALUES (510800, '广元市', 510000);
INSERT INTO `web_base_area` VALUES (510801, '市辖区', 510800);
INSERT INTO `web_base_area` VALUES (510802, '市中区', 510801);
INSERT INTO `web_base_area` VALUES (510811, '元坝区', 510801);
INSERT INTO `web_base_area` VALUES (510812, '朝天区', 510801);
INSERT INTO `web_base_area` VALUES (510821, '旺苍县', 510800);
INSERT INTO `web_base_area` VALUES (510822, '青川县', 510800);
INSERT INTO `web_base_area` VALUES (510823, '剑阁县', 510800);
INSERT INTO `web_base_area` VALUES (510824, '苍溪县', 510800);
INSERT INTO `web_base_area` VALUES (510900, '遂宁市', 510000);
INSERT INTO `web_base_area` VALUES (510901, '市辖区', 510900);
INSERT INTO `web_base_area` VALUES (510903, '船山区', 510901);
INSERT INTO `web_base_area` VALUES (510904, '安居区', 510901);
INSERT INTO `web_base_area` VALUES (510921, '蓬溪县', 510900);
INSERT INTO `web_base_area` VALUES (510922, '射洪县', 510900);
INSERT INTO `web_base_area` VALUES (510923, '大英县', 510900);
INSERT INTO `web_base_area` VALUES (511000, '内江市', 510000);
INSERT INTO `web_base_area` VALUES (511001, '市辖区', 511000);
INSERT INTO `web_base_area` VALUES (511002, '市中区', 511001);
INSERT INTO `web_base_area` VALUES (511011, '东兴区', 511001);
INSERT INTO `web_base_area` VALUES (511024, '威远县', 511000);
INSERT INTO `web_base_area` VALUES (511025, '资中县', 511000);
INSERT INTO `web_base_area` VALUES (511028, '隆昌县', 511000);
INSERT INTO `web_base_area` VALUES (511100, '乐山市', 510000);
INSERT INTO `web_base_area` VALUES (511101, '市辖区', 511100);
INSERT INTO `web_base_area` VALUES (511102, '市中区', 511101);
INSERT INTO `web_base_area` VALUES (511111, '沙湾区', 511101);
INSERT INTO `web_base_area` VALUES (511112, '五通桥区', 511101);
INSERT INTO `web_base_area` VALUES (511113, '金口河区', 511101);
INSERT INTO `web_base_area` VALUES (511123, '犍为县', 511100);
INSERT INTO `web_base_area` VALUES (511124, '井研县', 511100);
INSERT INTO `web_base_area` VALUES (511126, '夹江县', 511100);
INSERT INTO `web_base_area` VALUES (511129, '沐川县', 511100);
INSERT INTO `web_base_area` VALUES (511132, '峨边彝族自治县', 511100);
INSERT INTO `web_base_area` VALUES (511133, '马边彝族自治县', 511100);
INSERT INTO `web_base_area` VALUES (511181, '峨眉山市', 511100);
INSERT INTO `web_base_area` VALUES (511300, '南充市', 510000);
INSERT INTO `web_base_area` VALUES (511301, '市辖区', 511300);
INSERT INTO `web_base_area` VALUES (511302, '顺庆区', 511301);
INSERT INTO `web_base_area` VALUES (511303, '高坪区', 511301);
INSERT INTO `web_base_area` VALUES (511304, '嘉陵区', 511301);
INSERT INTO `web_base_area` VALUES (511321, '南部县', 511300);
INSERT INTO `web_base_area` VALUES (511322, '营山县', 511300);
INSERT INTO `web_base_area` VALUES (511323, '蓬安县', 511300);
INSERT INTO `web_base_area` VALUES (511324, '仪陇县', 511300);
INSERT INTO `web_base_area` VALUES (511325, '西充县', 511300);
INSERT INTO `web_base_area` VALUES (511381, '阆中市', 511300);
INSERT INTO `web_base_area` VALUES (511400, '眉山市', 510000);
INSERT INTO `web_base_area` VALUES (511401, '市辖区', 511400);
INSERT INTO `web_base_area` VALUES (511402, '东坡区', 511401);
INSERT INTO `web_base_area` VALUES (511421, '仁寿县', 511400);
INSERT INTO `web_base_area` VALUES (511422, '彭山县', 511400);
INSERT INTO `web_base_area` VALUES (511423, '洪雅县', 511400);
INSERT INTO `web_base_area` VALUES (511424, '丹棱县', 511400);
INSERT INTO `web_base_area` VALUES (511425, '青神县', 511400);
INSERT INTO `web_base_area` VALUES (511500, '宜宾市', 510000);
INSERT INTO `web_base_area` VALUES (511501, '市辖区', 511500);
INSERT INTO `web_base_area` VALUES (511502, '翠屏区', 511500);
INSERT INTO `web_base_area` VALUES (511521, '宜宾县', 511500);
INSERT INTO `web_base_area` VALUES (511522, '南溪县', 511500);
INSERT INTO `web_base_area` VALUES (511523, '江安县', 511500);
INSERT INTO `web_base_area` VALUES (511524, '长宁县', 511500);
INSERT INTO `web_base_area` VALUES (511525, '高县', 511500);
INSERT INTO `web_base_area` VALUES (511526, '珙县', 511500);
INSERT INTO `web_base_area` VALUES (511527, '筠连县', 511500);
INSERT INTO `web_base_area` VALUES (511528, '兴文县', 511500);
INSERT INTO `web_base_area` VALUES (511529, '屏山县', 511500);
INSERT INTO `web_base_area` VALUES (511600, '广安市', 510000);
INSERT INTO `web_base_area` VALUES (511601, '市辖区', 511600);
INSERT INTO `web_base_area` VALUES (511602, '广安区', 511601);
INSERT INTO `web_base_area` VALUES (511621, '岳池县', 511600);
INSERT INTO `web_base_area` VALUES (511622, '武胜县', 511600);
INSERT INTO `web_base_area` VALUES (511623, '邻水县', 511600);
INSERT INTO `web_base_area` VALUES (511681, '华蓥市', 511600);
INSERT INTO `web_base_area` VALUES (511682, '广安区', 511600);
INSERT INTO `web_base_area` VALUES (511700, '达州市', 510000);
INSERT INTO `web_base_area` VALUES (511701, '市辖区', 511700);
INSERT INTO `web_base_area` VALUES (511702, '通川区', 511701);
INSERT INTO `web_base_area` VALUES (511721, '达川区', 511700);
INSERT INTO `web_base_area` VALUES (511722, '宣汉县', 511700);
INSERT INTO `web_base_area` VALUES (511723, '开江县', 511700);
INSERT INTO `web_base_area` VALUES (511724, '大竹县', 511700);
INSERT INTO `web_base_area` VALUES (511725, '渠县', 511700);
INSERT INTO `web_base_area` VALUES (511781, '万源市', 511700);
INSERT INTO `web_base_area` VALUES (511800, '雅安市', 510000);
INSERT INTO `web_base_area` VALUES (511801, '雨城区', 511800);
INSERT INTO `web_base_area` VALUES (511802, '雨城区', 511801);
INSERT INTO `web_base_area` VALUES (511821, '名山区', 511800);
INSERT INTO `web_base_area` VALUES (511822, '荥经县', 511800);
INSERT INTO `web_base_area` VALUES (511823, '汉源县', 511800);
INSERT INTO `web_base_area` VALUES (511824, '石棉县', 511800);
INSERT INTO `web_base_area` VALUES (511825, '天全县', 511800);
INSERT INTO `web_base_area` VALUES (511826, '芦山县', 511800);
INSERT INTO `web_base_area` VALUES (511827, '宝兴县', 511800);
INSERT INTO `web_base_area` VALUES (511900, '巴中市', 510000);
INSERT INTO `web_base_area` VALUES (511901, '市辖区', 511900);
INSERT INTO `web_base_area` VALUES (511902, '巴州区', 511901);
INSERT INTO `web_base_area` VALUES (511921, '通江县', 511900);
INSERT INTO `web_base_area` VALUES (511922, '南江县', 511900);
INSERT INTO `web_base_area` VALUES (511923, '平昌县', 511900);
INSERT INTO `web_base_area` VALUES (512000, '资阳市', 510000);
INSERT INTO `web_base_area` VALUES (512001, '市辖区', 512000);
INSERT INTO `web_base_area` VALUES (512002, '雁江区', 512001);
INSERT INTO `web_base_area` VALUES (512021, '安岳县', 512000);
INSERT INTO `web_base_area` VALUES (512022, '乐至县', 512000);
INSERT INTO `web_base_area` VALUES (512081, '简阳市', 512000);
INSERT INTO `web_base_area` VALUES (513200, '阿坝藏族羌族自治州', 510000);
INSERT INTO `web_base_area` VALUES (513221, '汶川县', 513200);
INSERT INTO `web_base_area` VALUES (513222, '理县', 513200);
INSERT INTO `web_base_area` VALUES (513223, '茂县', 513200);
INSERT INTO `web_base_area` VALUES (513224, '松潘县', 513200);
INSERT INTO `web_base_area` VALUES (513225, '九寨沟县', 513200);
INSERT INTO `web_base_area` VALUES (513226, '金川县', 513200);
INSERT INTO `web_base_area` VALUES (513227, '小金县', 513200);
INSERT INTO `web_base_area` VALUES (513228, '黑水县', 513200);
INSERT INTO `web_base_area` VALUES (513229, '马尔康县', 513200);
INSERT INTO `web_base_area` VALUES (513230, '壤塘县', 513200);
INSERT INTO `web_base_area` VALUES (513231, '阿坝县', 513200);
INSERT INTO `web_base_area` VALUES (513232, '若尔盖县', 513200);
INSERT INTO `web_base_area` VALUES (513233, '红原县', 513200);
INSERT INTO `web_base_area` VALUES (513300, '甘孜藏族自治州', 510000);
INSERT INTO `web_base_area` VALUES (513321, '康定县', 513300);
INSERT INTO `web_base_area` VALUES (513322, '泸定县', 513300);
INSERT INTO `web_base_area` VALUES (513323, '丹巴县', 513300);
INSERT INTO `web_base_area` VALUES (513324, '九龙县', 513300);
INSERT INTO `web_base_area` VALUES (513325, '雅江县', 513300);
INSERT INTO `web_base_area` VALUES (513326, '道孚县', 513300);
INSERT INTO `web_base_area` VALUES (513327, '炉霍县', 513300);
INSERT INTO `web_base_area` VALUES (513328, '甘孜县', 513300);
INSERT INTO `web_base_area` VALUES (513329, '新龙县', 513300);
INSERT INTO `web_base_area` VALUES (513330, '德格县', 513300);
INSERT INTO `web_base_area` VALUES (513331, '白玉县', 513300);
INSERT INTO `web_base_area` VALUES (513332, '石渠县', 513300);
INSERT INTO `web_base_area` VALUES (513333, '色达县', 513300);
INSERT INTO `web_base_area` VALUES (513334, '理塘县', 513300);
INSERT INTO `web_base_area` VALUES (513335, '巴塘县', 513300);
INSERT INTO `web_base_area` VALUES (513336, '乡城县', 513300);
INSERT INTO `web_base_area` VALUES (513337, '稻城县', 513300);
INSERT INTO `web_base_area` VALUES (513338, '得荣县', 513300);
INSERT INTO `web_base_area` VALUES (513400, '凉山彝族自治州', 510000);
INSERT INTO `web_base_area` VALUES (513401, '西昌市', 513400);
INSERT INTO `web_base_area` VALUES (513422, '木里藏族自治县', 513400);
INSERT INTO `web_base_area` VALUES (513423, '盐源县', 513400);
INSERT INTO `web_base_area` VALUES (513424, '德昌县', 513400);
INSERT INTO `web_base_area` VALUES (513425, '会理县', 513400);
INSERT INTO `web_base_area` VALUES (513426, '会东县', 513400);
INSERT INTO `web_base_area` VALUES (513427, '宁南县', 513400);
INSERT INTO `web_base_area` VALUES (513428, '普格县', 513400);
INSERT INTO `web_base_area` VALUES (513429, '布拖县', 513400);
INSERT INTO `web_base_area` VALUES (513430, '金阳县', 513400);
INSERT INTO `web_base_area` VALUES (513431, '昭觉县', 513400);
INSERT INTO `web_base_area` VALUES (513432, '喜德县', 513400);
INSERT INTO `web_base_area` VALUES (513433, '冕宁县', 513400);
INSERT INTO `web_base_area` VALUES (513434, '越西县', 513400);
INSERT INTO `web_base_area` VALUES (513435, '甘洛县', 513400);
INSERT INTO `web_base_area` VALUES (513436, '美姑县', 513400);
INSERT INTO `web_base_area` VALUES (513437, '雷波县', 513400);
INSERT INTO `web_base_area` VALUES (520000, '贵州省', 0);
INSERT INTO `web_base_area` VALUES (520100, '贵阳市', 520000);
INSERT INTO `web_base_area` VALUES (520101, '市辖区', 520100);
INSERT INTO `web_base_area` VALUES (520102, '南明区', 520101);
INSERT INTO `web_base_area` VALUES (520103, '云岩区', 520101);
INSERT INTO `web_base_area` VALUES (520111, '花溪区', 520101);
INSERT INTO `web_base_area` VALUES (520112, '乌当区', 520100);
INSERT INTO `web_base_area` VALUES (520113, '白云区', 520101);
INSERT INTO `web_base_area` VALUES (520114, '小河区', 520101);
INSERT INTO `web_base_area` VALUES (520121, '开阳县', 520100);
INSERT INTO `web_base_area` VALUES (520122, '息烽县', 520100);
INSERT INTO `web_base_area` VALUES (520123, '修文县', 520100);
INSERT INTO `web_base_area` VALUES (520181, '清镇市', 520100);
INSERT INTO `web_base_area` VALUES (520200, '六盘水市', 520000);
INSERT INTO `web_base_area` VALUES (520201, '钟山区', 520200);
INSERT INTO `web_base_area` VALUES (520203, '六枝特区', 520200);
INSERT INTO `web_base_area` VALUES (520221, '水城县', 520200);
INSERT INTO `web_base_area` VALUES (520222, '盘县', 520200);
INSERT INTO `web_base_area` VALUES (520300, '遵义市', 520000);
INSERT INTO `web_base_area` VALUES (520301, '市辖区', 520300);
INSERT INTO `web_base_area` VALUES (520302, '红花岗区', 520301);
INSERT INTO `web_base_area` VALUES (520303, '汇川区', 520301);
INSERT INTO `web_base_area` VALUES (520321, '遵义县', 520300);
INSERT INTO `web_base_area` VALUES (520322, '桐梓县', 520300);
INSERT INTO `web_base_area` VALUES (520323, '绥阳县', 520300);
INSERT INTO `web_base_area` VALUES (520324, '正安县', 520300);
INSERT INTO `web_base_area` VALUES (520325, '道真仡佬族苗族自治县', 520300);
INSERT INTO `web_base_area` VALUES (520326, '务川仡佬族苗族自治县', 520300);
INSERT INTO `web_base_area` VALUES (520327, '凤冈县', 520300);
INSERT INTO `web_base_area` VALUES (520328, '湄潭县', 520300);
INSERT INTO `web_base_area` VALUES (520329, '余庆县', 520300);
INSERT INTO `web_base_area` VALUES (520330, '习水县', 520300);
INSERT INTO `web_base_area` VALUES (520381, '赤水市', 520300);
INSERT INTO `web_base_area` VALUES (520382, '仁怀市', 520300);
INSERT INTO `web_base_area` VALUES (520400, '安顺市', 520000);
INSERT INTO `web_base_area` VALUES (520401, '市辖区', 520400);
INSERT INTO `web_base_area` VALUES (520402, '西秀区', 520401);
INSERT INTO `web_base_area` VALUES (520421, '平坝县', 520400);
INSERT INTO `web_base_area` VALUES (520422, '普定县', 520400);
INSERT INTO `web_base_area` VALUES (520423, '镇宁布依族苗族自治县', 520400);
INSERT INTO `web_base_area` VALUES (520424, '关岭布依族苗族自治县', 520400);
INSERT INTO `web_base_area` VALUES (520425, '紫云苗族布依族自治县', 520400);
INSERT INTO `web_base_area` VALUES (522200, '铜仁市', 520000);
INSERT INTO `web_base_area` VALUES (522201, '碧江区', 522200);
INSERT INTO `web_base_area` VALUES (522222, '江口县', 522200);
INSERT INTO `web_base_area` VALUES (522223, '玉屏侗族自治县', 522200);
INSERT INTO `web_base_area` VALUES (522224, '石阡县', 522200);
INSERT INTO `web_base_area` VALUES (522225, '思南县', 522200);
INSERT INTO `web_base_area` VALUES (522226, '印江土家族苗族自治县', 522200);
INSERT INTO `web_base_area` VALUES (522227, '德江县', 522200);
INSERT INTO `web_base_area` VALUES (522228, '沿河土家族自治县', 522200);
INSERT INTO `web_base_area` VALUES (522229, '松桃苗族自治县', 522200);
INSERT INTO `web_base_area` VALUES (522230, '万山区', 522200);
INSERT INTO `web_base_area` VALUES (522300, '黔西南布依族苗族自治州', 520000);
INSERT INTO `web_base_area` VALUES (522301, '兴义市', 522300);
INSERT INTO `web_base_area` VALUES (522322, '兴仁县', 522300);
INSERT INTO `web_base_area` VALUES (522323, '普安县', 522300);
INSERT INTO `web_base_area` VALUES (522324, '晴隆县', 522300);
INSERT INTO `web_base_area` VALUES (522325, '贞丰县', 522300);
INSERT INTO `web_base_area` VALUES (522326, '望谟县', 522300);
INSERT INTO `web_base_area` VALUES (522327, '册亨县', 522300);
INSERT INTO `web_base_area` VALUES (522328, '安龙县', 522300);
INSERT INTO `web_base_area` VALUES (522400, '毕节市', 520000);
INSERT INTO `web_base_area` VALUES (522401, '七星关区', 522400);
INSERT INTO `web_base_area` VALUES (522422, '大方县', 522400);
INSERT INTO `web_base_area` VALUES (522423, '黔西县', 522400);
INSERT INTO `web_base_area` VALUES (522424, '金沙县', 522400);
INSERT INTO `web_base_area` VALUES (522425, '织金县', 522400);
INSERT INTO `web_base_area` VALUES (522426, '纳雍县', 522400);
INSERT INTO `web_base_area` VALUES (522427, '威宁彝族回族苗族自治县', 522400);
INSERT INTO `web_base_area` VALUES (522428, '赫章县', 522400);
INSERT INTO `web_base_area` VALUES (522600, '黔东南苗族侗族自治州', 520000);
INSERT INTO `web_base_area` VALUES (522601, '凯里市', 522600);
INSERT INTO `web_base_area` VALUES (522622, '黄平县', 522600);
INSERT INTO `web_base_area` VALUES (522623, '施秉县', 522600);
INSERT INTO `web_base_area` VALUES (522624, '三穗县', 522600);
INSERT INTO `web_base_area` VALUES (522625, '镇远县', 522600);
INSERT INTO `web_base_area` VALUES (522626, '岑巩县', 522600);
INSERT INTO `web_base_area` VALUES (522627, '天柱县', 522600);
INSERT INTO `web_base_area` VALUES (522628, '锦屏县', 522600);
INSERT INTO `web_base_area` VALUES (522629, '剑河县', 522600);
INSERT INTO `web_base_area` VALUES (522630, '台江县', 522600);
INSERT INTO `web_base_area` VALUES (522631, '黎平县', 522600);
INSERT INTO `web_base_area` VALUES (522632, '榕江县', 522600);
INSERT INTO `web_base_area` VALUES (522633, '从江县', 522600);
INSERT INTO `web_base_area` VALUES (522634, '雷山县', 522600);
INSERT INTO `web_base_area` VALUES (522635, '麻江县', 522600);
INSERT INTO `web_base_area` VALUES (522636, '丹寨县', 522600);
INSERT INTO `web_base_area` VALUES (522700, '黔南布依族苗族自治州', 520000);
INSERT INTO `web_base_area` VALUES (522701, '都匀市', 522700);
INSERT INTO `web_base_area` VALUES (522702, '福泉市', 522700);
INSERT INTO `web_base_area` VALUES (522722, '荔波县', 522700);
INSERT INTO `web_base_area` VALUES (522723, '贵定县', 522700);
INSERT INTO `web_base_area` VALUES (522725, '瓮安县', 522700);
INSERT INTO `web_base_area` VALUES (522726, '独山县', 522700);
INSERT INTO `web_base_area` VALUES (522727, '平塘县', 522700);
INSERT INTO `web_base_area` VALUES (522728, '罗甸县', 522700);
INSERT INTO `web_base_area` VALUES (522729, '长顺县', 522700);
INSERT INTO `web_base_area` VALUES (522730, '龙里县', 522700);
INSERT INTO `web_base_area` VALUES (522731, '惠水县', 522700);
INSERT INTO `web_base_area` VALUES (522732, '三都水族自治县', 522700);
INSERT INTO `web_base_area` VALUES (530000, '云南省', 0);
INSERT INTO `web_base_area` VALUES (530100, '昆明市', 530000);
INSERT INTO `web_base_area` VALUES (530101, '市辖区', 530100);
INSERT INTO `web_base_area` VALUES (530102, '五华区', 530101);
INSERT INTO `web_base_area` VALUES (530103, '盘龙区', 530101);
INSERT INTO `web_base_area` VALUES (530111, '官渡区', 530101);
INSERT INTO `web_base_area` VALUES (530112, '西山区', 530101);
INSERT INTO `web_base_area` VALUES (530113, '东川区', 530101);
INSERT INTO `web_base_area` VALUES (530121, '呈贡县', 530100);
INSERT INTO `web_base_area` VALUES (530122, '晋宁县', 530100);
INSERT INTO `web_base_area` VALUES (530124, '富民县', 530100);
INSERT INTO `web_base_area` VALUES (530125, '宜良县', 530100);
INSERT INTO `web_base_area` VALUES (530126, '石林彝族自治县', 530100);
INSERT INTO `web_base_area` VALUES (530127, '嵩明县', 530100);
INSERT INTO `web_base_area` VALUES (530128, '禄劝彝族苗族自治县', 530100);
INSERT INTO `web_base_area` VALUES (530129, '寻甸回族彝族自治县', 530100);
INSERT INTO `web_base_area` VALUES (530181, '安宁市', 530100);
INSERT INTO `web_base_area` VALUES (530300, '曲靖市', 530000);
INSERT INTO `web_base_area` VALUES (530301, '市辖区', 530300);
INSERT INTO `web_base_area` VALUES (530302, '麒麟区', 530301);
INSERT INTO `web_base_area` VALUES (530321, '马龙县', 530300);
INSERT INTO `web_base_area` VALUES (530322, '陆良县', 530300);
INSERT INTO `web_base_area` VALUES (530323, '师宗县', 530300);
INSERT INTO `web_base_area` VALUES (530324, '罗平县', 530300);
INSERT INTO `web_base_area` VALUES (530325, '富源县', 530300);
INSERT INTO `web_base_area` VALUES (530326, '会泽县', 530300);
INSERT INTO `web_base_area` VALUES (530328, '沾益县', 530300);
INSERT INTO `web_base_area` VALUES (530381, '宣威市', 530300);
INSERT INTO `web_base_area` VALUES (530400, '玉溪市', 530000);
INSERT INTO `web_base_area` VALUES (530401, '市辖区', 530400);
INSERT INTO `web_base_area` VALUES (530402, '红塔区', 530401);
INSERT INTO `web_base_area` VALUES (530421, '江川县', 530400);
INSERT INTO `web_base_area` VALUES (530422, '澄江县', 530400);
INSERT INTO `web_base_area` VALUES (530423, '通海县', 530400);
INSERT INTO `web_base_area` VALUES (530424, '华宁县', 530400);
INSERT INTO `web_base_area` VALUES (530425, '易门县', 530400);
INSERT INTO `web_base_area` VALUES (530426, '峨山彝族自治县', 530400);
INSERT INTO `web_base_area` VALUES (530427, '新平彝族傣族自治县', 530400);
INSERT INTO `web_base_area` VALUES (530428, '元江哈尼族彝族傣族自治县', 530400);
INSERT INTO `web_base_area` VALUES (530500, '保山市', 530000);
INSERT INTO `web_base_area` VALUES (530501, '市辖区', 530500);
INSERT INTO `web_base_area` VALUES (530502, '隆阳区', 530500);
INSERT INTO `web_base_area` VALUES (530521, '施甸县', 530500);
INSERT INTO `web_base_area` VALUES (530522, '腾冲县', 530500);
INSERT INTO `web_base_area` VALUES (530523, '龙陵县', 530500);
INSERT INTO `web_base_area` VALUES (530524, '昌宁县', 530500);
INSERT INTO `web_base_area` VALUES (530600, '昭通市', 530000);
INSERT INTO `web_base_area` VALUES (530601, '市辖区', 530600);
INSERT INTO `web_base_area` VALUES (530602, '昭阳区', 530601);
INSERT INTO `web_base_area` VALUES (530621, '鲁甸县', 530600);
INSERT INTO `web_base_area` VALUES (530622, '巧家县', 530600);
INSERT INTO `web_base_area` VALUES (530623, '盐津县', 530600);
INSERT INTO `web_base_area` VALUES (530624, '大关县', 530600);
INSERT INTO `web_base_area` VALUES (530625, '永善县', 530600);
INSERT INTO `web_base_area` VALUES (530626, '绥江县', 530600);
INSERT INTO `web_base_area` VALUES (530627, '镇雄县', 530600);
INSERT INTO `web_base_area` VALUES (530628, '彝良县', 530600);
INSERT INTO `web_base_area` VALUES (530629, '威信县', 530600);
INSERT INTO `web_base_area` VALUES (530630, '水富县', 530600);
INSERT INTO `web_base_area` VALUES (530700, '丽江市', 530000);
INSERT INTO `web_base_area` VALUES (530701, '市辖区', 530700);
INSERT INTO `web_base_area` VALUES (530702, '古城区', 530701);
INSERT INTO `web_base_area` VALUES (530721, '玉龙纳西族自治县', 530700);
INSERT INTO `web_base_area` VALUES (530722, '永胜县', 530700);
INSERT INTO `web_base_area` VALUES (530723, '华坪县', 530700);
INSERT INTO `web_base_area` VALUES (530724, '宁蒗彝族自治县', 530700);
INSERT INTO `web_base_area` VALUES (530800, '普洱市', 530000);
INSERT INTO `web_base_area` VALUES (530801, '市辖区', 530800);
INSERT INTO `web_base_area` VALUES (530802, '翠云区', 530801);
INSERT INTO `web_base_area` VALUES (530821, '宁洱哈尼族彝族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530822, '墨江哈尼族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530823, '景东彝族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530824, '景谷傣族彝族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530825, '镇沅彝族哈尼族拉祜族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530826, '江城哈尼族彝族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530827, '孟连傣族拉祜族佤族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530828, '澜沧拉祜族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530829, '西盟佤族自治县', 530800);
INSERT INTO `web_base_area` VALUES (530900, '临沧市', 530000);
INSERT INTO `web_base_area` VALUES (530901, '市辖区', 530900);
INSERT INTO `web_base_area` VALUES (530902, '临翔区', 530901);
INSERT INTO `web_base_area` VALUES (530921, '凤庆县', 530900);
INSERT INTO `web_base_area` VALUES (530922, '云县', 530900);
INSERT INTO `web_base_area` VALUES (530923, '永德县', 530900);
INSERT INTO `web_base_area` VALUES (530924, '镇康县', 530900);
INSERT INTO `web_base_area` VALUES (530925, '双江拉祜族佤族布朗族傣族自治县', 530900);
INSERT INTO `web_base_area` VALUES (530926, '耿马傣族佤族自治县', 530900);
INSERT INTO `web_base_area` VALUES (530927, '沧源佤族自治县', 530900);
INSERT INTO `web_base_area` VALUES (532300, '楚雄彝族自治州', 530000);
INSERT INTO `web_base_area` VALUES (532301, '楚雄市', 532300);
INSERT INTO `web_base_area` VALUES (532322, '双柏县', 532300);
INSERT INTO `web_base_area` VALUES (532323, '牟定县', 532300);
INSERT INTO `web_base_area` VALUES (532324, '南华县', 532300);
INSERT INTO `web_base_area` VALUES (532325, '姚安县', 532300);
INSERT INTO `web_base_area` VALUES (532326, '大姚县', 532300);
INSERT INTO `web_base_area` VALUES (532327, '永仁县', 532300);
INSERT INTO `web_base_area` VALUES (532328, '元谋县', 532300);
INSERT INTO `web_base_area` VALUES (532329, '武定县', 532300);
INSERT INTO `web_base_area` VALUES (532331, '禄丰县', 532300);
INSERT INTO `web_base_area` VALUES (532500, '红河哈尼族彝族自治州', 530000);
INSERT INTO `web_base_area` VALUES (532501, '个旧市', 532500);
INSERT INTO `web_base_area` VALUES (532502, '开远市', 532500);
INSERT INTO `web_base_area` VALUES (532522, '蒙自市', 532500);
INSERT INTO `web_base_area` VALUES (532523, '屏边苗族自治县', 532500);
INSERT INTO `web_base_area` VALUES (532524, '建水县', 532500);
INSERT INTO `web_base_area` VALUES (532525, '石屏县', 532500);
INSERT INTO `web_base_area` VALUES (532526, '弥勒市', 532500);
INSERT INTO `web_base_area` VALUES (532527, '泸西县', 532500);
INSERT INTO `web_base_area` VALUES (532528, '元阳县', 532500);
INSERT INTO `web_base_area` VALUES (532529, '红河县', 532500);
INSERT INTO `web_base_area` VALUES (532530, '金平苗族瑶族傣族自治县', 532500);
INSERT INTO `web_base_area` VALUES (532531, '绿春县', 532500);
INSERT INTO `web_base_area` VALUES (532532, '河口瑶族自治县', 532500);
INSERT INTO `web_base_area` VALUES (532600, '文山壮族苗族自治州', 530000);
INSERT INTO `web_base_area` VALUES (532621, '文山市', 532600);
INSERT INTO `web_base_area` VALUES (532622, '砚山县', 532600);
INSERT INTO `web_base_area` VALUES (532623, '西畴县', 532600);
INSERT INTO `web_base_area` VALUES (532624, '麻栗坡县', 532600);
INSERT INTO `web_base_area` VALUES (532625, '马关县', 532600);
INSERT INTO `web_base_area` VALUES (532626, '丘北县', 532600);
INSERT INTO `web_base_area` VALUES (532627, '广南县', 532600);
INSERT INTO `web_base_area` VALUES (532628, '富宁县', 532600);
INSERT INTO `web_base_area` VALUES (532800, '西双版纳傣族自治州', 530000);
INSERT INTO `web_base_area` VALUES (532801, '景洪市', 532800);
INSERT INTO `web_base_area` VALUES (532822, '勐海县', 532800);
INSERT INTO `web_base_area` VALUES (532823, '勐腊县', 532800);
INSERT INTO `web_base_area` VALUES (532900, '大理白族自治州', 530000);
INSERT INTO `web_base_area` VALUES (532901, '大理市', 532900);
INSERT INTO `web_base_area` VALUES (532922, '漾濞彝族自治县', 532900);
INSERT INTO `web_base_area` VALUES (532923, '祥云县', 532900);
INSERT INTO `web_base_area` VALUES (532924, '宾川县', 532900);
INSERT INTO `web_base_area` VALUES (532925, '弥渡县', 532900);
INSERT INTO `web_base_area` VALUES (532926, '南涧彝族自治县', 532900);
INSERT INTO `web_base_area` VALUES (532927, '巍山彝族回族自治县', 532900);
INSERT INTO `web_base_area` VALUES (532928, '永平县', 532900);
INSERT INTO `web_base_area` VALUES (532929, '云龙县', 532900);
INSERT INTO `web_base_area` VALUES (532930, '洱源县', 532900);
INSERT INTO `web_base_area` VALUES (532931, '剑川县', 532900);
INSERT INTO `web_base_area` VALUES (532932, '鹤庆县', 532900);
INSERT INTO `web_base_area` VALUES (533100, '德宏傣族景颇族自治州', 530000);
INSERT INTO `web_base_area` VALUES (533102, '瑞丽市', 533100);
INSERT INTO `web_base_area` VALUES (533103, '潞西市', 533100);
INSERT INTO `web_base_area` VALUES (533122, '梁河县', 533100);
INSERT INTO `web_base_area` VALUES (533123, '盈江县', 533100);
INSERT INTO `web_base_area` VALUES (533124, '陇川县', 533100);
INSERT INTO `web_base_area` VALUES (533300, '怒江傈僳族自治州', 530000);
INSERT INTO `web_base_area` VALUES (533321, '泸水县', 533300);
INSERT INTO `web_base_area` VALUES (533323, '福贡县', 533300);
INSERT INTO `web_base_area` VALUES (533324, '贡山独龙族怒族自治县', 533300);
INSERT INTO `web_base_area` VALUES (533325, '兰坪白族普米族自治县', 533300);
INSERT INTO `web_base_area` VALUES (533400, '迪庆藏族自治州', 530000);
INSERT INTO `web_base_area` VALUES (533421, '香格里拉县', 533400);
INSERT INTO `web_base_area` VALUES (533422, '德钦县', 533400);
INSERT INTO `web_base_area` VALUES (533423, '维西傈僳族自治县', 533400);
INSERT INTO `web_base_area` VALUES (540000, '西藏自治区', 0);
INSERT INTO `web_base_area` VALUES (540100, '拉萨市', 540000);
INSERT INTO `web_base_area` VALUES (540101, '市辖区', 540100);
INSERT INTO `web_base_area` VALUES (540102, '城关区', 540101);
INSERT INTO `web_base_area` VALUES (540121, '林周县', 540100);
INSERT INTO `web_base_area` VALUES (540122, '当雄县', 540100);
INSERT INTO `web_base_area` VALUES (540123, '尼木县', 540100);
INSERT INTO `web_base_area` VALUES (540124, '曲水县', 540100);
INSERT INTO `web_base_area` VALUES (540125, '堆龙德庆县', 540100);
INSERT INTO `web_base_area` VALUES (540126, '达孜县', 540100);
INSERT INTO `web_base_area` VALUES (540127, '墨竹工卡县', 540100);
INSERT INTO `web_base_area` VALUES (542100, '昌都地区', 540000);
INSERT INTO `web_base_area` VALUES (542121, '昌都县', 542100);
INSERT INTO `web_base_area` VALUES (542122, '江达县', 542100);
INSERT INTO `web_base_area` VALUES (542123, '贡觉县', 542100);
INSERT INTO `web_base_area` VALUES (542124, '类乌齐县', 542100);
INSERT INTO `web_base_area` VALUES (542125, '丁青县', 542100);
INSERT INTO `web_base_area` VALUES (542126, '察雅县', 542100);
INSERT INTO `web_base_area` VALUES (542127, '八宿县', 542100);
INSERT INTO `web_base_area` VALUES (542128, '左贡县', 542100);
INSERT INTO `web_base_area` VALUES (542129, '芒康县', 542100);
INSERT INTO `web_base_area` VALUES (542132, '洛隆县', 542100);
INSERT INTO `web_base_area` VALUES (542133, '边坝县', 542100);
INSERT INTO `web_base_area` VALUES (542200, '山南地区', 540000);
INSERT INTO `web_base_area` VALUES (542221, '乃东县', 542200);
INSERT INTO `web_base_area` VALUES (542222, '扎囊县', 542200);
INSERT INTO `web_base_area` VALUES (542223, '贡嘎县', 542200);
INSERT INTO `web_base_area` VALUES (542224, '桑日县', 542200);
INSERT INTO `web_base_area` VALUES (542225, '琼结县', 542200);
INSERT INTO `web_base_area` VALUES (542226, '曲松县', 542200);
INSERT INTO `web_base_area` VALUES (542227, '措美县', 542200);
INSERT INTO `web_base_area` VALUES (542228, '洛扎县', 542200);
INSERT INTO `web_base_area` VALUES (542229, '加查县', 542200);
INSERT INTO `web_base_area` VALUES (542231, '隆子县', 542200);
INSERT INTO `web_base_area` VALUES (542232, '错那县', 542200);
INSERT INTO `web_base_area` VALUES (542233, '浪卡子县', 542200);
INSERT INTO `web_base_area` VALUES (542300, '日喀则地区', 540000);
INSERT INTO `web_base_area` VALUES (542301, '日喀则市', 542300);
INSERT INTO `web_base_area` VALUES (542322, '南木林县', 542300);
INSERT INTO `web_base_area` VALUES (542323, '江孜县', 542300);
INSERT INTO `web_base_area` VALUES (542324, '定日县', 542300);
INSERT INTO `web_base_area` VALUES (542325, '萨迦县', 542300);
INSERT INTO `web_base_area` VALUES (542326, '拉孜县', 542300);
INSERT INTO `web_base_area` VALUES (542327, '昂仁县', 542300);
INSERT INTO `web_base_area` VALUES (542328, '谢通门县', 542300);
INSERT INTO `web_base_area` VALUES (542329, '白朗县', 542300);
INSERT INTO `web_base_area` VALUES (542330, '仁布县', 542300);
INSERT INTO `web_base_area` VALUES (542331, '康马县', 542300);
INSERT INTO `web_base_area` VALUES (542332, '定结县', 542300);
INSERT INTO `web_base_area` VALUES (542333, '仲巴县', 542300);
INSERT INTO `web_base_area` VALUES (542334, '亚东县', 542300);
INSERT INTO `web_base_area` VALUES (542335, '吉隆县', 542300);
INSERT INTO `web_base_area` VALUES (542336, '聂拉木县', 542300);
INSERT INTO `web_base_area` VALUES (542337, '萨嘎县', 542300);
INSERT INTO `web_base_area` VALUES (542338, '岗巴县', 542300);
INSERT INTO `web_base_area` VALUES (542400, '那曲地区', 540000);
INSERT INTO `web_base_area` VALUES (542421, '那曲县', 542400);
INSERT INTO `web_base_area` VALUES (542422, '嘉黎县', 542400);
INSERT INTO `web_base_area` VALUES (542423, '比如县', 542400);
INSERT INTO `web_base_area` VALUES (542424, '聂荣县', 542400);
INSERT INTO `web_base_area` VALUES (542425, '安多县', 542400);
INSERT INTO `web_base_area` VALUES (542426, '申扎县', 542400);
INSERT INTO `web_base_area` VALUES (542427, '索县', 542400);
INSERT INTO `web_base_area` VALUES (542428, '班戈县', 542400);
INSERT INTO `web_base_area` VALUES (542429, '巴青县', 542400);
INSERT INTO `web_base_area` VALUES (542430, '尼玛县', 542400);
INSERT INTO `web_base_area` VALUES (542500, '阿里地区', 540000);
INSERT INTO `web_base_area` VALUES (542521, '普兰县', 542500);
INSERT INTO `web_base_area` VALUES (542522, '札达县', 542500);
INSERT INTO `web_base_area` VALUES (542523, '噶尔县', 542500);
INSERT INTO `web_base_area` VALUES (542524, '日土县', 542500);
INSERT INTO `web_base_area` VALUES (542525, '革吉县', 542500);
INSERT INTO `web_base_area` VALUES (542526, '改则县', 542500);
INSERT INTO `web_base_area` VALUES (542527, '措勤县', 542500);
INSERT INTO `web_base_area` VALUES (542600, '林芝地区', 540000);
INSERT INTO `web_base_area` VALUES (542621, '林芝县', 542600);
INSERT INTO `web_base_area` VALUES (542622, '工布江达县', 542600);
INSERT INTO `web_base_area` VALUES (542623, '米林县', 542600);
INSERT INTO `web_base_area` VALUES (542624, '墨脱县', 542600);
INSERT INTO `web_base_area` VALUES (542625, '波密县', 542600);
INSERT INTO `web_base_area` VALUES (542626, '察隅县', 542600);
INSERT INTO `web_base_area` VALUES (542627, '朗县', 542600);
INSERT INTO `web_base_area` VALUES (610000, '陕西省', 0);
INSERT INTO `web_base_area` VALUES (610100, '西安市', 610000);
INSERT INTO `web_base_area` VALUES (610101, '长安区', 610100);
INSERT INTO `web_base_area` VALUES (610102, '新城区', 610100);
INSERT INTO `web_base_area` VALUES (610103, '碑林区', 610100);
INSERT INTO `web_base_area` VALUES (610104, '莲湖区', 610100);
INSERT INTO `web_base_area` VALUES (610111, '灞桥区', 610100);
INSERT INTO `web_base_area` VALUES (610112, '未央区', 610100);
INSERT INTO `web_base_area` VALUES (610113, '雁塔区', 610100);
INSERT INTO `web_base_area` VALUES (610114, '阎良区', 610100);
INSERT INTO `web_base_area` VALUES (610115, '临潼区', 610100);
INSERT INTO `web_base_area` VALUES (610122, '蓝田县', 610100);
INSERT INTO `web_base_area` VALUES (610124, '周至县', 610100);
INSERT INTO `web_base_area` VALUES (610125, '户县', 610100);
INSERT INTO `web_base_area` VALUES (610126, '高陵县', 610100);
INSERT INTO `web_base_area` VALUES (610200, '铜川市', 610000);
INSERT INTO `web_base_area` VALUES (610201, '市辖区', 610200);
INSERT INTO `web_base_area` VALUES (610202, '王益区', 610201);
INSERT INTO `web_base_area` VALUES (610203, '印台区', 610201);
INSERT INTO `web_base_area` VALUES (610204, '耀州区', 610201);
INSERT INTO `web_base_area` VALUES (610222, '宜君县', 610200);
INSERT INTO `web_base_area` VALUES (610300, '宝鸡市', 610000);
INSERT INTO `web_base_area` VALUES (610301, '市辖区', 610300);
INSERT INTO `web_base_area` VALUES (610302, '渭滨区', 610301);
INSERT INTO `web_base_area` VALUES (610303, '金台区', 610301);
INSERT INTO `web_base_area` VALUES (610304, '陈仓区', 610301);
INSERT INTO `web_base_area` VALUES (610322, '凤翔县', 610300);
INSERT INTO `web_base_area` VALUES (610323, '岐山县', 610300);
INSERT INTO `web_base_area` VALUES (610324, '扶风县', 610300);
INSERT INTO `web_base_area` VALUES (610326, '眉县', 610300);
INSERT INTO `web_base_area` VALUES (610327, '陇县', 610300);
INSERT INTO `web_base_area` VALUES (610328, '千阳县', 610300);
INSERT INTO `web_base_area` VALUES (610329, '麟游县', 610300);
INSERT INTO `web_base_area` VALUES (610330, '凤县', 610300);
INSERT INTO `web_base_area` VALUES (610331, '太白县', 610300);
INSERT INTO `web_base_area` VALUES (610400, '咸阳市', 610000);
INSERT INTO `web_base_area` VALUES (610401, '市辖区', 610400);
INSERT INTO `web_base_area` VALUES (610402, '秦都区', 610401);
INSERT INTO `web_base_area` VALUES (610404, '渭城区', 610401);
INSERT INTO `web_base_area` VALUES (610422, '三原县', 610400);
INSERT INTO `web_base_area` VALUES (610423, '泾阳县', 610400);
INSERT INTO `web_base_area` VALUES (610424, '乾县', 610400);
INSERT INTO `web_base_area` VALUES (610425, '礼泉县', 610400);
INSERT INTO `web_base_area` VALUES (610426, '永寿县', 610400);
INSERT INTO `web_base_area` VALUES (610427, '彬县', 610400);
INSERT INTO `web_base_area` VALUES (610428, '长武县', 610400);
INSERT INTO `web_base_area` VALUES (610429, '旬邑县', 610400);
INSERT INTO `web_base_area` VALUES (610430, '淳化县', 610400);
INSERT INTO `web_base_area` VALUES (610431, '武功县', 610400);
INSERT INTO `web_base_area` VALUES (610481, '兴平市', 610400);
INSERT INTO `web_base_area` VALUES (610500, '渭南市', 610000);
INSERT INTO `web_base_area` VALUES (610501, '市辖区', 610500);
INSERT INTO `web_base_area` VALUES (610502, '临渭区', 610501);
INSERT INTO `web_base_area` VALUES (610521, '华县', 610500);
INSERT INTO `web_base_area` VALUES (610522, '潼关县', 610500);
INSERT INTO `web_base_area` VALUES (610523, '大荔县', 610500);
INSERT INTO `web_base_area` VALUES (610524, '合阳县', 610500);
INSERT INTO `web_base_area` VALUES (610525, '澄城县', 610500);
INSERT INTO `web_base_area` VALUES (610526, '蒲城县', 610500);
INSERT INTO `web_base_area` VALUES (610527, '白水县', 610500);
INSERT INTO `web_base_area` VALUES (610528, '富平县', 610500);
INSERT INTO `web_base_area` VALUES (610581, '韩城市', 610500);
INSERT INTO `web_base_area` VALUES (610582, '华阴市', 610500);
INSERT INTO `web_base_area` VALUES (610600, '延安市', 610000);
INSERT INTO `web_base_area` VALUES (610601, '市辖区', 610600);
INSERT INTO `web_base_area` VALUES (610602, '宝塔区', 610601);
INSERT INTO `web_base_area` VALUES (610621, '延长县', 610600);
INSERT INTO `web_base_area` VALUES (610622, '延川县', 610600);
INSERT INTO `web_base_area` VALUES (610623, '子长县', 610600);
INSERT INTO `web_base_area` VALUES (610624, '安塞县', 610600);
INSERT INTO `web_base_area` VALUES (610625, '志丹县', 610600);
INSERT INTO `web_base_area` VALUES (610626, '吴起县', 610600);
INSERT INTO `web_base_area` VALUES (610627, '甘泉县', 610600);
INSERT INTO `web_base_area` VALUES (610628, '富县', 610600);
INSERT INTO `web_base_area` VALUES (610629, '洛川县', 610600);
INSERT INTO `web_base_area` VALUES (610630, '宜川县', 610600);
INSERT INTO `web_base_area` VALUES (610631, '黄龙县', 610600);
INSERT INTO `web_base_area` VALUES (610632, '黄陵县', 610600);
INSERT INTO `web_base_area` VALUES (610700, '汉中市', 610000);
INSERT INTO `web_base_area` VALUES (610701, '市辖区', 610700);
INSERT INTO `web_base_area` VALUES (610702, '汉台区', 610701);
INSERT INTO `web_base_area` VALUES (610721, '南郑县', 610700);
INSERT INTO `web_base_area` VALUES (610722, '城固县', 610700);
INSERT INTO `web_base_area` VALUES (610723, '洋县', 610700);
INSERT INTO `web_base_area` VALUES (610724, '西乡县', 610700);
INSERT INTO `web_base_area` VALUES (610725, '勉县', 610700);
INSERT INTO `web_base_area` VALUES (610726, '宁强县', 610700);
INSERT INTO `web_base_area` VALUES (610727, '略阳县', 610700);
INSERT INTO `web_base_area` VALUES (610728, '镇巴县', 610700);
INSERT INTO `web_base_area` VALUES (610729, '留坝县', 610700);
INSERT INTO `web_base_area` VALUES (610730, '佛坪县', 610700);
INSERT INTO `web_base_area` VALUES (610800, '榆林市', 610000);
INSERT INTO `web_base_area` VALUES (610801, '市辖区', 610800);
INSERT INTO `web_base_area` VALUES (610802, '榆阳区', 610800);
INSERT INTO `web_base_area` VALUES (610821, '神木县', 610800);
INSERT INTO `web_base_area` VALUES (610822, '府谷县', 610800);
INSERT INTO `web_base_area` VALUES (610823, '横山县', 610800);
INSERT INTO `web_base_area` VALUES (610824, '靖边县', 610800);
INSERT INTO `web_base_area` VALUES (610825, '定边县', 610800);
INSERT INTO `web_base_area` VALUES (610826, '绥德县', 610800);
INSERT INTO `web_base_area` VALUES (610827, '米脂县', 610800);
INSERT INTO `web_base_area` VALUES (610828, '佳县', 610800);
INSERT INTO `web_base_area` VALUES (610829, '吴堡县', 610800);
INSERT INTO `web_base_area` VALUES (610830, '清涧县', 610800);
INSERT INTO `web_base_area` VALUES (610831, '子洲县', 610800);
INSERT INTO `web_base_area` VALUES (610900, '安康市', 610000);
INSERT INTO `web_base_area` VALUES (610901, '市辖区', 610900);
INSERT INTO `web_base_area` VALUES (610902, '汉滨区', 610901);
INSERT INTO `web_base_area` VALUES (610921, '汉阴县', 610900);
INSERT INTO `web_base_area` VALUES (610922, '石泉县', 610900);
INSERT INTO `web_base_area` VALUES (610923, '宁陕县', 610900);
INSERT INTO `web_base_area` VALUES (610924, '紫阳县', 610900);
INSERT INTO `web_base_area` VALUES (610925, '岚皋县', 610900);
INSERT INTO `web_base_area` VALUES (610926, '平利县', 610900);
INSERT INTO `web_base_area` VALUES (610927, '镇坪县', 610900);
INSERT INTO `web_base_area` VALUES (610928, '旬阳县', 610900);
INSERT INTO `web_base_area` VALUES (610929, '白河县', 610900);
INSERT INTO `web_base_area` VALUES (611000, '商洛市', 610000);
INSERT INTO `web_base_area` VALUES (611001, '市辖区', 611000);
INSERT INTO `web_base_area` VALUES (611002, '商州区', 611001);
INSERT INTO `web_base_area` VALUES (611021, '洛南县', 611000);
INSERT INTO `web_base_area` VALUES (611022, '丹凤县', 611000);
INSERT INTO `web_base_area` VALUES (611023, '商南县', 611000);
INSERT INTO `web_base_area` VALUES (611024, '山阳县', 611000);
INSERT INTO `web_base_area` VALUES (611025, '镇安县', 611000);
INSERT INTO `web_base_area` VALUES (611026, '柞水县', 611000);
INSERT INTO `web_base_area` VALUES (611100, '杨凌示范区', 610000);
INSERT INTO `web_base_area` VALUES (611103, '杨凌区', 611100);
INSERT INTO `web_base_area` VALUES (620000, '甘肃省', 0);
INSERT INTO `web_base_area` VALUES (620100, '兰州市', 620000);
INSERT INTO `web_base_area` VALUES (620101, '市辖区', 620100);
INSERT INTO `web_base_area` VALUES (620102, '城关区', 620101);
INSERT INTO `web_base_area` VALUES (620103, '七里河区', 620101);
INSERT INTO `web_base_area` VALUES (620104, '西固区', 620101);
INSERT INTO `web_base_area` VALUES (620105, '安宁区', 620101);
INSERT INTO `web_base_area` VALUES (620111, '红古区', 620101);
INSERT INTO `web_base_area` VALUES (620121, '永登县', 620100);
INSERT INTO `web_base_area` VALUES (620122, '皋兰县', 620100);
INSERT INTO `web_base_area` VALUES (620123, '榆中县', 620100);
INSERT INTO `web_base_area` VALUES (620200, '嘉峪关市', 620000);
INSERT INTO `web_base_area` VALUES (620201, '市辖区', 620200);
INSERT INTO `web_base_area` VALUES (620300, '金昌市', 620000);
INSERT INTO `web_base_area` VALUES (620301, '金川区', 620300);
INSERT INTO `web_base_area` VALUES (620321, '永昌县', 620300);
INSERT INTO `web_base_area` VALUES (620400, '白银市', 620000);
INSERT INTO `web_base_area` VALUES (620401, '市辖区', 620400);
INSERT INTO `web_base_area` VALUES (620402, '白银区', 620401);
INSERT INTO `web_base_area` VALUES (620403, '平川区', 620401);
INSERT INTO `web_base_area` VALUES (620421, '靖远县', 620400);
INSERT INTO `web_base_area` VALUES (620422, '会宁县', 620400);
INSERT INTO `web_base_area` VALUES (620423, '景泰县', 620400);
INSERT INTO `web_base_area` VALUES (620500, '天水市', 620000);
INSERT INTO `web_base_area` VALUES (620501, '麦积区', 620500);
INSERT INTO `web_base_area` VALUES (620502, '秦州区', 620500);
INSERT INTO `web_base_area` VALUES (620521, '清水县', 620500);
INSERT INTO `web_base_area` VALUES (620522, '秦安县', 620500);
INSERT INTO `web_base_area` VALUES (620523, '甘谷县', 620500);
INSERT INTO `web_base_area` VALUES (620524, '武山县', 620500);
INSERT INTO `web_base_area` VALUES (620525, '张家川回族自治县', 620500);
INSERT INTO `web_base_area` VALUES (620600, '武威市', 620000);
INSERT INTO `web_base_area` VALUES (620601, '市辖区', 620600);
INSERT INTO `web_base_area` VALUES (620602, '凉州区', 620601);
INSERT INTO `web_base_area` VALUES (620621, '民勤县', 620600);
INSERT INTO `web_base_area` VALUES (620622, '古浪县', 620600);
INSERT INTO `web_base_area` VALUES (620623, '天祝藏族自治县', 620600);
INSERT INTO `web_base_area` VALUES (620700, '张掖市', 620000);
INSERT INTO `web_base_area` VALUES (620701, '市辖区', 620700);
INSERT INTO `web_base_area` VALUES (620702, '甘州区', 620701);
INSERT INTO `web_base_area` VALUES (620721, '肃南裕固族自治县', 620700);
INSERT INTO `web_base_area` VALUES (620722, '民乐县', 620700);
INSERT INTO `web_base_area` VALUES (620723, '临泽县', 620700);
INSERT INTO `web_base_area` VALUES (620724, '高台县', 620700);
INSERT INTO `web_base_area` VALUES (620725, '山丹县', 620700);
INSERT INTO `web_base_area` VALUES (620800, '平凉市', 620000);
INSERT INTO `web_base_area` VALUES (620801, '市辖区', 620800);
INSERT INTO `web_base_area` VALUES (620802, '崆峒区', 620801);
INSERT INTO `web_base_area` VALUES (620821, '泾川县', 620800);
INSERT INTO `web_base_area` VALUES (620822, '灵台县', 620800);
INSERT INTO `web_base_area` VALUES (620823, '崇信县', 620800);
INSERT INTO `web_base_area` VALUES (620824, '华亭县', 620800);
INSERT INTO `web_base_area` VALUES (620825, '庄浪县', 620800);
INSERT INTO `web_base_area` VALUES (620826, '静宁县', 620800);
INSERT INTO `web_base_area` VALUES (620900, '酒泉市', 620000);
INSERT INTO `web_base_area` VALUES (620901, '市辖区', 620900);
INSERT INTO `web_base_area` VALUES (620902, '肃州区', 620901);
INSERT INTO `web_base_area` VALUES (620921, '金塔县', 620900);
INSERT INTO `web_base_area` VALUES (620922, '瓜洲县', 620900);
INSERT INTO `web_base_area` VALUES (620923, '肃北蒙古族自治县', 620900);
INSERT INTO `web_base_area` VALUES (620924, '阿克塞哈萨克族自治县', 620900);
INSERT INTO `web_base_area` VALUES (620981, '玉门市', 620900);
INSERT INTO `web_base_area` VALUES (620982, '敦煌市', 620900);
INSERT INTO `web_base_area` VALUES (621000, '庆阳市', 620000);
INSERT INTO `web_base_area` VALUES (621001, '市辖区', 621000);
INSERT INTO `web_base_area` VALUES (621002, '西峰区', 621001);
INSERT INTO `web_base_area` VALUES (621021, '庆城县', 621000);
INSERT INTO `web_base_area` VALUES (621022, '环县', 621000);
INSERT INTO `web_base_area` VALUES (621023, '华池县', 621000);
INSERT INTO `web_base_area` VALUES (621024, '合水县', 621000);
INSERT INTO `web_base_area` VALUES (621025, '正宁县', 621000);
INSERT INTO `web_base_area` VALUES (621026, '宁县', 621000);
INSERT INTO `web_base_area` VALUES (621027, '镇原县', 621000);
INSERT INTO `web_base_area` VALUES (621100, '定西市', 620000);
INSERT INTO `web_base_area` VALUES (621101, '市辖区', 621100);
INSERT INTO `web_base_area` VALUES (621102, '安定区', 621101);
INSERT INTO `web_base_area` VALUES (621121, '通渭县', 621100);
INSERT INTO `web_base_area` VALUES (621122, '陇西县', 621100);
INSERT INTO `web_base_area` VALUES (621123, '渭源县', 621100);
INSERT INTO `web_base_area` VALUES (621124, '临洮县', 621100);
INSERT INTO `web_base_area` VALUES (621125, '漳县', 621100);
INSERT INTO `web_base_area` VALUES (621126, '岷县', 621100);
INSERT INTO `web_base_area` VALUES (621200, '陇南市', 620000);
INSERT INTO `web_base_area` VALUES (621201, '武都区', 621200);
INSERT INTO `web_base_area` VALUES (621221, '成县', 621200);
INSERT INTO `web_base_area` VALUES (621222, '文县', 621200);
INSERT INTO `web_base_area` VALUES (621223, '宕昌县', 621200);
INSERT INTO `web_base_area` VALUES (621224, '康县', 621200);
INSERT INTO `web_base_area` VALUES (621225, '西和县', 621200);
INSERT INTO `web_base_area` VALUES (621226, '礼县', 621200);
INSERT INTO `web_base_area` VALUES (621227, '徽县', 621200);
INSERT INTO `web_base_area` VALUES (621228, '两当县', 621200);
INSERT INTO `web_base_area` VALUES (622900, '临夏回族自治州', 620000);
INSERT INTO `web_base_area` VALUES (622901, '临夏市', 622900);
INSERT INTO `web_base_area` VALUES (622921, '临夏县', 622900);
INSERT INTO `web_base_area` VALUES (622922, '康乐县', 622900);
INSERT INTO `web_base_area` VALUES (622923, '永靖县', 622900);
INSERT INTO `web_base_area` VALUES (622924, '广河县', 622900);
INSERT INTO `web_base_area` VALUES (622925, '和政县', 622900);
INSERT INTO `web_base_area` VALUES (622926, '东乡族自治县', 622900);
INSERT INTO `web_base_area` VALUES (622927, '积石山保安族东乡族撒拉族自治县', 622900);
INSERT INTO `web_base_area` VALUES (623000, '甘南藏族自治州', 620000);
INSERT INTO `web_base_area` VALUES (623001, '合作市', 623000);
INSERT INTO `web_base_area` VALUES (623021, '临潭县', 623000);
INSERT INTO `web_base_area` VALUES (623022, '卓尼县', 623000);
INSERT INTO `web_base_area` VALUES (623023, '舟曲县', 623000);
INSERT INTO `web_base_area` VALUES (623024, '迭部县', 623000);
INSERT INTO `web_base_area` VALUES (623025, '玛曲县', 623000);
INSERT INTO `web_base_area` VALUES (623026, '碌曲县', 623000);
INSERT INTO `web_base_area` VALUES (623027, '夏河县', 623000);
INSERT INTO `web_base_area` VALUES (630000, '青海省', 0);
INSERT INTO `web_base_area` VALUES (630100, '西宁市', 630000);
INSERT INTO `web_base_area` VALUES (630101, '市辖区', 630100);
INSERT INTO `web_base_area` VALUES (630102, '城东区', 630101);
INSERT INTO `web_base_area` VALUES (630103, '城中区', 630101);
INSERT INTO `web_base_area` VALUES (630104, '城西区', 630101);
INSERT INTO `web_base_area` VALUES (630105, '城北区', 630101);
INSERT INTO `web_base_area` VALUES (630121, '大通回族土族自治县', 630100);
INSERT INTO `web_base_area` VALUES (630122, '湟中县', 630100);
INSERT INTO `web_base_area` VALUES (630123, '湟源县', 630100);
INSERT INTO `web_base_area` VALUES (632100, '海东市', 630000);
INSERT INTO `web_base_area` VALUES (632121, '平安县', 632100);
INSERT INTO `web_base_area` VALUES (632122, '民和回族土族自治县', 632100);
INSERT INTO `web_base_area` VALUES (632123, '乐都区', 632100);
INSERT INTO `web_base_area` VALUES (632126, '互助土族自治县', 632100);
INSERT INTO `web_base_area` VALUES (632127, '化隆回族自治县', 632100);
INSERT INTO `web_base_area` VALUES (632128, '循化撒拉族自治县', 632100);
INSERT INTO `web_base_area` VALUES (632200, '海北藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632221, '门源回族自治县', 632200);
INSERT INTO `web_base_area` VALUES (632222, '祁连县', 632200);
INSERT INTO `web_base_area` VALUES (632223, '海晏县', 632200);
INSERT INTO `web_base_area` VALUES (632224, '刚察县', 632200);
INSERT INTO `web_base_area` VALUES (632300, '黄南藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632321, '同仁县', 632300);
INSERT INTO `web_base_area` VALUES (632322, '尖扎县', 632300);
INSERT INTO `web_base_area` VALUES (632323, '泽库县', 632300);
INSERT INTO `web_base_area` VALUES (632324, '河南蒙古族自治县', 632300);
INSERT INTO `web_base_area` VALUES (632500, '海南藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632521, '共和县', 632500);
INSERT INTO `web_base_area` VALUES (632522, '同德县', 632500);
INSERT INTO `web_base_area` VALUES (632523, '贵德县', 632500);
INSERT INTO `web_base_area` VALUES (632524, '兴海县', 632500);
INSERT INTO `web_base_area` VALUES (632525, '贵南县', 632500);
INSERT INTO `web_base_area` VALUES (632600, '果洛藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632621, '玛沁县', 632600);
INSERT INTO `web_base_area` VALUES (632622, '班玛县', 632600);
INSERT INTO `web_base_area` VALUES (632623, '甘德县', 632600);
INSERT INTO `web_base_area` VALUES (632624, '达日县', 632600);
INSERT INTO `web_base_area` VALUES (632625, '久治县', 632600);
INSERT INTO `web_base_area` VALUES (632626, '玛多县', 632600);
INSERT INTO `web_base_area` VALUES (632700, '玉树藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632721, '玉树县', 632700);
INSERT INTO `web_base_area` VALUES (632722, '杂多县', 632700);
INSERT INTO `web_base_area` VALUES (632723, '称多县', 632700);
INSERT INTO `web_base_area` VALUES (632724, '治多县', 632700);
INSERT INTO `web_base_area` VALUES (632725, '囊谦县', 632700);
INSERT INTO `web_base_area` VALUES (632726, '曲麻莱县', 632700);
INSERT INTO `web_base_area` VALUES (632800, '海西蒙古族藏族自治州', 630000);
INSERT INTO `web_base_area` VALUES (632801, '格尔木市', 632800);
INSERT INTO `web_base_area` VALUES (632802, '德令哈市', 632800);
INSERT INTO `web_base_area` VALUES (632821, '乌兰县', 632800);
INSERT INTO `web_base_area` VALUES (632822, '都兰县', 632800);
INSERT INTO `web_base_area` VALUES (632823, '天峻县', 632800);
INSERT INTO `web_base_area` VALUES (640000, '宁夏回族自治区', 0);
INSERT INTO `web_base_area` VALUES (640100, '银川市', 640000);
INSERT INTO `web_base_area` VALUES (640104, '兴庆区', 640100);
INSERT INTO `web_base_area` VALUES (640105, '西夏区', 640100);
INSERT INTO `web_base_area` VALUES (640106, '金凤区', 640100);
INSERT INTO `web_base_area` VALUES (640121, '永宁县', 640100);
INSERT INTO `web_base_area` VALUES (640122, '贺兰县', 640100);
INSERT INTO `web_base_area` VALUES (640181, '灵武市', 640100);
INSERT INTO `web_base_area` VALUES (640200, '石嘴山市', 640000);
INSERT INTO `web_base_area` VALUES (640202, '大武口区', 640200);
INSERT INTO `web_base_area` VALUES (640205, '惠农县', 640200);
INSERT INTO `web_base_area` VALUES (640221, '平罗县', 640200);
INSERT INTO `web_base_area` VALUES (640300, '吴忠市', 640000);
INSERT INTO `web_base_area` VALUES (640301, '红寺堡区', 640300);
INSERT INTO `web_base_area` VALUES (640302, '利通区', 640300);
INSERT INTO `web_base_area` VALUES (640323, '盐池县', 640300);
INSERT INTO `web_base_area` VALUES (640324, '同心县', 640300);
INSERT INTO `web_base_area` VALUES (640381, '青铜峡市', 640300);
INSERT INTO `web_base_area` VALUES (640400, '固原市', 640000);
INSERT INTO `web_base_area` VALUES (640401, '市辖区', 640400);
INSERT INTO `web_base_area` VALUES (640402, '原州区', 640400);
INSERT INTO `web_base_area` VALUES (640422, '西吉县', 640400);
INSERT INTO `web_base_area` VALUES (640423, '隆德县', 640400);
INSERT INTO `web_base_area` VALUES (640424, '泾源县', 640400);
INSERT INTO `web_base_area` VALUES (640425, '彭阳县', 640400);
INSERT INTO `web_base_area` VALUES (640500, '中卫市', 640000);
INSERT INTO `web_base_area` VALUES (640501, '市辖区', 640500);
INSERT INTO `web_base_area` VALUES (640502, '沙坡头区', 640500);
INSERT INTO `web_base_area` VALUES (640521, '中宁县', 640500);
INSERT INTO `web_base_area` VALUES (640522, '海原县', 640500);
INSERT INTO `web_base_area` VALUES (650000, '新疆维吾尔自治区', 0);
INSERT INTO `web_base_area` VALUES (650100, '乌鲁木齐市', 650000);
INSERT INTO `web_base_area` VALUES (650101, '市辖区', 650100);
INSERT INTO `web_base_area` VALUES (650102, '天山区', 650101);
INSERT INTO `web_base_area` VALUES (650103, '沙依巴克区', 650101);
INSERT INTO `web_base_area` VALUES (650104, '新市区', 650101);
INSERT INTO `web_base_area` VALUES (650105, '水磨沟区', 650101);
INSERT INTO `web_base_area` VALUES (650106, '头屯河区', 650101);
INSERT INTO `web_base_area` VALUES (650107, '达坂城区', 650101);
INSERT INTO `web_base_area` VALUES (650108, '东山区', 650101);
INSERT INTO `web_base_area` VALUES (650121, '乌鲁木齐县', 650100);
INSERT INTO `web_base_area` VALUES (650200, '克拉玛依市', 650000);
INSERT INTO `web_base_area` VALUES (650201, '市辖区', 650200);
INSERT INTO `web_base_area` VALUES (650202, '独山子区', 650201);
INSERT INTO `web_base_area` VALUES (650203, '克拉玛依区', 650201);
INSERT INTO `web_base_area` VALUES (650204, '白碱滩区', 650201);
INSERT INTO `web_base_area` VALUES (650205, '乌尔禾区', 650201);
INSERT INTO `web_base_area` VALUES (652100, '吐鲁番地区', 650000);
INSERT INTO `web_base_area` VALUES (652101, '吐鲁番市', 652100);
INSERT INTO `web_base_area` VALUES (652122, '鄯善县', 652100);
INSERT INTO `web_base_area` VALUES (652123, '托克逊县', 652100);
INSERT INTO `web_base_area` VALUES (652200, '哈密地区', 650000);
INSERT INTO `web_base_area` VALUES (652201, '哈密市', 652200);
INSERT INTO `web_base_area` VALUES (652222, '巴里坤哈萨克自治县', 652200);
INSERT INTO `web_base_area` VALUES (652223, '伊吾县', 652200);
INSERT INTO `web_base_area` VALUES (652300, '昌吉回族自治州', 650000);
INSERT INTO `web_base_area` VALUES (652301, '昌吉市', 652300);
INSERT INTO `web_base_area` VALUES (652302, '阜康市', 652300);
INSERT INTO `web_base_area` VALUES (652303, '米泉市', 652300);
INSERT INTO `web_base_area` VALUES (652323, '呼图壁县', 652300);
INSERT INTO `web_base_area` VALUES (652324, '玛纳斯县', 652300);
INSERT INTO `web_base_area` VALUES (652325, '奇台县', 652300);
INSERT INTO `web_base_area` VALUES (652327, '吉木萨尔县', 652300);
INSERT INTO `web_base_area` VALUES (652328, '木垒哈萨克自治县', 652300);
INSERT INTO `web_base_area` VALUES (652700, '博尔塔拉蒙古自治州', 650000);
INSERT INTO `web_base_area` VALUES (652701, '博乐市', 652700);
INSERT INTO `web_base_area` VALUES (652722, '精河县', 652700);
INSERT INTO `web_base_area` VALUES (652723, '温泉县', 652700);
INSERT INTO `web_base_area` VALUES (652800, '巴音郭楞蒙古自治州', 650000);
INSERT INTO `web_base_area` VALUES (652801, '库尔勒市', 652800);
INSERT INTO `web_base_area` VALUES (652822, '轮台县', 652800);
INSERT INTO `web_base_area` VALUES (652823, '尉犁县', 652800);
INSERT INTO `web_base_area` VALUES (652824, '若羌县', 652800);
INSERT INTO `web_base_area` VALUES (652825, '且末县', 652800);
INSERT INTO `web_base_area` VALUES (652826, '焉耆回族自治县', 652800);
INSERT INTO `web_base_area` VALUES (652827, '和静县', 652800);
INSERT INTO `web_base_area` VALUES (652828, '和硕县', 652800);
INSERT INTO `web_base_area` VALUES (652829, '博湖县', 652800);
INSERT INTO `web_base_area` VALUES (652900, '阿克苏地区', 650000);
INSERT INTO `web_base_area` VALUES (652901, '阿克苏市', 652900);
INSERT INTO `web_base_area` VALUES (652922, '温宿县', 652900);
INSERT INTO `web_base_area` VALUES (652923, '库车县', 652900);
INSERT INTO `web_base_area` VALUES (652924, '沙雅县', 652900);
INSERT INTO `web_base_area` VALUES (652925, '新和县', 652900);
INSERT INTO `web_base_area` VALUES (652926, '拜城县', 652900);
INSERT INTO `web_base_area` VALUES (652927, '乌什县', 652900);
INSERT INTO `web_base_area` VALUES (652928, '阿瓦提县', 652900);
INSERT INTO `web_base_area` VALUES (652929, '柯坪县', 652900);
INSERT INTO `web_base_area` VALUES (653000, '克孜勒苏柯尔克孜自治州', 650000);
INSERT INTO `web_base_area` VALUES (653001, '阿图什市', 653000);
INSERT INTO `web_base_area` VALUES (653022, '阿克陶县', 653000);
INSERT INTO `web_base_area` VALUES (653023, '阿合奇县', 653000);
INSERT INTO `web_base_area` VALUES (653024, '乌恰县', 653000);
INSERT INTO `web_base_area` VALUES (653100, '喀什地区', 650000);
INSERT INTO `web_base_area` VALUES (653101, '喀什市', 653100);
INSERT INTO `web_base_area` VALUES (653121, '疏附县', 653100);
INSERT INTO `web_base_area` VALUES (653122, '疏勒县', 653100);
INSERT INTO `web_base_area` VALUES (653123, '英吉沙县', 653100);
INSERT INTO `web_base_area` VALUES (653124, '泽普县', 653100);
INSERT INTO `web_base_area` VALUES (653125, '莎车县', 653100);
INSERT INTO `web_base_area` VALUES (653126, '叶城县', 653100);
INSERT INTO `web_base_area` VALUES (653127, '麦盖提县', 653100);
INSERT INTO `web_base_area` VALUES (653128, '岳普湖县', 653100);
INSERT INTO `web_base_area` VALUES (653129, '伽师县', 653100);
INSERT INTO `web_base_area` VALUES (653130, '巴楚县', 653100);
INSERT INTO `web_base_area` VALUES (653131, '塔什库尔干塔吉克自治县', 653100);
INSERT INTO `web_base_area` VALUES (653200, '和田地区', 650000);
INSERT INTO `web_base_area` VALUES (653201, '和田市', 653200);
INSERT INTO `web_base_area` VALUES (653221, '和田县', 653200);
INSERT INTO `web_base_area` VALUES (653222, '墨玉县', 653200);
INSERT INTO `web_base_area` VALUES (653223, '皮山县', 653200);
INSERT INTO `web_base_area` VALUES (653224, '洛浦县', 653200);
INSERT INTO `web_base_area` VALUES (653225, '策勒县', 653200);
INSERT INTO `web_base_area` VALUES (653226, '于田县', 653200);
INSERT INTO `web_base_area` VALUES (653227, '民丰县', 653200);
INSERT INTO `web_base_area` VALUES (654000, '伊犁哈萨克自治州', 650000);
INSERT INTO `web_base_area` VALUES (654002, '伊宁市', 654000);
INSERT INTO `web_base_area` VALUES (654003, '奎屯市', 654000);
INSERT INTO `web_base_area` VALUES (654021, '伊宁县', 654000);
INSERT INTO `web_base_area` VALUES (654022, '察布查尔锡伯自治县', 654000);
INSERT INTO `web_base_area` VALUES (654023, '霍城县', 654000);
INSERT INTO `web_base_area` VALUES (654024, '巩留县', 654000);
INSERT INTO `web_base_area` VALUES (654025, '新源县', 654000);
INSERT INTO `web_base_area` VALUES (654026, '昭苏县', 654000);
INSERT INTO `web_base_area` VALUES (654027, '特克斯县', 654000);
INSERT INTO `web_base_area` VALUES (654028, '尼勒克县', 654000);
INSERT INTO `web_base_area` VALUES (654200, '塔城地区', 650000);
INSERT INTO `web_base_area` VALUES (654201, '塔城市', 654200);
INSERT INTO `web_base_area` VALUES (654202, '乌苏市', 654200);
INSERT INTO `web_base_area` VALUES (654221, '额敏县', 654200);
INSERT INTO `web_base_area` VALUES (654223, '沙湾县', 654200);
INSERT INTO `web_base_area` VALUES (654224, '托里县', 654200);
INSERT INTO `web_base_area` VALUES (654225, '裕民县', 654200);
INSERT INTO `web_base_area` VALUES (654226, '和布克赛尔蒙古自治县', 654200);
INSERT INTO `web_base_area` VALUES (654300, '阿勒泰地区', 650000);
INSERT INTO `web_base_area` VALUES (654301, '阿勒泰市', 654300);
INSERT INTO `web_base_area` VALUES (654321, '布尔津县', 654300);
INSERT INTO `web_base_area` VALUES (654322, '富蕴县', 654300);
INSERT INTO `web_base_area` VALUES (654323, '福海县', 654300);
INSERT INTO `web_base_area` VALUES (654324, '哈巴河县', 654300);
INSERT INTO `web_base_area` VALUES (654325, '青河县', 654300);
INSERT INTO `web_base_area` VALUES (654326, '吉木乃县', 654300);
INSERT INTO `web_base_area` VALUES (659000, '省直辖行政单位', 650000);
INSERT INTO `web_base_area` VALUES (659001, '石河子市', 659000);
INSERT INTO `web_base_area` VALUES (659002, '阿拉尔市', 659000);
INSERT INTO `web_base_area` VALUES (659003, '图木舒克市', 659000);
INSERT INTO `web_base_area` VALUES (659004, '五家渠市', 659000);
INSERT INTO `web_base_area` VALUES (990000, '新疆建设兵团', 0);
INSERT INTO `web_base_area` VALUES (990100, '第一师', 990000);
INSERT INTO `web_base_area` VALUES (990200, '第二师', 990000);
INSERT INTO `web_base_area` VALUES (990300, '第三师', 990000);
INSERT INTO `web_base_area` VALUES (990400, '第四师', 990000);
INSERT INTO `web_base_area` VALUES (990500, '第五师', 990000);
INSERT INTO `web_base_area` VALUES (990600, '第六师', 990000);
INSERT INTO `web_base_area` VALUES (990700, '第七师', 990000);
INSERT INTO `web_base_area` VALUES (990800, '第八师', 990000);
INSERT INTO `web_base_area` VALUES (990900, '第九师', 990000);
INSERT INTO `web_base_area` VALUES (991000, '第十师', 990000);
INSERT INTO `web_base_area` VALUES (991100, '建工师', 990000);
INSERT INTO `web_base_area` VALUES (991200, '第十二师', 990000);
INSERT INTO `web_base_area` VALUES (991300, '第十三师', 990000);
INSERT INTO `web_base_area` VALUES (991400, '第十四师', 990000);

-- ----------------------------
-- Table structure for web_brand_model
-- ----------------------------
DROP TABLE IF EXISTS `web_brand_model`;
CREATE TABLE `web_brand_model`  (
  `id` int NOT NULL COMMENT '品牌号',
  `level` int NOT NULL COMMENT '层级',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '品牌名称',
  `alias` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '品牌名称（别名）',
  `p_id` int NOT NULL COMMENT '品牌父级id'
) ENGINE = InnoDB AUTO_INCREMENT = 5051 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '设备品牌表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_brand_model
-- ----------------------------
INSERT INTO `web_brand_model` VALUES (100, 1, '苹果', 'APPLE', 0);
INSERT INTO `web_brand_model` VALUES (101, 1, '中国移动', '中国移动', 0);
INSERT INTO `web_brand_model` VALUES (102, 1, '酷派', 'COOLPAD', 0);
INSERT INTO `web_brand_model` VALUES (103, 1, '金立', 'GIONEE', 0);
INSERT INTO `web_brand_model` VALUES (104, 1, '海信', '海信', 0);
INSERT INTO `web_brand_model` VALUES (105, 1, '荣耀', 'HONOR', 0);
INSERT INTO `web_brand_model` VALUES (106, 1, 'HTC', 'HTC', 0);
INSERT INTO `web_brand_model` VALUES (107, 1, '华为', 'HUAWEI', 0);
INSERT INTO `web_brand_model` VALUES (108, 1, '金星', '金星', 0);
INSERT INTO `web_brand_model` VALUES (109, 1, '联想', 'LENOVO', 0);
INSERT INTO `web_brand_model` VALUES (110, 1, '百立丰', '百立丰', 0);
INSERT INTO `web_brand_model` VALUES (111, 1, '乐视', '乐视', 0);
INSERT INTO `web_brand_model` VALUES (112, 1, '魅族', 'MEIZU', 0);
INSERT INTO `web_brand_model` VALUES (113, 1, '诺基亚', 'NOKIA', 0);
INSERT INTO `web_brand_model` VALUES (114, 1, '努比亚', 'NUBIA', 0);
INSERT INTO `web_brand_model` VALUES (115, 1, '一加', 'ONEPLUS', 0);
INSERT INTO `web_brand_model` VALUES (116, 1, 'OPPO', 'OPPO', 0);
INSERT INTO `web_brand_model` VALUES (117, 1, '奇酷', '奇酷', 0);
INSERT INTO `web_brand_model` VALUES (118, 1, '三星', 'SAMSUNG', 0);
INSERT INTO `web_brand_model` VALUES (119, 1, '锤子', 'APOBICO', 0);
INSERT INTO `web_brand_model` VALUES (120, 1, 'TCL', 'TCL', 0);
INSERT INTO `web_brand_model` VALUES (121, 1, '红米', 'REDMI', 0);
INSERT INTO `web_brand_model` VALUES (122, 1, 'VIVO', 'VIVO', 0);
INSERT INTO `web_brand_model` VALUES (123, 1, '小米', 'XIAOMI', 0);
INSERT INTO `web_brand_model` VALUES (124, 1, '语信', '语信', 0);
INSERT INTO `web_brand_model` VALUES (125, 1, '中兴', 'ZTE', 0);
INSERT INTO `web_brand_model` VALUES (126, 1, 'LG', 'LG', 0);
INSERT INTO `web_brand_model` VALUES (127, 1, '小辣椒', 'XIAOLAJIAO', 0);
INSERT INTO `web_brand_model` VALUES (128, 1, '天语', 'K-TOUCH', 0);
INSERT INTO `web_brand_model` VALUES (1021000, 2, 'COOLPAD_1841-C0', 'COOLPAD_1841-C0', 102);
INSERT INTO `web_brand_model` VALUES (1021001, 2, 'COOLPAD9976T', 'COOLPAD9976T', 102);
INSERT INTO `web_brand_model` VALUES (1021002, 2, 'COOLPADS6-NC1', 'COOLPADS6-NC1', 102);
INSERT INTO `web_brand_model` VALUES (1021003, 2, 'COOLPADY891', 'COOLPADY891', 102);
INSERT INTO `web_brand_model` VALUES (1021004, 2, 'COOLPAD8732', 'COOLPAD8732', 102);
INSERT INTO `web_brand_model` VALUES (1021005, 2, 'COOLPAD5263', 'COOLPAD5263', 102);
INSERT INTO `web_brand_model` VALUES (1021006, 2, 'COOLPAD8297D', 'COOLPAD8297D', 102);
INSERT INTO `web_brand_model` VALUES (1021007, 2, 'COOLPAD7296', 'COOLPAD7296', 102);
INSERT INTO `web_brand_model` VALUES (1021008, 2, 'COOLPADB770S', 'COOLPADB770S', 102);
INSERT INTO `web_brand_model` VALUES (1021009, 2, 'COOLPAD7295C', 'COOLPAD7295C', 102);
INSERT INTO `web_brand_model` VALUES (1021010, 2, 'COOLPAD_COOLPAD8675-FHD', 'COOLPAD_COOLPAD8675-FHD', 102);
INSERT INTO `web_brand_model` VALUES (1021011, 2, 'COOLPADT2-00', 'COOLPADT2-00', 102);
INSERT INTO `web_brand_model` VALUES (1021012, 2, 'COOLPADA8-932', 'COOLPADA8-932', 102);
INSERT INTO `web_brand_model` VALUES (1021013, 2, 'COOLPAD8105', 'COOLPAD8105', 102);
INSERT INTO `web_brand_model` VALUES (1021014, 2, 'COOLPAD8021', 'COOLPAD8021', 102);
INSERT INTO `web_brand_model` VALUES (1021015, 2, 'COOLPAD5367', 'COOLPAD5367', 102);
INSERT INTO `web_brand_model` VALUES (1021016, 2, 'COOLPADS6-NT', 'COOLPADS6-NT', 102);
INSERT INTO `web_brand_model` VALUES (1021017, 2, 'COOLPAD5950', 'COOLPAD5950', 102);
INSERT INTO `web_brand_model` VALUES (1021018, 2, 'COOLPAD8670', 'COOLPAD8670', 102);
INSERT INTO `web_brand_model` VALUES (1021019, 2, 'COOLPAD_COOLPAD8675-HD', 'COOLPAD_COOLPAD8675-HD', 102);
INSERT INTO `web_brand_model` VALUES (1021020, 2, 'COOLPADE501', 'COOLPADE501', 102);
INSERT INTO `web_brand_model` VALUES (1021021, 2, 'COOLPAD7320', 'COOLPAD7320', 102);
INSERT INTO `web_brand_model` VALUES (1021022, 2, 'COOLPAD8298-M02', 'COOLPAD8298-M02', 102);
INSERT INTO `web_brand_model` VALUES (1021023, 2, 'COOLPAD7296S', 'COOLPAD7296S', 102);
INSERT INTO `web_brand_model` VALUES (1021024, 2, 'COOLPADE571', 'COOLPADE571', 102);
INSERT INTO `web_brand_model` VALUES (1021025, 2, 'COOLPAD8971', 'COOLPAD8971', 102);
INSERT INTO `web_brand_model` VALUES (1021026, 2, 'COOLPAD5200S', 'COOLPAD5200S', 102);
INSERT INTO `web_brand_model` VALUES (1021027, 2, 'COOLPADK1-NT', 'COOLPADK1-NT', 102);
INSERT INTO `web_brand_model` VALUES (1021028, 2, 'COOLPAD7620L-W00', 'COOLPAD7620L-W00', 102);
INSERT INTO `web_brand_model` VALUES (1021029, 2, 'COOLPAD5951', 'COOLPAD5951', 102);
INSERT INTO `web_brand_model` VALUES (1021030, 2, 'COOLPADV1-C', 'COOLPADV1-C', 102);
INSERT INTO `web_brand_model` VALUES (1021031, 2, 'COOLPAD7298D', 'COOLPAD7298D', 102);
INSERT INTO `web_brand_model` VALUES (1021032, 2, 'COOLPAD8017-T00', 'COOLPAD8017-T00', 102);
INSERT INTO `web_brand_model` VALUES (1021033, 2, 'COOLPAD5891', 'COOLPAD5891', 102);
INSERT INTO `web_brand_model` VALUES (1021034, 2, 'COOLPAD5891Q', 'COOLPAD5891Q', 102);
INSERT INTO `web_brand_model` VALUES (1021035, 2, 'COOLPAD8707', 'COOLPAD8707', 102);
INSERT INTO `web_brand_model` VALUES (1021036, 2, 'COOLPAD8717', 'COOLPAD8717', 102);
INSERT INTO `web_brand_model` VALUES (1021037, 2, 'COOLPAD8713', 'COOLPAD8713', 102);
INSERT INTO `web_brand_model` VALUES (1021038, 2, 'COOLPAD5367C', 'COOLPAD5367C', 102);
INSERT INTO `web_brand_model` VALUES (1021039, 2, 'COOLPAD8017', 'COOLPAD8017', 102);
INSERT INTO `web_brand_model` VALUES (1021040, 2, 'COOLPAD8297-W01', 'COOLPAD8297-W01', 102);
INSERT INTO `web_brand_model` VALUES (1021041, 2, 'COOLPAD5721', 'COOLPAD5721', 102);
INSERT INTO `web_brand_model` VALUES (1021042, 2, 'COOLPAD8029', 'COOLPAD8029', 102);
INSERT INTO `web_brand_model` VALUES (1021043, 2, 'ALPS_COOLPAD8675', 'ALPS_COOLPAD8675', 102);
INSERT INTO `web_brand_model` VALUES (1021044, 2, 'COOLPAD5316', 'COOLPAD5316', 102);
INSERT INTO `web_brand_model` VALUES (1021045, 2, 'COOLPADV1-T', 'COOLPADV1-T', 102);
INSERT INTO `web_brand_model` VALUES (1021046, 2, 'COOLPAD 8729', 'COOLPAD 8729', 102);
INSERT INTO `web_brand_model` VALUES (1021047, 2, 'COOLPAD8297-T02', 'COOLPAD8297-T02', 102);
INSERT INTO `web_brand_model` VALUES (1021048, 2, 'COOLPAD7605', 'COOLPAD7605', 102);
INSERT INTO `web_brand_model` VALUES (1021049, 2, 'COOLPADA8-931N', 'COOLPADA8-931N', 102);
INSERT INTO `web_brand_model` VALUES (1021050, 2, 'COOLPAD7105', 'COOLPAD7105', 102);
INSERT INTO `web_brand_model` VALUES (1021051, 2, 'COOLPAD5263C', 'COOLPAD5263C', 102);
INSERT INTO `web_brand_model` VALUES (1021052, 2, 'COOLPAD7295', 'COOLPAD7295', 102);
INSERT INTO `web_brand_model` VALUES (1021053, 2, 'COOLPADY70-C', 'COOLPADY70-C', 102);
INSERT INTO `web_brand_model` VALUES (1021054, 2, 'COOLPAD8198T', 'COOLPAD8198T', 102);
INSERT INTO `web_brand_model` VALUES (1021055, 2, 'COOLPAD8750', 'COOLPAD8750', 102);
INSERT INTO `web_brand_model` VALUES (1021056, 2, 'COOLPAD5879', 'COOLPAD5879', 102);
INSERT INTO `web_brand_model` VALUES (1021057, 2, 'COOLPAD5261', 'COOLPAD5261', 102);
INSERT INTO `web_brand_model` VALUES (1021058, 2, 'COOLPAD5216S', 'COOLPAD5216S', 102);
INSERT INTO `web_brand_model` VALUES (1021059, 2, 'COOLPAD8085Q', 'COOLPAD8085Q', 102);
INSERT INTO `web_brand_model` VALUES (1021060, 2, 'COOLPADF101', 'COOLPADF101', 102);
INSERT INTO `web_brand_model` VALUES (1021061, 2, 'COOLPADY82-720', 'COOLPADY82-720', 102);
INSERT INTO `web_brand_model` VALUES (1021062, 2, 'COOLPAD_COOLPAD8675-W00', 'COOLPAD_COOLPAD8675-W00', 102);
INSERT INTO `web_brand_model` VALUES (1021063, 2, 'COOLPADA8-931', 'COOLPADA8-931', 102);
INSERT INTO `web_brand_model` VALUES (1021064, 2, 'COOLPAD_COOLPAD8297-C00', 'COOLPAD_COOLPAD8297-C00', 102);
INSERT INTO `web_brand_model` VALUES (1021065, 2, 'COOLPAD8676-M01', 'COOLPAD8676-M01', 102);
INSERT INTO `web_brand_model` VALUES (1021066, 2, 'COOLPADA8', 'COOLPADA8', 102);
INSERT INTO `web_brand_model` VALUES (1021067, 2, 'COOLPAD_COOLPAD8297-W01', 'COOLPAD_COOLPAD8297-W01', 102);
INSERT INTO `web_brand_model` VALUES (1021068, 2, 'COOLPAD7251', 'COOLPAD7251', 102);
INSERT INTO `web_brand_model` VALUES (1021069, 2, 'COOLPADF1', 'COOLPADF1', 102);
INSERT INTO `web_brand_model` VALUES (1021070, 2, 'COOLPAD7275', 'COOLPAD7275', 102);
INSERT INTO `web_brand_model` VALUES (1021071, 2, 'COOLPAD 8712S', 'COOLPAD 8712S', 102);
INSERT INTO `web_brand_model` VALUES (1021072, 2, 'COOLPAD_1801-T0', 'COOLPAD_1801-T0', 102);
INSERT INTO `web_brand_model` VALUES (1021073, 2, 'COOLPADF103', 'COOLPADF103', 102);
INSERT INTO `web_brand_model` VALUES (1021074, 2, 'COOLPAD 5263CS', 'COOLPAD 5263CS', 102);
INSERT INTO `web_brand_model` VALUES (1021075, 2, 'COOLPAD5890', 'COOLPAD5890', 102);
INSERT INTO `web_brand_model` VALUES (1021076, 2, 'COOLPAD 5950', 'COOLPAD 5950', 102);
INSERT INTO `web_brand_model` VALUES (1021077, 2, 'COOLPAD 5951', 'COOLPAD 5951', 102);
INSERT INTO `web_brand_model` VALUES (1021078, 2, 'COOLPAD5872', 'COOLPAD5872', 102);
INSERT INTO `web_brand_model` VALUES (1021079, 2, 'COOLPAD7298A', 'COOLPAD7298A', 102);
INSERT INTO `web_brand_model` VALUES (1021080, 2, 'COOLPAD8676-A01', 'COOLPAD8676-A01', 102);
INSERT INTO `web_brand_model` VALUES (1021081, 2, 'COOLPAD 8712', 'COOLPAD 8712', 102);
INSERT INTO `web_brand_model` VALUES (1021082, 2, 'COOLPAD8720Q', 'COOLPAD8720Q', 102);
INSERT INTO `web_brand_model` VALUES (1021083, 2, 'COOLPAD 8705', 'COOLPAD 8705', 102);
INSERT INTO `web_brand_model` VALUES (1021084, 2, 'COOLPAD7270', 'COOLPAD7270', 102);
INSERT INTO `web_brand_model` VALUES (1021085, 2, '4G_COOLPAD', '4G_COOLPAD', 102);
INSERT INTO `web_brand_model` VALUES (1021086, 2, 'COOLPAD5930', 'COOLPAD5930', 102);
INSERT INTO `web_brand_model` VALUES (1021087, 2, 'COOLPADY71-511S', 'COOLPADY71-511S', 102);
INSERT INTO `web_brand_model` VALUES (1021088, 2, 'COOLPAD 8690', 'COOLPAD 8690', 102);
INSERT INTO `web_brand_model` VALUES (1021089, 2, 'COOLPAD_ART-T0', 'COOLPAD_ART-T0', 102);
INSERT INTO `web_brand_model` VALUES (1021090, 2, 'COOLPAD9150', 'COOLPAD9150', 102);
INSERT INTO `web_brand_model` VALUES (1021091, 2, 'COOLPADM3', 'COOLPADM3', 102);
INSERT INTO `web_brand_model` VALUES (1021092, 2, 'COOLPAD 5360', 'COOLPAD 5360', 102);
INSERT INTO `web_brand_model` VALUES (1021093, 2, 'COOLPAD5311', 'COOLPAD5311', 102);
INSERT INTO `web_brand_model` VALUES (1021094, 2, 'COOLPAD5313S', 'COOLPAD5313S', 102);
INSERT INTO `web_brand_model` VALUES (1021095, 2, 'COOLPAD7269', 'COOLPAD7269', 102);
INSERT INTO `web_brand_model` VALUES (1021096, 2, 'COOLPAD8295M', 'COOLPAD8295M', 102);
INSERT INTO `web_brand_model` VALUES (1021097, 2, 'COOLPAD8736', 'COOLPAD8736', 102);
INSERT INTO `web_brand_model` VALUES (1021098, 2, 'COOLPADY60-W', 'COOLPADY60-W', 102);
INSERT INTO `web_brand_model` VALUES (1021099, 2, 'COOLPAD 5952', 'COOLPAD 5952', 102);
INSERT INTO `web_brand_model` VALUES (1021100, 2, 'COOLPAD 8675-A', 'COOLPAD 8675-A', 102);
INSERT INTO `web_brand_model` VALUES (1021101, 2, 'COOLPAD Y80D', 'COOLPAD Y80D', 102);
INSERT INTO `web_brand_model` VALUES (1021102, 2, 'COOLPAD_1821-T0', 'COOLPAD_1821-T0', 102);
INSERT INTO `web_brand_model` VALUES (1021103, 2, 'COOLPAD5217', 'COOLPAD5217', 102);
INSERT INTO `web_brand_model` VALUES (1021104, 2, 'COOLPAD7722CT', 'COOLPAD7722CT', 102);
INSERT INTO `web_brand_model` VALUES (1021105, 2, 'COOLPAD8089', 'COOLPAD8089', 102);
INSERT INTO `web_brand_model` VALUES (1021106, 2, 'COOLPAD9150W', 'COOLPAD9150W', 102);
INSERT INTO `web_brand_model` VALUES (1021107, 2, 'COOLPAD T2-C01', 'COOLPAD T2-C01', 102);
INSERT INTO `web_brand_model` VALUES (1021108, 2, 'COOLPAD Y82-520', 'COOLPAD Y82-520', 102);
INSERT INTO `web_brand_model` VALUES (1021109, 2, 'COOLPAD5315', 'COOLPAD5315', 102);
INSERT INTO `web_brand_model` VALUES (1021110, 2, 'COOLPAD8122', 'COOLPAD8122', 102);
INSERT INTO `web_brand_model` VALUES (1021111, 2, 'COOLPAD8297-T01JS', 'COOLPAD8297-T01JS', 102);
INSERT INTO `web_brand_model` VALUES (1021112, 2, 'COOLPAD8675-C00', 'COOLPAD8675-C00', 102);
INSERT INTO `web_brand_model` VALUES (1021113, 2, 'COOLPADY803', 'COOLPADY803', 102);
INSERT INTO `web_brand_model` VALUES (1021114, 2, 'YL-COOLPAD9960', 'YL-COOLPAD9960', 102);
INSERT INTO `web_brand_model` VALUES (1021115, 2, 'COOLPAD 5891', 'COOLPAD 5891', 102);
INSERT INTO `web_brand_model` VALUES (1021116, 2, 'COOLPAD 8105', 'COOLPAD 8105', 102);
INSERT INTO `web_brand_model` VALUES (1021117, 2, 'COOLPAD 8297-C00', 'COOLPAD 8297-C00', 102);
INSERT INTO `web_brand_model` VALUES (1021118, 2, 'COOLPAD 8707', 'COOLPAD 8707', 102);
INSERT INTO `web_brand_model` VALUES (1021119, 2, 'COOLPAD5219', 'COOLPAD5219', 102);
INSERT INTO `web_brand_model` VALUES (1021120, 2, 'COOLPAD7295A', 'COOLPAD7295A', 102);
INSERT INTO `web_brand_model` VALUES (1021121, 2, 'COOLPAD8079', 'COOLPAD8079', 102);
INSERT INTO `web_brand_model` VALUES (1021122, 2, 'COOLPAD8295C', 'COOLPAD8295C', 102);
INSERT INTO `web_brand_model` VALUES (1021123, 2, 'COOLPADK1-NW', 'COOLPADK1-NW', 102);
INSERT INTO `web_brand_model` VALUES (1021124, 2, 'COOLPADY92-8', 'COOLPADY92-8', 102);
INSERT INTO `web_brand_model` VALUES (1021125, 2, 'COOLPAD 5267', 'COOLPAD 5267', 102);
INSERT INTO `web_brand_model` VALUES (1021126, 2, 'COOLPAD 7620L-W00', 'COOLPAD 7620L-W00', 102);
INSERT INTO `web_brand_model` VALUES (1021127, 2, 'COOLPAD 8017-T00', 'COOLPAD 8017-T00', 102);
INSERT INTO `web_brand_model` VALUES (1021128, 2, 'COOLPAD 8670', 'COOLPAD 8670', 102);
INSERT INTO `web_brand_model` VALUES (1021129, 2, 'COOLPAD 8675-HD', 'COOLPAD 8675-HD', 102);
INSERT INTO `web_brand_model` VALUES (1021130, 2, 'COOLPAD 8715', 'COOLPAD 8715', 102);
INSERT INTO `web_brand_model` VALUES (1021131, 2, 'COOLPAD 8730L', 'COOLPAD 8730L', 102);
INSERT INTO `web_brand_model` VALUES (1021132, 2, 'COOLPAD 9190L', 'COOLPAD 9190L', 102);
INSERT INTO `web_brand_model` VALUES (1021133, 2, 'COOLPAD A8-831', 'COOLPAD A8-831', 102);
INSERT INTO `web_brand_model` VALUES (1021134, 2, 'COOLPAD_COOLPAD8675', 'COOLPAD_COOLPAD8675', 102);
INSERT INTO `web_brand_model` VALUES (1021135, 2, 'COOLPAD_COOLPADS6-NT', 'COOLPAD_COOLPADS6-NT', 102);
INSERT INTO `web_brand_model` VALUES (1021136, 2, 'COOLPAD_COOLPADSK1-01', 'COOLPAD_COOLPADSK1-01', 102);
INSERT INTO `web_brand_model` VALUES (1021137, 2, 'COOLPAD5109S', 'COOLPAD5109S', 102);
INSERT INTO `web_brand_model` VALUES (1021138, 2, 'COOLPAD7061', 'COOLPAD7061', 102);
INSERT INTO `web_brand_model` VALUES (1021139, 2, 'COOLPAD7235', 'COOLPAD7235', 102);
INSERT INTO `web_brand_model` VALUES (1021140, 2, 'COOLPAD8076', 'COOLPAD8076', 102);
INSERT INTO `web_brand_model` VALUES (1021141, 2, 'COOLPAD8076D', 'COOLPAD8076D', 102);
INSERT INTO `web_brand_model` VALUES (1021142, 2, 'COOLPAD8297-D00', 'COOLPAD8297-D00', 102);
INSERT INTO `web_brand_model` VALUES (1021143, 2, 'COOLPAD9080W', 'COOLPAD9080W', 102);
INSERT INTO `web_brand_model` VALUES (1021144, 2, 'COOLPADR116', 'COOLPADR116', 102);
INSERT INTO `web_brand_model` VALUES (1021145, 2, 'COOLPADY60-C1', 'COOLPADY60-C1', 102);
INSERT INTO `web_brand_model` VALUES (1021146, 2, 'COOLPADY82', 'COOLPADY82', 102);
INSERT INTO `web_brand_model` VALUES (1021147, 2, 'COOLPADY92-9', 'COOLPADY92-9', 102);
INSERT INTO `web_brand_model` VALUES (1021148, 2, 'YL-COOLPAD5210S', 'YL-COOLPAD5210S', 102);
INSERT INTO `web_brand_model` VALUES (1021149, 2, 'YL-COOLPAD5216', 'YL-COOLPAD5216', 102);
INSERT INTO `web_brand_model` VALUES (1021150, 2, 'COOLPAD 5263', 'COOLPAD 5263', 102);
INSERT INTO `web_brand_model` VALUES (1021151, 2, 'COOLPAD 5263S', 'COOLPAD 5263S', 102);
INSERT INTO `web_brand_model` VALUES (1021152, 2, 'COOLPAD 8029', 'COOLPAD 8029', 102);
INSERT INTO `web_brand_model` VALUES (1021153, 2, 'COOLPAD 8297', 'COOLPAD 8297', 102);
INSERT INTO `web_brand_model` VALUES (1021154, 2, 'COOLPAD 8721', 'COOLPAD 8721', 102);
INSERT INTO `web_brand_model` VALUES (1021155, 2, 'COOLPAD Y82-820', 'COOLPAD Y82-820', 102);
INSERT INTO `web_brand_model` VALUES (1021156, 2, 'COOLPAD_COOLPADS6-NC1', 'COOLPAD_COOLPADS6-NC1', 102);
INSERT INTO `web_brand_model` VALUES (1021157, 2, 'COOLPAD5213', 'COOLPAD5213', 102);
INSERT INTO `web_brand_model` VALUES (1021158, 2, 'COOLPAD7060S', 'COOLPAD7060S', 102);
INSERT INTO `web_brand_model` VALUES (1021159, 2, 'COOLPAD7231', 'COOLPAD7231', 102);
INSERT INTO `web_brand_model` VALUES (1021160, 2, 'COOLPAD7232', 'COOLPAD7232', 102);
INSERT INTO `web_brand_model` VALUES (1021161, 2, 'COOLPAD7268', 'COOLPAD7268', 102);
INSERT INTO `web_brand_model` VALUES (1021162, 2, 'COOLPAD8297L-I00', 'COOLPAD8297L-I00', 102);
INSERT INTO `web_brand_model` VALUES (1021163, 2, 'COOLPAD8908', 'COOLPAD8908', 102);
INSERT INTO `web_brand_model` VALUES (1021164, 2, 'COOLPAD9190L-C00', 'COOLPAD9190L-C00', 102);
INSERT INTO `web_brand_model` VALUES (1021165, 2, 'COOLPAD9970', 'COOLPAD9970', 102);
INSERT INTO `web_brand_model` VALUES (1021166, 2, 'COOLPADA8-531', 'COOLPADA8-531', 102);
INSERT INTO `web_brand_model` VALUES (1021167, 2, 'COOLPADK1', 'COOLPADK1', 102);
INSERT INTO `web_brand_model` VALUES (1021168, 2, 'COOLPADT2', 'COOLPADT2', 102);
INSERT INTO `web_brand_model` VALUES (1021169, 2, 'COOLPADTHD-M0', 'COOLPADTHD-M0', 102);
INSERT INTO `web_brand_model` VALUES (1021170, 2, 'COOLPADV1', 'COOLPADV1', 102);
INSERT INTO `web_brand_model` VALUES (1021171, 2, 'COOLPADY71-811', 'COOLPADY71-811', 102);
INSERT INTO `web_brand_model` VALUES (1021172, 2, 'COOLPADY83-900', 'COOLPADY83-900', 102);
INSERT INTO `web_brand_model` VALUES (1021173, 2, 'COOLPADY91', 'COOLPADY91', 102);
INSERT INTO `web_brand_model` VALUES (1021174, 2, 'COOLPADY92', 'COOLPADY92', 102);
INSERT INTO `web_brand_model` VALUES (1021175, 2, 'R108', 'R108', 102);
INSERT INTO `web_brand_model` VALUES (1031000, 2, 'GIONEE S10', 'GIONEE S10', 103);
INSERT INTO `web_brand_model` VALUES (1031001, 2, 'GIONEE S10L', 'GIONEE S10L', 103);
INSERT INTO `web_brand_model` VALUES (1031002, 2, 'GIONEE M7', 'GIONEE M7', 103);
INSERT INTO `web_brand_model` VALUES (1031003, 2, 'GIONEE S10CL', 'GIONEE S10CL', 103);
INSERT INTO `web_brand_model` VALUES (1031004, 2, 'GIONEE S10C', 'GIONEE S10C', 103);
INSERT INTO `web_brand_model` VALUES (1031005, 2, 'GIONEE GN5007', 'GIONEE GN5007', 103);
INSERT INTO `web_brand_model` VALUES (1031006, 2, 'GIONEE F6', 'GIONEE F6', 103);
INSERT INTO `web_brand_model` VALUES (1031007, 2, 'GIONEE M7L', 'GIONEE M7L', 103);
INSERT INTO `web_brand_model` VALUES (1031008, 2, 'GIONEE F6L', 'GIONEE F6L', 103);
INSERT INTO `web_brand_model` VALUES (1031009, 2, 'GIONEE GN5007L', 'GIONEE GN5007L', 103);
INSERT INTO `web_brand_model` VALUES (1031010, 2, 'GIONEE S10B', 'GIONEE S10B', 103);
INSERT INTO `web_brand_model` VALUES (1031011, 2, 'GIONEE S10BL', 'GIONEE S10BL', 103);
INSERT INTO `web_brand_model` VALUES (1031012, 2, 'GIONEE_GN8003', 'GIONEE_GN8003', 103);
INSERT INTO `web_brand_model` VALUES (1031013, 2, 'GIONEE_GN8002S', 'GIONEE_GN8002S', 103);
INSERT INTO `web_brand_model` VALUES (1031014, 2, 'GN5001S', 'GN5001S', 103);
INSERT INTO `web_brand_model` VALUES (1031015, 2, 'Q1', 'Q1', 103);
INSERT INTO `web_brand_model` VALUES (1031016, 2, 'GIONEE F109L', 'GIONEE F109L', 103);
INSERT INTO `web_brand_model` VALUES (1031017, 2, 'GN5005', 'GN5005', 103);
INSERT INTO `web_brand_model` VALUES (1031018, 2, 'GIONEE_GN5005', 'GIONEE_GN5005', 103);
INSERT INTO `web_brand_model` VALUES (1031019, 2, 'GN8003', 'GN8003', 103);
INSERT INTO `web_brand_model` VALUES (1031020, 2, 'F100S', 'F100S', 103);
INSERT INTO `web_brand_model` VALUES (1031021, 2, '4G', '4G', 103);
INSERT INTO `web_brand_model` VALUES (1031022, 2, 'GIONEE_GIONEES10', 'GIONEE_GIONEES10', 103);
INSERT INTO `web_brand_model` VALUES (1031023, 2, 'GIONEE_GN5003', 'GIONEE_GN5003', 103);
INSERT INTO `web_brand_model` VALUES (1031024, 2, 'F100L', 'F100L', 103);
INSERT INTO `web_brand_model` VALUES (1031025, 2, 'GN8002S', 'GN8002S', 103);
INSERT INTO `web_brand_model` VALUES (1031026, 2, 'GIONEE_F100S', 'GIONEE_F100S', 103);
INSERT INTO `web_brand_model` VALUES (1031027, 2, 'GIONEE F109', 'GIONEE F109', 103);
INSERT INTO `web_brand_model` VALUES (1031028, 2, 'GIONEE_F5', 'GIONEE_F5', 103);
INSERT INTO `web_brand_model` VALUES (1031029, 2, 'GN5005L', 'GN5005L', 103);
INSERT INTO `web_brand_model` VALUES (1031030, 2, 'GIONEES10', 'GIONEES10', 103);
INSERT INTO `web_brand_model` VALUES (1031031, 2, 'GIONEE_GN9012', 'GIONEE_GN9012', 103);
INSERT INTO `web_brand_model` VALUES (1031032, 2, 'GN5003', 'GN5003', 103);
INSERT INTO `web_brand_model` VALUES (1031033, 2, 'GIONEE_GN5005L', 'GIONEE_GN5005L', 103);
INSERT INTO `web_brand_model` VALUES (1031034, 2, 'GIONEE_S9', 'GIONEE_S9', 103);
INSERT INTO `web_brand_model` VALUES (1031035, 2, 'GIONEE_GIONEES10L', 'GIONEE_GIONEES10L', 103);
INSERT INTO `web_brand_model` VALUES (1031036, 2, 'F100', 'F100', 103);
INSERT INTO `web_brand_model` VALUES (1031037, 2, 'GIONEES10L', 'GIONEES10L', 103);
INSERT INTO `web_brand_model` VALUES (1031038, 2, 'F106', 'F106', 103);
INSERT INTO `web_brand_model` VALUES (1031039, 2, 'GIONEE_GIONEEM7', 'GIONEE_GIONEEM7', 103);
INSERT INTO `web_brand_model` VALUES (1031040, 2, 'GN9012', 'GN9012', 103);
INSERT INTO `web_brand_model` VALUES (1031041, 2, 'GIONEEM7', 'GIONEEM7', 103);
INSERT INTO `web_brand_model` VALUES (1031042, 2, 'GIONEE_GN9010', 'GIONEE_GN9010', 103);
INSERT INTO `web_brand_model` VALUES (1031043, 2, 'GN3003', 'GN3003', 103);
INSERT INTO `web_brand_model` VALUES (1031044, 2, 'GIONEE_F106', 'GIONEE_F106', 103);
INSERT INTO `web_brand_model` VALUES (1031045, 2, 'GIONEE_GN3001', 'GIONEE_GN3001', 103);
INSERT INTO `web_brand_model` VALUES (1031046, 2, 'GIONEE_GN3003', 'GIONEE_GN3003', 103);
INSERT INTO `web_brand_model` VALUES (1031047, 2, 'GIONEE_GN8001', 'GIONEE_GN8001', 103);
INSERT INTO `web_brand_model` VALUES (1031048, 2, 'F105', 'F105', 103);
INSERT INTO `web_brand_model` VALUES (1031049, 2, 'GIONEES10C', 'GIONEES10C', 103);
INSERT INTO `web_brand_model` VALUES (1031050, 2, 'GN9010', 'GN9010', 103);
INSERT INTO `web_brand_model` VALUES (1031051, 2, 'GIONEEGN5007', 'GIONEEGN5007', 103);
INSERT INTO `web_brand_model` VALUES (1031052, 2, 'GIONEES10CL', 'GIONEES10CL', 103);
INSERT INTO `web_brand_model` VALUES (1031053, 2, 'GN8003L', 'GN8003L', 103);
INSERT INTO `web_brand_model` VALUES (1031054, 2, 'GIONEE_GIONEEGN5007', 'GIONEE_GIONEEGN5007', 103);
INSERT INTO `web_brand_model` VALUES (1031055, 2, 'GN3001', 'GN3001', 103);
INSERT INTO `web_brand_model` VALUES (1031056, 2, 'GIONEEF6', 'GIONEEF6', 103);
INSERT INTO `web_brand_model` VALUES (1031057, 2, 'GIONEEM7L', 'GIONEEM7L', 103);
INSERT INTO `web_brand_model` VALUES (1031058, 2, 'GN9011', 'GN9011', 103);
INSERT INTO `web_brand_model` VALUES (1031059, 2, 'F106L', 'F106L', 103);
INSERT INTO `web_brand_model` VALUES (1031060, 2, 'GIONEE_GIONEEM7L', 'GIONEE_GIONEEM7L', 103);
INSERT INTO `web_brand_model` VALUES (1031061, 2, 'GIONEE_GN8002', 'GIONEE_GN8002', 103);
INSERT INTO `web_brand_model` VALUES (1031062, 2, 'GIONEEF6L', 'GIONEEF6L', 103);
INSERT INTO `web_brand_model` VALUES (1031063, 2, 'GIONEE_GN8003L', 'GIONEE_GN8003L', 103);
INSERT INTO `web_brand_model` VALUES (1031064, 2, 'GN8002', 'GN8002', 103);
INSERT INTO `web_brand_model` VALUES (1031065, 2, 'GN8001', 'GN8001', 103);
INSERT INTO `web_brand_model` VALUES (1031066, 2, 'GIONEE_GIONEES10C', 'GIONEE_GIONEES10C', 103);
INSERT INTO `web_brand_model` VALUES (1031067, 2, 'S11 PLUS', 'S11 PLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031068, 2, 'GIONEEGN5007L', 'GIONEEGN5007L', 103);
INSERT INTO `web_brand_model` VALUES (1031069, 2, 'GIONEE_GN9011', 'GIONEE_GN9011', 103);
INSERT INTO `web_brand_model` VALUES (1031070, 2, 'GIONEES10B', 'GIONEES10B', 103);
INSERT INTO `web_brand_model` VALUES (1031071, 2, 'S10CL', 'S10CL', 103);
INSERT INTO `web_brand_model` VALUES (1031072, 2, 'S10C', 'S10C', 103);
INSERT INTO `web_brand_model` VALUES (1031073, 2, 'GN5007', 'GN5007', 103);
INSERT INTO `web_brand_model` VALUES (1031074, 2, 'GIONEE_F100L', 'GIONEE_F100L', 103);
INSERT INTO `web_brand_model` VALUES (1031075, 2, 'F100A', 'F100A', 103);
INSERT INTO `web_brand_model` VALUES (1031076, 2, 'GIONEE_GIONEES10CL', 'GIONEE_GIONEES10CL', 103);
INSERT INTO `web_brand_model` VALUES (1031077, 2, 'S9L', 'S9L', 103);
INSERT INTO `web_brand_model` VALUES (1031078, 2, 'GIONEES10BL', 'GIONEES10BL', 103);
INSERT INTO `web_brand_model` VALUES (1031079, 2, 'GIONEE', 'GIONEE', 103);
INSERT INTO `web_brand_model` VALUES (1031080, 2, 'GIONEE_GIONEEF6', 'GIONEE_GIONEEF6', 103);
INSERT INTO `web_brand_model` VALUES (1031081, 2, 'GIONEE_W909', 'GIONEE_W909', 103);
INSERT INTO `web_brand_model` VALUES (1031082, 2, 'GIONEE_F106L', 'GIONEE_F106L', 103);
INSERT INTO `web_brand_model` VALUES (1031083, 2, 'GIONEE_GIONEEGN5007L', 'GIONEE_GIONEEGN5007L', 103);
INSERT INTO `web_brand_model` VALUES (1031084, 2, 'GIONEE_GN3002', 'GIONEE_GN3002', 103);
INSERT INTO `web_brand_model` VALUES (1031085, 2, 'GIONEE F109N', 'GIONEE F109N', 103);
INSERT INTO `web_brand_model` VALUES (1031086, 2, 'GIONEE_GIONEES10B', 'GIONEE_GIONEES10B', 103);
INSERT INTO `web_brand_model` VALUES (1031087, 2, 'GIONEE_S9L', 'GIONEE_S9L', 103);
INSERT INTO `web_brand_model` VALUES (1031088, 2, 'GIONEE_M6SPLUS', 'GIONEE_M6SPLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031089, 2, 'GIONEE_GIONEEF6L', 'GIONEE_GIONEEF6L', 103);
INSERT INTO `web_brand_model` VALUES (1031090, 2, 'GN3002', 'GN3002', 103);
INSERT INTO `web_brand_model` VALUES (1031091, 2, 'GN3003L', 'GN3003L', 103);
INSERT INTO `web_brand_model` VALUES (1031092, 2, 'M7L', 'M7L', 103);
INSERT INTO `web_brand_model` VALUES (1031093, 2, 'GIONEE_F100SL', 'GIONEE_F100SL', 103);
INSERT INTO `web_brand_model` VALUES (1031094, 2, 'GIONEE_GIONEES10BL', 'GIONEE_GIONEES10BL', 103);
INSERT INTO `web_brand_model` VALUES (1031095, 2, 'GIONEE S11', 'GIONEE S11', 103);
INSERT INTO `web_brand_model` VALUES (1031096, 2, 'GN5007L', 'GN5007L', 103);
INSERT INTO `web_brand_model` VALUES (1031097, 2, 'GN5002', 'GN5002', 103);
INSERT INTO `web_brand_model` VALUES (1031098, 2, 'GIONEE_GIONEES11', 'GIONEE_GIONEES11', 103);
INSERT INTO `web_brand_model` VALUES (1031099, 2, 'F6L', 'F6L', 103);
INSERT INTO `web_brand_model` VALUES (1031100, 2, 'F9', 'F9', 103);
INSERT INTO `web_brand_model` VALUES (1031101, 2, 'GIONEE_GN5001S', 'GIONEE_GN5001S', 103);
INSERT INTO `web_brand_model` VALUES (1031102, 2, 'GIONEE GN5006', 'GIONEE GN5006', 103);
INSERT INTO `web_brand_model` VALUES (1031103, 2, 'GIONEEF109L', 'GIONEEF109L', 103);
INSERT INTO `web_brand_model` VALUES (1031104, 2, 'S10B', 'S10B', 103);
INSERT INTO `web_brand_model` VALUES (1031105, 2, 'GN5001', 'GN5001', 103);
INSERT INTO `web_brand_model` VALUES (1031106, 2, 'GIONEE_GN3003L', 'GIONEE_GN3003L', 103);
INSERT INTO `web_brand_model` VALUES (1031107, 2, 'GIONEE_F100', 'GIONEE_F100', 103);
INSERT INTO `web_brand_model` VALUES (1031108, 2, 'GIONEEF109', 'GIONEEF109', 103);
INSERT INTO `web_brand_model` VALUES (1031109, 2, 'GIONEE F205', 'GIONEE F205', 103);
INSERT INTO `web_brand_model` VALUES (1031110, 2, 'GIONEE F205L', 'GIONEE F205L', 103);
INSERT INTO `web_brand_model` VALUES (1031111, 2, 'GIONEE S11L', 'GIONEE S11L', 103);
INSERT INTO `web_brand_model` VALUES (1031112, 2, 'GN3002L', 'GN3002L', 103);
INSERT INTO `web_brand_model` VALUES (1031113, 2, 'GN152', 'GN152', 103);
INSERT INTO `web_brand_model` VALUES (1031114, 2, 'GIONEE_GIONEEGN5006', 'GIONEE_GIONEEGN5006', 103);
INSERT INTO `web_brand_model` VALUES (1031115, 2, 'GIONEE GN5001S', 'GIONEE GN5001S', 103);
INSERT INTO `web_brand_model` VALUES (1031116, 2, 'GIONEE_GIONEES11L', 'GIONEE_GIONEES11L', 103);
INSERT INTO `web_brand_model` VALUES (1031117, 2, 'GIONEE_F100A', 'GIONEE_F100A', 103);
INSERT INTO `web_brand_model` VALUES (1031118, 2, 'GN5006', 'GN5006', 103);
INSERT INTO `web_brand_model` VALUES (1031119, 2, 'GIONEE_GIONEEF205', 'GIONEE_GIONEEF205', 103);
INSERT INTO `web_brand_model` VALUES (1031120, 2, 'GN9007', 'GN9007', 103);
INSERT INTO `web_brand_model` VALUES (1031121, 2, 'GN9010L', 'GN9010L', 103);
INSERT INTO `web_brand_model` VALUES (1031122, 2, 'GIONEE GN8003', 'GIONEE GN8003', 103);
INSERT INTO `web_brand_model` VALUES (1031123, 2, 'GIONEE_F105', 'GIONEE_F105', 103);
INSERT INTO `web_brand_model` VALUES (1031124, 2, 'GIONEE GN5005', 'GIONEE GN5005', 103);
INSERT INTO `web_brand_model` VALUES (1031125, 2, 'GIONEE_GIONEEF205L', 'GIONEE_GIONEEF205L', 103);
INSERT INTO `web_brand_model` VALUES (1031126, 2, 'GIONEE_M5', 'GIONEE_M5', 103);
INSERT INTO `web_brand_model` VALUES (1031127, 2, 'GIONEE GN8002S', 'GIONEE GN8002S', 103);
INSERT INTO `web_brand_model` VALUES (1031128, 2, 'GIONEE_GIONEEF109L', 'GIONEE_GIONEEF109L', 103);
INSERT INTO `web_brand_model` VALUES (1031129, 2, 'GIONEE_GIONEEF109', 'GIONEE_GIONEEF109', 103);
INSERT INTO `web_brand_model` VALUES (1031130, 2, 'GIONEE_GN9007', 'GIONEE_GN9007', 103);
INSERT INTO `web_brand_model` VALUES (1031131, 2, 'GIONEE_GN3001L', 'GIONEE_GN3001L', 103);
INSERT INTO `web_brand_model` VALUES (1031132, 2, 'GIONEE F100S', 'GIONEE F100S', 103);
INSERT INTO `web_brand_model` VALUES (1031133, 2, 'GIONEE_F100B', 'GIONEE_F100B', 103);
INSERT INTO `web_brand_model` VALUES (1031134, 2, 'GIONEE GN5005L', 'GIONEE GN5005L', 103);
INSERT INTO `web_brand_model` VALUES (1031135, 2, 'GIONEE_GN3002L', 'GIONEE_GN3002L', 103);
INSERT INTO `web_brand_model` VALUES (1031136, 2, 'GIONEE F100L', 'GIONEE F100L', 103);
INSERT INTO `web_brand_model` VALUES (1031137, 2, 'GIONEE GN5003', 'GIONEE GN5003', 103);
INSERT INTO `web_brand_model` VALUES (1031138, 2, 'GIONEES11', 'GIONEES11', 103);
INSERT INTO `web_brand_model` VALUES (1031139, 2, 'GIONEE S9', 'GIONEE S9', 103);
INSERT INTO `web_brand_model` VALUES (1031140, 2, 'GIONEE_GN5002', 'GIONEE_GN5002', 103);
INSERT INTO `web_brand_model` VALUES (1031141, 2, 'GN9006', 'GN9006', 103);
INSERT INTO `web_brand_model` VALUES (1031142, 2, 'GIONEE_GN9010L', 'GIONEE_GN9010L', 103);
INSERT INTO `web_brand_model` VALUES (1031143, 2, 'GN8001L', 'GN8001L', 103);
INSERT INTO `web_brand_model` VALUES (1031144, 2, 'GN3001L', 'GN3001L', 103);
INSERT INTO `web_brand_model` VALUES (1031145, 2, 'GIONEEGN5006', 'GIONEEGN5006', 103);
INSERT INTO `web_brand_model` VALUES (1031146, 2, 'GIONEEF109N', 'GIONEEF109N', 103);
INSERT INTO `web_brand_model` VALUES (1031147, 2, 'GIONEE GN5006L', 'GIONEE GN5006L', 103);
INSERT INTO `web_brand_model` VALUES (1031148, 2, 'GIONEE GN3003', 'GIONEE GN3003', 103);
INSERT INTO `web_brand_model` VALUES (1031149, 2, 'GN5001L', 'GN5001L', 103);
INSERT INTO `web_brand_model` VALUES (1031150, 2, 'GIONEE_GN9008', 'GIONEE_GN9008', 103);
INSERT INTO `web_brand_model` VALUES (1031151, 2, 'GIONEE F5', 'GIONEE F5', 103);
INSERT INTO `web_brand_model` VALUES (1031152, 2, 'GIONEE_GN152', 'GIONEE_GN152', 103);
INSERT INTO `web_brand_model` VALUES (1031153, 2, 'GIONEE F100', 'GIONEE F100', 103);
INSERT INTO `web_brand_model` VALUES (1031154, 2, 'GIONEEF205L', 'GIONEEF205L', 103);
INSERT INTO `web_brand_model` VALUES (1031155, 2, 'GIONEE_GN8001L', 'GIONEE_GN8001L', 103);
INSERT INTO `web_brand_model` VALUES (1031156, 2, 'GIONEE GN9010', 'GIONEE GN9010', 103);
INSERT INTO `web_brand_model` VALUES (1031157, 2, 'GIONEE M5', 'GIONEE M5', 103);
INSERT INTO `web_brand_model` VALUES (1031158, 2, 'GIONEE GN8001', 'GIONEE GN8001', 103);
INSERT INTO `web_brand_model` VALUES (1031159, 2, 'GIONEE F106', 'GIONEE F106', 103);
INSERT INTO `web_brand_model` VALUES (1031160, 2, 'GIONEE GN3001', 'GIONEE GN3001', 103);
INSERT INTO `web_brand_model` VALUES (1031161, 2, 'GIONEEF205', 'GIONEEF205', 103);
INSERT INTO `web_brand_model` VALUES (1031162, 2, 'GIONEE GN9011', 'GIONEE GN9011', 103);
INSERT INTO `web_brand_model` VALUES (1031163, 2, 'GIONEE F105', 'GIONEE F105', 103);
INSERT INTO `web_brand_model` VALUES (1031164, 2, 'GIONEE_GIONEEGN5006L', 'GIONEE_GIONEEGN5006L', 103);
INSERT INTO `web_brand_model` VALUES (1031165, 2, 'GIONEES11L', 'GIONEES11L', 103);
INSERT INTO `web_brand_model` VALUES (1031166, 2, 'GIONEE GN9012', 'GIONEE GN9012', 103);
INSERT INTO `web_brand_model` VALUES (1031167, 2, 'GIONEE GN8003L', 'GIONEE GN8003L', 103);
INSERT INTO `web_brand_model` VALUES (1031168, 2, 'GIONEE_GN9006', 'GIONEE_GN9006', 103);
INSERT INTO `web_brand_model` VALUES (1031169, 2, 'GN9008', 'GN9008', 103);
INSERT INTO `web_brand_model` VALUES (1031170, 2, 'GIONEE GN8002', 'GIONEE GN8002', 103);
INSERT INTO `web_brand_model` VALUES (1031171, 2, 'GN151', 'GN151', 103);
INSERT INTO `web_brand_model` VALUES (1031172, 2, 'GIONEE F103', 'GIONEE F103', 103);
INSERT INTO `web_brand_model` VALUES (1031173, 2, 'GIONEE F106L', 'GIONEE F106L', 103);
INSERT INTO `web_brand_model` VALUES (1031174, 2, 'GN5006L', 'GN5006L', 103);
INSERT INTO `web_brand_model` VALUES (1031175, 2, 'GIONEE GN5002', 'GIONEE GN5002', 103);
INSERT INTO `web_brand_model` VALUES (1031176, 2, 'GIONEE GN3002', 'GIONEE GN3002', 103);
INSERT INTO `web_brand_model` VALUES (1031177, 2, 'GIONEE M6SPLUS', 'GIONEE M6SPLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031178, 2, 'GIONEE GN3003L', 'GIONEE GN3003L', 103);
INSERT INTO `web_brand_model` VALUES (1031179, 2, 'GIONEE S9L', 'GIONEE S9L', 103);
INSERT INTO `web_brand_model` VALUES (1031180, 2, 'GIONEE_F103', 'GIONEE_F103', 103);
INSERT INTO `web_brand_model` VALUES (1031181, 2, 'GIONEE S11S', 'GIONEE S11S', 103);
INSERT INTO `web_brand_model` VALUES (1031182, 2, 'GIONEE GN5001', 'GIONEE GN5001', 103);
INSERT INTO `web_brand_model` VALUES (1031183, 2, 'GIONEE GN9006', 'GIONEE GN9006', 103);
INSERT INTO `web_brand_model` VALUES (1031184, 2, 'GIONEE F100A', 'GIONEE F100A', 103);
INSERT INTO `web_brand_model` VALUES (1031185, 2, 'GIONEE F100SL', 'GIONEE F100SL', 103);
INSERT INTO `web_brand_model` VALUES (1031186, 2, 'GIONEE_GIONEEF109N', 'GIONEE_GIONEEF109N', 103);
INSERT INTO `web_brand_model` VALUES (1031187, 2, 'GIONEE_M3', 'GIONEE_M3', 103);
INSERT INTO `web_brand_model` VALUES (1031188, 2, 'GIONEE_GN5001L', 'GIONEE_GN5001L', 103);
INSERT INTO `web_brand_model` VALUES (1031189, 2, 'GIONEE GN152', 'GIONEE GN152', 103);
INSERT INTO `web_brand_model` VALUES (1031190, 2, 'GIONEEGN5001S', 'GIONEEGN5001S', 103);
INSERT INTO `web_brand_model` VALUES (1031191, 2, 'GIONEE_GIONEES11S', 'GIONEE_GIONEES11S', 103);
INSERT INTO `web_brand_model` VALUES (1031192, 2, 'GN9000', 'GN9000', 103);
INSERT INTO `web_brand_model` VALUES (1031193, 2, 'GN9000L', 'GN9000L', 103);
INSERT INTO `web_brand_model` VALUES (1031194, 2, 'GIONEEGN5006L', 'GIONEEGN5006L', 103);
INSERT INTO `web_brand_model` VALUES (1031195, 2, 'GIONEEGN8003', 'GIONEEGN8003', 103);
INSERT INTO `web_brand_model` VALUES (1031196, 2, 'GIONEE M2017', 'GIONEE M2017', 103);
INSERT INTO `web_brand_model` VALUES (1031197, 2, 'GIONEE W909', 'GIONEE W909', 103);
INSERT INTO `web_brand_model` VALUES (1031198, 2, 'GIONEE F100B', 'GIONEE F100B', 103);
INSERT INTO `web_brand_model` VALUES (1031199, 2, 'GIONEE M3', 'GIONEE M3', 103);
INSERT INTO `web_brand_model` VALUES (1031200, 2, 'GIONEE GN3002L', 'GIONEE GN3002L', 103);
INSERT INTO `web_brand_model` VALUES (1031201, 2, 'GIONEE_GN5001', 'GIONEE_GN5001', 103);
INSERT INTO `web_brand_model` VALUES (1031202, 2, 'GIONEEGN5005', 'GIONEEGN5005', 103);
INSERT INTO `web_brand_model` VALUES (1031203, 2, 'GIONEEF100L', 'GIONEEF100L', 103);
INSERT INTO `web_brand_model` VALUES (1031204, 2, 'GN9005', 'GN9005', 103);
INSERT INTO `web_brand_model` VALUES (1031205, 2, 'GIONEEGN8002S', 'GIONEEGN8002S', 103);
INSERT INTO `web_brand_model` VALUES (1031206, 2, 'GIONEE GN3001L', 'GIONEE GN3001L', 103);
INSERT INTO `web_brand_model` VALUES (1031207, 2, 'GIONEE GN9010L', 'GIONEE GN9010L', 103);
INSERT INTO `web_brand_model` VALUES (1031208, 2, 'GIONEEGN5005L', 'GIONEEGN5005L', 103);
INSERT INTO `web_brand_model` VALUES (1031209, 2, 'GIONEE GN9007', 'GIONEE GN9007', 103);
INSERT INTO `web_brand_model` VALUES (1031210, 2, 'GIONEEF100S', 'GIONEEF100S', 103);
INSERT INTO `web_brand_model` VALUES (1031211, 2, 'GIONEE GN5001L', 'GIONEE GN5001L', 103);
INSERT INTO `web_brand_model` VALUES (1031212, 2, 'GIONEEGN9012', 'GIONEEGN9012', 103);
INSERT INTO `web_brand_model` VALUES (1031213, 2, 'GIONEEGN3003', 'GIONEEGN3003', 103);
INSERT INTO `web_brand_model` VALUES (1031214, 2, 'GIONEE S11SL', 'GIONEE S11SL', 103);
INSERT INTO `web_brand_model` VALUES (1031215, 2, 'GIONEEGN5003', 'GIONEEGN5003', 103);
INSERT INTO `web_brand_model` VALUES (1031216, 2, 'GIONEES9', 'GIONEES9', 103);
INSERT INTO `web_brand_model` VALUES (1031217, 2, 'GIONEEF105', 'GIONEEF105', 103);
INSERT INTO `web_brand_model` VALUES (1031218, 2, 'GIONEEF100', 'GIONEEF100', 103);
INSERT INTO `web_brand_model` VALUES (1031219, 2, 'GN810', 'GN810', 103);
INSERT INTO `web_brand_model` VALUES (1031220, 2, 'GIONEEGN8003L', 'GIONEEGN8003L', 103);
INSERT INTO `web_brand_model` VALUES (1031221, 2, 'GIONEEF5', 'GIONEEF5', 103);
INSERT INTO `web_brand_model` VALUES (1031222, 2, 'GIONEEGN3001', 'GIONEEGN3001', 103);
INSERT INTO `web_brand_model` VALUES (1031223, 2, 'GN9004', 'GN9004', 103);
INSERT INTO `web_brand_model` VALUES (1031224, 2, 'PGN611', 'PGN611', 103);
INSERT INTO `web_brand_model` VALUES (1031225, 2, 'GIONEE F103L', 'GIONEE F103L', 103);
INSERT INTO `web_brand_model` VALUES (1031226, 2, 'GIONEE GN9008', 'GIONEE GN9008', 103);
INSERT INTO `web_brand_model` VALUES (1031227, 2, 'GIONEE_F100SD', 'GIONEE_F100SD', 103);
INSERT INTO `web_brand_model` VALUES (1031228, 2, 'GIONEEF106', 'GIONEEF106', 103);
INSERT INTO `web_brand_model` VALUES (1031229, 2, 'GIONEEM5', 'GIONEEM5', 103);
INSERT INTO `web_brand_model` VALUES (1031230, 2, 'PGN522', 'PGN522', 103);
INSERT INTO `web_brand_model` VALUES (1031231, 2, 'GIONEE F103S', 'GIONEE F103S', 103);
INSERT INTO `web_brand_model` VALUES (1031232, 2, 'GIONEE GN8001L', 'GIONEE GN8001L', 103);
INSERT INTO `web_brand_model` VALUES (1031233, 2, 'GIONEE_M5L', 'GIONEE_M5L', 103);
INSERT INTO `web_brand_model` VALUES (1031234, 2, 'GIONEEF103', 'GIONEEF103', 103);
INSERT INTO `web_brand_model` VALUES (1031235, 2, 'GIONEEGN3003L', 'GIONEEGN3003L', 103);
INSERT INTO `web_brand_model` VALUES (1031236, 2, 'GIONEEGN5002', 'GIONEEGN5002', 103);
INSERT INTO `web_brand_model` VALUES (1031237, 2, 'GN708W', 'GN708W', 103);
INSERT INTO `web_brand_model` VALUES (1031238, 2, 'GIONEE F303', 'GIONEE F303', 103);
INSERT INTO `web_brand_model` VALUES (1031239, 2, 'GIONEEF106L', 'GIONEEF106L', 103);
INSERT INTO `web_brand_model` VALUES (1031240, 2, 'GIONEELY72', 'GIONEELY72', 103);
INSERT INTO `web_brand_model` VALUES (1031241, 2, 'GIONEES11S', 'GIONEES11S', 103);
INSERT INTO `web_brand_model` VALUES (1031242, 2, 'GN708T', 'GN708T', 103);
INSERT INTO `web_brand_model` VALUES (1031243, 2, 'GIONEEGN9010', 'GIONEEGN9010', 103);
INSERT INTO `web_brand_model` VALUES (1031244, 2, 'GIONEEGN9011', 'GIONEEGN9011', 103);
INSERT INTO `web_brand_model` VALUES (1031245, 2, 'GN715', 'GN715', 103);
INSERT INTO `web_brand_model` VALUES (1031246, 2, 'GIONEE M5L', 'GIONEE M5L', 103);
INSERT INTO `web_brand_model` VALUES (1031247, 2, 'GIONEE_GN9005', 'GIONEE_GN9005', 103);
INSERT INTO `web_brand_model` VALUES (1031248, 2, 'GIONEE_M3S', 'GIONEE_M3S', 103);
INSERT INTO `web_brand_model` VALUES (1031249, 2, 'GIONEEGN5001', 'GIONEEGN5001', 103);
INSERT INTO `web_brand_model` VALUES (1031250, 2, 'GIONEEGN8002', 'GIONEEGN8002', 103);
INSERT INTO `web_brand_model` VALUES (1031251, 2, 'GIONEES9L', 'GIONEES9L', 103);
INSERT INTO `web_brand_model` VALUES (1031252, 2, 'GIONEE W900S', 'GIONEE W900S', 103);
INSERT INTO `web_brand_model` VALUES (1031253, 2, 'GIONEE_F303', 'GIONEE_F303', 103);
INSERT INTO `web_brand_model` VALUES (1031254, 2, 'GIONEE_GIONEES11SL', 'GIONEE_GIONEES11SL', 103);
INSERT INTO `web_brand_model` VALUES (1031255, 2, 'GIONEEF100A', 'GIONEEF100A', 103);
INSERT INTO `web_brand_model` VALUES (1031256, 2, 'GIONEEF100SL', 'GIONEEF100SL', 103);
INSERT INTO `web_brand_model` VALUES (1031257, 2, 'GIONEEGN3002', 'GIONEEGN3002', 103);
INSERT INTO `web_brand_model` VALUES (1031258, 2, 'GIONEEGN8001', 'GIONEEGN8001', 103);
INSERT INTO `web_brand_model` VALUES (1031259, 2, 'GIONEEGN9006', 'GIONEEGN9006', 103);
INSERT INTO `web_brand_model` VALUES (1031260, 2, 'GIONEEM2017', 'GIONEEM2017', 103);
INSERT INTO `web_brand_model` VALUES (1031261, 2, 'GIONEEM6SPLUS', 'GIONEEM6SPLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031262, 2, 'GIONEEM7PLUS', 'GIONEEM7PLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031263, 2, 'GIONEEGN9007', 'GIONEEGN9007', 103);
INSERT INTO `web_brand_model` VALUES (1031264, 2, 'GIONEEM3', 'GIONEEM3', 103);
INSERT INTO `web_brand_model` VALUES (1031265, 2, 'GN150', 'GN150', 103);
INSERT INTO `web_brand_model` VALUES (1031266, 2, 'GN700T', 'GN700T', 103);
INSERT INTO `web_brand_model` VALUES (1031267, 2, 'GN706L', 'GN706L', 103);
INSERT INTO `web_brand_model` VALUES (1031268, 2, 'GN9002', 'GN9002', 103);
INSERT INTO `web_brand_model` VALUES (1031269, 2, 'T8PLUSML', 'T8PLUSML', 103);
INSERT INTO `web_brand_model` VALUES (1031270, 2, 'GIONEE A1', 'GIONEE A1', 103);
INSERT INTO `web_brand_model` VALUES (1031271, 2, 'GIONEE M7PLUS', 'GIONEE M7PLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031272, 2, 'GIONEE_F103L', 'GIONEE_F103L', 103);
INSERT INTO `web_brand_model` VALUES (1031273, 2, 'GIONEE_GIONEEM7PLUS', 'GIONEE_GIONEEM7PLUS', 103);
INSERT INTO `web_brand_model` VALUES (1031274, 2, 'GIONEEGN152', 'GIONEEGN152', 103);
INSERT INTO `web_brand_model` VALUES (1031275, 2, 'GIONEEGN3001L', 'GIONEEGN3001L', 103);
INSERT INTO `web_brand_model` VALUES (1031276, 2, 'GIONEEGN3002L', 'GIONEEGN3002L', 103);
INSERT INTO `web_brand_model` VALUES (1031277, 2, 'GIONEEGN708W', 'GIONEEGN708W', 103);
INSERT INTO `web_brand_model` VALUES (1031278, 2, 'GIONEEGN9008', 'GIONEEGN9008', 103);
INSERT INTO `web_brand_model` VALUES (1031279, 2, 'GIONEEGN9010L', 'GIONEEGN9010L', 103);
INSERT INTO `web_brand_model` VALUES (1031280, 2, 'GIONEES11SL', 'GIONEES11SL', 103);
INSERT INTO `web_brand_model` VALUES (1031281, 2, 'GIONEEW909', 'GIONEEW909', 103);
INSERT INTO `web_brand_model` VALUES (1031282, 2, 'GN136T', 'GN136T', 103);
INSERT INTO `web_brand_model` VALUES (1031283, 2, 'GN160', 'GN160', 103);
INSERT INTO `web_brand_model` VALUES (1031284, 2, 'GN180', 'GN180', 103);
INSERT INTO `web_brand_model` VALUES (1031285, 2, 'GN709L', 'GN709L', 103);
INSERT INTO `web_brand_model` VALUES (1031286, 2, 'GN800', 'GN800', 103);
INSERT INTO `web_brand_model` VALUES (1031287, 2, 'GN878', 'GN878', 103);
INSERT INTO `web_brand_model` VALUES (1031288, 2, 'GNF103', 'GNF103', 103);
INSERT INTO `web_brand_model` VALUES (1061000, 2, 'M7', 'M7', 106);
INSERT INTO `web_brand_model` VALUES (1061001, 2, 'HTCDESIRE830DUALSIM', 'HTCDESIRE830DUALSIM', 106);
INSERT INTO `web_brand_model` VALUES (1061002, 2, 'HTCDESIRE820SDUALSIM', 'HTCDESIRE820SDUALSIM', 106);
INSERT INTO `web_brand_model` VALUES (1061003, 2, 'HTCEVODESIGN4G', 'HTCEVODESIGN4G', 106);
INSERT INTO `web_brand_model` VALUES (1071000, 2, 'HUAWEITAG-AL00', 'HUAWEITAG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071001, 2, 'MHA-AL00', 'MHA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071002, 2, 'CUN-AL00', 'CUN-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071003, 2, 'BND-AL10', 'BND-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071004, 2, '4A', '4A', 107);
INSERT INTO `web_brand_model` VALUES (1071005, 2, 'HUAWEIMLA-AL10', 'HUAWEIMLA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071006, 2, 'HUAWEITAG-TL00', 'HUAWEITAG-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071007, 2, 'MYA-AL10', 'MYA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071008, 2, 'TRT-AL00A', 'TRT-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071009, 2, 'DIG-AL00', 'DIG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071010, 2, 'PRA-AL00X', 'PRA-AL00X', 107);
INSERT INTO `web_brand_model` VALUES (1071011, 2, 'HWI-AL00', 'HWI-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071012, 2, 'DUK-AL20', 'DUK-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071013, 2, 'CUN-TL00', 'CUN-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071014, 2, 'SLA-AL00', 'SLA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071015, 2, 'AL00', 'AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071016, 2, 'BLN-AL10', 'BLN-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071017, 2, 'HUAWEINXT-AL10', 'HUAWEINXT-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071018, 2, 'LND-AL30', 'LND-AL30', 107);
INSERT INTO `web_brand_model` VALUES (1071019, 2, 'BLN-AL40', 'BLN-AL40', 107);
INSERT INTO `web_brand_model` VALUES (1071020, 2, 'PRA-AL00', 'PRA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071021, 2, 'VTR-AL00', 'VTR-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071022, 2, 'HUAWEIRIO-AL00', 'HUAWEIRIO-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071023, 2, 'COL-AL10', 'COL-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071024, 2, 'EML-AL00', 'EML-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071025, 2, 'HUAWEICAZ-AL10', 'HUAWEICAZ-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071026, 2, 'FRD-AL10', 'FRD-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071027, 2, 'HUAWEITIT-TL00', 'HUAWEITIT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071028, 2, 'BKL-AL20', 'BKL-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071029, 2, 'KIW-AL10', 'KIW-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071030, 2, 'LDN-AL00', 'LDN-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071031, 2, 'ALP-AL00', 'ALP-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071032, 2, 'HUAWEITIT-AL00', 'HUAWEITIT-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071033, 2, 'WAS-AL00', 'WAS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071034, 2, 'STF-AL10', 'STF-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071035, 2, 'BND-AL00', 'BND-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071036, 2, 'VKY-AL00', 'VKY-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071037, 2, 'JSN-AL00', 'JSN-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071038, 2, 'DLI-AL10', 'DLI-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071039, 2, 'CAM-TL00', 'CAM-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071040, 2, 'BAC-AL00', 'BAC-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071041, 2, 'H60-L01', 'H60-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071042, 2, 'TL00', 'TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071043, 2, 'JSN-AL00A', 'JSN-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071044, 2, 'AL10', 'AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071045, 2, 'EVA-AL10', 'EVA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071046, 2, 'PAR-AL00', 'PAR-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071047, 2, 'TRT-AL00', 'TRT-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071048, 2, 'RNE-AL00', 'RNE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071049, 2, 'INE-AL00', 'INE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071050, 2, 'JMM-AL00', 'JMM-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071051, 2, 'BLA-AL00', 'BLA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071052, 2, 'STF-AL00', 'STF-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071053, 2, 'ANE-AL00', 'ANE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071054, 2, 'FLA-AL10', 'FLA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071055, 2, 'HMA-AL00', 'HMA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071056, 2, 'LLD-AL20', 'LLD-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071057, 2, 'LLD-AL00', 'LLD-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071058, 2, 'CHE1-CL20', 'CHE1-CL20', 107);
INSERT INTO `web_brand_model` VALUES (1071059, 2, 'KIW-TL00', 'KIW-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071060, 2, 'NEM-AL10', 'NEM-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071061, 2, 'LLD-AL10', 'LLD-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071062, 2, 'SCL-AL00', 'SCL-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071063, 2, 'LON-AL00', 'LON-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071064, 2, 'ATU-AL10', 'ATU-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071065, 2, 'CHM-TL00H', 'CHM-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071066, 2, 'JKM-AL00B', 'JKM-AL00B', 107);
INSERT INTO `web_brand_model` VALUES (1071067, 2, 'MYA-TL10', 'MYA-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071068, 2, 'DIG-TL10', 'DIG-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071069, 2, 'PLE-703L', 'PLE-703L', 107);
INSERT INTO `web_brand_model` VALUES (1071070, 2, 'PLK-AL10', 'PLK-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071071, 2, 'JDN-W09', 'JDN-W09', 107);
INSERT INTO `web_brand_model` VALUES (1071072, 2, 'SCL-TL00', 'SCL-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071073, 2, 'FIG-AL10', 'FIG-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071074, 2, 'CAM-AL00', 'CAM-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071075, 2, 'DUB-AL00', 'DUB-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071076, 2, 'JDN-AL00', 'JDN-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071077, 2, 'TRT-TL10A', 'TRT-TL10A', 107);
INSERT INTO `web_brand_model` VALUES (1071078, 2, 'BLN-TL10', 'BLN-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071079, 2, 'ATH-AL00', 'ATH-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071080, 2, 'BLN-AL20', 'BLN-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071081, 2, 'SLA-TL10', 'SLA-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071082, 2, 'LLD-AL30', 'LLD-AL30', 107);
INSERT INTO `web_brand_model` VALUES (1071083, 2, 'COR-AL10', 'COR-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071084, 2, 'JMM-AL10', 'JMM-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071085, 2, 'FLA-AL20', 'FLA-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071086, 2, 'PIC-AL00', 'PIC-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071087, 2, 'CHM-TL00', 'CHM-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071088, 2, 'NCE-AL10', 'NCE-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071089, 2, 'LYA-AL00', 'LYA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071090, 2, 'CLT-AL00', 'CLT-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071091, 2, 'HUAWEIP7-L07', 'HUAWEIP7-L07', 107);
INSERT INTO `web_brand_model` VALUES (1071092, 2, 'DUA-AL00', 'DUA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071093, 2, 'HUAWEIMT7-TL10', 'HUAWEIMT7-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071094, 2, 'JKM-AL00', 'JKM-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071095, 2, 'HUAWEIVNS-AL00', 'HUAWEIVNS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071096, 2, 'AUM-AL00', 'AUM-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071097, 2, 'EVA-AL00', 'EVA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071098, 2, 'LDN-AL20', 'LDN-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071099, 2, 'FRD-AL00', 'FRD-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071100, 2, 'AUM-AL20', 'AUM-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071101, 2, 'VIE-AL10', 'VIE-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071102, 2, 'PE-TL20', 'PE-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071103, 2, 'KIW-TL00H', 'KIW-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071104, 2, 'HUAWEI', 'HUAWEI', 107);
INSERT INTO `web_brand_model` VALUES (1071105, 2, 'VCE-AL00', 'VCE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071106, 2, 'PCT-AL10', 'PCT-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071107, 2, 'PLK-TL01H', 'PLK-TL01H', 107);
INSERT INTO `web_brand_model` VALUES (1071108, 2, 'NCE-TL10', 'NCE-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071109, 2, 'PRA-TL10', 'PRA-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071110, 2, 'TRT-TL10', 'TRT-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071111, 2, 'BKK-AL10', 'BKK-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071112, 2, '4G_V9', '4G_V9', 107);
INSERT INTO `web_brand_model` VALUES (1071113, 2, 'BND-TL10', 'BND-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071114, 2, 'HRY-AL00A', 'HRY-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071115, 2, 'HUAWEIM2-801W', 'HUAWEIM2-801W', 107);
INSERT INTO `web_brand_model` VALUES (1071116, 2, 'BLN-AL30', 'BLN-AL30', 107);
INSERT INTO `web_brand_model` VALUES (1071117, 2, 'HUAWEIGRA-TL00', 'HUAWEIGRA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071118, 2, 'PE-TL10', 'PE-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071119, 2, 'KNT-AL10', 'KNT-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071120, 2, 'CHE-TL00H', 'CHE-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071121, 2, 'CHE2-TL00M', 'CHE2-TL00M', 107);
INSERT INTO `web_brand_model` VALUES (1071122, 2, 'SCL-TL00H', 'SCL-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071123, 2, 'ALE-TL00', 'ALE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071124, 2, 'LND-AL40', 'LND-AL40', 107);
INSERT INTO `web_brand_model` VALUES (1071125, 2, 'HUAWEIG7-TL00', 'HUAWEIG7-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071126, 2, 'HUAWEIP8MAX', 'HUAWEIP8MAX', 107);
INSERT INTO `web_brand_model` VALUES (1071127, 2, 'DLI-TL20', 'DLI-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071128, 2, 'NCE-AL00', 'NCE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071129, 2, 'ELE-AL00', 'ELE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071130, 2, 'HUAWEIGRA-UL10', 'HUAWEIGRA-UL10', 107);
INSERT INTO `web_brand_model` VALUES (1071131, 2, 'HWI-TL00', 'HWI-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071132, 2, 'EDI-AL10', 'EDI-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071133, 2, 'CAM-TL00H', 'CAM-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071134, 2, 'KNT-AL20', 'KNT-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071135, 2, 'ALE-UL00', 'ALE-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071136, 2, 'EVA-TL00', 'EVA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071137, 2, 'ARE-AL00', 'ARE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071138, 2, 'ARS-AL00', 'ARS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071139, 2, 'HUAWEIMT7-CL00', 'HUAWEIMT7-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071140, 2, 'HUAWEICAZ-TL20', 'HUAWEICAZ-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071141, 2, 'HUAWEITIT-CL00', 'HUAWEITIT-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071142, 2, 'DRA-AL00', 'DRA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071143, 2, 'HUAWEINXT-TL00', 'HUAWEINXT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071144, 2, 'HUAWEIMT7-TL00', 'HUAWEIMT7-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071145, 2, 'EVR-AL00', 'EVR-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071146, 2, 'FLA-TL10', 'FLA-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071147, 2, 'HUAWEIVNS-TL00', 'HUAWEIVNS-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071148, 2, 'BKK-AL00', 'BKK-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071149, 2, 'CHE2-TL00', 'CHE2-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071150, 2, 'CHE-TL00', 'CHE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071151, 2, 'HUAWEIM2-803L', 'HUAWEIM2-803L', 107);
INSERT INTO `web_brand_model` VALUES (1071152, 2, 'FIG-AL00', 'FIG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071153, 2, 'PE-TL00M', 'PE-TL00M', 107);
INSERT INTO `web_brand_model` VALUES (1071154, 2, 'RVL-AL09', 'RVL-AL09', 107);
INSERT INTO `web_brand_model` VALUES (1071155, 2, 'HUAWEIRIO-TL00', 'HUAWEIRIO-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071156, 2, 'WAS-TL10', 'WAS-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071157, 2, 'AL20', 'AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071158, 2, 'HUAWEIMLA-TL10', 'HUAWEIMLA-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071159, 2, 'FIG-TL10', 'FIG-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071160, 2, 'JKM-TL00', 'JKM-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071161, 2, 'JKM-AL00A', 'JKM-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071162, 2, 'SNE-AL00', 'SNE-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071163, 2, 'HUAWEIP7-L09', 'HUAWEIP7-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071164, 2, 'ANE-TL00', 'ANE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071165, 2, 'JAT-AL00', 'JAT-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071166, 2, 'HUAWEICRR-UL00', 'HUAWEICRR-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071167, 2, 'ATU-TL10', 'ATU-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071168, 2, 'LDN-TL20', 'LDN-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071169, 2, 'HUAWEISC-UL10', 'HUAWEISC-UL10', 107);
INSERT INTO `web_brand_model` VALUES (1071170, 2, 'HUAWEIG750-T01', 'HUAWEIG750-T01', 107);
INSERT INTO `web_brand_model` VALUES (1071171, 2, 'BAC-TL00', 'BAC-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071172, 2, 'CLT-AL01', 'CLT-AL01', 107);
INSERT INTO `web_brand_model` VALUES (1071173, 2, 'BKL-AL00', 'BKL-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071174, 2, 'HUAWEIALE-CL00', 'HUAWEIALE-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071175, 2, 'BTV-W09', 'BTV-W09', 107);
INSERT INTO `web_brand_model` VALUES (1071176, 2, 'DUB-TL00', 'DUB-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071177, 2, 'HUAWEIG628-TL00', 'HUAWEIG628-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071178, 2, 'HUAWEIG7-UL20', 'HUAWEIG7-UL20', 107);
INSERT INTO `web_brand_model` VALUES (1071179, 2, 'HUAWEIGRA-CL00', 'HUAWEIGRA-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071180, 2, 'HUAWEITIT-CL10', 'HUAWEITIT-CL10', 107);
INSERT INTO `web_brand_model` VALUES (1071181, 2, 'HUAWEITAG-CL00', 'HUAWEITAG-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071182, 2, 'AUM-TL20', 'AUM-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071183, 2, 'TNY-AL00', 'TNY-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071184, 2, 'G621-TL00', 'G621-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071185, 2, 'HRY-AL00', 'HRY-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071186, 2, 'HONOR', 'HONOR', 107);
INSERT INTO `web_brand_model` VALUES (1071187, 2, 'HUAWEIRIO-UL00', 'HUAWEIRIO-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071188, 2, 'INE-TL00', 'INE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071189, 2, 'VTR-TL00', 'VTR-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071190, 2, 'HUAWEIGRA-UL00', 'HUAWEIGRA-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071191, 2, 'MAR-AL00', 'MAR-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071192, 2, 'LND-TL40', 'LND-TL40', 107);
INSERT INTO `web_brand_model` VALUES (1071193, 2, 'COR-AL00', 'COR-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071194, 2, 'HUAWEICAZ-TL10', 'HUAWEICAZ-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071195, 2, 'VOG-AL00', 'VOG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071196, 2, 'JSN-TL00', 'JSN-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071197, 2, 'HUAWEIM2-A01W', 'HUAWEIM2-A01W', 107);
INSERT INTO `web_brand_model` VALUES (1071198, 2, 'CAM-UL00', 'CAM-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071199, 2, 'BTV-DL09', 'BTV-DL09', 107);
INSERT INTO `web_brand_model` VALUES (1071200, 2, 'HUAWEIC8818', 'HUAWEIC8818', 107);
INSERT INTO `web_brand_model` VALUES (1071201, 2, 'MATE8', 'MATE8', 107);
INSERT INTO `web_brand_model` VALUES (1071202, 2, 'HUAWEINXT-DL00', 'HUAWEINXT-DL00', 107);
INSERT INTO `web_brand_model` VALUES (1071203, 2, 'ALP-TL00', 'ALP-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071204, 2, 'CPN-AL00', 'CPN-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071205, 2, 'VOG-AL10', 'VOG-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071206, 2, 'PIC-TL00', 'PIC-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071207, 2, 'DUA-TL00', 'DUA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071208, 2, 'NEM-TL00', 'NEM-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071209, 2, 'MHA-TL00', 'MHA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071210, 2, 'HUAWEIMLA-AL00', 'HUAWEIMLA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071211, 2, 'DUB-AL20', 'DUB-AL20', 107);
INSERT INTO `web_brand_model` VALUES (1071212, 2, 'LDN-TL00', 'LDN-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071213, 2, 'HUAWEIM2-A01L', 'HUAWEIM2-A01L', 107);
INSERT INTO `web_brand_model` VALUES (1071214, 2, 'TIT-AL00', 'TIT-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071215, 2, 'EML-TL00', 'EML-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071216, 2, 'ALPS_4G', 'ALPS_4G', 107);
INSERT INTO `web_brand_model` VALUES (1071217, 2, 'LYA-AL10', 'LYA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071218, 2, 'LLD-TL10', 'LLD-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071219, 2, 'MLA-TL00', 'MLA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071220, 2, 'MLA-AL00', 'MLA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071221, 2, 'VNS-DL00', 'VNS-DL00', 107);
INSERT INTO `web_brand_model` VALUES (1071222, 2, 'HUAWEIGRA-CL10', 'HUAWEIGRA-CL10', 107);
INSERT INTO `web_brand_model` VALUES (1071223, 2, 'MLA-UL00', 'MLA-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071224, 2, 'HMA-TL00', 'HMA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071225, 2, 'HUAWEIVNS-DL00', 'HUAWEIVNS-DL00', 107);
INSERT INTO `web_brand_model` VALUES (1071226, 2, 'PLK-TL00', 'PLK-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071227, 2, 'ATH-TL00H', 'ATH-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071228, 2, 'RIO-AL00', 'RIO-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071229, 2, 'GRA-TL00', 'GRA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071230, 2, 'TAG-TL00', 'TAG-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071231, 2, 'BKL-TL10', 'BKL-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071232, 2, 'RIO-UL00', 'RIO-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071233, 2, 'HUAWEIC199', 'HUAWEIC199', 107);
INSERT INTO `web_brand_model` VALUES (1071234, 2, 'DUK-TL30', 'DUK-TL30', 107);
INSERT INTO `web_brand_model` VALUES (1071235, 2, 'MT7-TL00', 'MT7-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071236, 2, 'RIO-TL00', 'RIO-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071237, 2, 'TAG-AL00', 'TAG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071238, 2, 'NXT-AL10', 'NXT-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071239, 2, 'VNS-TL00', 'VNS-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071240, 2, 'JMM-TL10', 'JMM-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071241, 2, 'POT-AL00A', 'POT-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071242, 2, 'Y635-TL00', 'Y635-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071243, 2, 'BAH-AL00', 'BAH-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071244, 2, 'STF-TL10', 'STF-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071245, 2, 'VKY-TL00', 'VKY-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071246, 2, 'NXT-TL00', 'NXT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071247, 2, 'G628-TL00', 'G628-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071248, 2, 'AL00A', 'AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071249, 2, 'HUAWEINXT-CL00', 'HUAWEINXT-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071250, 2, 'MLA-AL10', 'MLA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071251, 2, 'TIT-TL00', 'TIT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071252, 2, 'VNS-AL00', 'VNS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071253, 2, 'HUAWEIP7-L00', 'HUAWEIP7-L00', 107);
INSERT INTO `web_brand_model` VALUES (1071254, 2, 'HUAWEIB199', 'HUAWEIB199', 107);
INSERT INTO `web_brand_model` VALUES (1071255, 2, 'ARE-AL10', 'ARE-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071256, 2, 'HUAWEIG750-T00', 'HUAWEIG750-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071257, 2, 'RIO', 'RIO', 107);
INSERT INTO `web_brand_model` VALUES (1071258, 2, 'LDN-AL10', 'LDN-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071259, 2, 'BLN-TL00', 'BLN-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071260, 2, 'NEM-TL00H', 'NEM-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071261, 2, 'HUAWEIMLA-TL00', 'HUAWEIMLA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071262, 2, 'HUAWEIG629-UL00', 'HUAWEIG629-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071263, 2, 'PAR-TL00', 'PAR-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071264, 2, 'DRA-TL00', 'DRA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071265, 2, 'HUAWEICRR-CL00', 'HUAWEICRR-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071266, 2, 'SHT-AL09', 'SHT-AL09', 107);
INSERT INTO `web_brand_model` VALUES (1071267, 2, 'AL30', 'AL30', 107);
INSERT INTO `web_brand_model` VALUES (1071268, 2, 'BKK-TL00', 'BKK-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071269, 2, 'HUAWEIMT2-L01', 'HUAWEIMT2-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071270, 2, 'COL-TL10', 'COL-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071271, 2, 'FIG-TL00', 'FIG-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071272, 2, 'NTS-AL00', 'NTS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071273, 2, 'HRY-AL00TA', 'HRY-AL00TA', 107);
INSERT INTO `web_brand_model` VALUES (1071274, 2, 'HUAWEIY560-CL00', 'HUAWEIY560-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071275, 2, 'AL00B', 'AL00B', 107);
INSERT INTO `web_brand_model` VALUES (1071276, 2, 'NEO-AL00', 'NEO-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071277, 2, 'HONORH30-L01', 'HONORH30-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071278, 2, 'KNT-TL10', 'KNT-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071279, 2, 'HONORH30-L01M', 'HONORH30-L01M', 107);
INSERT INTO `web_brand_model` VALUES (1071280, 2, 'HUAWEIC8817E', 'HUAWEIC8817E', 107);
INSERT INTO `web_brand_model` VALUES (1071281, 2, 'HUAWEIC199S', 'HUAWEIC199S', 107);
INSERT INTO `web_brand_model` VALUES (1071282, 2, 'HUAWEIY635-TL00', 'HUAWEIY635-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071283, 2, 'BLA-TL00', 'BLA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071284, 2, 'HUAWEIRIO-CL00', 'HUAWEIRIO-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071285, 2, 'MRD-AL00', 'MRD-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071286, 2, 'AGS2-AL00', 'AGS2-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071287, 2, 'HUAWEISC-CL00', 'HUAWEISC-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071288, 2, 'BAH2-AL10', 'BAH2-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071289, 2, 'RNE-L22', 'RNE-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071290, 2, 'HUAWEIC8816', 'HUAWEIC8816', 107);
INSERT INTO `web_brand_model` VALUES (1071291, 2, 'ATH-TL00', 'ATH-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071292, 2, 'JAT-TL00', 'JAT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071293, 2, 'CMR-AL09', 'CMR-AL09', 107);
INSERT INTO `web_brand_model` VALUES (1071294, 2, 'SLA', 'SLA', 107);
INSERT INTO `web_brand_model` VALUES (1071295, 2, 'ARS-TL00', 'ARS-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071296, 2, 'HUAWEINXT-L29', 'HUAWEINXT-L29', 107);
INSERT INTO `web_brand_model` VALUES (1071297, 2, 'HUAWEIY635-CL00', 'HUAWEIY635-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071298, 2, 'HUAWEIMLA-UL00', 'HUAWEIMLA-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071299, 2, 'AL00X', 'AL00X', 107);
INSERT INTO `web_brand_model` VALUES (1071300, 2, 'HUAWEICRR-UL20', 'HUAWEICRR-UL20', 107);
INSERT INTO `web_brand_model` VALUES (1071301, 2, 'HUAWEIG610-T11', 'HUAWEIG610-T11', 107);
INSERT INTO `web_brand_model` VALUES (1071302, 2, 'HUAWEIG750-T20', 'HUAWEIG750-T20', 107);
INSERT INTO `web_brand_model` VALUES (1071303, 2, 'HUAWEIG610-U00', 'HUAWEIG610-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071304, 2, 'LON-AL00-PD', 'LON-AL00-PD', 107);
INSERT INTO `web_brand_model` VALUES (1071305, 2, 'RNE', 'RNE', 107);
INSERT INTO `web_brand_model` VALUES (1071306, 2, 'LYA-AL00P', 'LYA-AL00P', 107);
INSERT INTO `web_brand_model` VALUES (1071307, 2, 'LYA-TL00', 'LYA-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071308, 2, 'HONORH30-L02', 'HONORH30-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071309, 2, 'VCE-TL00', 'VCE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071310, 2, 'HUAWEIG730-T00', 'HUAWEIG730-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071311, 2, 'AL40', 'AL40', 107);
INSERT INTO `web_brand_model` VALUES (1071312, 2, 'HUAWEIRIO-L01', 'HUAWEIRIO-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071313, 2, 'HUAWEIG730-U00', 'HUAWEIG730-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071314, 2, 'ALP-L29', 'ALP-L29', 107);
INSERT INTO `web_brand_model` VALUES (1071315, 2, 'RNE-L21', 'RNE-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071316, 2, 'AGS2-AL00HN', 'AGS2-AL00HN', 107);
INSERT INTO `web_brand_model` VALUES (1071317, 2, 'MAR-TL00', 'MAR-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071318, 2, 'HUAWEIC8816D', 'HUAWEIC8816D', 107);
INSERT INTO `web_brand_model` VALUES (1071319, 2, 'Y105-TL', 'Y105-TL', 107);
INSERT INTO `web_brand_model` VALUES (1071320, 2, 'CLT-TL00', 'CLT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071321, 2, 'HRY-AL00T', 'HRY-AL00T', 107);
INSERT INTO `web_brand_model` VALUES (1071322, 2, 'HUAWEIP6-C00', 'HUAWEIP6-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071323, 2, 'HUAWEIVNS-L31', 'HUAWEIVNS-L31', 107);
INSERT INTO `web_brand_model` VALUES (1071324, 2, 'HUAWEI CAZ-AL10', 'HUAWEI CAZ-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071325, 2, 'HUAWEIG730-L075', 'HUAWEIG730-L075', 107);
INSERT INTO `web_brand_model` VALUES (1071326, 2, 'ARE-TL00', 'ARE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071327, 2, 'HUAWEIP6-T00', 'HUAWEIP6-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071328, 2, 'LDN-TL10', 'LDN-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071329, 2, 'HUAWEITIT', 'HUAWEITIT', 107);
INSERT INTO `web_brand_model` VALUES (1071330, 2, 'HUAWEINXT', 'HUAWEINXT', 107);
INSERT INTO `web_brand_model` VALUES (1071331, 2, 'HRY-TL00', 'HRY-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071332, 2, 'ELE-TL00', 'ELE-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071333, 2, 'HUAWEIMLA', 'HUAWEIMLA', 107);
INSERT INTO `web_brand_model` VALUES (1071334, 2, 'HUAWEITAG', 'HUAWEITAG', 107);
INSERT INTO `web_brand_model` VALUES (1071335, 2, 'COR-TL10', 'COR-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071336, 2, 'CLT-TL01', 'CLT-TL01', 107);
INSERT INTO `web_brand_model` VALUES (1071337, 2, 'HUAWEIMT7-UL00', 'HUAWEIMT7-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071338, 2, 'SLA-AL10', 'SLA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071339, 2, 'ALE-L21', 'ALE-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071340, 2, 'CHE2-TL00H', 'CHE2-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071341, 2, 'DUB-AL00A', 'DUB-AL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071342, 2, 'HUAWEIG700-U00', 'HUAWEIG700-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071343, 2, 'HUAWEIC8815', 'HUAWEIC8815', 107);
INSERT INTO `web_brand_model` VALUES (1071344, 2, 'HUAWEIP6S-U06', 'HUAWEIP6S-U06', 107);
INSERT INTO `web_brand_model` VALUES (1071345, 2, 'CLT-AL00L', 'CLT-AL00L', 107);
INSERT INTO `web_brand_model` VALUES (1071346, 2, 'HUAWEIC8813Q', 'HUAWEIC8813Q', 107);
INSERT INTO `web_brand_model` VALUES (1071347, 2, 'HUAWEIY511-T00', 'HUAWEIY511-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071348, 2, 'G621-TL00M', 'G621-TL00M', 107);
INSERT INTO `web_brand_model` VALUES (1071349, 2, 'HUAWEICAZ', 'HUAWEICAZ', 107);
INSERT INTO `web_brand_model` VALUES (1071350, 2, 'AL01', 'AL01', 107);
INSERT INTO `web_brand_model` VALUES (1071351, 2, 'HUAWEIP7-L05', 'HUAWEIP7-L05', 107);
INSERT INTO `web_brand_model` VALUES (1071352, 2, 'HUAWEIMT2-C00', 'HUAWEIMT2-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071353, 2, 'HUAWEI-MEDIAPAD', 'HUAWEI-MEDIAPAD', 107);
INSERT INTO `web_brand_model` VALUES (1071354, 2, 'HUAWEIVNS-L21', 'HUAWEIVNS-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071355, 2, 'HM-I506-TL', 'HM-I506-TL', 107);
INSERT INTO `web_brand_model` VALUES (1071356, 2, 'MRD-TL00', 'MRD-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071357, 2, 'PCT-TL10', 'PCT-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071358, 2, 'POT-TL00A', 'POT-TL00A', 107);
INSERT INTO `web_brand_model` VALUES (1071359, 2, 'HUAWEIG700-T00', 'HUAWEIG700-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071360, 2, 'HUAWEIM2', 'HUAWEIM2', 107);
INSERT INTO `web_brand_model` VALUES (1071361, 2, 'HUAWEIMT2-L05', 'HUAWEIMT2-L05', 107);
INSERT INTO `web_brand_model` VALUES (1071362, 2, 'HUAWEIC8812', 'HUAWEIC8812', 107);
INSERT INTO `web_brand_model` VALUES (1071363, 2, 'VOG-TL00', 'VOG-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071364, 2, 'HUAWEIGRA-L09', 'HUAWEIGRA-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071365, 2, 'HUAWEIP20PRO', 'HUAWEIP20PRO', 107);
INSERT INTO `web_brand_model` VALUES (1071366, 2, 'HUAWEIEH880', 'HUAWEIEH880', 107);
INSERT INTO `web_brand_model` VALUES (1071367, 2, 'HUAWEIMAIMANG5', 'HUAWEIMAIMANG5', 107);
INSERT INTO `web_brand_model` VALUES (1071368, 2, 'HUAWEIMATE20', 'HUAWEIMATE20', 107);
INSERT INTO `web_brand_model` VALUES (1071369, 2, 'HUAWEIP10PLUS', 'HUAWEIP10PLUS', 107);
INSERT INTO `web_brand_model` VALUES (1071370, 2, 'PAR-TL20', 'PAR-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071371, 2, 'HUAWEIG660-L075', 'HUAWEIG660-L075', 107);
INSERT INTO `web_brand_model` VALUES (1071372, 2, 'HUAWEIMATE9', 'HUAWEIMATE9', 107);
INSERT INTO `web_brand_model` VALUES (1071373, 2, 'HUAWEIG730-C00', 'HUAWEIG730-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071374, 2, 'HUAWEIA199', 'HUAWEIA199', 107);
INSERT INTO `web_brand_model` VALUES (1071375, 2, 'HUAWEIG6-C00', 'HUAWEIG6-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071376, 2, 'HUAWEINOVA', 'HUAWEINOVA', 107);
INSERT INTO `web_brand_model` VALUES (1071377, 2, 'HUAWEIP9', 'HUAWEIP9', 107);
INSERT INTO `web_brand_model` VALUES (1071378, 2, 'HUAWEIY523-L176', 'HUAWEIY523-L176', 107);
INSERT INTO `web_brand_model` VALUES (1071379, 2, 'HUAWEIMT7', 'HUAWEIMT7', 107);
INSERT INTO `web_brand_model` VALUES (1071380, 2, 'HUAWEIP10', 'HUAWEIP10', 107);
INSERT INTO `web_brand_model` VALUES (1071381, 2, 'HUAWEICRR-L09', 'HUAWEICRR-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071382, 2, 'HUAWEIMATE9PRO', 'HUAWEIMATE9PRO', 107);
INSERT INTO `web_brand_model` VALUES (1071383, 2, 'MSM8916FORARM64', 'MSM8916FORARM64', 107);
INSERT INTO `web_brand_model` VALUES (1071384, 2, 'HUAWEIU9508', 'HUAWEIU9508', 107);
INSERT INTO `web_brand_model` VALUES (1071385, 2, 'HUAWEIVNS', 'HUAWEIVNS', 107);
INSERT INTO `web_brand_model` VALUES (1071386, 2, 'HUAWEIXIANG7PLUS', 'HUAWEIXIANG7PLUS', 107);
INSERT INTO `web_brand_model` VALUES (1071387, 2, 'HUAWEICRR-CL20', 'HUAWEICRR-CL20', 107);
INSERT INTO `web_brand_model` VALUES (1071388, 2, 'HUAWEIG7', 'HUAWEIG7', 107);
INSERT INTO `web_brand_model` VALUES (1071389, 2, 'HUAWEIG9PLUS', 'HUAWEIG9PLUS', 107);
INSERT INTO `web_brand_model` VALUES (1071390, 2, 'HUAWEIGRA', 'HUAWEIGRA', 107);
INSERT INTO `web_brand_model` VALUES (1071391, 2, 'HUAWEIMT1-U06', 'HUAWEIMT1-U06', 107);
INSERT INTO `web_brand_model` VALUES (1071392, 2, 'HUAWEI GRA-UL00', 'HUAWEI GRA-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071393, 2, 'HUAWEIALE-L04', 'HUAWEIALE-L04', 107);
INSERT INTO `web_brand_model` VALUES (1071394, 2, 'HUAWEIKII-L21', 'HUAWEIKII-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071395, 2, 'HUAWEIMATE20PRO', 'HUAWEIMATE20PRO', 107);
INSERT INTO `web_brand_model` VALUES (1071396, 2, 'TNY-TL00', 'TNY-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071397, 2, 'HUAWEIG520-5000', 'HUAWEIG520-5000', 107);
INSERT INTO `web_brand_model` VALUES (1071398, 2, 'HUAWEIG716-L070', 'HUAWEIG716-L070', 107);
INSERT INTO `web_brand_model` VALUES (1071399, 2, 'HUAWEILUA-U22', 'HUAWEILUA-U22', 107);
INSERT INTO `web_brand_model` VALUES (1071400, 2, 'HUAWEIMATE10', 'HUAWEIMATE10', 107);
INSERT INTO `web_brand_model` VALUES (1071401, 2, 'HUAWEIXIANG6S', 'HUAWEIXIANG6S', 107);
INSERT INTO `web_brand_model` VALUES (1071402, 2, 'HUAWEIG610-T00', 'HUAWEIG610-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071403, 2, 'HUAWEIP6-U06', 'HUAWEIP6-U06', 107);
INSERT INTO `web_brand_model` VALUES (1071404, 2, 'HUAWEIRIO-L02', 'HUAWEIRIO-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071405, 2, 'HUAWEITAG-L22', 'HUAWEITAG-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071406, 2, 'HUAWEIG610-C00', 'HUAWEIG610-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071407, 2, 'HUAWEIMT2-L02', 'HUAWEIMT2-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071408, 2, 'HUAWEIXIANG6', 'HUAWEIXIANG6', 107);
INSERT INTO `web_brand_model` VALUES (1071409, 2, 'HUAWEI NXT-AL10', 'HUAWEI NXT-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071410, 2, 'HUAWEIMT7-L09', 'HUAWEIMT7-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071411, 2, 'HUAWEINOVA2', 'HUAWEINOVA2', 107);
INSERT INTO `web_brand_model` VALUES (1071412, 2, 'HUAWEIP20', 'HUAWEIP20', 107);
INSERT INTO `web_brand_model` VALUES (1071413, 2, 'HUAWEICAN-L11', 'HUAWEICAN-L11', 107);
INSERT INTO `web_brand_model` VALUES (1071414, 2, 'HUAWEIC8817L', 'HUAWEIC8817L', 107);
INSERT INTO `web_brand_model` VALUES (1071415, 2, 'HUAWEINOVA3', 'HUAWEINOVA3', 107);
INSERT INTO `web_brand_model` VALUES (1071416, 2, 'HUAWEIG6-T00', 'HUAWEIG6-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071417, 2, 'HUAWEIRIO', 'HUAWEIRIO', 107);
INSERT INTO `web_brand_model` VALUES (1071418, 2, 'HUAWEIY520-U03', 'HUAWEIY520-U03', 107);
INSERT INTO `web_brand_model` VALUES (1071419, 2, 'HUAWEIY541-U02', 'HUAWEIY541-U02', 107);
INSERT INTO `web_brand_model` VALUES (1071420, 2, 'EVR-TL00', 'EVR-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071421, 2, 'HUAWEI G610-T11', 'HUAWEI G610-T11', 107);
INSERT INTO `web_brand_model` VALUES (1071422, 2, 'HUAWEIMLA-L11', 'HUAWEIMLA-L11', 107);
INSERT INTO `web_brand_model` VALUES (1071423, 2, 'HUAWEIVNS-L22', 'HUAWEIVNS-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071424, 2, 'RNE-L23', 'RNE-L23', 107);
INSERT INTO `web_brand_model` VALUES (1071425, 2, 'HUAWEI MLA-AL10', 'HUAWEI MLA-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071426, 2, 'HUAWEI TAG-TL00', 'HUAWEI TAG-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071427, 2, 'HUAWEIMT7-J1', 'HUAWEIMT7-J1', 107);
INSERT INTO `web_brand_model` VALUES (1071428, 2, 'HUAWEIY360-U23', 'HUAWEIY360-U23', 107);
INSERT INTO `web_brand_model` VALUES (1071429, 2, 'HUAWEI MT7-TL00', 'HUAWEI MT7-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071430, 2, 'HUAWEI VNS-AL00', 'HUAWEI VNS-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071431, 2, 'HUAWEIG7-L11', 'HUAWEIG7-L11', 107);
INSERT INTO `web_brand_model` VALUES (1071432, 2, 'HUAWEIP7-L10', 'HUAWEIP7-L10', 107);
INSERT INTO `web_brand_model` VALUES (1071433, 2, 'HUAWEI TAG-AL00', 'HUAWEI TAG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071434, 2, 'HUAWEIHN3-U01', 'HUAWEIHN3-U01', 107);
INSERT INTO `web_brand_model` VALUES (1071435, 2, 'HUAWEIMT1-T00', 'HUAWEIMT1-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071436, 2, 'HUAWEITAG-L01', 'HUAWEITAG-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071437, 2, 'HUAWEIP9PLUS', 'HUAWEIP9PLUS', 107);
INSERT INTO `web_brand_model` VALUES (1071438, 2, 'HUAWEIY321-C00', 'HUAWEIY321-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071439, 2, 'SLA-L22', 'SLA-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071440, 2, 'G7-TL00', 'G7-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071441, 2, 'HUAWEIM2-801L', 'HUAWEIM2-801L', 107);
INSERT INTO `web_brand_model` VALUES (1071442, 2, 'HUAWEINMO-L31', 'HUAWEINMO-L31', 107);
INSERT INTO `web_brand_model` VALUES (1071443, 2, 'HUAWEIP7', 'HUAWEIP7', 107);
INSERT INTO `web_brand_model` VALUES (1071444, 2, 'HUAWEIY330-C00', 'HUAWEIY330-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071445, 2, 'HUAWEIY516-T00', 'HUAWEIY516-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071446, 2, 'HUAWEIY618-T00', 'HUAWEIY618-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071447, 2, 'HUAWEI CRR-UL00', 'HUAWEI CRR-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071448, 2, 'HUAWEIC8813DQ', 'HUAWEIC8813DQ', 107);
INSERT INTO `web_brand_model` VALUES (1071449, 2, 'HUAWEIG620-L72', 'HUAWEIG620-L72', 107);
INSERT INTO `web_brand_model` VALUES (1071450, 2, 'HUAWEIM2-802L', 'HUAWEIM2-802L', 107);
INSERT INTO `web_brand_model` VALUES (1071451, 2, 'HUAWEITIT-U02', 'HUAWEITIT-U02', 107);
INSERT INTO `web_brand_model` VALUES (1071452, 2, 'HUAWEIY518-T00', 'HUAWEIY518-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071453, 2, 'HUAWEIY535D-C00', 'HUAWEIY535D-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071454, 2, 'HUAWEIY600D-C00', 'HUAWEIY600D-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071455, 2, 'HUAWEI TIT-CL00', 'HUAWEI TIT-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071456, 2, 'HUAWEIC8813', 'HUAWEIC8813', 107);
INSERT INTO `web_brand_model` VALUES (1071457, 2, 'HUAWEIG520-0000', 'HUAWEIG520-0000', 107);
INSERT INTO `web_brand_model` VALUES (1071458, 2, 'HUAWEIG521-L076', 'HUAWEIG521-L076', 107);
INSERT INTO `web_brand_model` VALUES (1071459, 2, 'HUAWEIG6-U00', 'HUAWEIG6-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071460, 2, 'HUAWEIG750', 'HUAWEIG750', 107);
INSERT INTO `web_brand_model` VALUES (1071461, 2, 'HUAWEIMLA-L03', 'HUAWEIMLA-L03', 107);
INSERT INTO `web_brand_model` VALUES (1071462, 2, 'HUAWEIT8833', 'HUAWEIT8833', 107);
INSERT INTO `web_brand_model` VALUES (1071463, 2, 'HUAWEIY330-U11', 'HUAWEIY330-U11', 107);
INSERT INTO `web_brand_model` VALUES (1071464, 2, 'HUAWEIY600-U00', 'HUAWEIY600-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071465, 2, '4G_HUAWEI', '4G_HUAWEI', 107);
INSERT INTO `web_brand_model` VALUES (1071466, 2, 'HUAWEIALE', 'HUAWEIALE', 107);
INSERT INTO `web_brand_model` VALUES (1071467, 2, 'HUAWEICRR', 'HUAWEICRR', 107);
INSERT INTO `web_brand_model` VALUES (1071468, 2, 'HUAWEIG520-T10', 'HUAWEIG520-T10', 107);
INSERT INTO `web_brand_model` VALUES (1071469, 2, 'HUAWEIY320-T00', 'HUAWEIY320-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071470, 2, 'HUAWEIY610-U00', 'HUAWEIY610-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071471, 2, 'HUAWEI CAZ-TL10', 'HUAWEI CAZ-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071472, 2, 'HUAWEI G629-UL00', 'HUAWEI G629-UL00', 107);
INSERT INTO `web_brand_model` VALUES (1071473, 2, 'HUAWEI RIO-TL00', 'HUAWEI RIO-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071474, 2, 'HUAWEI SC-UL10', 'HUAWEI SC-UL10', 107);
INSERT INTO `web_brand_model` VALUES (1071475, 2, 'HUAWEICAN-L12', 'HUAWEICAN-L12', 107);
INSERT INTO `web_brand_model` VALUES (1071476, 2, 'HUAWEID2-6070', 'HUAWEID2-6070', 107);
INSERT INTO `web_brand_model` VALUES (1071477, 2, 'HUAWEINXT-L09', 'HUAWEINXT-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071478, 2, 'RNE-L01', 'RNE-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071479, 2, 'HUAWEI MLA-AL00', 'HUAWEI MLA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071480, 2, 'HUAWEI MT1-U06', 'HUAWEI MT1-U06', 107);
INSERT INTO `web_brand_model` VALUES (1071481, 2, 'HUAWEI TIT-TL00', 'HUAWEI TIT-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071482, 2, 'HUAWEI Y500-T00', 'HUAWEI Y500-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071483, 2, 'HUAWEI Y511-T00', 'HUAWEI Y511-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071484, 2, 'HUAWEIC8825D', 'HUAWEIC8825D', 107);
INSERT INTO `web_brand_model` VALUES (1071485, 2, 'HUAWEICAZ-AL00', 'HUAWEICAZ-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071486, 2, 'HUAWEICUN-L22', 'HUAWEICUN-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071487, 2, 'HUAWEID2-2010', 'HUAWEID2-2010', 107);
INSERT INTO `web_brand_model` VALUES (1071488, 2, 'HUAWEIG630-U00', 'HUAWEIG630-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071489, 2, 'HUAWEIT8950', 'HUAWEIT8950', 107);
INSERT INTO `web_brand_model` VALUES (1071490, 2, 'HUAWEIU8950D', 'HUAWEIU8950D', 107);
INSERT INTO `web_brand_model` VALUES (1071491, 2, 'HUAWEIY221-U03', 'HUAWEIY221-U03', 107);
INSERT INTO `web_brand_model` VALUES (1071492, 2, 'HUAWEIY625-U32', 'HUAWEIY625-U32', 107);
INSERT INTO `web_brand_model` VALUES (1071493, 2, 'RNE-L03', 'RNE-L03', 107);
INSERT INTO `web_brand_model` VALUES (1071494, 2, 'HONORH30', 'HONORH30', 107);
INSERT INTO `web_brand_model` VALUES (1071495, 2, 'HUAWEIC8813D', 'HUAWEIC8813D', 107);
INSERT INTO `web_brand_model` VALUES (1071496, 2, 'HUAWEIC8950D', 'HUAWEIC8950D', 107);
INSERT INTO `web_brand_model` VALUES (1071497, 2, 'HUAWEICAN-L01', 'HUAWEICAN-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071498, 2, 'HUAWEICUN-L23', 'HUAWEICUN-L23', 107);
INSERT INTO `web_brand_model` VALUES (1071499, 2, 'HUAWEIG606-T00', 'HUAWEIG606-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071500, 2, 'HUAWEIG730-U10', 'HUAWEIG730-U10', 107);
INSERT INTO `web_brand_model` VALUES (1071501, 2, 'HUAWEILYO-L01', 'HUAWEILYO-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071502, 2, 'HUAWEIP7-L12', 'HUAWEIP7-L12', 107);
INSERT INTO `web_brand_model` VALUES (1071503, 2, 'HUAWEISCC-U21', 'HUAWEISCC-U21', 107);
INSERT INTO `web_brand_model` VALUES (1071504, 2, 'HUAWEIVNS-CL00', 'HUAWEIVNS-CL00', 107);
INSERT INTO `web_brand_model` VALUES (1071505, 2, 'HUAWEIVNS-L23', 'HUAWEIVNS-L23', 107);
INSERT INTO `web_brand_model` VALUES (1071506, 2, 'HUAWEIVNS-L52', 'HUAWEIVNS-L52', 107);
INSERT INTO `web_brand_model` VALUES (1071507, 2, 'HUAWEIY336-U02', 'HUAWEIY336-U02', 107);
INSERT INTO `web_brand_model` VALUES (1071508, 2, 'HUAWEIY523-L076', 'HUAWEIY523-L076', 107);
INSERT INTO `web_brand_model` VALUES (1071509, 2, 'HONOR5C', 'HONOR5C', 107);
INSERT INTO `web_brand_model` VALUES (1071510, 2, 'HONOR9X', 'HONOR9X', 107);
INSERT INTO `web_brand_model` VALUES (1071511, 2, 'HUAWEI G610-U00', 'HUAWEI G610-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071512, 2, 'HUAWEI G750-T01', 'HUAWEI G750-T01', 107);
INSERT INTO `web_brand_model` VALUES (1071513, 2, 'HUAWEI P7-L09', 'HUAWEI P7-L09', 107);
INSERT INTO `web_brand_model` VALUES (1071514, 2, 'HUAWEIBLN-AL10', 'HUAWEIBLN-AL10', 107);
INSERT INTO `web_brand_model` VALUES (1071515, 2, 'HUAWEICUN-L21', 'HUAWEICUN-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071516, 2, 'HUAWEIG510-0010', 'HUAWEIG510-0010', 107);
INSERT INTO `web_brand_model` VALUES (1071517, 2, 'HUAWEIG615-U10', 'HUAWEIG615-U10', 107);
INSERT INTO `web_brand_model` VALUES (1071518, 2, 'HUAWEIG730-U27', 'HUAWEIG730-U27', 107);
INSERT INTO `web_brand_model` VALUES (1071519, 2, 'HUAWEIG750-U10', 'HUAWEIG750-U10', 107);
INSERT INTO `web_brand_model` VALUES (1071520, 2, 'HUAWEIG7-L01', 'HUAWEIG7-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071521, 2, 'HUAWEIKII-L23', 'HUAWEIKII-L23', 107);
INSERT INTO `web_brand_model` VALUES (1071522, 2, 'HUAWEIMT2', 'HUAWEIMT2', 107);
INSERT INTO `web_brand_model` VALUES (1071523, 2, 'HUAWEIT8951', 'HUAWEIT8951', 107);
INSERT INTO `web_brand_model` VALUES (1071524, 2, 'HUAWEIU8825D', 'HUAWEIU8825D', 107);
INSERT INTO `web_brand_model` VALUES (1071525, 2, 'HUAWEIY320-C00', 'HUAWEIY320-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071526, 2, 'HUAWEIY330-U05', 'HUAWEIY330-U05', 107);
INSERT INTO `web_brand_model` VALUES (1071527, 2, 'HUAWEIY360-U31', 'HUAWEIY360-U31', 107);
INSERT INTO `web_brand_model` VALUES (1071528, 2, 'HUAWEIY535-C00', 'HUAWEIY535-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071529, 2, 'HUAWEIY560-U02', 'HUAWEIY560-U02', 107);
INSERT INTO `web_brand_model` VALUES (1071530, 2, 'HUAWEIY600-U351', 'HUAWEIY600-U351', 107);
INSERT INTO `web_brand_model` VALUES (1071531, 2, 'RNE-L02', 'RNE-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071532, 2, 'SLA-L02', 'SLA-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071533, 2, 'BSLA', 'BSLA', 107);
INSERT INTO `web_brand_model` VALUES (1071534, 2, 'CAZ-TL20', 'CAZ-TL20', 107);
INSERT INTO `web_brand_model` VALUES (1071535, 2, 'GNA-AL00', 'GNA-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071536, 2, 'HBO-TL00H', 'HBO-TL00H', 107);
INSERT INTO `web_brand_model` VALUES (1071537, 2, 'HONOR H30-L01', 'HONOR H30-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071538, 2, 'HONOR4A', 'HONOR4A', 107);
INSERT INTO `web_brand_model` VALUES (1071539, 2, 'HUAWEI G610-C00', 'HUAWEI G610-C00', 107);
INSERT INTO `web_brand_model` VALUES (1071540, 2, 'HUAWEI G700-T00', 'HUAWEI G700-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071541, 2, 'HUAWEI G700-U00', 'HUAWEI G700-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071542, 2, 'HUAWEI G716-L070', 'HUAWEI G716-L070', 107);
INSERT INTO `web_brand_model` VALUES (1071543, 2, 'HUAWEI G730-T00', 'HUAWEI G730-T00', 107);
INSERT INTO `web_brand_model` VALUES (1071544, 2, 'HUAWEI MT7-TL10', 'HUAWEI MT7-TL10', 107);
INSERT INTO `web_brand_model` VALUES (1071545, 2, 'HUAWEI T8950', 'HUAWEI T8950', 107);
INSERT INTO `web_brand_model` VALUES (1071546, 2, 'HUAWEI VNS-DL00', 'HUAWEI VNS-DL00', 107);
INSERT INTO `web_brand_model` VALUES (1071547, 2, 'HUAWEI Y635-TL00', 'HUAWEI Y635-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071548, 2, 'HUAWEIANT-L13', 'HUAWEIANT-L13', 107);
INSERT INTO `web_brand_model` VALUES (1071549, 2, 'HUAWEICAN-L13', 'HUAWEICAN-L13', 107);
INSERT INTO `web_brand_model` VALUES (1071550, 2, 'HUAWEICRR-TL00', 'HUAWEICRR-TL00', 107);
INSERT INTO `web_brand_model` VALUES (1071551, 2, 'HUAWEICUN-L01', 'HUAWEICUN-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071552, 2, 'HUAWEID2-0082', 'HUAWEID2-0082', 107);
INSERT INTO `web_brand_model` VALUES (1071553, 2, 'HUAWEIG610-U20', 'HUAWEIG610-U20', 107);
INSERT INTO `web_brand_model` VALUES (1071554, 2, 'HUAWEIG628', 'HUAWEIG628', 107);
INSERT INTO `web_brand_model` VALUES (1071555, 2, 'HUAWEIG7-L02', 'HUAWEIG7-L02', 107);
INSERT INTO `web_brand_model` VALUES (1071556, 2, 'HUAWEIG7-L03', 'HUAWEIG7-L03', 107);
INSERT INTO `web_brand_model` VALUES (1071557, 2, 'HUAWEILUA-L22', 'HUAWEILUA-L22', 107);
INSERT INTO `web_brand_model` VALUES (1071558, 2, 'HUAWEILUA-U23', 'HUAWEILUA-U23', 107);
INSERT INTO `web_brand_model` VALUES (1071559, 2, 'HUAWEIMEDIAPAD', 'HUAWEIMEDIAPAD', 107);
INSERT INTO `web_brand_model` VALUES (1071560, 2, 'HUAWEIMLA-L01', 'HUAWEIMLA-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071561, 2, 'HUAWEINMO-L21', 'HUAWEINMO-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071562, 2, 'HUAWEIP6', 'HUAWEIP6', 107);
INSERT INTO `web_brand_model` VALUES (1071563, 2, 'HUAWEIP6S', 'HUAWEIP6S', 107);
INSERT INTO `web_brand_model` VALUES (1071564, 2, 'HUAWEIP6-S-U06', 'HUAWEIP6-S-U06', 107);
INSERT INTO `web_brand_model` VALUES (1071565, 2, 'HUAWEIRIO-L03', 'HUAWEIRIO-L03', 107);
INSERT INTO `web_brand_model` VALUES (1071566, 2, 'HUAWEISC', 'HUAWEISC', 107);
INSERT INTO `web_brand_model` VALUES (1071567, 2, 'HUAWEI-TAG-AL00', 'HUAWEI-TAG-AL00', 107);
INSERT INTO `web_brand_model` VALUES (1071568, 2, 'HUAWEITAG-L21', 'HUAWEITAG-L21', 107);
INSERT INTO `web_brand_model` VALUES (1071569, 2, 'HUAWEITAG-L23', 'HUAWEITAG-L23', 107);
INSERT INTO `web_brand_model` VALUES (1071570, 2, 'HUAWEITAG-L32', 'HUAWEITAG-L32', 107);
INSERT INTO `web_brand_model` VALUES (1071571, 2, 'HUAWEIVNS-L62', 'HUAWEIVNS-L62', 107);
INSERT INTO `web_brand_model` VALUES (1071572, 2, 'HUAWEIY300-0000', 'HUAWEIY300-0000', 107);
INSERT INTO `web_brand_model` VALUES (1071573, 2, 'HUAWEIY300C', 'HUAWEIY300C', 107);
INSERT INTO `web_brand_model` VALUES (1071574, 2, 'HUAWEIY310-5000', 'HUAWEIY310-5000', 107);
INSERT INTO `web_brand_model` VALUES (1071575, 2, 'HUAWEIY310-T10', 'HUAWEIY310-T10', 107);
INSERT INTO `web_brand_model` VALUES (1071576, 2, 'HUAWEIY530-U00', 'HUAWEIY530-U00', 107);
INSERT INTO `web_brand_model` VALUES (1071577, 2, 'HUAWEIY560-L01', 'HUAWEIY560-L01', 107);
INSERT INTO `web_brand_model` VALUES (1071578, 2, 'HUAWEIY600-U20', 'HUAWEIY600-U20', 107);
INSERT INTO `web_brand_model` VALUES (1071579, 2, 'SM6125FORARM64', 'SM6125FORARM64', 107);
INSERT INTO `web_brand_model` VALUES (1151000, 2, 'ONEPLUSA5000', 'ONEPLUSA5000', 115);
INSERT INTO `web_brand_model` VALUES (1151001, 2, 'ONEPLUSA5010', 'ONEPLUSA5010', 115);
INSERT INTO `web_brand_model` VALUES (1151002, 2, 'ONEPLUSA6000', 'ONEPLUSA6000', 115);
INSERT INTO `web_brand_model` VALUES (1151003, 2, 'ONEPLUSA3000', 'ONEPLUSA3000', 115);
INSERT INTO `web_brand_model` VALUES (1151004, 2, 'ONEPLUSA3010', 'ONEPLUSA3010', 115);
INSERT INTO `web_brand_model` VALUES (1151005, 2, 'ONEPLUSA6010', 'ONEPLUSA6010', 115);
INSERT INTO `web_brand_model` VALUES (1151006, 2, 'ONEPLUS', 'ONEPLUS', 115);
INSERT INTO `web_brand_model` VALUES (1151007, 2, 'MI-ONEPLUS', 'MI-ONEPLUS', 115);
INSERT INTO `web_brand_model` VALUES (1151008, 2, 'ONEPLUSA6003', 'ONEPLUSA6003', 115);
INSERT INTO `web_brand_model` VALUES (1151009, 2, 'ONEPLUSA6013', 'ONEPLUSA6013', 115);
INSERT INTO `web_brand_model` VALUES (1151010, 2, 'ONEPLUSA3003', 'ONEPLUSA3003', 115);
INSERT INTO `web_brand_model` VALUES (1151011, 2, 'ONEPLUS A5010', 'ONEPLUS A5010', 115);
INSERT INTO `web_brand_model` VALUES (1151012, 2, 'ONEPLUS3T', 'ONEPLUS3T', 115);
INSERT INTO `web_brand_model` VALUES (1151013, 2, 'ONEPLUS3', 'ONEPLUS3', 115);
INSERT INTO `web_brand_model` VALUES (1151014, 2, 'ONEPLUS5', 'ONEPLUS5', 115);
INSERT INTO `web_brand_model` VALUES (1151015, 2, 'ONEPLUS A6000', 'ONEPLUS A6000', 115);
INSERT INTO `web_brand_model` VALUES (1151016, 2, 'ONEPLUS A5000', 'ONEPLUS A5000', 115);
INSERT INTO `web_brand_model` VALUES (1151017, 2, 'ONEPLUS5T', 'ONEPLUS5T', 115);
INSERT INTO `web_brand_model` VALUES (1151018, 2, 'ONEPLUS6', 'ONEPLUS6', 115);
INSERT INTO `web_brand_model` VALUES (1151019, 2, 'ONEPLUS7PRO', 'ONEPLUS7PRO', 115);
INSERT INTO `web_brand_model` VALUES (1161000, 2, 'OPPOA33', 'OPPOA33', 116);
INSERT INTO `web_brand_model` VALUES (1161001, 2, 'OPPOA57', 'OPPOA57', 116);
INSERT INTO `web_brand_model` VALUES (1161002, 2, 'OPPOA59S', 'OPPOA59S', 116);
INSERT INTO `web_brand_model` VALUES (1161003, 2, 'OPPOA33M', 'OPPOA33M', 116);
INSERT INTO `web_brand_model` VALUES (1161004, 2, 'OPPOR9M', 'OPPOR9M', 116);
INSERT INTO `web_brand_model` VALUES (1161005, 2, 'R7PLUS', 'R7PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161006, 2, 'OPPOR7SM', 'OPPOR7SM', 116);
INSERT INTO `web_brand_model` VALUES (1161007, 2, 'OPPOA37M', 'OPPOA37M', 116);
INSERT INTO `web_brand_model` VALUES (1161008, 2, 'OPPOR9S', 'OPPOR9S', 116);
INSERT INTO `web_brand_model` VALUES (1161009, 2, 'OPPOR7S', 'OPPOR7S', 116);
INSERT INTO `web_brand_model` VALUES (1161010, 2, 'OPPOR11S', 'OPPOR11S', 116);
INSERT INTO `web_brand_model` VALUES (1161011, 2, 'OPPOR7', 'OPPOR7', 116);
INSERT INTO `web_brand_model` VALUES (1161012, 2, 'R7PLUSM', 'R7PLUSM', 116);
INSERT INTO `web_brand_model` VALUES (1161013, 2, 'A31', 'A31', 116);
INSERT INTO `web_brand_model` VALUES (1161014, 2, 'OPPOA57T', 'OPPOA57T', 116);
INSERT INTO `web_brand_model` VALUES (1161015, 2, 'OPPOA59M', 'OPPOA59M', 116);
INSERT INTO `web_brand_model` VALUES (1161016, 2, 'OPPOA83', 'OPPOA83', 116);
INSERT INTO `web_brand_model` VALUES (1161017, 2, 'OPPOR9TM', 'OPPOR9TM', 116);
INSERT INTO `web_brand_model` VALUES (1161018, 2, 'OPPOR9PLUSMA', 'OPPOR9PLUSMA', 116);
INSERT INTO `web_brand_model` VALUES (1161019, 2, 'R8207', 'R8207', 116);
INSERT INTO `web_brand_model` VALUES (1161020, 2, 'PBAM00', 'PBAM00', 116);
INSERT INTO `web_brand_model` VALUES (1161021, 2, 'OPPOR11ST', 'OPPOR11ST', 116);
INSERT INTO `web_brand_model` VALUES (1161022, 2, 'OPPOR9SK', 'OPPOR9SK', 116);
INSERT INTO `web_brand_model` VALUES (1161023, 2, 'OPPOA53', 'OPPOA53', 116);
INSERT INTO `web_brand_model` VALUES (1161024, 2, 'OPPOR7SPLUS', 'OPPOR7SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161025, 2, 'A51', 'A51', 116);
INSERT INTO `web_brand_model` VALUES (1161026, 2, 'OPPOA53M', 'OPPOA53M', 116);
INSERT INTO `web_brand_model` VALUES (1161027, 2, 'OPPOR9SPLUS', 'OPPOR9SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161028, 2, 'OPPOR11', 'OPPOR11', 116);
INSERT INTO `web_brand_model` VALUES (1161029, 2, 'PACM00', 'PACM00', 116);
INSERT INTO `web_brand_model` VALUES (1161030, 2, 'PBEM00', 'PBEM00', 116);
INSERT INTO `web_brand_model` VALUES (1161031, 2, 'OPPOA83T', 'OPPOA83T', 116);
INSERT INTO `web_brand_model` VALUES (1161032, 2, 'OPPOA37T', 'OPPOA37T', 116);
INSERT INTO `web_brand_model` VALUES (1161033, 2, 'OPPOA73', 'OPPOA73', 116);
INSERT INTO `web_brand_model` VALUES (1161034, 2, 'R8107', 'R8107', 116);
INSERT INTO `web_brand_model` VALUES (1161035, 2, 'OPPOR9PLUSTMA', 'OPPOR9PLUSTMA', 116);
INSERT INTO `web_brand_model` VALUES (1161036, 2, 'OPPOR9T', 'OPPOR9T', 116);
INSERT INTO `web_brand_model` VALUES (1161037, 2, 'R7T', 'R7T', 116);
INSERT INTO `web_brand_model` VALUES (1161038, 2, 'OPPOA33T', 'OPPOA33T', 116);
INSERT INTO `web_brand_model` VALUES (1161039, 2, '6607', '6607', 116);
INSERT INTO `web_brand_model` VALUES (1161040, 2, 'OPPOA73T', 'OPPOA73T', 116);
INSERT INTO `web_brand_model` VALUES (1161041, 2, 'OPPOR11T', 'OPPOR11T', 116);
INSERT INTO `web_brand_model` VALUES (1161042, 2, 'R8205', 'R8205', 116);
INSERT INTO `web_brand_model` VALUES (1161043, 2, 'OPPOR9ST', 'OPPOR9ST', 116);
INSERT INTO `web_brand_model` VALUES (1161044, 2, 'A31C', 'A31C', 116);
INSERT INTO `web_brand_model` VALUES (1161045, 2, 'PBAT00', 'PBAT00', 116);
INSERT INTO `web_brand_model` VALUES (1161046, 2, 'R7PLUST', 'R7PLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161047, 2, 'R7C', 'R7C', 116);
INSERT INTO `web_brand_model` VALUES (1161048, 2, 'OPPOR11SPLUS', 'OPPOR11SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161049, 2, 'N5207', 'N5207', 116);
INSERT INTO `web_brand_model` VALUES (1161050, 2, 'A31T', 'A31T', 116);
INSERT INTO `web_brand_model` VALUES (1161051, 2, 'PACT00', 'PACT00', 116);
INSERT INTO `web_brand_model` VALUES (1161052, 2, 'X9007', 'X9007', 116);
INSERT INTO `web_brand_model` VALUES (1161053, 2, 'OPPOA77', 'OPPOA77', 116);
INSERT INTO `web_brand_model` VALUES (1161054, 2, 'OPPOR9KM', 'OPPOR9KM', 116);
INSERT INTO `web_brand_model` VALUES (1161055, 2, 'R9', 'R9', 116);
INSERT INTO `web_brand_model` VALUES (1161056, 2, 'R11S', 'R11S', 116);
INSERT INTO `web_brand_model` VALUES (1161057, 2, 'R7SM', 'R7SM', 116);
INSERT INTO `web_brand_model` VALUES (1161058, 2, 'OPPOA79', 'OPPOA79', 116);
INSERT INTO `web_brand_model` VALUES (1161059, 2, 'R9M', 'R9M', 116);
INSERT INTO `web_brand_model` VALUES (1161060, 2, 'PBCM10', 'PBCM10', 116);
INSERT INTO `web_brand_model` VALUES (1161061, 2, 'R7005', 'R7005', 116);
INSERT INTO `web_brand_model` VALUES (1161062, 2, 'PAAM00', 'PAAM00', 116);
INSERT INTO `web_brand_model` VALUES (1161063, 2, 'OPPOR7T', 'OPPOR7T', 116);
INSERT INTO `web_brand_model` VALUES (1161064, 2, 'R8200', 'R8200', 116);
INSERT INTO `web_brand_model` VALUES (1161065, 2, 'OPPOR7ST', 'OPPOR7ST', 116);
INSERT INTO `web_brand_model` VALUES (1161066, 2, 'OPPOR11PLUS', 'OPPOR11PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161067, 2, 'OPPOA79K', 'OPPOA79K', 116);
INSERT INTO `web_brand_model` VALUES (1161068, 2, 'OPPOA77T', 'OPPOA77T', 116);
INSERT INTO `web_brand_model` VALUES (1161069, 2, 'PBBT00', 'PBBT00', 116);
INSERT INTO `web_brand_model` VALUES (1161070, 2, 'PBFM00', 'PBFM00', 116);
INSERT INTO `web_brand_model` VALUES (1161071, 2, 'OPPOR11SPLUST', 'OPPOR11SPLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161072, 2, 'R11', 'R11', 116);
INSERT INTO `web_brand_model` VALUES (1161073, 2, 'PBET00', 'PBET00', 116);
INSERT INTO `web_brand_model` VALUES (1161074, 2, 'R9S', 'R9S', 116);
INSERT INTO `web_brand_model` VALUES (1161075, 2, 'OPPOA79T', 'OPPOA79T', 116);
INSERT INTO `web_brand_model` VALUES (1161076, 2, 'R9TM', 'R9TM', 116);
INSERT INTO `web_brand_model` VALUES (1161077, 2, 'R7007', 'R7007', 116);
INSERT INTO `web_brand_model` VALUES (1161078, 2, 'PBCM30', 'PBCM30', 116);
INSERT INTO `web_brand_model` VALUES (1161079, 2, 'OPPOA79KT', 'OPPOA79KT', 116);
INSERT INTO `web_brand_model` VALUES (1161080, 2, 'R7', 'R7', 116);
INSERT INTO `web_brand_model` VALUES (1161081, 2, 'OPPOA30', 'OPPOA30', 116);
INSERT INTO `web_brand_model` VALUES (1161082, 2, 'R2017', 'R2017', 116);
INSERT INTO `web_brand_model` VALUES (1161083, 2, 'R831S', 'R831S', 116);
INSERT INTO `web_brand_model` VALUES (1161084, 2, 'R5', 'R5', 116);
INSERT INTO `web_brand_model` VALUES (1161085, 2, 'OPPOR11PLUSKT', 'OPPOR11PLUSKT', 116);
INSERT INTO `web_brand_model` VALUES (1161086, 2, 'R6007', 'R6007', 116);
INSERT INTO `web_brand_model` VALUES (1161087, 2, 'R9PLUSMA', 'R9PLUSMA', 116);
INSERT INTO `web_brand_model` VALUES (1161088, 2, 'OPPOA59ST', 'OPPOA59ST', 116);
INSERT INTO `web_brand_model` VALUES (1161089, 2, 'R7S', 'R7S', 116);
INSERT INTO `web_brand_model` VALUES (1161090, 2, 'R8007', 'R8007', 116);
INSERT INTO `web_brand_model` VALUES (1161091, 2, 'OPPOR9SPLUST', 'OPPOR9SPLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161092, 2, 'OPPOR11PLUSK', 'OPPOR11PLUSK', 116);
INSERT INTO `web_brand_model` VALUES (1161093, 2, 'OPPOA53T', 'OPPOA53T', 116);
INSERT INTO `web_brand_model` VALUES (1161094, 2, 'R9KM', 'R9KM', 116);
INSERT INTO `web_brand_model` VALUES (1161095, 2, 'PBBM30', 'PBBM30', 116);
INSERT INTO `web_brand_model` VALUES (1161096, 2, 'OPPOR9SKT', 'OPPOR9SKT', 116);
INSERT INTO `web_brand_model` VALUES (1161097, 2, 'PBCT10', 'PBCT10', 116);
INSERT INTO `web_brand_model` VALUES (1161098, 2, 'PBFT00', 'PBFT00', 116);
INSERT INTO `web_brand_model` VALUES (1161099, 2, 'PBBT30', 'PBBT30', 116);
INSERT INTO `web_brand_model` VALUES (1161100, 2, 'OPPOR9PLUSTA', 'OPPOR9PLUSTA', 116);
INSERT INTO `web_brand_model` VALUES (1161101, 2, 'R9PLUSTMA', 'R9PLUSTMA', 116);
INSERT INTO `web_brand_model` VALUES (1161102, 2, 'PBDM00', 'PBDM00', 116);
INSERT INTO `web_brand_model` VALUES (1161103, 2, 'R11S PLUS', 'R11S PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161104, 2, 'R7SPLUS', 'R7SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161105, 2, 'R8', 'R8', 116);
INSERT INTO `web_brand_model` VALUES (1161106, 2, 'R827T', 'R827T', 116);
INSERT INTO `web_brand_model` VALUES (1161107, 2, 'R11DIM', 'R11DIM', 116);
INSERT INTO `web_brand_model` VALUES (1161108, 2, 'OPPOA59T', 'OPPOA59T', 116);
INSERT INTO `web_brand_model` VALUES (1161109, 2, 'R3', 'R3', 116);
INSERT INTO `web_brand_model` VALUES (1161110, 2, 'R9SK', 'R9SK', 116);
INSERT INTO `web_brand_model` VALUES (1161111, 2, 'R6', 'R6', 116);
INSERT INTO `web_brand_model` VALUES (1161112, 2, 'R9SPLUS', 'R9SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161113, 2, 'OPPOR17PRO', 'OPPOR17PRO', 116);
INSERT INTO `web_brand_model` VALUES (1161114, 2, 'R821T', 'R821T', 116);
INSERT INTO `web_brand_model` VALUES (1161115, 2, 'R2', 'R2', 116);
INSERT INTO `web_brand_model` VALUES (1161116, 2, 'R11SPLUS', 'R11SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161117, 2, 'R819T', 'R819T', 116);
INSERT INTO `web_brand_model` VALUES (1161118, 2, 'R7ST', 'R7ST', 116);
INSERT INTO `web_brand_model` VALUES (1161119, 2, 'OPPO R11', 'OPPO R11', 116);
INSERT INTO `web_brand_model` VALUES (1161120, 2, 'OPPO R11S', 'OPPO R11S', 116);
INSERT INTO `web_brand_model` VALUES (1161121, 2, 'R1', 'R1', 116);
INSERT INTO `web_brand_model` VALUES (1161122, 2, 'OPPO A57', 'OPPO A57', 116);
INSERT INTO `web_brand_model` VALUES (1161123, 2, 'R831T', 'R831T', 116);
INSERT INTO `web_brand_model` VALUES (1161124, 2, 'R8000', 'R8000', 116);
INSERT INTO `web_brand_model` VALUES (1161125, 2, 'R833T', 'R833T', 116);
INSERT INTO `web_brand_model` VALUES (1161126, 2, 'OPPO R9M', 'OPPO R9M', 116);
INSERT INTO `web_brand_model` VALUES (1161127, 2, 'OPPO R9S', 'OPPO R9S', 116);
INSERT INTO `web_brand_model` VALUES (1161128, 2, '4G_OPPO', '4G_OPPO', 116);
INSERT INTO `web_brand_model` VALUES (1161129, 2, 'R9T', 'R9T', 116);
INSERT INTO `web_brand_model` VALUES (1161130, 2, 'OPPO A83', 'OPPO A83', 116);
INSERT INTO `web_brand_model` VALUES (1161131, 2, 'R10', 'R10', 116);
INSERT INTO `web_brand_model` VALUES (1161132, 2, 'R11ST', 'R11ST', 116);
INSERT INTO `web_brand_model` VALUES (1161133, 2, 'R7KT', 'R7KT', 116);
INSERT INTO `web_brand_model` VALUES (1161134, 2, 'R11T', 'R11T', 116);
INSERT INTO `web_brand_model` VALUES (1161135, 2, 'OPPO A59S', 'OPPO A59S', 116);
INSERT INTO `web_brand_model` VALUES (1161136, 2, 'R8109', 'R8109', 116);
INSERT INTO `web_brand_model` VALUES (1161137, 2, 'R830', 'R830', 116);
INSERT INTO `web_brand_model` VALUES (1161138, 2, 'R2010', 'R2010', 116);
INSERT INTO `web_brand_model` VALUES (1161139, 2, 'OPPO A73', 'OPPO A73', 116);
INSERT INTO `web_brand_model` VALUES (1161140, 2, 'OPPO R9TM', 'OPPO R9TM', 116);
INSERT INTO `web_brand_model` VALUES (1161141, 2, 'OPPO R9 PLUSM A', 'OPPO R9 PLUSM A', 116);
INSERT INTO `web_brand_model` VALUES (1161142, 2, 'R811', 'R811', 116);
INSERT INTO `web_brand_model` VALUES (1161143, 2, 'R830S', 'R830S', 116);
INSERT INTO `web_brand_model` VALUES (1161144, 2, 'R7S-Z20', 'R7S-Z20', 116);
INSERT INTO `web_brand_model` VALUES (1161145, 2, 'R815T', 'R815T', 116);
INSERT INTO `web_brand_model` VALUES (1161146, 2, 'OPPO A79K', 'OPPO A79K', 116);
INSERT INTO `web_brand_model` VALUES (1161147, 2, 'R11PLUS', 'R11PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161148, 2, 'R19PLUS', 'R19PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161149, 2, 'R7SF', 'R7SF', 116);
INSERT INTO `web_brand_model` VALUES (1161150, 2, 'OPPOR15X', 'OPPOR15X', 116);
INSERT INTO `web_brand_model` VALUES (1161151, 2, 'OPPO R9S PLUS', 'OPPO R9S PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161152, 2, 'OPPO_OPPO', 'OPPO_OPPO', 116);
INSERT INTO `web_brand_model` VALUES (1161153, 2, 'OPPOA31T', 'OPPOA31T', 116);
INSERT INTO `web_brand_model` VALUES (1161154, 2, 'R9ST', 'R9ST', 116);
INSERT INTO `web_brand_model` VALUES (1161155, 2, 'OPPOR15', 'OPPOR15', 116);
INSERT INTO `web_brand_model` VALUES (1161156, 2, 'R8S', 'R8S', 116);
INSERT INTO `web_brand_model` VALUES (1161157, 2, 'OPPOK1', 'OPPOK1', 116);
INSERT INTO `web_brand_model` VALUES (1161158, 2, 'OPPO A77', 'OPPO A77', 116);
INSERT INTO `web_brand_model` VALUES (1161159, 2, 'R5S', 'R5S', 116);
INSERT INTO `web_brand_model` VALUES (1161160, 2, 'OPPO R11 PLUSKT', 'OPPO R11 PLUSKT', 116);
INSERT INTO `web_brand_model` VALUES (1161161, 2, 'R11SPLUST', 'R11SPLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161162, 2, 'R7S-H117', 'R7S-H117', 116);
INSERT INTO `web_brand_model` VALUES (1161163, 2, 'R809T', 'R809T', 116);
INSERT INTO `web_brand_model` VALUES (1161164, 2, 'R820', 'R820', 116);
INSERT INTO `web_brand_model` VALUES (1161165, 2, 'OPPO A37M', 'OPPO A37M', 116);
INSERT INTO `web_brand_model` VALUES (1161166, 2, 'OPPO A83T', 'OPPO A83T', 116);
INSERT INTO `web_brand_model` VALUES (1161167, 2, 'OPPOFINDX', 'OPPOFINDX', 116);
INSERT INTO `web_brand_model` VALUES (1161168, 2, 'OPPOR17', 'OPPOR17', 116);
INSERT INTO `web_brand_model` VALUES (1161169, 2, 'OPPO_OPPOR11', 'OPPO_OPPOR11', 116);
INSERT INTO `web_brand_model` VALUES (1161170, 2, 'R30', 'R30', 116);
INSERT INTO `web_brand_model` VALUES (1161171, 2, 'OPPOA51', 'OPPOA51', 116);
INSERT INTO `web_brand_model` VALUES (1161172, 2, 'OPPO R11S PLUS', 'OPPO R11S PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161173, 2, 'OPPOA5', 'OPPOA5', 116);
INSERT INTO `web_brand_model` VALUES (1161174, 2, 'OPPO A57T', 'OPPO A57T', 116);
INSERT INTO `web_brand_model` VALUES (1161175, 2, 'OPPO A73T', 'OPPO A73T', 116);
INSERT INTO `web_brand_model` VALUES (1161176, 2, 'PBDT00', 'PBDT00', 116);
INSERT INTO `web_brand_model` VALUES (1161177, 2, 'R7PLUSF', 'R7PLUSF', 116);
INSERT INTO `web_brand_model` VALUES (1161178, 2, 'R8106', 'R8106', 116);
INSERT INTO `web_brand_model` VALUES (1161179, 2, 'R9SKT', 'R9SKT', 116);
INSERT INTO `web_brand_model` VALUES (1161180, 2, 'OPPO R11S PLUST', 'OPPO R11S PLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161181, 2, 'R20', 'R20', 116);
INSERT INTO `web_brand_model` VALUES (1161182, 2, 'R817T', 'R817T', 116);
INSERT INTO `web_brand_model` VALUES (1161183, 2, 'OPPO A30', 'OPPO A30', 116);
INSERT INTO `web_brand_model` VALUES (1161184, 2, 'OPPO A37T', 'OPPO A37T', 116);
INSERT INTO `web_brand_model` VALUES (1161185, 2, 'OPPO R9SK', 'OPPO R9SK', 116);
INSERT INTO `web_brand_model` VALUES (1161186, 2, 'R9SPLUST', 'R9SPLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161187, 2, 'R7S-M16', 'R7S-M16', 116);
INSERT INTO `web_brand_model` VALUES (1161188, 2, 'OPPOA31', 'OPPOA31', 116);
INSERT INTO `web_brand_model` VALUES (1161189, 2, 'R7F', 'R7F', 116);
INSERT INTO `web_brand_model` VALUES (1161190, 2, 'R9PLUSTA', 'R9PLUSTA', 116);
INSERT INTO `web_brand_model` VALUES (1161191, 2, 'RVL', 'RVL', 116);
INSERT INTO `web_brand_model` VALUES (1161192, 2, 'OPPO R7S', 'OPPO R7S', 116);
INSERT INTO `web_brand_model` VALUES (1161193, 2, 'OPPO R9SKT', 'OPPO R9SKT', 116);
INSERT INTO `web_brand_model` VALUES (1161194, 2, 'R11PLUSK', 'R11PLUSK', 116);
INSERT INTO `web_brand_model` VALUES (1161195, 2, 'OPPO R7', 'OPPO R7', 116);
INSERT INTO `web_brand_model` VALUES (1161196, 2, 'R11 PLUS', 'R11 PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161197, 2, 'R15', 'R15', 116);
INSERT INTO `web_brand_model` VALUES (1161198, 2, 'R17S', 'R17S', 116);
INSERT INTO `web_brand_model` VALUES (1161199, 2, 'R813T', 'R813T', 116);
INSERT INTO `web_brand_model` VALUES (1161200, 2, 'R817', 'R817', 116);
INSERT INTO `web_brand_model` VALUES (1161201, 2, 'OPPO A77T', 'OPPO A77T', 116);
INSERT INTO `web_brand_model` VALUES (1161202, 2, 'OPPO A79T', 'OPPO A79T', 116);
INSERT INTO `web_brand_model` VALUES (1161203, 2, 'R12', 'R12', 116);
INSERT INTO `web_brand_model` VALUES (1161204, 2, 'R5S PLUS', 'R5S PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161205, 2, 'R850', 'R850', 116);
INSERT INTO `web_brand_model` VALUES (1161206, 2, 'RMX1811', 'RMX1811', 116);
INSERT INTO `web_brand_model` VALUES (1161207, 2, 'OPPO A59M', 'OPPO A59M', 116);
INSERT INTO `web_brand_model` VALUES (1161208, 2, 'OPPO R11T', 'OPPO R11T', 116);
INSERT INTO `web_brand_model` VALUES (1161209, 2, 'OPPO R9 PLUSTM A', 'OPPO R9 PLUSTM A', 116);
INSERT INTO `web_brand_model` VALUES (1161210, 2, 'R7KF', 'R7KF', 116);
INSERT INTO `web_brand_model` VALUES (1161211, 2, 'R7S-K17', 'R7S-K17', 116);
INSERT INTO `web_brand_model` VALUES (1161212, 2, 'PB602', 'PB602', 116);
INSERT INTO `web_brand_model` VALUES (1161213, 2, 'R11PLUSKT', 'R11PLUSKT', 116);
INSERT INTO `web_brand_model` VALUES (1161214, 2, 'R17', 'R17', 116);
INSERT INTO `web_brand_model` VALUES (1161215, 2, 'R8206', 'R8206', 116);
INSERT INTO `web_brand_model` VALUES (1161216, 2, 'R99', 'R99', 116);
INSERT INTO `web_brand_model` VALUES (1161217, 2, 'OPPO A33', 'OPPO A33', 116);
INSERT INTO `web_brand_model` VALUES (1161218, 2, 'OPPO A79', 'OPPO A79', 116);
INSERT INTO `web_brand_model` VALUES (1161219, 2, 'OPPO R11 PLUS', 'OPPO R11 PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161220, 2, 'OPPO_OPPOR9S', 'OPPO_OPPOR9S', 116);
INSERT INTO `web_brand_model` VALUES (1161221, 2, 'OPPO-R9', 'OPPO-R9', 116);
INSERT INTO `web_brand_model` VALUES (1161222, 2, 'R1001', 'R1001', 116);
INSERT INTO `web_brand_model` VALUES (1161223, 2, 'R10S', 'R10S', 116);
INSERT INTO `web_brand_model` VALUES (1161224, 2, 'OPPO R11 PLUSK', 'OPPO R11 PLUSK', 116);
INSERT INTO `web_brand_model` VALUES (1161225, 2, 'OPPO R7SM', 'OPPO R7SM', 116);
INSERT INTO `web_brand_model` VALUES (1161226, 2, 'OPPO_OPPOA7X', 'OPPO_OPPOA7X', 116);
INSERT INTO `web_brand_model` VALUES (1161227, 2, 'OPPO_OPPOR11S', 'OPPO_OPPOR11S', 116);
INSERT INTO `web_brand_model` VALUES (1161228, 2, 'R18', 'R18', 116);
INSERT INTO `web_brand_model` VALUES (1161229, 2, 'R5SPLUS', 'R5SPLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161230, 2, 'R9PLUS', 'R9PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161231, 2, 'OPPO A33M', 'OPPO A33M', 116);
INSERT INTO `web_brand_model` VALUES (1161232, 2, 'OPPO R7T', 'OPPO R7T', 116);
INSERT INTO `web_brand_model` VALUES (1161233, 2, 'OPPO R9ST', 'OPPO R9ST', 116);
INSERT INTO `web_brand_model` VALUES (1161234, 2, 'OPPOR7PLUS', 'OPPOR7PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161235, 2, 'OPPOR821T', 'OPPOR821T', 116);
INSERT INTO `web_brand_model` VALUES (1161236, 2, 'OPPOR9PLUST', 'OPPOR9PLUST', 116);
INSERT INTO `web_brand_model` VALUES (1161237, 2, 'OPPSSONQ3C', 'OPPSSONQ3C', 116);
INSERT INTO `web_brand_model` VALUES (1161238, 2, 'R109', 'R109', 116);
INSERT INTO `web_brand_model` VALUES (1161239, 2, 'R2001', 'R2001', 116);
INSERT INTO `web_brand_model` VALUES (1161240, 2, 'R801T', 'R801T', 116);
INSERT INTO `web_brand_model` VALUES (1161241, 2, 'R815W', 'R815W', 116);
INSERT INTO `web_brand_model` VALUES (1161242, 2, 'R827', 'R827', 116);
INSERT INTO `web_brand_model` VALUES (1161243, 2, 'R909T', 'R909T', 116);
INSERT INTO `web_brand_model` VALUES (1161244, 2, 'OPPO A79KT', 'OPPO A79KT', 116);
INSERT INTO `web_brand_model` VALUES (1161245, 2, 'OPPO_R9S', 'OPPO_R9S', 116);
INSERT INTO `web_brand_model` VALUES (1161246, 2, 'OPPOPBBM00', 'OPPOPBBM00', 116);
INSERT INTO `web_brand_model` VALUES (1161247, 2, 'OPPOX27', 'OPPOX27', 116);
INSERT INTO `web_brand_model` VALUES (1161248, 2, 'OPPOX9000', 'OPPOX9000', 116);
INSERT INTO `web_brand_model` VALUES (1161249, 2, 'OPPOX9077', 'OPPOX9077', 116);
INSERT INTO `web_brand_model` VALUES (1161250, 2, 'R13', 'R13', 116);
INSERT INTO `web_brand_model` VALUES (1161251, 2, 'R15S', 'R15S', 116);
INSERT INTO `web_brand_model` VALUES (1161252, 2, 'R1PLUS', 'R1PLUS', 116);
INSERT INTO `web_brand_model` VALUES (1161253, 2, 'R4', 'R4', 116);
INSERT INTO `web_brand_model` VALUES (1161254, 2, 'R602', 'R602', 116);
INSERT INTO `web_brand_model` VALUES (1161255, 2, 'R6PRO', 'R6PRO', 116);
INSERT INTO `web_brand_model` VALUES (1161256, 2, 'R7G', 'R7G', 116);
INSERT INTO `web_brand_model` VALUES (1161257, 2, 'R811W', 'R811W', 116);
INSERT INTO `web_brand_model` VALUES (1161258, 2, 'R829', 'R829', 116);
INSERT INTO `web_brand_model` VALUES (1181000, 2, 'S9', 'S9', 118);
INSERT INTO `web_brand_model` VALUES (1181001, 2, 'S10', 'S10', 118);
INSERT INTO `web_brand_model` VALUES (1181002, 2, 'A900', 'A900', 118);
INSERT INTO `web_brand_model` VALUES (1181003, 2, 'SM-G9550', 'SM-G9550', 118);
INSERT INTO `web_brand_model` VALUES (1181004, 2, 'A8000', 'A8000', 118);
INSERT INTO `web_brand_model` VALUES (1181005, 2, 'SM-G9500', 'SM-G9500', 118);
INSERT INTO `web_brand_model` VALUES (1181006, 2, 'SM-G9350', 'SM-G9350', 118);
INSERT INTO `web_brand_model` VALUES (1181007, 2, 'SM-G9650', 'SM-G9650', 118);
INSERT INTO `web_brand_model` VALUES (1181008, 2, 'SM-N9500', 'SM-N9500', 118);
INSERT INTO `web_brand_model` VALUES (1181009, 2, 'SM-A7000', 'SM-A7000', 118);
INSERT INTO `web_brand_model` VALUES (1181010, 2, 'SM-A5000', 'SM-A5000', 118);
INSERT INTO `web_brand_model` VALUES (1181011, 2, 'SM-C7000', 'SM-C7000', 118);
INSERT INTO `web_brand_model` VALUES (1181012, 2, 'SM-N9006', 'SM-N9006', 118);
INSERT INTO `web_brand_model` VALUES (1181013, 2, 'GT-N7100', 'GT-N7100', 118);
INSERT INTO `web_brand_model` VALUES (1181014, 2, 'SM-G9280', 'SM-G9280', 118);
INSERT INTO `web_brand_model` VALUES (1181015, 2, 'SM-C9000', 'SM-C9000', 118);
INSERT INTO `web_brand_model` VALUES (1181016, 2, 'SM-N9008V', 'SM-N9008V', 118);
INSERT INTO `web_brand_model` VALUES (1181017, 2, 'SM-N9009', 'SM-N9009', 118);
INSERT INTO `web_brand_model` VALUES (1181018, 2, 'SM-G5500', 'SM-G5500', 118);
INSERT INTO `web_brand_model` VALUES (1181019, 2, 'SM-G9250', 'SM-G9250', 118);
INSERT INTO `web_brand_model` VALUES (1181020, 2, 'SM-G5308W', 'SM-G5308W', 118);
INSERT INTO `web_brand_model` VALUES (1181021, 2, 'SM-G9750', 'SM-G9750', 118);
INSERT INTO `web_brand_model` VALUES (1181022, 2, 'SM-G7508Q', 'SM-G7508Q', 118);
INSERT INTO `web_brand_model` VALUES (1181023, 2, 'SM-G9600', 'SM-G9600', 118);
INSERT INTO `web_brand_model` VALUES (1181024, 2, 'SM-N9002', 'SM-N9002', 118);
INSERT INTO `web_brand_model` VALUES (1181025, 2, 'SM-J5008', 'SM-J5008', 118);
INSERT INTO `web_brand_model` VALUES (1181026, 2, 'SM-G6000', 'SM-G6000', 118);
INSERT INTO `web_brand_model` VALUES (1181027, 2, 'SM-N9600', 'SM-N9600', 118);
INSERT INTO `web_brand_model` VALUES (1181028, 2, 'SM-C5000', 'SM-C5000', 118);
INSERT INTO `web_brand_model` VALUES (1181029, 2, 'SM-N9008', 'SM-N9008', 118);
INSERT INTO `web_brand_model` VALUES (1181030, 2, 'SM-G7200', 'SM-G7200', 118);
INSERT INTO `web_brand_model` VALUES (1181031, 2, 'SM-G7106', 'SM-G7106', 118);
INSERT INTO `web_brand_model` VALUES (1181032, 2, 'SM-G9730', 'SM-G9730', 118);
INSERT INTO `web_brand_model` VALUES (1181033, 2, 'SM-N7508V', 'SM-N7508V', 118);
INSERT INTO `web_brand_model` VALUES (1181034, 2, 'SM-J3109', 'SM-J3109', 118);
INSERT INTO `web_brand_model` VALUES (1181035, 2, 'SM-J7008', 'SM-J7008', 118);
INSERT INTO `web_brand_model` VALUES (1181036, 2, 'SM-N9100', 'SM-N9100', 118);
INSERT INTO `web_brand_model` VALUES (1181037, 2, 'SM-A9000', 'SM-A9000', 118);
INSERT INTO `web_brand_model` VALUES (1181038, 2, 'SM-G9200', 'SM-G9200', 118);
INSERT INTO `web_brand_model` VALUES (1181039, 2, 'SM-J3119', 'SM-J3119', 118);
INSERT INTO `web_brand_model` VALUES (1181040, 2, 'SM-N9005', 'SM-N9005', 118);
INSERT INTO `web_brand_model` VALUES (1181041, 2, 'SM-E7000', 'SM-E7000', 118);
INSERT INTO `web_brand_model` VALUES (1181042, 2, 'GT-I9500', 'GT-I9500', 118);
INSERT INTO `web_brand_model` VALUES (1181043, 2, 'SM-A8000', 'SM-A8000', 118);
INSERT INTO `web_brand_model` VALUES (1181044, 2, 'SM-A7009', 'SM-A7009', 118);
INSERT INTO `web_brand_model` VALUES (1181045, 2, 'SM-N9200', 'SM-N9200', 118);
INSERT INTO `web_brand_model` VALUES (1181046, 2, 'SM-N900', 'SM-N900', 118);
INSERT INTO `web_brand_model` VALUES (1181047, 2, 'SM-G9300', 'SM-G9300', 118);
INSERT INTO `web_brand_model` VALUES (1181048, 2, 'SM-J3110', 'SM-J3110', 118);
INSERT INTO `web_brand_model` VALUES (1181049, 2, 'SM-A7100', 'SM-A7100', 118);
INSERT INTO `web_brand_model` VALUES (1181050, 2, 'SM-N9008S', 'SM-N9008S', 118);
INSERT INTO `web_brand_model` VALUES (1181051, 2, 'SM-G9008V', 'SM-G9008V', 118);
INSERT INTO `web_brand_model` VALUES (1181052, 2, 'SM-G7108V', 'SM-G7108V', 118);
INSERT INTO `web_brand_model` VALUES (1181053, 2, 'SM-C7100', 'SM-C7100', 118);
INSERT INTO `web_brand_model` VALUES (1181054, 2, 'SM-G6200', 'SM-G6200', 118);
INSERT INTO `web_brand_model` VALUES (1181055, 2, 'SM-C7010', 'SM-C7010', 118);
INSERT INTO `web_brand_model` VALUES (1181056, 2, 'GT-N7102', 'GT-N7102', 118);
INSERT INTO `web_brand_model` VALUES (1181057, 2, 'SM-G7109', 'SM-G7109', 118);
INSERT INTO `web_brand_model` VALUES (1181058, 2, 'SM-J5108', 'SM-J5108', 118);
INSERT INTO `web_brand_model` VALUES (1181059, 2, 'GT-I9158V', 'GT-I9158V', 118);
INSERT INTO `web_brand_model` VALUES (1181060, 2, 'SM-G6100', 'SM-G6100', 118);
INSERT INTO `web_brand_model` VALUES (1181061, 2, 'SM-N9108V', 'SM-N9108V', 118);
INSERT INTO `web_brand_model` VALUES (1181062, 2, 'GT-I9508', 'GT-I9508', 118);
INSERT INTO `web_brand_model` VALUES (1181063, 2, 'SM-N7506V', 'SM-N7506V', 118);
INSERT INTO `web_brand_model` VALUES (1181064, 2, 'SM-N9109W', 'SM-N9109W', 118);
INSERT INTO `web_brand_model` VALUES (1181065, 2, 'SM-A5009', 'SM-A5009', 118);
INSERT INTO `web_brand_model` VALUES (1181066, 2, 'GT-N7108', 'GT-N7108', 118);
INSERT INTO `web_brand_model` VALUES (1181067, 2, 'SM-G9208', 'SM-G9208', 118);
INSERT INTO `web_brand_model` VALUES (1181068, 2, 'SM-C5010', 'SM-C5010', 118);
INSERT INTO `web_brand_model` VALUES (1181069, 2, 'SM-J7108', 'SM-J7108', 118);
INSERT INTO `web_brand_model` VALUES (1181070, 2, 'SM-A9100', 'SM-A9100', 118);
INSERT INTO `web_brand_model` VALUES (1181071, 2, 'SM-G7509', 'SM-G7509', 118);
INSERT INTO `web_brand_model` VALUES (1181072, 2, 'SM-G5309W', 'SM-G5309W', 118);
INSERT INTO `web_brand_model` VALUES (1181073, 2, 'SM-G9008W', 'SM-G9008W', 118);
INSERT INTO `web_brand_model` VALUES (1181074, 2, 'SM-G8870', 'SM-G8870', 118);
INSERT INTO `web_brand_model` VALUES (1181075, 2, 'SM-A5100', 'SM-A5100', 118);
INSERT INTO `web_brand_model` VALUES (1181076, 2, 'SM-G5510', 'SM-G5510', 118);
INSERT INTO `web_brand_model` VALUES (1181077, 2, 'SM-E7009', 'SM-E7009', 118);
INSERT INTO `web_brand_model` VALUES (1181078, 2, 'GT-I9300', 'GT-I9300', 118);
INSERT INTO `web_brand_model` VALUES (1181079, 2, 'SM-A6050', 'SM-A6050', 118);
INSERT INTO `web_brand_model` VALUES (1181080, 2, 'SM-G9508', 'SM-G9508', 118);
INSERT INTO `web_brand_model` VALUES (1181081, 2, 'SM-G955F', 'SM-G955F', 118);
INSERT INTO `web_brand_model` VALUES (1181082, 2, 'SM-G5108Q', 'SM-G5108Q', 118);
INSERT INTO `web_brand_model` VALUES (1181083, 2, 'SM-G7108', 'SM-G7108', 118);
INSERT INTO `web_brand_model` VALUES (1181084, 2, 'GT-I9152P', 'GT-I9152P', 118);
INSERT INTO `web_brand_model` VALUES (1181085, 2, 'SM-G5700', 'SM-G5700', 118);
INSERT INTO `web_brand_model` VALUES (1181086, 2, 'SM-W2016', 'SM-W2016', 118);
INSERT INTO `web_brand_model` VALUES (1181087, 2, 'SM-G9009D', 'SM-G9009D', 118);
INSERT INTO `web_brand_model` VALUES (1181088, 2, 'SM-G9209', 'SM-G9209', 118);
INSERT INTO `web_brand_model` VALUES (1181089, 2, 'SM-J7109', 'SM-J7109', 118);
INSERT INTO `web_brand_model` VALUES (1181090, 2, 'SM-W2015', 'SM-W2015', 118);
INSERT INTO `web_brand_model` VALUES (1181091, 2, 'SM-G9308', 'SM-G9308', 118);
INSERT INTO `web_brand_model` VALUES (1181092, 2, 'SM-G9006V', 'SM-G9006V', 118);
INSERT INTO `web_brand_model` VALUES (1181093, 2, 'GT-I9502', 'GT-I9502', 118);
INSERT INTO `web_brand_model` VALUES (1181094, 2, 'SM-T331C', 'SM-T331C', 118);
INSERT INTO `web_brand_model` VALUES (1181095, 2, 'SM-A9200', 'SM-A9200', 118);
INSERT INTO `web_brand_model` VALUES (1181096, 2, 'SM-G8850', 'SM-G8850', 118);
INSERT INTO `web_brand_model` VALUES (1181097, 2, 'SM-G955N', 'SM-G955N', 118);
INSERT INTO `web_brand_model` VALUES (1181098, 2, 'SM-A7108', 'SM-A7108', 118);
INSERT INTO `web_brand_model` VALUES (1181099, 2, 'SM-G9009W', 'SM-G9009W', 118);
INSERT INTO `web_brand_model` VALUES (1181100, 2, 'SM-G3568V', 'SM-G3568V', 118);
INSERT INTO `web_brand_model` VALUES (1181101, 2, 'SM-P601', 'SM-P601', 118);
INSERT INTO `web_brand_model` VALUES (1181102, 2, 'SM-T311', 'SM-T311', 118);
INSERT INTO `web_brand_model` VALUES (1181103, 2, 'GT-I9300I', 'GT-I9300I', 118);
INSERT INTO `web_brand_model` VALUES (1181104, 2, 'SM-G935F', 'SM-G935F', 118);
INSERT INTO `web_brand_model` VALUES (1181105, 2, 'SM-G900F', 'SM-G900F', 118);
INSERT INTO `web_brand_model` VALUES (1181106, 2, 'GT-N5100', 'GT-N5100', 118);
INSERT INTO `web_brand_model` VALUES (1181107, 2, 'SM-G5109', 'SM-G5109', 118);
INSERT INTO `web_brand_model` VALUES (1181108, 2, 'SM-G950F', 'SM-G950F', 118);
INSERT INTO `web_brand_model` VALUES (1181109, 2, 'SM-G3608', 'SM-G3608', 118);
INSERT INTO `web_brand_model` VALUES (1181110, 2, 'GT-I9152', 'GT-I9152', 118);
INSERT INTO `web_brand_model` VALUES (1181111, 2, 'SM-G5520', 'SM-G5520', 118);
INSERT INTO `web_brand_model` VALUES (1181112, 2, 'SM-T705C', 'SM-T705C', 118);
INSERT INTO `web_brand_model` VALUES (1181113, 2, 'SM-W2017', 'SM-W2017', 118);
INSERT INTO `web_brand_model` VALUES (1181114, 2, 'SM705', 'SM705', 118);
INSERT INTO `web_brand_model` VALUES (1181115, 2, 'SM-G5108', 'SM-G5108', 118);
INSERT INTO `web_brand_model` VALUES (1181116, 2, 'SM-N950F', 'SM-N950F', 118);
INSERT INTO `web_brand_model` VALUES (1181117, 2, 'SM-T555C', 'SM-T555C', 118);
INSERT INTO `web_brand_model` VALUES (1181118, 2, 'GT-I9507V', 'GT-I9507V', 118);
INSERT INTO `web_brand_model` VALUES (1181119, 2, 'GT-N7105', 'GT-N7105', 118);
INSERT INTO `web_brand_model` VALUES (1181120, 2, 'GT-N8000', 'GT-N8000', 118);
INSERT INTO `web_brand_model` VALUES (1181121, 2, 'SAMSUNGNOTE3', 'SAMSUNGNOTE3', 118);
INSERT INTO `web_brand_model` VALUES (1181122, 2, 'SM-T805C', 'SM-T805C', 118);
INSERT INTO `web_brand_model` VALUES (1181123, 2, 'SM-G9287', 'SM-G9287', 118);
INSERT INTO `web_brand_model` VALUES (1181124, 2, 'SM-A3000', 'SM-A3000', 118);
INSERT INTO `web_brand_model` VALUES (1181125, 2, 'SM-W2014', 'SM-W2014', 118);
INSERT INTO `web_brand_model` VALUES (1181126, 2, 'SM-A5108', 'SM-A5108', 118);
INSERT INTO `web_brand_model` VALUES (1181127, 2, 'SAMSUNG', 'SAMSUNG', 118);
INSERT INTO `web_brand_model` VALUES (1181128, 2, 'GT-I9200', 'GT-I9200', 118);
INSERT INTO `web_brand_model` VALUES (1181129, 2, 'SM-G1600', 'SM-G1600', 118);
INSERT INTO `web_brand_model` VALUES (1181130, 2, 'SM-N9150', 'SM-N9150', 118);
INSERT INTO `web_brand_model` VALUES (1181131, 2, 'GT-I9158', 'GT-I9158', 118);
INSERT INTO `web_brand_model` VALUES (1181132, 2, 'SM-J3300', 'SM-J3300', 118);
INSERT INTO `web_brand_model` VALUES (1181133, 2, 'GALAXYNOTE3', 'GALAXYNOTE3', 118);
INSERT INTO `web_brand_model` VALUES (1181134, 2, 'SM-W2018', 'SM-W2018', 118);
INSERT INTO `web_brand_model` VALUES (1181135, 2, 'GT-I9505', 'GT-I9505', 118);
INSERT INTO `web_brand_model` VALUES (1181136, 2, 'GT-I9508V', 'GT-I9508V', 118);
INSERT INTO `web_brand_model` VALUES (1181137, 2, 'SM-G8750', 'SM-G8750', 118);
INSERT INTO `web_brand_model` VALUES (1181138, 2, 'SM-T231', 'SM-T231', 118);
INSERT INTO `web_brand_model` VALUES (1181139, 2, 'SM901', 'SM901', 118);
INSERT INTO `web_brand_model` VALUES (1181140, 2, 'SM801', 'SM801', 118);
INSERT INTO `web_brand_model` VALUES (1181141, 2, 'SM-G3588V', 'SM-G3588V', 118);
INSERT INTO `web_brand_model` VALUES (1181142, 2, 'SM-G3518', 'SM-G3518', 118);
INSERT INTO `web_brand_model` VALUES (1181143, 2, 'SM-G3818', 'SM-G3818', 118);
INSERT INTO `web_brand_model` VALUES (1181144, 2, 'SM-J3119S', 'SM-J3119S', 118);
INSERT INTO `web_brand_model` VALUES (1181145, 2, 'SM-G928V', 'SM-G928V', 118);
INSERT INTO `web_brand_model` VALUES (1181146, 2, 'SM-T355C', 'SM-T355C', 118);
INSERT INTO `web_brand_model` VALUES (1181147, 2, 'GT-S7272C', 'GT-S7272C', 118);
INSERT INTO `web_brand_model` VALUES (1181148, 2, 'SM-G3502I', 'SM-G3502I', 118);
INSERT INTO `web_brand_model` VALUES (1181149, 2, 'SM-J3308', 'SM-J3308', 118);
INSERT INTO `web_brand_model` VALUES (1181150, 2, 'SM701', 'SM701', 118);
INSERT INTO `web_brand_model` VALUES (1181151, 2, 'SM-A6060', 'SM-A6060', 118);
INSERT INTO `web_brand_model` VALUES (1181152, 2, 'SM-A7050', 'SM-A7050', 118);
INSERT INTO `web_brand_model` VALUES (1181153, 2, 'SM-N9508', 'SM-N9508', 118);
INSERT INTO `web_brand_model` VALUES (1181154, 2, 'GT-I8552', 'GT-I8552', 118);
INSERT INTO `web_brand_model` VALUES (1181155, 2, 'SM-J700F', 'SM-J700F', 118);
INSERT INTO `web_brand_model` VALUES (1181156, 2, 'SM-N950N', 'SM-N950N', 118);
INSERT INTO `web_brand_model` VALUES (1181157, 2, 'SM-N960F', 'SM-N960F', 118);
INSERT INTO `web_brand_model` VALUES (1181158, 2, 'SM-G610F', 'SM-G610F', 118);
INSERT INTO `web_brand_model` VALUES (1181159, 2, 'SM-G8508S', 'SM-G8508S', 118);
INSERT INTO `web_brand_model` VALUES (1181160, 2, 'SM-A700YD', 'SM-A700YD', 118);
INSERT INTO `web_brand_model` VALUES (1181161, 2, 'GT-I9308', 'GT-I9308', 118);
INSERT INTO `web_brand_model` VALUES (1181162, 2, 'SM-G925F', 'SM-G925F', 118);
INSERT INTO `web_brand_model` VALUES (1181163, 2, 'SM-G930F', 'SM-G930F', 118);
INSERT INTO `web_brand_model` VALUES (1181164, 2, 'SM-N960N', 'SM-N960N', 118);
INSERT INTO `web_brand_model` VALUES (1181165, 2, 'SM-G955U', 'SM-G955U', 118);
INSERT INTO `web_brand_model` VALUES (1181166, 2, 'SM-G965F', 'SM-G965F', 118);
INSERT INTO `web_brand_model` VALUES (1181167, 2, 'SM-G3509I', 'SM-G3509I', 118);
INSERT INTO `web_brand_model` VALUES (1181168, 2, 'SM-T715C', 'SM-T715C', 118);
INSERT INTO `web_brand_model` VALUES (1181169, 2, 'SM-G9700', 'SM-G9700', 118);
INSERT INTO `web_brand_model` VALUES (1181170, 2, 'GT-I9158P', 'GT-I9158P', 118);
INSERT INTO `web_brand_model` VALUES (1181171, 2, 'SMART-PHONE', 'SMART-PHONE', 118);
INSERT INTO `web_brand_model` VALUES (1181172, 2, 'SM-G5306W', 'SM-G5306W', 118);
INSERT INTO `web_brand_model` VALUES (1181173, 2, 'GT-I9308I', 'GT-I9308I', 118);
INSERT INTO `web_brand_model` VALUES (1181174, 2, 'SM-G3559', 'SM-G3559', 118);
INSERT INTO `web_brand_model` VALUES (1181175, 2, 'SM-N910U', 'SM-N910U', 118);
INSERT INTO `web_brand_model` VALUES (1181176, 2, 'SM-N9106W', 'SM-N9106W', 118);
INSERT INTO `web_brand_model` VALUES (1181177, 2, 'SM-G950N', 'SM-G950N', 118);
INSERT INTO `web_brand_model` VALUES (1181178, 2, 'GT-I9208', 'GT-I9208', 118);
INSERT INTO `web_brand_model` VALUES (1181179, 2, 'SM-G9608', 'SM-G9608', 118);
INSERT INTO `web_brand_model` VALUES (1181180, 2, 'GT-S7572', 'GT-S7572', 118);
INSERT INTO `web_brand_model` VALUES (1181181, 2, 'SM-G950U', 'SM-G950U', 118);
INSERT INTO `web_brand_model` VALUES (1181182, 2, 'SM-N920L', 'SM-N920L', 118);
INSERT INTO `web_brand_model` VALUES (1181183, 2, 'SM-G9198', 'SM-G9198', 118);
INSERT INTO `web_brand_model` VALUES (1181184, 2, 'SM-G9298', 'SM-G9298', 118);
INSERT INTO `web_brand_model` VALUES (1181185, 2, 'SM-N9007', 'SM-N9007', 118);
INSERT INTO `web_brand_model` VALUES (1181186, 2, 'SM-W2019', 'SM-W2019', 118);
INSERT INTO `web_brand_model` VALUES (1181187, 2, 'SM-G7102', 'SM-G7102', 118);
INSERT INTO `web_brand_model` VALUES (1181188, 2, 'SM-G9006W', 'SM-G9006W', 118);
INSERT INTO `web_brand_model` VALUES (1181189, 2, 'SM-N9208', 'SM-N9208', 118);
INSERT INTO `web_brand_model` VALUES (1181190, 2, 'SM-G3139D', 'SM-G3139D', 118);
INSERT INTO `web_brand_model` VALUES (1181191, 2, 'GT-S7568', 'GT-S7568', 118);
INSERT INTO `web_brand_model` VALUES (1181192, 2, 'SM-N7509V', 'SM-N7509V', 118);
INSERT INTO `web_brand_model` VALUES (1181193, 2, 'SM-N900S', 'SM-N900S', 118);
INSERT INTO `web_brand_model` VALUES (1181194, 2, 'SM-T211', 'SM-T211', 118);
INSERT INTO `web_brand_model` VALUES (1181195, 2, 'SM-G925P', 'SM-G925P', 118);
INSERT INTO `web_brand_model` VALUES (1181196, 2, 'SM-G930K', 'SM-G930K', 118);
INSERT INTO `web_brand_model` VALUES (1181197, 2, 'SM-N7505', 'SM-N7505', 118);
INSERT INTO `web_brand_model` VALUES (1181198, 2, 'GT-I9082', 'GT-I9082', 118);
INSERT INTO `web_brand_model` VALUES (1181199, 2, 'SM-G3508J', 'SM-G3508J', 118);
INSERT INTO `web_brand_model` VALUES (1181200, 2, 'SM-G3812', 'SM-G3812', 118);
INSERT INTO `web_brand_model` VALUES (1181201, 2, 'SM-G965N', 'SM-G965N', 118);
INSERT INTO `web_brand_model` VALUES (1181202, 2, 'SM-A6058', 'SM-A6058', 118);
INSERT INTO `web_brand_model` VALUES (1181203, 2, 'SM-G1650', 'SM-G1650', 118);
INSERT INTO `web_brand_model` VALUES (1181204, 2, 'SM-G3609', 'SM-G3609', 118);
INSERT INTO `web_brand_model` VALUES (1181205, 2, 'SM-N920S', 'SM-N920S', 118);
INSERT INTO `web_brand_model` VALUES (1181206, 2, 'GT-I9082C', 'GT-I9082C', 118);
INSERT INTO `web_brand_model` VALUES (1181207, 2, 'SM-J710GN', 'SM-J710GN', 118);
INSERT INTO `web_brand_model` VALUES (1181208, 2, 'SM-A730F', 'SM-A730F', 118);
INSERT INTO `web_brand_model` VALUES (1181209, 2, 'SM-G3589W', 'SM-G3589W', 118);
INSERT INTO `web_brand_model` VALUES (1181210, 2, 'SM-T321', 'SM-T321', 118);
INSERT INTO `web_brand_model` VALUES (1181211, 2, 'SM-G3502C', 'SM-G3502C', 118);
INSERT INTO `web_brand_model` VALUES (1181212, 2, 'SM-G925V', 'SM-G925V', 118);
INSERT INTO `web_brand_model` VALUES (1181213, 2, 'SM-G977N', 'SM-G977N', 118);
INSERT INTO `web_brand_model` VALUES (1181214, 2, 'GT-I9082I', 'GT-I9082I', 118);
INSERT INTO `web_brand_model` VALUES (1181215, 2, 'SM-A3009', 'SM-A3009', 118);
INSERT INTO `web_brand_model` VALUES (1181216, 2, 'SM-G3819D', 'SM-G3819D', 118);
INSERT INTO `web_brand_model` VALUES (1181217, 2, 'SM-G900H', 'SM-G900H', 118);
INSERT INTO `web_brand_model` VALUES (1181218, 2, 'GT-I8558', 'GT-I8558', 118);
INSERT INTO `web_brand_model` VALUES (1181219, 2, 'SM-G532G', 'SM-G532G', 118);
INSERT INTO `web_brand_model` VALUES (1181220, 2, 'SM-G960F', 'SM-G960F', 118);
INSERT INTO `web_brand_model` VALUES (1181221, 2, 'SM-J600G', 'SM-J600G', 118);
INSERT INTO `web_brand_model` VALUES (1181222, 2, 'SM-N900L', 'SM-N900L', 118);
INSERT INTO `web_brand_model` VALUES (1181223, 2, 'XSMAX', 'XSMAX', 118);
INSERT INTO `web_brand_model` VALUES (1181224, 2, 'GT-P3100', 'GT-P3100', 118);
INSERT INTO `web_brand_model` VALUES (1181225, 2, 'SAMSUNGGALAXYA9', 'SAMSUNGGALAXYA9', 118);
INSERT INTO `web_brand_model` VALUES (1181226, 2, 'SM-G965U', 'SM-G965U', 118);
INSERT INTO `web_brand_model` VALUES (1181227, 2, 'SM-T705', 'SM-T705', 118);
INSERT INTO `web_brand_model` VALUES (1181228, 2, 'GT-I9128E', 'GT-I9128E', 118);
INSERT INTO `web_brand_model` VALUES (1181229, 2, 'SM-C1158', 'SM-C1158', 118);
INSERT INTO `web_brand_model` VALUES (1181230, 2, 'SM-N900V', 'SM-N900V', 118);
INSERT INTO `web_brand_model` VALUES (1181231, 2, 'SM-N916S', 'SM-N916S', 118);
INSERT INTO `web_brand_model` VALUES (1181232, 2, 'GT-I9128I', 'GT-I9128I', 118);
INSERT INTO `web_brand_model` VALUES (1181233, 2, 'GT-N5120', 'GT-N5120', 118);
INSERT INTO `web_brand_model` VALUES (1181234, 2, 'SAMSUNGGALAXYS7', 'SAMSUNGGALAXYS7', 118);
INSERT INTO `web_brand_model` VALUES (1181235, 2, 'SM-A3050', 'SM-A3050', 118);
INSERT INTO `web_brand_model` VALUES (1181236, 2, 'SM-G935S', 'SM-G935S', 118);
INSERT INTO `web_brand_model` VALUES (1181237, 2, 'SM-N920K', 'SM-N920K', 118);
INSERT INTO `web_brand_model` VALUES (1181238, 2, 'SM-N910C', 'SM-N910C', 118);
INSERT INTO `web_brand_model` VALUES (1181239, 2, 'SM-N950U', 'SM-N950U', 118);
INSERT INTO `web_brand_model` VALUES (1181240, 2, 'SM-A750GN', 'SM-A750GN', 118);
INSERT INTO `web_brand_model` VALUES (1181241, 2, 'SM-T2519', 'SM-T2519', 118);
INSERT INTO `web_brand_model` VALUES (1181242, 2, 'SAMSUNG-SM-N900A', 'SAMSUNG-SM-N900A', 118);
INSERT INTO `web_brand_model` VALUES (1181243, 2, 'SM-G3509', 'SM-G3509', 118);
INSERT INTO `web_brand_model` VALUES (1181244, 2, 'SM-G610Y', 'SM-G610Y', 118);
INSERT INTO `web_brand_model` VALUES (1181245, 2, 'SM-G920P', 'SM-G920P', 118);
INSERT INTO `web_brand_model` VALUES (1181246, 2, 'SM-G960U', 'SM-G960U', 118);
INSERT INTO `web_brand_model` VALUES (1181247, 2, 'SM-J730GM', 'SM-J730GM', 118);
INSERT INTO `web_brand_model` VALUES (1181248, 2, 'SM-A520F', 'SM-A520F', 118);
INSERT INTO `web_brand_model` VALUES (1181249, 2, 'SM-J250F', 'SM-J250F', 118);
INSERT INTO `web_brand_model` VALUES (1181250, 2, 'SM-N960U', 'SM-N960U', 118);
INSERT INTO `web_brand_model` VALUES (1181251, 2, 'SM-T2556', 'SM-T2556', 118);
INSERT INTO `web_brand_model` VALUES (1181252, 2, 'SAMSUNG-SM-G891A', 'SAMSUNG-SM-G891A', 118);
INSERT INTO `web_brand_model` VALUES (1181253, 2, 'SM-G8858', 'SM-G8858', 118);
INSERT INTO `web_brand_model` VALUES (1181254, 2, 'SM-C7018', 'SM-C7018', 118);
INSERT INTO `web_brand_model` VALUES (1181255, 2, 'SM-G3586V', 'SM-G3586V', 118);
INSERT INTO `web_brand_model` VALUES (1181256, 2, 'SM-G965U1', 'SM-G965U1', 118);
INSERT INTO `web_brand_model` VALUES (1181257, 2, 'SM-P901', 'SM-P901', 118);
INSERT INTO `web_brand_model` VALUES (1181258, 2, 'SM-T805', 'SM-T805', 118);
INSERT INTO `web_brand_model` VALUES (1181259, 2, 'GT-I9168I', 'GT-I9168I', 118);
INSERT INTO `web_brand_model` VALUES (1181260, 2, 'SM-J500G', 'SM-J500G', 118);
INSERT INTO `web_brand_model` VALUES (1181261, 2, 'SM-J510L', 'SM-J510L', 118);
INSERT INTO `web_brand_model` VALUES (1181262, 2, 'SM-T285', 'SM-T285', 118);
INSERT INTO `web_brand_model` VALUES (1181263, 2, 'SM-G975F', 'SM-G975F', 118);
INSERT INTO `web_brand_model` VALUES (1181264, 2, 'SM-T815C', 'SM-T815C', 118);
INSERT INTO `web_brand_model` VALUES (1181265, 2, 'GT-I9100G', 'GT-I9100G', 118);
INSERT INTO `web_brand_model` VALUES (1181266, 2, 'GT-P5100', 'GT-P5100', 118);
INSERT INTO `web_brand_model` VALUES (1181267, 2, 'SAMSUNGGT-I9508', 'SAMSUNGGT-I9508', 118);
INSERT INTO `web_brand_model` VALUES (1181268, 2, 'SM-G920F', 'SM-G920F', 118);
INSERT INTO `web_brand_model` VALUES (1181269, 2, 'SM-G920I', 'SM-G920I', 118);
INSERT INTO `web_brand_model` VALUES (1181270, 2, 'SM-G928P', 'SM-G928P', 118);
INSERT INTO `web_brand_model` VALUES (1181271, 2, 'SM-G930S', 'SM-G930S', 118);
INSERT INTO `web_brand_model` VALUES (1181272, 2, 'SM-J330G', 'SM-J330G', 118);
INSERT INTO `web_brand_model` VALUES (1181273, 2, 'T8-PLUSMS', 'T8-PLUSMS', 118);
INSERT INTO `web_brand_model` VALUES (1181274, 2, 'SAMSUNGGALAXYC5', 'SAMSUNGGALAXYC5', 118);
INSERT INTO `web_brand_model` VALUES (1181275, 2, 'SM-G900J', 'SM-G900J', 118);
INSERT INTO `web_brand_model` VALUES (1181276, 2, 'SM-J500F', 'SM-J500F', 118);
INSERT INTO `web_brand_model` VALUES (1181277, 2, 'SM-J700K', 'SM-J700K', 118);
INSERT INTO `web_brand_model` VALUES (1181278, 2, 'SM-T2558', 'SM-T2558', 118);
INSERT INTO `web_brand_model` VALUES (1181279, 2, 'SAMSUNGGALAXYC7', 'SAMSUNGGALAXYC7', 118);
INSERT INTO `web_brand_model` VALUES (1181280, 2, 'SAMSUNGGALAXYNOTE5', 'SAMSUNGGALAXYNOTE5', 118);
INSERT INTO `web_brand_model` VALUES (1181281, 2, 'SM-G900V', 'SM-G900V', 118);
INSERT INTO `web_brand_model` VALUES (1181282, 2, 'SM-G960N', 'SM-G960N', 118);
INSERT INTO `web_brand_model` VALUES (1181283, 2, 'SM-P605', 'SM-P605', 118);
INSERT INTO `web_brand_model` VALUES (1181284, 2, 'SM-T561', 'SM-T561', 118);
INSERT INTO `web_brand_model` VALUES (1181285, 2, 'GT-I9260', 'GT-I9260', 118);
INSERT INTO `web_brand_model` VALUES (1181286, 2, 'GT-N7000', 'GT-N7000', 118);
INSERT INTO `web_brand_model` VALUES (1181287, 2, 'GT-S7562I', 'GT-S7562I', 118);
INSERT INTO `web_brand_model` VALUES (1181288, 2, 'SM-G9098', 'SM-G9098', 118);
INSERT INTO `web_brand_model` VALUES (1181289, 2, 'SM-T320', 'SM-T320', 118);
INSERT INTO `web_brand_model` VALUES (1181290, 2, 'SM-T531', 'SM-T531', 118);
INSERT INTO `web_brand_model` VALUES (1181291, 2, 'GALAXYS7EDGE', 'GALAXYS7EDGE', 118);
INSERT INTO `web_brand_model` VALUES (1181292, 2, 'GT-N7108D', 'GT-N7108D', 118);
INSERT INTO `web_brand_model` VALUES (1181293, 2, 'MEIGU_M7', 'MEIGU_M7', 118);
INSERT INTO `web_brand_model` VALUES (1181294, 2, 'SAMSUNGGALAXYC9', 'SAMSUNGGALAXYC9', 118);
INSERT INTO `web_brand_model` VALUES (1181295, 2, 'SAMSUNGGALAXYNOTE4', 'SAMSUNGGALAXYNOTE4', 118);
INSERT INTO `web_brand_model` VALUES (1181296, 2, 'SM-G531H', 'SM-G531H', 118);
INSERT INTO `web_brand_model` VALUES (1181297, 2, 'SM-N920I', 'SM-N920I', 118);
INSERT INTO `web_brand_model` VALUES (1181298, 2, 'GT-I9235', 'GT-I9235', 118);
INSERT INTO `web_brand_model` VALUES (1181299, 2, 'GT-S7898', 'GT-S7898', 118);
INSERT INTO `web_brand_model` VALUES (1181300, 2, 'SAMSUNGGALAXYNOTE3', 'SAMSUNGGALAXYNOTE3', 118);
INSERT INTO `web_brand_model` VALUES (1181301, 2, 'SM-G3556D', 'SM-G3556D', 118);
INSERT INTO `web_brand_model` VALUES (1181302, 2, 'SM-G920L', 'SM-G920L', 118);
INSERT INTO `web_brand_model` VALUES (1181303, 2, 'SM-N900K', 'SM-N900K', 118);
INSERT INTO `web_brand_model` VALUES (1181304, 2, 'SM-N910S', 'SM-N910S', 118);
INSERT INTO `web_brand_model` VALUES (1181305, 2, 'SM-T719C', 'SM-T719C', 118);
INSERT INTO `web_brand_model` VALUES (1181306, 2, 'GT-I9100', 'GT-I9100', 118);
INSERT INTO `web_brand_model` VALUES (1181307, 2, 'GT-I9128', 'GT-I9128', 118);
INSERT INTO `web_brand_model` VALUES (1181308, 2, 'SM-A720F', 'SM-A720F', 118);
INSERT INTO `web_brand_model` VALUES (1181309, 2, 'SM-C7108', 'SM-C7108', 118);
INSERT INTO `web_brand_model` VALUES (1181310, 2, 'SM-G935V', 'SM-G935V', 118);
INSERT INTO `web_brand_model` VALUES (1181311, 2, 'SM-J320FN', 'SM-J320FN', 118);
INSERT INTO `web_brand_model` VALUES (1181312, 2, 'SM-N900P', 'SM-N900P', 118);
INSERT INTO `web_brand_model` VALUES (1181313, 2, 'SM-N960U1', 'SM-N960U1', 118);
INSERT INTO `web_brand_model` VALUES (1181314, 2, 'SM-P555C', 'SM-P555C', 118);
INSERT INTO `web_brand_model` VALUES (1181315, 2, 'SM-T285YD', 'SM-T285YD', 118);
INSERT INTO `web_brand_model` VALUES (1181316, 2, 'GT-I8268', 'GT-I8268', 118);
INSERT INTO `web_brand_model` VALUES (1181317, 2, 'GT-I9105P', 'GT-I9105P', 118);
INSERT INTO `web_brand_model` VALUES (1181318, 2, 'GT-I9168', 'GT-I9168', 118);
INSERT INTO `web_brand_model` VALUES (1181319, 2, 'SM-G930L', 'SM-G930L', 118);
INSERT INTO `web_brand_model` VALUES (1181320, 2, 'SM-J200G', 'SM-J200G', 118);
INSERT INTO `web_brand_model` VALUES (1181321, 2, 'SM-N935F', 'SM-N935F', 118);
INSERT INTO `web_brand_model` VALUES (1181322, 2, 'SM-A500H', 'SM-A500H', 118);
INSERT INTO `web_brand_model` VALUES (1181323, 2, 'SM-J710F', 'SM-J710F', 118);
INSERT INTO `web_brand_model` VALUES (1181324, 2, 'SM-N910F', 'SM-N910F', 118);
INSERT INTO `web_brand_model` VALUES (1181325, 2, 'SM-N910K', 'SM-N910K', 118);
INSERT INTO `web_brand_model` VALUES (1181326, 2, 'SM-T3777', 'SM-T3777', 118);
INSERT INTO `web_brand_model` VALUES (1181327, 2, 'GT-I9305', 'GT-I9305', 118);
INSERT INTO `web_brand_model` VALUES (1181328, 2, 'SAMSUNGSM-J3119', 'SAMSUNGSM-J3119', 118);
INSERT INTO `web_brand_model` VALUES (1181329, 2, 'SM-A530F', 'SM-A530F', 118);
INSERT INTO `web_brand_model` VALUES (1181330, 2, 'SM-A530N', 'SM-A530N', 118);
INSERT INTO `web_brand_model` VALUES (1181331, 2, 'SM-G530H', 'SM-G530H', 118);
INSERT INTO `web_brand_model` VALUES (1181332, 2, 'SM-G900I', 'SM-G900I', 118);
INSERT INTO `web_brand_model` VALUES (1181333, 2, 'SM-G935L', 'SM-G935L', 118);
INSERT INTO `web_brand_model` VALUES (1181334, 2, 'SM-J701F', 'SM-J701F', 118);
INSERT INTO `web_brand_model` VALUES (1181335, 2, 'SM-A505F', 'SM-A505F', 118);
INSERT INTO `web_brand_model` VALUES (1181336, 2, 'SM-A700S', 'SM-A700S', 118);
INSERT INTO `web_brand_model` VALUES (1181337, 2, 'SM-G532F', 'SM-G532F', 118);
INSERT INTO `web_brand_model` VALUES (1181338, 2, 'SM-T585N0', 'SM-T585N0', 118);
INSERT INTO `web_brand_model` VALUES (1181339, 2, 'SAMSUNGGALAXYS6', 'SAMSUNGGALAXYS6', 118);
INSERT INTO `web_brand_model` VALUES (1181340, 2, 'SM-C9008', 'SM-C9008', 118);
INSERT INTO `web_brand_model` VALUES (1181341, 2, 'SM-G5528', 'SM-G5528', 118);
INSERT INTO `web_brand_model` VALUES (1181342, 2, 'SM-G720N0', 'SM-G720N0', 118);
INSERT INTO `web_brand_model` VALUES (1181343, 2, 'SM-G900P', 'SM-G900P', 118);
INSERT INTO `web_brand_model` VALUES (1181344, 2, 'SM-J510GN', 'SM-J510GN', 118);
INSERT INTO `web_brand_model` VALUES (1181345, 2, 'SM-J530Y', 'SM-J530Y', 118);
INSERT INTO `web_brand_model` VALUES (1181346, 2, 'SM-P355C', 'SM-P355C', 118);
INSERT INTO `web_brand_model` VALUES (1181347, 2, 'SM-P600', 'SM-P600', 118);
INSERT INTO `web_brand_model` VALUES (1181348, 2, 'SM-A920F', 'SM-A920F', 118);
INSERT INTO `web_brand_model` VALUES (1181349, 2, 'SM-G570Y', 'SM-G570Y', 118);
INSERT INTO `web_brand_model` VALUES (1181350, 2, 'SM-G920S', 'SM-G920S', 118);
INSERT INTO `web_brand_model` VALUES (1181351, 2, 'SM-G965W', 'SM-G965W', 118);
INSERT INTO `web_brand_model` VALUES (1181352, 2, 'SM-N900A', 'SM-N900A', 118);
INSERT INTO `web_brand_model` VALUES (1181353, 2, 'SM-N920P', 'SM-N920P', 118);
INSERT INTO `web_brand_model` VALUES (1181354, 2, 'SM-N9300', 'SM-N9300', 118);
INSERT INTO `web_brand_model` VALUES (1181355, 2, 'SM-T325', 'SM-T325', 118);
INSERT INTO `web_brand_model` VALUES (1181356, 2, 'SM-T713', 'SM-T713', 118);
INSERT INTO `web_brand_model` VALUES (1181357, 2, 'GT-I9268', 'GT-I9268', 118);
INSERT INTO `web_brand_model` VALUES (1181358, 2, 'GT-S6818', 'GT-S6818', 118);
INSERT INTO `web_brand_model` VALUES (1181359, 2, 'GT-S7568I', 'GT-S7568I', 118);
INSERT INTO `web_brand_model` VALUES (1181360, 2, 'SM-A710L', 'SM-A710L', 118);
INSERT INTO `web_brand_model` VALUES (1181361, 2, 'SM-G7105', 'SM-G7105', 118);
INSERT INTO `web_brand_model` VALUES (1181362, 2, 'SM-G900L', 'SM-G900L', 118);
INSERT INTO `web_brand_model` VALUES (1181363, 2, 'SM-G920W8', 'SM-G920W8', 118);
INSERT INTO `web_brand_model` VALUES (1181364, 2, 'SM-G935K', 'SM-G935K', 118);
INSERT INTO `web_brand_model` VALUES (1181365, 2, 'SM-G975U1', 'SM-G975U1', 118);
INSERT INTO `web_brand_model` VALUES (1181366, 2, 'SM-J320N0', 'SM-J320N0', 118);
INSERT INTO `web_brand_model` VALUES (1181367, 2, 'SM-T116NU', 'SM-T116NU', 118);
INSERT INTO `web_brand_model` VALUES (1181368, 2, 'SM-T715Y', 'SM-T715Y', 118);
INSERT INTO `web_brand_model` VALUES (1181369, 2, 'SM-T827V', 'SM-T827V', 118);
INSERT INTO `web_brand_model` VALUES (1181370, 2, 'GT-I9507', 'GT-I9507', 118);
INSERT INTO `web_brand_model` VALUES (1181371, 2, 'SAMSUNG-T805S', 'SAMSUNG-T805S', 118);
INSERT INTO `web_brand_model` VALUES (1181372, 2, 'SM-A500F', 'SM-A500F', 118);
INSERT INTO `web_brand_model` VALUES (1181373, 2, 'SM-A710F', 'SM-A710F', 118);
INSERT INTO `web_brand_model` VALUES (1181374, 2, 'SM-C101', 'SM-C101', 118);
INSERT INTO `web_brand_model` VALUES (1181375, 2, 'SM-G3858', 'SM-G3858', 118);
INSERT INTO `web_brand_model` VALUES (1181376, 2, 'SM-G925L', 'SM-G925L', 118);
INSERT INTO `web_brand_model` VALUES (1181377, 2, 'SM-G928T', 'SM-G928T', 118);
INSERT INTO `web_brand_model` VALUES (1181378, 2, 'SM-J200GU', 'SM-J200GU', 118);
INSERT INTO `web_brand_model` VALUES (1181379, 2, 'SM-N910G', 'SM-N910G', 118);
INSERT INTO `web_brand_model` VALUES (1181380, 2, 'SM-N910L', 'SM-N910L', 118);
INSERT INTO `web_brand_model` VALUES (1181381, 2, 'SM-N920T', 'SM-N920T', 118);
INSERT INTO `web_brand_model` VALUES (1181382, 2, 'SM-S327VL', 'SM-S327VL', 118);
INSERT INTO `web_brand_model` VALUES (1181383, 2, 'SM-T357T', 'SM-T357T', 118);
INSERT INTO `web_brand_model` VALUES (1181384, 2, 'GT-I9060I', 'GT-I9060I', 118);
INSERT INTO `web_brand_model` VALUES (1181385, 2, 'GT-I9301I', 'GT-I9301I', 118);
INSERT INTO `web_brand_model` VALUES (1181386, 2, 'GT-P5200', 'GT-P5200', 118);
INSERT INTO `web_brand_model` VALUES (1181387, 2, 'SM-G3502U', 'SM-G3502U', 118);
INSERT INTO `web_brand_model` VALUES (1181388, 2, 'SM-G906S', 'SM-G906S', 118);
INSERT INTO `web_brand_model` VALUES (1181389, 2, 'SM-G950U1', 'SM-G950U1', 118);
INSERT INTO `web_brand_model` VALUES (1181390, 2, 'SM-J415GN', 'SM-J415GN', 118);
INSERT INTO `web_brand_model` VALUES (1181391, 2, 'SM-J727T1', 'SM-J727T1', 118);
INSERT INTO `web_brand_model` VALUES (1181392, 2, 'SM-N910H', 'SM-N910H', 118);
INSERT INTO `web_brand_model` VALUES (1181393, 2, 'GALAXYS4', 'GALAXYS4', 118);
INSERT INTO `web_brand_model` VALUES (1181394, 2, 'SM-G3558', 'SM-G3558', 118);
INSERT INTO `web_brand_model` VALUES (1181395, 2, 'SM-G920T', 'SM-G920T', 118);
INSERT INTO `web_brand_model` VALUES (1181396, 2, 'SM-G950W', 'SM-G950W', 118);
INSERT INTO `web_brand_model` VALUES (1181397, 2, 'SM-J330F', 'SM-J330F', 118);
INSERT INTO `web_brand_model` VALUES (1181398, 2, 'SM-J5007', 'SM-J5007', 118);
INSERT INTO `web_brand_model` VALUES (1181399, 2, 'SM-N915G', 'SM-N915G', 118);
INSERT INTO `web_brand_model` VALUES (1181400, 2, 'SM-T560', 'SM-T560', 118);
INSERT INTO `web_brand_model` VALUES (1181401, 2, 'SM-T700', 'SM-T700', 118);
INSERT INTO `web_brand_model` VALUES (1181402, 2, 'GT-I8262D', 'GT-I8262D', 118);
INSERT INTO `web_brand_model` VALUES (1181403, 2, 'SM-G360H', 'SM-G360H', 118);
INSERT INTO `web_brand_model` VALUES (1181404, 2, 'SM-G610S', 'SM-G610S', 118);
INSERT INTO `web_brand_model` VALUES (1181405, 2, 'SM-G900', 'SM-G900', 118);
INSERT INTO `web_brand_model` VALUES (1181406, 2, 'SM-G920K', 'SM-G920K', 118);
INSERT INTO `web_brand_model` VALUES (1181407, 2, 'SM-G955U1', 'SM-G955U1', 118);
INSERT INTO `web_brand_model` VALUES (1181408, 2, 'SM-J400F', 'SM-J400F', 118);
INSERT INTO `web_brand_model` VALUES (1181409, 2, 'SM-J500N0', 'SM-J500N0', 118);
INSERT INTO `web_brand_model` VALUES (1181410, 2, 'SM-N900W8', 'SM-N900W8', 118);
INSERT INTO `web_brand_model` VALUES (1181411, 2, 'SM-N960W', 'SM-N960W', 118);
INSERT INTO `web_brand_model` VALUES (1181412, 2, 'SM-P555', 'SM-P555', 118);
INSERT INTO `web_brand_model` VALUES (1181413, 2, 'SM-T111', 'SM-T111', 118);
INSERT INTO `web_brand_model` VALUES (1181414, 2, 'SM-T835C', 'SM-T835C', 118);
INSERT INTO `web_brand_model` VALUES (1181415, 2, 'GT-S7562C', 'GT-S7562C', 118);
INSERT INTO `web_brand_model` VALUES (1181416, 2, 'RF-V7100', 'RF-V7100', 118);
INSERT INTO `web_brand_model` VALUES (1181417, 2, 'SM-G3606', 'SM-G3606', 118);
INSERT INTO `web_brand_model` VALUES (1181418, 2, 'SM-G532M', 'SM-G532M', 118);
INSERT INTO `web_brand_model` VALUES (1181419, 2, 'SM-G925K', 'SM-G925K', 118);
INSERT INTO `web_brand_model` VALUES (1181420, 2, 'SM-G935W8', 'SM-G935W8', 118);
INSERT INTO `web_brand_model` VALUES (1181421, 2, 'SM-G975N', 'SM-G975N', 118);
INSERT INTO `web_brand_model` VALUES (1181422, 2, 'SM-J415F', 'SM-J415F', 118);
INSERT INTO `web_brand_model` VALUES (1181423, 2, 'SM-J530F', 'SM-J530F', 118);
INSERT INTO `web_brand_model` VALUES (1181424, 2, 'SM-J700H', 'SM-J700H', 118);
INSERT INTO `web_brand_model` VALUES (1181425, 2, 'SM-J730G', 'SM-J730G', 118);
INSERT INTO `web_brand_model` VALUES (1181426, 2, 'SM-N910P', 'SM-N910P', 118);
INSERT INTO `web_brand_model` VALUES (1181427, 2, 'SM-N935K', 'SM-N935K', 118);
INSERT INTO `web_brand_model` VALUES (1181428, 2, 'SM-N950W', 'SM-N950W', 118);
INSERT INTO `web_brand_model` VALUES (1181429, 2, 'SM-T385C', 'SM-T385C', 118);
INSERT INTO `web_brand_model` VALUES (1181430, 2, 'SM-T530', 'SM-T530', 118);
INSERT INTO `web_brand_model` VALUES (1181431, 2, 'GT-I9220', 'GT-I9220', 118);
INSERT INTO `web_brand_model` VALUES (1181432, 2, 'GT-S7562', 'GT-S7562', 118);
INSERT INTO `web_brand_model` VALUES (1181433, 2, 'SAMSUNG-N9106', 'SAMSUNG-N9106', 118);
INSERT INTO `web_brand_model` VALUES (1181434, 2, 'SM-A500K', 'SM-A500K', 118);
INSERT INTO `web_brand_model` VALUES (1181435, 2, 'SM-A510F', 'SM-A510F', 118);
INSERT INTO `web_brand_model` VALUES (1181436, 2, 'SMART', 'SMART', 118);
INSERT INTO `web_brand_model` VALUES (1181437, 2, 'SM-G3508', 'SM-G3508', 118);
INSERT INTO `web_brand_model` VALUES (1181438, 2, 'SM-G600S', 'SM-G600S', 118);
INSERT INTO `web_brand_model` VALUES (1181439, 2, 'SM-G610M', 'SM-G610M', 118);
INSERT INTO `web_brand_model` VALUES (1181440, 2, 'SM-G850F', 'SM-G850F', 118);
INSERT INTO `web_brand_model` VALUES (1181441, 2, 'SM-G925T', 'SM-G925T', 118);
INSERT INTO `web_brand_model` VALUES (1181442, 2, 'SM-G928F', 'SM-G928F', 118);
INSERT INTO `web_brand_model` VALUES (1181443, 2, 'SM-G935U', 'SM-G935U', 118);
INSERT INTO `web_brand_model` VALUES (1181444, 2, 'SM-G955W', 'SM-G955W', 118);
INSERT INTO `web_brand_model` VALUES (1181445, 2, 'SM-G973F', 'SM-G973F', 118);
INSERT INTO `web_brand_model` VALUES (1181446, 2, 'SM-J810Y', 'SM-J810Y', 118);
INSERT INTO `web_brand_model` VALUES (1181447, 2, 'SM-N920V', 'SM-N920V', 118);
INSERT INTO `web_brand_model` VALUES (1181448, 2, 'SM-T215', 'SM-T215', 118);
INSERT INTO `web_brand_model` VALUES (1181449, 2, 'SM-T331', 'SM-T331', 118);
INSERT INTO `web_brand_model` VALUES (1181450, 2, 'SM-T550', 'SM-T550', 118);
INSERT INTO `web_brand_model` VALUES (1181451, 2, 'SM-A105M', 'SM-A105M', 118);
INSERT INTO `web_brand_model` VALUES (1181452, 2, 'SM-C5018', 'SM-C5018', 118);
INSERT INTO `web_brand_model` VALUES (1181453, 2, 'SM-G9708', 'SM-G9708', 118);
INSERT INTO `web_brand_model` VALUES (1181454, 2, 'SM-G973U1', 'SM-G973U1', 118);
INSERT INTO `web_brand_model` VALUES (1181455, 2, 'SM-J120F', 'SM-J120F', 118);
INSERT INTO `web_brand_model` VALUES (1181456, 2, 'SM-J500H', 'SM-J500H', 118);
INSERT INTO `web_brand_model` VALUES (1181457, 2, 'SM-J510FN', 'SM-J510FN', 118);
INSERT INTO `web_brand_model` VALUES (1181458, 2, 'SM-J510UN', 'SM-J510UN', 118);
INSERT INTO `web_brand_model` VALUES (1181459, 2, 'SM-N950', 'SM-N950', 118);
INSERT INTO `web_brand_model` VALUES (1181460, 2, 'SM-T385', 'SM-T385', 118);
INSERT INTO `web_brand_model` VALUES (1181461, 2, 'SM-T555', 'SM-T555', 118);
INSERT INTO `web_brand_model` VALUES (1181462, 2, 'SM-T585C', 'SM-T585C', 118);
INSERT INTO `web_brand_model` VALUES (1181463, 2, 'GT-I9205', 'GT-I9205', 118);
INSERT INTO `web_brand_model` VALUES (1181464, 2, 'SAMSUNG-SM-G925A', 'SAMSUNG-SM-G925A', 118);
INSERT INTO `web_brand_model` VALUES (1181465, 2, 'SM-G355H', 'SM-G355H', 118);
INSERT INTO `web_brand_model` VALUES (1181466, 2, 'SM-G355M', 'SM-G355M', 118);
INSERT INTO `web_brand_model` VALUES (1181467, 2, 'SM-G900S', 'SM-G900S', 118);
INSERT INTO `web_brand_model` VALUES (1181468, 2, 'SM-G925A', 'SM-G925A', 118);
INSERT INTO `web_brand_model` VALUES (1181469, 2, 'SM-G925S', 'SM-G925S', 118);
INSERT INTO `web_brand_model` VALUES (1181470, 2, 'SM-G930V', 'SM-G930V', 118);
INSERT INTO `web_brand_model` VALUES (1181471, 2, 'SM-G935T', 'SM-G935T', 118);
INSERT INTO `web_brand_model` VALUES (1181472, 2, 'SM-G970N', 'SM-G970N', 118);
INSERT INTO `web_brand_model` VALUES (1181473, 2, 'SM-G975U', 'SM-G975U', 118);
INSERT INTO `web_brand_model` VALUES (1181474, 2, 'SM-J320G', 'SM-J320G', 118);
INSERT INTO `web_brand_model` VALUES (1181475, 2, 'SM-J410F', 'SM-J410F', 118);
INSERT INTO `web_brand_model` VALUES (1181476, 2, 'SM-J500M', 'SM-J500M', 118);
INSERT INTO `web_brand_model` VALUES (1181477, 2, 'SM-J610FN', 'SM-J610FN', 118);
INSERT INTO `web_brand_model` VALUES (1181478, 2, 'SM-J710K', 'SM-J710K', 118);
INSERT INTO `web_brand_model` VALUES (1181479, 2, 'SM-N950U1', 'SM-N950U1', 118);
INSERT INTO `web_brand_model` VALUES (1181480, 2, 'SM-P355', 'SM-P355', 118);
INSERT INTO `web_brand_model` VALUES (1181481, 2, 'SM-T377P', 'SM-T377P', 118);
INSERT INTO `web_brand_model` VALUES (1181482, 2, 'SM-T710', 'SM-T710', 118);
INSERT INTO `web_brand_model` VALUES (1181483, 2, 'GALAXYA9', 'GALAXYA9', 118);
INSERT INTO `web_brand_model` VALUES (1181484, 2, 'GT-I8258', 'GT-I8258', 118);
INSERT INTO `web_brand_model` VALUES (1181485, 2, 'GT-I9228', 'GT-I9228', 118);
INSERT INTO `web_brand_model` VALUES (1181486, 2, 'SAMSUNG-SM-J320A', 'SAMSUNG-SM-J320A', 118);
INSERT INTO `web_brand_model` VALUES (1181487, 2, 'SM-A520L', 'SM-A520L', 118);
INSERT INTO `web_brand_model` VALUES (1181488, 2, 'SM-A700FD', 'SM-A700FD', 118);
INSERT INTO `web_brand_model` VALUES (1181489, 2, 'SM-C1116', 'SM-C1116', 118);
INSERT INTO `web_brand_model` VALUES (1181490, 2, 'SM-G3502', 'SM-G3502', 118);
INSERT INTO `web_brand_model` VALUES (1181491, 2, 'SM-G570F', 'SM-G570F', 118);
INSERT INTO `web_brand_model` VALUES (1181492, 2, 'SM-G600FY', 'SM-G600FY', 118);
INSERT INTO `web_brand_model` VALUES (1181493, 2, 'SM-G900K', 'SM-G900K', 118);
INSERT INTO `web_brand_model` VALUES (1181494, 2, 'SM-G960U1', 'SM-G960U1', 118);
INSERT INTO `web_brand_model` VALUES (1181495, 2, 'SM-J111F', 'SM-J111F', 118);
INSERT INTO `web_brand_model` VALUES (1181496, 2, 'SM-J810M', 'SM-J810M', 118);
INSERT INTO `web_brand_model` VALUES (1181497, 2, 'SM-N916K', 'SM-N916K', 118);
INSERT INTO `web_brand_model` VALUES (1181498, 2, 'SM-N920C', 'SM-N920C', 118);
INSERT INTO `web_brand_model` VALUES (1181499, 2, 'SM-P607T', 'SM-P607T', 118);
INSERT INTO `web_brand_model` VALUES (1181500, 2, 'SM-T116', 'SM-T116', 118);
INSERT INTO `web_brand_model` VALUES (1181501, 2, 'SM-T239C', 'SM-T239C', 118);
INSERT INTO `web_brand_model` VALUES (1181502, 2, 'SM-T800', 'SM-T800', 118);
INSERT INTO `web_brand_model` VALUES (1181503, 2, 'GALAXYSERIES8', 'GALAXYSERIES8', 118);
INSERT INTO `web_brand_model` VALUES (1181504, 2, 'GT-I8200', 'GT-I8200', 118);
INSERT INTO `web_brand_model` VALUES (1181505, 2, 'SAMSUNG-SGH-I337', 'SAMSUNG-SGH-I337', 118);
INSERT INTO `web_brand_model` VALUES (1181506, 2, 'SM-A520W', 'SM-A520W', 118);
INSERT INTO `web_brand_model` VALUES (1181507, 2, 'SM-A600FN', 'SM-A600FN', 118);
INSERT INTO `web_brand_model` VALUES (1181508, 2, 'SM-A720S', 'SM-A720S', 118);
INSERT INTO `web_brand_model` VALUES (1181509, 2, 'SM-A750FN', 'SM-A750FN', 118);
INSERT INTO `web_brand_model` VALUES (1181510, 2, 'SM-A810YZ', 'SM-A810YZ', 118);
INSERT INTO `web_brand_model` VALUES (1181511, 2, 'SM-G3508I', 'SM-G3508I', 118);
INSERT INTO `web_brand_model` VALUES (1181512, 2, 'SM-G710K', 'SM-G710K', 118);
INSERT INTO `web_brand_model` VALUES (1181513, 2, 'SM-G750F', 'SM-G750F', 118);
INSERT INTO `web_brand_model` VALUES (1181514, 2, 'SM-G920V', 'SM-G920V', 118);
INSERT INTO `web_brand_model` VALUES (1181515, 2, 'SM-J200F', 'SM-J200F', 118);
INSERT INTO `web_brand_model` VALUES (1181516, 2, 'SM-J701M', 'SM-J701M', 118);
INSERT INTO `web_brand_model` VALUES (1181517, 2, 'SM-J727S', 'SM-J727S', 118);
INSERT INTO `web_brand_model` VALUES (1181518, 2, 'SM-J730K', 'SM-J730K', 118);
INSERT INTO `web_brand_model` VALUES (1181519, 2, 'SM-N900U', 'SM-N900U', 118);
INSERT INTO `web_brand_model` VALUES (1181520, 2, 'SM-T255S', 'SM-T255S', 118);
INSERT INTO `web_brand_model` VALUES (1181521, 2, 'SM-T810', 'SM-T810', 118);
INSERT INTO `web_brand_model` VALUES (1181522, 2, 'SM-T815Y', 'SM-T815Y', 118);
INSERT INTO `web_brand_model` VALUES (1181523, 2, 'GT-B9388', 'GT-B9388', 118);
INSERT INTO `web_brand_model` VALUES (1181524, 2, 'GT-I8190N', 'GT-I8190N', 118);
INSERT INTO `web_brand_model` VALUES (1181525, 2, 'GT-I8730', 'GT-I8730', 118);
INSERT INTO `web_brand_model` VALUES (1181526, 2, 'GT-I9103', 'GT-I9103', 118);
INSERT INTO `web_brand_model` VALUES (1181527, 2, 'GT-I9118', 'GT-I9118', 118);
INSERT INTO `web_brand_model` VALUES (1181528, 2, 'GT-P7500', 'GT-P7500', 118);
INSERT INTO `web_brand_model` VALUES (1181529, 2, 'GT-S7270', 'GT-S7270', 118);
INSERT INTO `web_brand_model` VALUES (1181530, 2, 'GT-S7278', 'GT-S7278', 118);
INSERT INTO `web_brand_model` VALUES (1181531, 2, 'GT-S7566', 'GT-S7566', 118);
INSERT INTO `web_brand_model` VALUES (1181532, 2, 'SAMSUNGNOTE4', 'SAMSUNGNOTE4', 118);
INSERT INTO `web_brand_model` VALUES (1181533, 2, 'SAMSUNG-SM-J727AZ', 'SAMSUNG-SM-J727AZ', 118);
INSERT INTO `web_brand_model` VALUES (1181534, 2, 'SAMSUNG-SM-N910A', 'SAMSUNG-SM-N910A', 118);
INSERT INTO `web_brand_model` VALUES (1181535, 2, 'SAMSUNG-SM-N920A', 'SAMSUNG-SM-N920A', 118);
INSERT INTO `web_brand_model` VALUES (1181536, 2, 'SM-A310F', 'SM-A310F', 118);
INSERT INTO `web_brand_model` VALUES (1181537, 2, 'SM-A500G', 'SM-A500G', 118);
INSERT INTO `web_brand_model` VALUES (1181538, 2, 'SM-A500L', 'SM-A500L', 118);
INSERT INTO `web_brand_model` VALUES (1181539, 2, 'SM-A750F', 'SM-A750F', 118);
INSERT INTO `web_brand_model` VALUES (1181540, 2, 'SM-C115', 'SM-C115', 118);
INSERT INTO `web_brand_model` VALUES (1181541, 2, 'SM-C710F', 'SM-C710F', 118);
INSERT INTO `web_brand_model` VALUES (1181542, 2, 'SM-G3815', 'SM-G3815', 118);
INSERT INTO `web_brand_model` VALUES (1181543, 2, 'SM-G570M', 'SM-G570M', 118);
INSERT INTO `web_brand_model` VALUES (1181544, 2, 'SM-G887N', 'SM-G887N', 118);
INSERT INTO `web_brand_model` VALUES (1181545, 2, 'SM-G906L', 'SM-G906L', 118);
INSERT INTO `web_brand_model` VALUES (1181546, 2, 'SM-G928K', 'SM-G928K', 118);
INSERT INTO `web_brand_model` VALUES (1181547, 2, 'SM-G960W', 'SM-G960W', 118);
INSERT INTO `web_brand_model` VALUES (1181548, 2, 'SM-G973N', 'SM-G973N', 118);
INSERT INTO `web_brand_model` VALUES (1181549, 2, 'SM-J110G', 'SM-J110G', 118);
INSERT INTO `web_brand_model` VALUES (1181550, 2, 'SM-J120H', 'SM-J120H', 118);
INSERT INTO `web_brand_model` VALUES (1181551, 2, 'SM-J200H', 'SM-J200H', 118);
INSERT INTO `web_brand_model` VALUES (1181552, 2, 'SM-J320W8', 'SM-J320W8', 118);
INSERT INTO `web_brand_model` VALUES (1181553, 2, 'SM-J600F', 'SM-J600F', 118);
INSERT INTO `web_brand_model` VALUES (1181554, 2, 'SM-J610F', 'SM-J610F', 118);
INSERT INTO `web_brand_model` VALUES (1181555, 2, 'SM-N900J', 'SM-N900J', 118);
INSERT INTO `web_brand_model` VALUES (1181556, 2, 'SM-T2397', 'SM-T2397', 118);
INSERT INTO `web_brand_model` VALUES (1181557, 2, 'SM-T337T', 'SM-T337T', 118);
INSERT INTO `web_brand_model` VALUES (1181558, 2, 'SM-T530NU', 'SM-T530NU', 118);
INSERT INTO `web_brand_model` VALUES (1181559, 2, 'SM-T535', 'SM-T535', 118);
INSERT INTO `web_brand_model` VALUES (1181560, 2, 'SM-T580', 'SM-T580', 118);
INSERT INTO `web_brand_model` VALUES (1181561, 2, 'SM-T585', 'SM-T585', 118);
INSERT INTO `web_brand_model` VALUES (1181562, 2, 'SM-T817P', 'SM-T817P', 118);
INSERT INTO `web_brand_model` VALUES (1181563, 2, 'SM-T817T', 'SM-T817T', 118);
INSERT INTO `web_brand_model` VALUES (1181564, 2, 'T-SMARTD28X', 'T-SMARTD28X', 118);
INSERT INTO `web_brand_model` VALUES (1181565, 2, 'AQUARISM5.5', 'AQUARISM5.5', 118);
INSERT INTO `web_brand_model` VALUES (1181566, 2, 'GALAXY', 'GALAXY', 118);
INSERT INTO `web_brand_model` VALUES (1181567, 2, 'GALAXYS9', 'GALAXYS9', 118);
INSERT INTO `web_brand_model` VALUES (1181568, 2, 'GT-I8190', 'GT-I8190', 118);
INSERT INTO `web_brand_model` VALUES (1181569, 2, 'GT-I8262', 'GT-I8262', 118);
INSERT INTO `web_brand_model` VALUES (1181570, 2, 'GT-I9108', 'GT-I9108', 118);
INSERT INTO `web_brand_model` VALUES (1181571, 2, 'GT-N8020', 'GT-N8020', 118);
INSERT INTO `web_brand_model` VALUES (1181572, 2, 'GT-P5210', 'GT-P5210', 118);
INSERT INTO `web_brand_model` VALUES (1181573, 2, 'GT-P6800', 'GT-P6800', 118);
INSERT INTO `web_brand_model` VALUES (1181574, 2, 'GT-P7300', 'GT-P7300', 118);
INSERT INTO `web_brand_model` VALUES (1181575, 2, 'SAMSUNGGT122S', 'SAMSUNGGT122S', 118);
INSERT INTO `web_brand_model` VALUES (1181576, 2, 'SAMSUNGT805', 'SAMSUNGT805', 118);
INSERT INTO `web_brand_model` VALUES (1181577, 2, 'SM-A520S', 'SM-A520S', 118);
INSERT INTO `web_brand_model` VALUES (1181578, 2, 'SM-A700K', 'SM-A700K', 118);
INSERT INTO `web_brand_model` VALUES (1181579, 2, 'SM-A710S', 'SM-A710S', 118);
INSERT INTO `web_brand_model` VALUES (1181580, 2, 'SM-A800IZ', 'SM-A800IZ', 118);
INSERT INTO `web_brand_model` VALUES (1181581, 2, 'SM-C900F', 'SM-C900F', 118);
INSERT INTO `web_brand_model` VALUES (1181582, 2, 'SM-C900Y', 'SM-C900Y', 118);
INSERT INTO `web_brand_model` VALUES (1181583, 2, 'SM-G530F', 'SM-G530F', 118);
INSERT INTO `web_brand_model` VALUES (1181584, 2, 'SM-G530FZ', 'SM-G530FZ', 118);
INSERT INTO `web_brand_model` VALUES (1181585, 2, 'SM-G532MT', 'SM-G532MT', 118);
INSERT INTO `web_brand_model` VALUES (1181586, 2, 'SM-G611L', 'SM-G611L', 118);
INSERT INTO `web_brand_model` VALUES (1181587, 2, 'SM-G800F', 'SM-G800F', 118);
INSERT INTO `web_brand_model` VALUES (1181588, 2, 'SM-G892A', 'SM-G892A', 118);
INSERT INTO `web_brand_model` VALUES (1181589, 2, 'SM-G900A', 'SM-G900A', 118);
INSERT INTO `web_brand_model` VALUES (1181590, 2, 'SM-G920', 'SM-G920', 118);
INSERT INTO `web_brand_model` VALUES (1181591, 2, 'SM-G9208(GALAXYS6)', 'SM-G9208(GALAXYS6)', 118);
INSERT INTO `web_brand_model` VALUES (1181592, 2, 'SM-G9287C', 'SM-G9287C', 118);
INSERT INTO `web_brand_model` VALUES (1181593, 2, 'SM-G928A', 'SM-G928A', 118);
INSERT INTO `web_brand_model` VALUES (1181594, 2, 'SM-G928C', 'SM-G928C', 118);
INSERT INTO `web_brand_model` VALUES (1181595, 2, 'SM-G973U', 'SM-G973U', 118);
INSERT INTO `web_brand_model` VALUES (1181596, 2, 'SM-J100F', 'SM-J100F', 118);
INSERT INTO `web_brand_model` VALUES (1181597, 2, 'SM-J111M', 'SM-J111M', 118);
INSERT INTO `web_brand_model` VALUES (1181598, 2, 'SM-J320F', 'SM-J320F', 118);
INSERT INTO `web_brand_model` VALUES (1181599, 2, 'SM-J600FN', 'SM-J600FN', 118);
INSERT INTO `web_brand_model` VALUES (1181600, 2, 'SM-J610G', 'SM-J610G', 118);
INSERT INTO `web_brand_model` VALUES (1181601, 2, 'SM-J710MN', 'SM-J710MN', 118);
INSERT INTO `web_brand_model` VALUES (1181602, 2, 'SM-N916L', 'SM-N916L', 118);
INSERT INTO `web_brand_model` VALUES (1181603, 2, 'SM-P555Y', 'SM-P555Y', 118);
INSERT INTO `web_brand_model` VALUES (1181604, 2, 'SM-P905V', 'SM-P905V', 118);
INSERT INTO `web_brand_model` VALUES (1181605, 2, 'SM-T235', 'SM-T235', 118);
INSERT INTO `web_brand_model` VALUES (1181606, 2, 'SM-T239', 'SM-T239', 118);
INSERT INTO `web_brand_model` VALUES (1181607, 2, 'SM-T595', 'SM-T595', 118);
INSERT INTO `web_brand_model` VALUES (1181608, 2, 'GALAXYNEXUS', 'GALAXYNEXUS', 118);
INSERT INTO `web_brand_model` VALUES (1181609, 2, 'GT-I8150', 'GT-I8150', 118);
INSERT INTO `web_brand_model` VALUES (1181610, 2, 'GT-I9060', 'GT-I9060', 118);
INSERT INTO `web_brand_model` VALUES (1181611, 2, 'GT-I9060L', 'GT-I9060L', 118);
INSERT INTO `web_brand_model` VALUES (1181612, 2, 'GT-I9082L', 'GT-I9082L', 118);
INSERT INTO `web_brand_model` VALUES (1181613, 2, 'GT-I9105', 'GT-I9105', 118);
INSERT INTO `web_brand_model` VALUES (1181614, 2, 'GT-I9128V', 'GT-I9128V', 118);
INSERT INTO `web_brand_model` VALUES (1181615, 2, 'GT-N5110', 'GT-N5110', 118);
INSERT INTO `web_brand_model` VALUES (1181616, 2, 'GT-P6200', 'GT-P6200', 118);
INSERT INTO `web_brand_model` VALUES (1181617, 2, 'JASMINE', 'JASMINE', 118);
INSERT INTO `web_brand_model` VALUES (1181618, 2, 'SAMSUNG-SM-G935A', 'SAMSUNG-SM-G935A', 118);
INSERT INTO `web_brand_model` VALUES (1181619, 2, 'SAMSUNG-SM-T337A', 'SAMSUNG-SM-T337A', 118);
INSERT INTO `web_brand_model` VALUES (1181620, 2, 'SAMSUNGT800', 'SAMSUNGT800', 118);
INSERT INTO `web_brand_model` VALUES (1181621, 2, 'SAMSUNG-T800', 'SAMSUNG-T800', 118);
INSERT INTO `web_brand_model` VALUES (1181622, 2, 'SM-A205GN', 'SM-A205GN', 118);
INSERT INTO `web_brand_model` VALUES (1181623, 2, 'SM-A3058', 'SM-A3058', 118);
INSERT INTO `web_brand_model` VALUES (1181624, 2, 'SM-A305F', 'SM-A305F', 118);
INSERT INTO `web_brand_model` VALUES (1181625, 2, 'SM-A500M', 'SM-A500M', 118);
INSERT INTO `web_brand_model` VALUES (1181626, 2, 'SM-A520K', 'SM-A520K', 118);
INSERT INTO `web_brand_model` VALUES (1181627, 2, 'SM-A600G', 'SM-A600G', 118);
INSERT INTO `web_brand_model` VALUES (1181628, 2, 'SM-A750N', 'SM-A750N', 118);
INSERT INTO `web_brand_model` VALUES (1181629, 2, 'SM-A910F', 'SM-A910F', 118);
INSERT INTO `web_brand_model` VALUES (1181630, 2, 'SM-A920N', 'SM-A920N', 118);
INSERT INTO `web_brand_model` VALUES (1181631, 2, 'SM-E500H', 'SM-E500H', 118);
INSERT INTO `web_brand_model` VALUES (1181632, 2, 'SM-G150NK', 'SM-G150NK', 118);
INSERT INTO `web_brand_model` VALUES (1181633, 2, 'SM-G3502T', 'SM-G3502T', 118);
INSERT INTO `web_brand_model` VALUES (1181634, 2, 'SM-G361H', 'SM-G361H', 118);
INSERT INTO `web_brand_model` VALUES (1181635, 2, 'SM-G386T1', 'SM-G386T1', 118);
INSERT INTO `web_brand_model` VALUES (1181636, 2, 'SM-G610L', 'SM-G610L', 118);
INSERT INTO `web_brand_model` VALUES (1181637, 2, 'SM-G885Y', 'SM-G885Y', 118);
INSERT INTO `web_brand_model` VALUES (1181638, 2, 'SM-G892U', 'SM-G892U', 118);
INSERT INTO `web_brand_model` VALUES (1181639, 2, 'SM-G9008V(GALAXYS5)', 'SM-G9008V(GALAXYS5)', 118);
INSERT INTO `web_brand_model` VALUES (1181640, 2, 'SM-G9092', 'SM-G9092', 118);
INSERT INTO `web_brand_model` VALUES (1181641, 2, 'SM-G925I', 'SM-G925I', 118);
INSERT INTO `web_brand_model` VALUES (1181642, 2, 'SM-G930T', 'SM-G930T', 118);
INSERT INTO `web_brand_model` VALUES (1181643, 2, 'SM-J105H', 'SM-J105H', 118);
INSERT INTO `web_brand_model` VALUES (1181644, 2, 'SM-J110L', 'SM-J110L', 118);
INSERT INTO `web_brand_model` VALUES (1181645, 2, 'SM-J320H', 'SM-J320H', 118);
INSERT INTO `web_brand_model` VALUES (1181646, 2, 'SM-J327T1', 'SM-J327T1', 118);
INSERT INTO `web_brand_model` VALUES (1181647, 2, 'SM-J415FN', 'SM-J415FN', 118);
INSERT INTO `web_brand_model` VALUES (1181648, 2, 'SM-J510S', 'SM-J510S', 118);
INSERT INTO `web_brand_model` VALUES (1181649, 2, 'SM-J530K', 'SM-J530K', 118);
INSERT INTO `web_brand_model` VALUES (1181650, 2, 'SM-J730F', 'SM-J730F', 118);
INSERT INTO `web_brand_model` VALUES (1181651, 2, 'SM-N750', 'SM-N750', 118);
INSERT INTO `web_brand_model` VALUES (1181652, 2, 'SM-N750L', 'SM-N750L', 118);
INSERT INTO `web_brand_model` VALUES (1181653, 2, 'SM-N750S', 'SM-N750S', 118);
INSERT INTO `web_brand_model` VALUES (1181654, 2, 'SM-N900D', 'SM-N900D', 118);
INSERT INTO `web_brand_model` VALUES (1181655, 2, 'SM-N920F', 'SM-N920F', 118);
INSERT INTO `web_brand_model` VALUES (1181656, 2, 'SM-N920G', 'SM-N920G', 118);
INSERT INTO `web_brand_model` VALUES (1181657, 2, 'SM-N920W8', 'SM-N920W8', 118);
INSERT INTO `web_brand_model` VALUES (1181658, 2, 'SM-P355Y', 'SM-P355Y', 118);
INSERT INTO `web_brand_model` VALUES (1181659, 2, 'SM-P905', 'SM-P905', 118);
INSERT INTO `web_brand_model` VALUES (1181660, 2, 'SM-T385L', 'SM-T385L', 118);
INSERT INTO `web_brand_model` VALUES (1181661, 2, 'SM-T819C', 'SM-T819C', 118);
INSERT INTO `web_brand_model` VALUES (1181662, 2, 'SM-T819Y', 'SM-T819Y', 118);
INSERT INTO `web_brand_model` VALUES (1181663, 2, 'T-SMARTL808S', 'T-SMARTL808S', 118);
INSERT INTO `web_brand_model` VALUES (1181664, 2, 'GALAXYS10', 'GALAXYS10', 118);
INSERT INTO `web_brand_model` VALUES (1181665, 2, 'GALAXYSERIES9', 'GALAXYSERIES9', 118);
INSERT INTO `web_brand_model` VALUES (1181666, 2, 'GT-I8160P', 'GT-I8160P', 118);
INSERT INTO `web_brand_model` VALUES (1181667, 2, 'GT-I9190', 'GT-I9190', 118);
INSERT INTO `web_brand_model` VALUES (1181668, 2, 'GT-I9195', 'GT-I9195', 118);
INSERT INTO `web_brand_model` VALUES (1181669, 2, 'GT-I9508C', 'GT-I9508C', 118);
INSERT INTO `web_brand_model` VALUES (1181670, 2, 'GT-N5105', 'GT-N5105', 118);
INSERT INTO `web_brand_model` VALUES (1181671, 2, 'GT-P5220', 'GT-P5220', 118);
INSERT INTO `web_brand_model` VALUES (1181672, 2, 'GT-S7278U', 'GT-S7278U', 118);
INSERT INTO `web_brand_model` VALUES (1181673, 2, 'IPHONEXSMAX', 'IPHONEXSMAX', 118);
INSERT INTO `web_brand_model` VALUES (1181674, 2, 'MSM8916', 'MSM8916', 118);
INSERT INTO `web_brand_model` VALUES (1181675, 2, 'MSM8953', 'MSM8953', 118);
INSERT INTO `web_brand_model` VALUES (1181676, 2, 'SAMSUNG-SM-G530AZ', 'SAMSUNG-SM-G530AZ', 118);
INSERT INTO `web_brand_model` VALUES (1181677, 2, 'SAMSUNG-SM-G850A', 'SAMSUNG-SM-G850A', 118);
INSERT INTO `web_brand_model` VALUES (1181678, 2, 'SAMSUNG-SM-J120A', 'SAMSUNG-SM-J120A', 118);
INSERT INTO `web_brand_model` VALUES (1181679, 2, 'SAMSUNG-SM-P907A', 'SAMSUNG-SM-P907A', 118);
INSERT INTO `web_brand_model` VALUES (1181680, 2, 'SAMSUNG-SM-T707A', 'SAMSUNG-SM-T707A', 118);
INSERT INTO `web_brand_model` VALUES (1181681, 2, 'SAMSUNG-SM-T817A', 'SAMSUNG-SM-T817A', 118);
INSERT INTO `web_brand_model` VALUES (1181682, 2, 'SM-A500FU', 'SM-A500FU', 118);
INSERT INTO `web_brand_model` VALUES (1181683, 2, 'SM-A500S', 'SM-A500S', 118);
INSERT INTO `web_brand_model` VALUES (1181684, 2, 'SM-A500Y', 'SM-A500Y', 118);
INSERT INTO `web_brand_model` VALUES (1181685, 2, 'SM-A600N', 'SM-A600N', 118);
INSERT INTO `web_brand_model` VALUES (1181686, 2, 'SM-A605GN', 'SM-A605GN', 118);
INSERT INTO `web_brand_model` VALUES (1181687, 2, 'SM-A710Y', 'SM-A710Y', 118);
INSERT INTO `web_brand_model` VALUES (1181688, 2, 'SM-A800F', 'SM-A800F', 118);
INSERT INTO `web_brand_model` VALUES (1181689, 2, 'SM-A800S', 'SM-A800S', 118);
INSERT INTO `web_brand_model` VALUES (1181690, 2, 'SM-E700H', 'SM-E700H', 118);
INSERT INTO `web_brand_model` VALUES (1181691, 2, 'SM-G530Y', 'SM-G530Y', 118);
INSERT INTO `web_brand_model` VALUES (1181692, 2, 'SM-G550T1', 'SM-G550T1', 118);
INSERT INTO `web_brand_model` VALUES (1181693, 2, 'SM-G610K', 'SM-G610K', 118);
INSERT INTO `web_brand_model` VALUES (1181694, 2, 'SM-G611F', 'SM-G611F', 118);
INSERT INTO `web_brand_model` VALUES (1181695, 2, 'SM-G615F', 'SM-G615F', 118);
INSERT INTO `web_brand_model` VALUES (1181696, 2, 'SM-G710', 'SM-G710', 118);
INSERT INTO `web_brand_model` VALUES (1181697, 2, 'SM-G900W8', 'SM-G900W8', 118);
INSERT INTO `web_brand_model` VALUES (1181698, 2, 'SM-G928L', 'SM-G928L', 118);
INSERT INTO `web_brand_model` VALUES (1181699, 2, 'SM-G928S', 'SM-G928S', 118);
INSERT INTO `web_brand_model` VALUES (1181700, 2, 'SM-J100H', 'SM-J100H', 118);
INSERT INTO `web_brand_model` VALUES (1181701, 2, 'SM-J106B', 'SM-J106B', 118);
INSERT INTO `web_brand_model` VALUES (1181702, 2, 'SM-J110H', 'SM-J110H', 118);
INSERT INTO `web_brand_model` VALUES (1181703, 2, 'SM-J120G', 'SM-J120G', 118);
INSERT INTO `web_brand_model` VALUES (1181704, 2, 'SM-J250G', 'SM-J250G', 118);
INSERT INTO `web_brand_model` VALUES (1181705, 2, 'SM-J320YZ', 'SM-J320YZ', 118);
INSERT INTO `web_brand_model` VALUES (1181706, 2, 'SM-J327T', 'SM-J327T', 118);
INSERT INTO `web_brand_model` VALUES (1181707, 2, 'SM-J327V', 'SM-J327V', 118);
INSERT INTO `web_brand_model` VALUES (1181708, 2, 'SM-J400G', 'SM-J400G', 118);
INSERT INTO `web_brand_model` VALUES (1181709, 2, 'SM-J400M', 'SM-J400M', 118);
INSERT INTO `web_brand_model` VALUES (1181710, 2, 'SM-J410G', 'SM-J410G', 118);
INSERT INTO `web_brand_model` VALUES (1181711, 2, 'SM-J727U', 'SM-J727U', 118);
INSERT INTO `web_brand_model` VALUES (1181712, 2, 'SM-N750K', 'SM-N750K', 118);
INSERT INTO `web_brand_model` VALUES (1181713, 2, 'SM-N900T', 'SM-N900T', 118);
INSERT INTO `web_brand_model` VALUES (1181714, 2, 'SM-N910T', 'SM-N910T', 118);
INSERT INTO `web_brand_model` VALUES (1181715, 2, 'SM-N910V', 'SM-N910V', 118);
INSERT INTO `web_brand_model` VALUES (1181716, 2, 'SM-P550', 'SM-P550', 118);
INSERT INTO `web_brand_model` VALUES (1181717, 2, 'SM-P900', 'SM-P900', 118);
INSERT INTO `web_brand_model` VALUES (1181718, 2, 'SM-T230', 'SM-T230', 118);
INSERT INTO `web_brand_model` VALUES (1181719, 2, 'SM-T235Y', 'SM-T235Y', 118);
INSERT INTO `web_brand_model` VALUES (1181720, 2, 'SM-T350', 'SM-T350', 118);
INSERT INTO `web_brand_model` VALUES (1181721, 2, 'SM-T375S', 'SM-T375S', 118);
INSERT INTO `web_brand_model` VALUES (1181722, 2, 'SM-T560NU', 'SM-T560NU', 118);
INSERT INTO `web_brand_model` VALUES (1181723, 2, 'SM-T715', 'SM-T715', 118);
INSERT INTO `web_brand_model` VALUES (1181724, 2, 'SM-T715N0', 'SM-T715N0', 118);
INSERT INTO `web_brand_model` VALUES (1181725, 2, 'SM-T719Y', 'SM-T719Y', 118);
INSERT INTO `web_brand_model` VALUES (1181726, 2, 'GALAXYS7', 'GALAXYS7', 118);
INSERT INTO `web_brand_model` VALUES (1181727, 2, 'GALAXYSERIES6S', 'GALAXYSERIES6S', 118);
INSERT INTO `web_brand_model` VALUES (1181728, 2, 'GT-B9062', 'GT-B9062', 118);
INSERT INTO `web_brand_model` VALUES (1181729, 2, 'GT-I8160', 'GT-I8160', 118);
INSERT INTO `web_brand_model` VALUES (1181730, 2, 'GT-I8580', 'GT-I8580', 118);
INSERT INTO `web_brand_model` VALUES (1181731, 2, 'GT-I9506', 'GT-I9506', 118);
INSERT INTO `web_brand_model` VALUES (1181732, 2, 'GT-P1000', 'GT-P1000', 118);
INSERT INTO `web_brand_model` VALUES (1181733, 2, 'GT-S6812I', 'GT-S6812I', 118);
INSERT INTO `web_brand_model` VALUES (1181734, 2, 'GT-S7898I', 'GT-S7898I', 118);
INSERT INTO `web_brand_model` VALUES (1181735, 2, 'SAMSUNGP5200', 'SAMSUNGP5200', 118);
INSERT INTO `web_brand_model` VALUES (1181736, 2, 'SAMSUNG-SM-G870A', 'SAMSUNG-SM-G870A', 118);
INSERT INTO `web_brand_model` VALUES (1181737, 2, 'SAMSUNG-SM-G890A', 'SAMSUNG-SM-G890A', 118);
INSERT INTO `web_brand_model` VALUES (1181738, 2, 'SAMSUNGT805S', 'SAMSUNGT805S', 118);
INSERT INTO `web_brand_model` VALUES (1181739, 2, 'SAMSUNGTAB4', 'SAMSUNGTAB4', 118);
INSERT INTO `web_brand_model` VALUES (1181740, 2, 'SM-A105G', 'SM-A105G', 118);
INSERT INTO `web_brand_model` VALUES (1181741, 2, 'SM-A300H', 'SM-A300H', 118);
INSERT INTO `web_brand_model` VALUES (1181742, 2, 'SM-A305GN', 'SM-A305GN', 118);
INSERT INTO `web_brand_model` VALUES (1181743, 2, 'SM-A320FL', 'SM-A320FL', 118);
INSERT INTO `web_brand_model` VALUES (1181744, 2, 'SM-A510M', 'SM-A510M', 118);
INSERT INTO `web_brand_model` VALUES (1181745, 2, 'SM-A510S', 'SM-A510S', 118);
INSERT INTO `web_brand_model` VALUES (1181746, 2, 'SM-A530W', 'SM-A530W', 118);
INSERT INTO `web_brand_model` VALUES (1181747, 2, 'SM-A605FN', 'SM-A605FN', 118);
INSERT INTO `web_brand_model` VALUES (1181748, 2, 'SM-A605G', 'SM-A605G', 118);
INSERT INTO `web_brand_model` VALUES (1181749, 2, 'SM-A605K', 'SM-A605K', 118);
INSERT INTO `web_brand_model` VALUES (1181750, 2, 'SM-A705F', 'SM-A705F', 118);
INSERT INTO `web_brand_model` VALUES (1181751, 2, 'SM-A710K', 'SM-A710K', 118);
INSERT INTO `web_brand_model` VALUES (1181752, 2, 'SM-A800I', 'SM-A800I', 118);
INSERT INTO `web_brand_model` VALUES (1181753, 2, 'SM-E700F', 'SM-E700F', 118);
INSERT INTO `web_brand_model` VALUES (1181754, 2, 'SM-G318H', 'SM-G318H', 118);
INSERT INTO `web_brand_model` VALUES (1181755, 2, 'SM-G350', 'SM-G350', 118);
INSERT INTO `web_brand_model` VALUES (1181756, 2, 'SM-G350E', 'SM-G350E', 118);
INSERT INTO `web_brand_model` VALUES (1181757, 2, 'SM-G357M', 'SM-G357M', 118);
INSERT INTO `web_brand_model` VALUES (1181758, 2, 'SM-G531F', 'SM-G531F', 118);
INSERT INTO `web_brand_model` VALUES (1181759, 2, 'SM-G550T', 'SM-G550T', 118);
INSERT INTO `web_brand_model` VALUES (1181760, 2, 'SM-G611K', 'SM-G611K', 118);
INSERT INTO `web_brand_model` VALUES (1181761, 2, 'SM-G7508W', 'SM-G7508W', 118);
INSERT INTO `web_brand_model` VALUES (1181762, 2, 'SM-G885S', 'SM-G885S', 118);
INSERT INTO `web_brand_model` VALUES (1181763, 2, 'SM-G900M', 'SM-G900M', 118);
INSERT INTO `web_brand_model` VALUES (1181764, 2, 'SM-G903W', 'SM-G903W', 118);
INSERT INTO `web_brand_model` VALUES (1181765, 2, 'SM-G930U', 'SM-G930U', 118);
INSERT INTO `web_brand_model` VALUES (1181766, 2, 'SM-G930W8', 'SM-G930W8', 118);
INSERT INTO `web_brand_model` VALUES (1181767, 2, 'SM-G970F', 'SM-G970F', 118);
INSERT INTO `web_brand_model` VALUES (1181768, 2, 'SM-G970U', 'SM-G970U', 118);
INSERT INTO `web_brand_model` VALUES (1181769, 2, 'SMGALAXYS8EDGE', 'SMGALAXYS8EDGE', 118);
INSERT INTO `web_brand_model` VALUES (1181770, 2, 'SM-J105B', 'SM-J105B', 118);
INSERT INTO `web_brand_model` VALUES (1181771, 2, 'SM-J106H', 'SM-J106H', 118);
INSERT INTO `web_brand_model` VALUES (1181772, 2, 'SM-J110M', 'SM-J110M', 118);
INSERT INTO `web_brand_model` VALUES (1181773, 2, 'SM-J250M', 'SM-J250M', 118);
INSERT INTO `web_brand_model` VALUES (1181774, 2, 'SM-J320M', 'SM-J320M', 118);
INSERT INTO `web_brand_model` VALUES (1181775, 2, 'SM-J327U', 'SM-J327U', 118);
INSERT INTO `web_brand_model` VALUES (1181776, 2, 'SM-J330FN', 'SM-J330FN', 118);
INSERT INTO `web_brand_model` VALUES (1181777, 2, 'SM-J337U', 'SM-J337U', 118);
INSERT INTO `web_brand_model` VALUES (1181778, 2, 'SM-J337VPP', 'SM-J337VPP', 118);
INSERT INTO `web_brand_model` VALUES (1181779, 2, 'SM-J415N', 'SM-J415N', 118);
INSERT INTO `web_brand_model` VALUES (1181780, 2, 'SM-J500FN', 'SM-J500FN', 118);
INSERT INTO `web_brand_model` VALUES (1181781, 2, 'SM-J510F', 'SM-J510F', 118);
INSERT INTO `web_brand_model` VALUES (1181782, 2, 'SM-J510H', 'SM-J510H', 118);
INSERT INTO `web_brand_model` VALUES (1181783, 2, 'SM-J510K', 'SM-J510K', 118);
INSERT INTO `web_brand_model` VALUES (1181784, 2, 'SM-J530S', 'SM-J530S', 118);
INSERT INTO `web_brand_model` VALUES (1181785, 2, 'SM-J600L', 'SM-J600L', 118);
INSERT INTO `web_brand_model` VALUES (1181786, 2, 'SM-J700T', 'SM-J700T', 118);
INSERT INTO `web_brand_model` VALUES (1181787, 2, 'SM-J701MT', 'SM-J701MT', 118);
INSERT INTO `web_brand_model` VALUES (1181788, 2, 'SM-J727P', 'SM-J727P', 118);
INSERT INTO `web_brand_model` VALUES (1181789, 2, 'SM-J727T', 'SM-J727T', 118);
INSERT INTO `web_brand_model` VALUES (1181790, 2, 'SM-J737P', 'SM-J737P', 118);
INSERT INTO `web_brand_model` VALUES (1181791, 2, 'SM-J737S', 'SM-J737S', 118);
INSERT INTO `web_brand_model` VALUES (1181792, 2, 'SM-J810F', 'SM-J810F', 118);
INSERT INTO `web_brand_model` VALUES (1181793, 2, 'SMMS8H3G', 'SMMS8H3G', 118);
INSERT INTO `web_brand_model` VALUES (1181794, 2, 'SM-N7100', 'SM-N7100', 118);
INSERT INTO `web_brand_model` VALUES (1181795, 2, 'SM-N7507', 'SM-N7507', 118);
INSERT INTO `web_brand_model` VALUES (1181796, 2, 'SM-N9008(GALAXYNOTEIII)', 'SM-N9008(GALAXYNOTEIII)', 118);
INSERT INTO `web_brand_model` VALUES (1181797, 2, 'SM-N9008V(NOTE3LTE)', 'SM-N9008V(NOTE3LTE)', 118);
INSERT INTO `web_brand_model` VALUES (1181798, 2, 'SM-N915K', 'SM-N915K', 118);
INSERT INTO `web_brand_model` VALUES (1181799, 2, 'SM-N915V', 'SM-N915V', 118);
INSERT INTO `web_brand_model` VALUES (1181800, 2, 'SM-P205', 'SM-P205', 118);
INSERT INTO `web_brand_model` VALUES (1181801, 2, 'SM-P350', 'SM-P350', 118);
INSERT INTO `web_brand_model` VALUES (1181802, 2, 'SM-S8 EDGE', 'SM-S8 EDGE', 118);
INSERT INTO `web_brand_model` VALUES (1181803, 2, 'SM-T111M', 'SM-T111M', 118);
INSERT INTO `web_brand_model` VALUES (1181804, 2, 'SM-T230NU', 'SM-T230NU', 118);
INSERT INTO `web_brand_model` VALUES (1181805, 2, 'SM-T315', 'SM-T315', 118);
INSERT INTO `web_brand_model` VALUES (1181806, 2, 'SM-T330', 'SM-T330', 118);
INSERT INTO `web_brand_model` VALUES (1181807, 2, 'SM-T378L', 'SM-T378L', 118);
INSERT INTO `web_brand_model` VALUES (1181808, 2, 'SM-T385K', 'SM-T385K', 118);
INSERT INTO `web_brand_model` VALUES (1181809, 2, 'SM-T587P', 'SM-T587P', 118);
INSERT INTO `web_brand_model` VALUES (1181810, 2, 'SM-T705Y', 'SM-T705Y', 118);
INSERT INTO `web_brand_model` VALUES (1181811, 2, 'SM-T805Y', 'SM-T805Y', 118);
INSERT INTO `web_brand_model` VALUES (1181812, 2, 'SM-T817V', 'SM-T817V', 118);
INSERT INTO `web_brand_model` VALUES (1181813, 2, 'SM-T825Y', 'SM-T825Y', 118);
INSERT INTO `web_brand_model` VALUES (1181814, 2, 'SM-T835N', 'SM-T835N', 118);
INSERT INTO `web_brand_model` VALUES (1181815, 2, 'GALAXYNOTE4', 'GALAXYNOTE4', 118);
INSERT INTO `web_brand_model` VALUES (1181816, 2, 'GALAXYS8', 'GALAXYS8', 118);
INSERT INTO `web_brand_model` VALUES (1181818, 2, 'GT-I8530', 'GT-I8530', 118);
INSERT INTO `web_brand_model` VALUES (1181819, 2, 'GT-I9008L', 'GT-I9008L', 118);
INSERT INTO `web_brand_model` VALUES (1181820, 2, 'GT-I9100M', 'GT-I9100M', 118);
INSERT INTO `web_brand_model` VALUES (1181821, 2, 'GT-I9192', 'GT-I9192', 118);
INSERT INTO `web_brand_model` VALUES (1181822, 2, 'GT-I9295', 'GT-I9295', 118);
INSERT INTO `web_brand_model` VALUES (1181823, 2, 'GT-M60', 'GT-M60', 118);
INSERT INTO `web_brand_model` VALUES (1181824, 2, 'GT-N7100T', 'GT-N7100T', 118);
INSERT INTO `web_brand_model` VALUES (1181825, 2, 'GT-N7102I', 'GT-N7102I', 118);
INSERT INTO `web_brand_model` VALUES (1181826, 2, 'GT-N8010', 'GT-N8010', 118);
INSERT INTO `web_brand_model` VALUES (1181827, 2, 'GT-P3108', 'GT-P3108', 118);
INSERT INTO `web_brand_model` VALUES (1181828, 2, 'GT-P3110', 'GT-P3110', 118);
INSERT INTO `web_brand_model` VALUES (1181829, 2, 'GT-S5301', 'GT-S5301', 118);
INSERT INTO `web_brand_model` VALUES (1181830, 2, 'GT-S5670', 'GT-S5670', 118);
INSERT INTO `web_brand_model` VALUES (1181831, 2, 'GT-S5830I', 'GT-S5830I', 118);
INSERT INTO `web_brand_model` VALUES (1181832, 2, 'GT-S5831I', 'GT-S5831I', 118);
INSERT INTO `web_brand_model` VALUES (1181833, 2, 'GT-S6352', 'GT-S6352', 118);
INSERT INTO `web_brand_model` VALUES (1181834, 2, 'GT-S7275R', 'GT-S7275R', 118);
INSERT INTO `web_brand_model` VALUES (1181835, 2, 'GT-S7500', 'GT-S7500', 118);
INSERT INTO `web_brand_model` VALUES (1181836, 2, 'GT-S7560', 'GT-S7560', 118);
INSERT INTO `web_brand_model` VALUES (1181837, 2, 'GT-S7580', 'GT-S7580', 118);
INSERT INTO `web_brand_model` VALUES (1181838, 2, 'GT-S7582', 'GT-S7582', 118);
INSERT INTO `web_brand_model` VALUES (1181839, 2, 'SAMSUNG_SM-A7000', 'SAMSUNG_SM-A7000', 118);
INSERT INTO `web_brand_model` VALUES (1181840, 2, 'SAMSUNGGT-I8160', 'SAMSUNGGT-I8160', 118);
INSERT INTO `web_brand_model` VALUES (1181841, 2, 'SAMSUNG-KNCRAINBOWT10', 'SAMSUNG-KNCRAINBOWT10', 118);
INSERT INTO `web_brand_model` VALUES (1181842, 2, 'SAMSUNG-N9106HD', 'SAMSUNG-N9106HD', 118);
INSERT INTO `web_brand_model` VALUES (1181843, 2, 'SAMSUNG-P7510', 'SAMSUNG-P7510', 118);
INSERT INTO `web_brand_model` VALUES (1181844, 2, 'SAMSUNG-SGH-I537', 'SAMSUNG-SGH-I537', 118);
INSERT INTO `web_brand_model` VALUES (1181845, 2, 'SAMSUNG-SM-C105A', 'SAMSUNG-SM-C105A', 118);
INSERT INTO `web_brand_model` VALUES (1181846, 2, 'SAMSUNG-SM-G930AZ', 'SAMSUNG-SM-G930AZ', 118);
INSERT INTO `web_brand_model` VALUES (1181847, 2, 'SAMSUNG-SM-J120AZ', 'SAMSUNG-SM-J120AZ', 118);
INSERT INTO `web_brand_model` VALUES (1181848, 2, 'SAMSUNG-SM-J327A', 'SAMSUNG-SM-J327A', 118);
INSERT INTO `web_brand_model` VALUES (1181849, 2, 'SAMSUNGST107', 'SAMSUNGST107', 118);
INSERT INTO `web_brand_model` VALUES (1181850, 2, 'SAMSUNGT118', 'SAMSUNGT118', 118);
INSERT INTO `web_brand_model` VALUES (1181851, 2, 'SAMSUNG-T908S', 'SAMSUNG-T908S', 118);
INSERT INTO `web_brand_model` VALUES (1181852, 2, 'SM-A205F', 'SM-A205F', 118);
INSERT INTO `web_brand_model` VALUES (1181853, 2, 'SM-A300F', 'SM-A300F', 118);
INSERT INTO `web_brand_model` VALUES (1181854, 2, 'SM-A300YZ', 'SM-A300YZ', 118);
INSERT INTO `web_brand_model` VALUES (1181855, 2, 'SM-A500YZ', 'SM-A500YZ', 118);
INSERT INTO `web_brand_model` VALUES (1181856, 2, 'SM-A505GN', 'SM-A505GN', 118);
INSERT INTO `web_brand_model` VALUES (1181857, 2, 'SM-A510K', 'SM-A510K', 118);
INSERT INTO `web_brand_model` VALUES (1181858, 2, 'SM-A510Y', 'SM-A510Y', 118);
INSERT INTO `web_brand_model` VALUES (1181859, 2, 'SM-A600F', 'SM-A600F', 118);
INSERT INTO `web_brand_model` VALUES (1181860, 2, 'SM-A605F', 'SM-A605F', 118);
INSERT INTO `web_brand_model` VALUES (1181861, 2, 'SM-A750G', 'SM-A750G', 118);
INSERT INTO `web_brand_model` VALUES (1181862, 2, 'SM-E500F', 'SM-E500F', 118);
INSERT INTO `web_brand_model` VALUES (1181863, 2, 'SM-E500M', 'SM-E500M', 118);
INSERT INTO `web_brand_model` VALUES (1181864, 2, 'SM-F9000', 'SM-F9000', 118);
INSERT INTO `web_brand_model` VALUES (1181865, 2, 'SM-G130E', 'SM-G130E', 118);
INSERT INTO `web_brand_model` VALUES (1181866, 2, 'SM-G130M', 'SM-G130M', 118);
INSERT INTO `web_brand_model` VALUES (1181867, 2, 'SM-G318HZ', 'SM-G318HZ', 118);
INSERT INTO `web_brand_model` VALUES (1181868, 2, 'SM-G318ML', 'SM-G318ML', 118);
INSERT INTO `web_brand_model` VALUES (1181869, 2, 'SM-G355HN', 'SM-G355HN', 118);
INSERT INTO `web_brand_model` VALUES (1181870, 2, 'SM-G357FZ', 'SM-G357FZ', 118);
INSERT INTO `web_brand_model` VALUES (1181871, 2, 'SM-G361F', 'SM-G361F', 118);
INSERT INTO `web_brand_model` VALUES (1181872, 2, 'SM-G361HU', 'SM-G361HU', 118);
INSERT INTO `web_brand_model` VALUES (1181873, 2, 'SM-G386F', 'SM-G386F', 118);
INSERT INTO `web_brand_model` VALUES (1181874, 2, 'SM-G530T', 'SM-G530T', 118);
INSERT INTO `web_brand_model` VALUES (1181875, 2, 'SM-G531Y', 'SM-G531Y', 118);
INSERT INTO `web_brand_model` VALUES (1181876, 2, 'SM-G611S', 'SM-G611S', 118);
INSERT INTO `web_brand_model` VALUES (1181877, 2, 'SM-G710L', 'SM-G710L', 118);
INSERT INTO `web_brand_model` VALUES (1181878, 2, 'SM-G7202', 'SM-G7202', 118);
INSERT INTO `web_brand_model` VALUES (1181879, 2, 'SM-G850K', 'SM-G850K', 118);
INSERT INTO `web_brand_model` VALUES (1181880, 2, 'SM-G885F', 'SM-G885F', 118);
INSERT INTO `web_brand_model` VALUES (1181881, 2, 'SM-G900FD', 'SM-G900FD', 118);
INSERT INTO `web_brand_model` VALUES (1181882, 2, 'SM-G903F', 'SM-G903F', 118);
INSERT INTO `web_brand_model` VALUES (1181883, 2, 'SM-G906K', 'SM-G906K', 118);
INSERT INTO `web_brand_model` VALUES (1181884, 2, 'SM-G910S', 'SM-G910S', 118);
INSERT INTO `web_brand_model` VALUES (1181885, 2, 'SM-G920A', 'SM-G920A', 118);
INSERT INTO `web_brand_model` VALUES (1181886, 2, 'SM-G925R7', 'SM-G925R7', 118);
INSERT INTO `web_brand_model` VALUES (1181887, 2, 'SM-G928I', 'SM-G928I', 118);
INSERT INTO `web_brand_model` VALUES (1181888, 2, 'SM-G928R4', 'SM-G928R4', 118);
INSERT INTO `web_brand_model` VALUES (1181889, 2, 'SM-G930P', 'SM-G930P', 118);
INSERT INTO `web_brand_model` VALUES (1181890, 2, 'SM-G935P', 'SM-G935P', 118);
INSERT INTO `web_brand_model` VALUES (1181891, 2, 'SM-G955FD', 'SM-G955FD', 118);
INSERT INTO `web_brand_model` VALUES (1181892, 2, 'SM-G970U1', 'SM-G970U1', 118);
INSERT INTO `web_brand_model` VALUES (1181893, 2, 'SM-G973W', 'SM-G973W', 118);
INSERT INTO `web_brand_model` VALUES (1181894, 2, 'SMGALAXYS6', 'SMGALAXYS6', 118);
INSERT INTO `web_brand_model` VALUES (1181895, 2, 'SM-J106F', 'SM-J106F', 118);
INSERT INTO `web_brand_model` VALUES (1181896, 2, 'SM-J200M', 'SM-J200M', 118);
INSERT INTO `web_brand_model` VALUES (1181897, 2, 'SM-J210F', 'SM-J210F', 118);
INSERT INTO `web_brand_model` VALUES (1181898, 2, 'SM-J260G', 'SM-J260G', 118);
INSERT INTO `web_brand_model` VALUES (1181899, 2, 'SM-J320ZN', 'SM-J320ZN', 118);
INSERT INTO `web_brand_model` VALUES (1181900, 2, 'SM-J327P', 'SM-J327P', 118);
INSERT INTO `web_brand_model` VALUES (1181901, 2, 'SM-J327P-DROIDOM', 'SM-J327P-DROIDOM', 118);
INSERT INTO `web_brand_model` VALUES (1181902, 2, 'SM-J330L', 'SM-J330L', 118);
INSERT INTO `web_brand_model` VALUES (1181903, 2, 'SM-J530L', 'SM-J530L', 118);
INSERT INTO `web_brand_model` VALUES (1181904, 2, 'SM-J720F', 'SM-J720F', 118);
INSERT INTO `web_brand_model` VALUES (1181905, 2, 'SM-J727F', 'SM-J727F', 118);
INSERT INTO `web_brand_model` VALUES (1181906, 2, 'SM-J730FM', 'SM-J730FM', 118);
INSERT INTO `web_brand_model` VALUES (1181907, 2, 'SM-M105F', 'SM-M105F', 118);
INSERT INTO `web_brand_model` VALUES (1181908, 2, 'SM-M305M', 'SM-M305M', 118);
INSERT INTO `web_brand_model` VALUES (1181909, 2, 'SM-N915L', 'SM-N915L', 118);
INSERT INTO `web_brand_model` VALUES (1181910, 2, 'SM-N915P', 'SM-N915P', 118);
INSERT INTO `web_brand_model` VALUES (1181911, 2, 'SM-N920A', 'SM-N920A', 118);
INSERT INTO `web_brand_model` VALUES (1181912, 2, 'SM-N935L', 'SM-N935L', 118);
INSERT INTO `web_brand_model` VALUES (1181913, 2, 'SM-N935S', 'SM-N935S', 118);
INSERT INTO `web_brand_model` VALUES (1181914, 2, 'SM-P585Y', 'SM-P585Y', 118);
INSERT INTO `web_brand_model` VALUES (1181915, 2, 'SM-P588C', 'SM-P588C', 118);
INSERT INTO `web_brand_model` VALUES (1181916, 2, 'SM-S9 EDGE', 'SM-S9 EDGE', 118);
INSERT INTO `web_brand_model` VALUES (1181917, 2, 'SM-T116BU', 'SM-T116BU', 118);
INSERT INTO `web_brand_model` VALUES (1181918, 2, 'SM-T210', 'SM-T210', 118);
INSERT INTO `web_brand_model` VALUES (1181919, 2, 'SM-T280', 'SM-T280', 118);
INSERT INTO `web_brand_model` VALUES (1181920, 2, 'SM-T335', 'SM-T335', 118);
INSERT INTO `web_brand_model` VALUES (1181921, 2, 'SM-T335L', 'SM-T335L', 118);
INSERT INTO `web_brand_model` VALUES (1181922, 2, 'SM-T377T', 'SM-T377T', 118);
INSERT INTO `web_brand_model` VALUES (1181923, 2, 'SM-T520', 'SM-T520', 118);
INSERT INTO `web_brand_model` VALUES (1181924, 2, 'SM-T525', 'SM-T525', 118);
INSERT INTO `web_brand_model` VALUES (1181925, 2, 'SM-T595C', 'SM-T595C', 118);
INSERT INTO `web_brand_model` VALUES (1181926, 2, 'SM-T807T', 'SM-T807T', 118);
INSERT INTO `web_brand_model` VALUES (1181927, 2, 'SM-T813', 'SM-T813', 118);
INSERT INTO `web_brand_model` VALUES (1181928, 2, 'SM-T815N0', 'SM-T815N0', 118);
INSERT INTO `web_brand_model` VALUES (1181929, 2, 'SM-T818V', 'SM-T818V', 118);
INSERT INTO `web_brand_model` VALUES (1181930, 2, 'SM-T825C', 'SM-T825C', 118);
INSERT INTO `web_brand_model` VALUES (1181931, 2, 'SM-T827R4', 'SM-T827R4', 118);
INSERT INTO `web_brand_model` VALUES (1181932, 2, 'SM-T835', 'SM-T835', 118);
INSERT INTO `web_brand_model` VALUES (1181933, 2, 'SM-T837V', 'SM-T837V', 118);
INSERT INTO `web_brand_model` VALUES (1181934, 2, 'SM-T900', 'SM-T900', 118);
INSERT INTO `web_brand_model` VALUES (1201000, 2, 'T106', 'T106', 120);
INSERT INTO `web_brand_model` VALUES (1201001, 2, 'TCLP590L', 'TCLP590L', 120);
INSERT INTO `web_brand_model` VALUES (1201002, 2, 'TCL580', 'TCL580', 120);
INSERT INTO `web_brand_model` VALUES (1201003, 2, 'TCLM2M', 'TCLM2M', 120);
INSERT INTO `web_brand_model` VALUES (1201004, 2, 'TCL750', 'TCL750', 120);
INSERT INTO `web_brand_model` VALUES (1201005, 2, 'TCLP588L', 'TCLP588L', 120);
INSERT INTO `web_brand_model` VALUES (1201006, 2, 'TCLY660', 'TCLY660', 120);
INSERT INTO `web_brand_model` VALUES (1201007, 2, 'TCL520', 'TCL520', 120);
INSERT INTO `web_brand_model` VALUES (1201008, 2, 'TCLP308L', 'TCLP308L', 120);
INSERT INTO `web_brand_model` VALUES (1201009, 2, 'TCLV760', 'TCLV760', 120);
INSERT INTO `web_brand_model` VALUES (1201010, 2, 'TCL302U', 'TCL302U', 120);
INSERT INTO `web_brand_model` VALUES (1201011, 2, 'TCLP301M', 'TCLP301M', 120);
INSERT INTO `web_brand_model` VALUES (1201012, 2, 'TCLP501M', 'TCLP501M', 120);
INSERT INTO `web_brand_model` VALUES (1201013, 2, 'TCLM2U', 'TCLM2U', 120);
INSERT INTO `web_brand_model` VALUES (1201014, 2, 'TCLP331M', 'TCLP331M', 120);
INSERT INTO `web_brand_model` VALUES (1201015, 2, 'TCLP689L', 'TCLP689L', 120);
INSERT INTO `web_brand_model` VALUES (1201016, 2, 'TCLJ738M', 'TCLJ738M', 120);
INSERT INTO `web_brand_model` VALUES (1201017, 2, 'TCLP500M', 'TCLP500M', 120);
INSERT INTO `web_brand_model` VALUES (1201018, 2, 'TCLP728M', 'TCLP728M', 120);
INSERT INTO `web_brand_model` VALUES (1201019, 2, 'TCLP561U', 'TCLP561U', 120);
INSERT INTO `web_brand_model` VALUES (1201020, 2, 'TCL-550', 'TCL-550', 120);
INSERT INTO `web_brand_model` VALUES (1201021, 2, 'TCLP560M', 'TCLP560M', 120);
INSERT INTO `web_brand_model` VALUES (1201022, 2, 'TCLS720T', 'TCLS720T', 120);
INSERT INTO `web_brand_model` VALUES (1201023, 2, 'TCL_TCL950A', 'TCL_TCL950A', 120);
INSERT INTO `web_brand_model` VALUES (1201024, 2, 'TCLP307L', 'TCLP307L', 120);
INSERT INTO `web_brand_model` VALUES (1201025, 2, 'TCLP316L', 'TCLP316L', 120);
INSERT INTO `web_brand_model` VALUES (1201026, 2, 'TCLI718M', 'TCLI718M', 120);
INSERT INTO `web_brand_model` VALUES (1201027, 2, 'TCLP586L', 'TCLP586L', 120);
INSERT INTO `web_brand_model` VALUES (1201028, 2, 'TCL950', 'TCL950', 120);
INSERT INTO `web_brand_model` VALUES (1201029, 2, 'TCLP502U', 'TCLP502U', 120);
INSERT INTO `web_brand_model` VALUES (1201030, 2, 'TCL-P306C', 'TCL-P306C', 120);
INSERT INTO `web_brand_model` VALUES (1201031, 2, 'TCLI806', 'TCLI806', 120);
INSERT INTO `web_brand_model` VALUES (1201032, 2, 'TCLM3G', 'TCLM3G', 120);
INSERT INTO `web_brand_model` VALUES (1201033, 2, 'TCLP335M', 'TCLP335M', 120);
INSERT INTO `web_brand_model` VALUES (1201034, 2, 'TCLP520L', 'TCLP520L', 120);
INSERT INTO `web_brand_model` VALUES (1201035, 2, 'TCL 950A', 'TCL 950A', 120);
INSERT INTO `web_brand_model` VALUES (1201036, 2, 'TCL M2U', 'TCL M2U', 120);
INSERT INTO `web_brand_model` VALUES (1201037, 2, 'TCLP332U', 'TCLP332U', 120);
INSERT INTO `web_brand_model` VALUES (1201038, 2, 'TCL_950', 'TCL_950', 120);
INSERT INTO `web_brand_model` VALUES (1201039, 2, 'TCL598', 'TCL598', 120);
INSERT INTO `web_brand_model` VALUES (1201040, 2, 'TCLP589L', 'TCLP589L', 120);
INSERT INTO `web_brand_model` VALUES (1201041, 2, 'TCL P307L', 'TCL P307L', 120);
INSERT INTO `web_brand_model` VALUES (1201042, 2, 'TCLM2L', 'TCLM2L', 120);
INSERT INTO `web_brand_model` VALUES (1201043, 2, 'TCL-P688L', 'TCL-P688L', 120);
INSERT INTO `web_brand_model` VALUES (1201044, 2, 'TCLP360W', 'TCLP360W', 120);
INSERT INTO `web_brand_model` VALUES (1201045, 2, 'TCLP530M', 'TCLP530M', 120);
INSERT INTO `web_brand_model` VALUES (1201046, 2, 'TCLP580L', 'TCLP580L', 120);
INSERT INTO `web_brand_model` VALUES (1201047, 2, 'TCLP606T', 'TCLP606T', 120);
INSERT INTO `web_brand_model` VALUES (1201048, 2, 'TCLP618L', 'TCLP618L', 120);
INSERT INTO `web_brand_model` VALUES (1201049, 2, 'TCL P308L', 'TCL P308L', 120);
INSERT INTO `web_brand_model` VALUES (1201050, 2, 'TCLI709M', 'TCLI709M', 120);
INSERT INTO `web_brand_model` VALUES (1201051, 2, 'TCL-J736L', 'TCL-J736L', 120);
INSERT INTO `web_brand_model` VALUES (1201052, 2, 'TCLP550U', 'TCLP550U', 120);
INSERT INTO `web_brand_model` VALUES (1201053, 2, 'TCL P500M', 'TCL P500M', 120);
INSERT INTO `web_brand_model` VALUES (1201054, 2, 'TCL P588L', 'TCL P588L', 120);
INSERT INTO `web_brand_model` VALUES (1201055, 2, 'TCL309T', 'TCL309T', 120);
INSERT INTO `web_brand_model` VALUES (1201056, 2, 'TCL310M', 'TCL310M', 120);
INSERT INTO `web_brand_model` VALUES (1201057, 2, 'TCLJ928', 'TCLJ928', 120);
INSERT INTO `web_brand_model` VALUES (1201058, 2, 'TCL-J929L', 'TCL-J929L', 120);
INSERT INTO `web_brand_model` VALUES (1201059, 2, 'TCL-P302C', 'TCL-P302C', 120);
INSERT INTO `web_brand_model` VALUES (1201060, 2, 'TCLP350M', 'TCLP350M', 120);
INSERT INTO `web_brand_model` VALUES (1201061, 2, 'TCLP516L', 'TCLP516L', 120);
INSERT INTO `web_brand_model` VALUES (1201062, 2, 'TCLS950', 'TCLS950', 120);
INSERT INTO `web_brand_model` VALUES (1201063, 2, 'TCLS960T', 'TCLS960T', 120);
INSERT INTO `web_brand_model` VALUES (1201064, 2, 'TCLY910', 'TCLY910', 120);
INSERT INTO `web_brand_model` VALUES (1201065, 2, 'TCL M2M', 'TCL M2M', 120);
INSERT INTO `web_brand_model` VALUES (1201066, 2, 'TCLI708U', 'TCLI708U', 120);
INSERT INTO `web_brand_model` VALUES (1201067, 2, 'TCLJ310', 'TCLJ310', 120);
INSERT INTO `web_brand_model` VALUES (1201068, 2, 'TCLJ600T', 'TCLJ600T', 120);
INSERT INTO `web_brand_model` VALUES (1201069, 2, 'TCLJ620', 'TCLJ620', 120);
INSERT INTO `web_brand_model` VALUES (1201070, 2, 'TCLJ726T', 'TCLJ726T', 120);
INSERT INTO `web_brand_model` VALUES (1201071, 2, 'TCLJ926T', 'TCLJ926T', 120);
INSERT INTO `web_brand_model` VALUES (1201072, 2, 'TCLJ938M', 'TCLJ938M', 120);
INSERT INTO `web_brand_model` VALUES (1201073, 2, 'TCLP518L', 'TCLP518L', 120);
INSERT INTO `web_brand_model` VALUES (1201074, 2, 'TCLP668L', 'TCLP668L', 120);
INSERT INTO `web_brand_model` VALUES (1201075, 2, 'TCLS300T', 'TCLS300T', 120);
INSERT INTO `web_brand_model` VALUES (1201076, 2, 'TCLS530T', 'TCLS530T', 120);
INSERT INTO `web_brand_model` VALUES (1201077, 2, 'TCLS720', 'TCLS720', 120);
INSERT INTO `web_brand_model` VALUES (1201078, 2, 'TCL-S850L', 'TCL-S850L', 120);
INSERT INTO `web_brand_model` VALUES (1201079, 2, 'TCLY710', 'TCLY710', 120);
INSERT INTO `web_brand_model` VALUES (1221000, 2, 'VIVOY66', 'VIVOY66', 122);
INSERT INTO `web_brand_model` VALUES (1221001, 2, 'VIVOX21A', 'VIVOX21A', 122);
INSERT INTO `web_brand_model` VALUES (1221002, 2, 'VIVOX7', 'VIVOX7', 122);
INSERT INTO `web_brand_model` VALUES (1221003, 2, 'VIVOY51', 'VIVOY51', 122);
INSERT INTO `web_brand_model` VALUES (1221004, 2, 'VIVOY51A', 'VIVOY51A', 122);
INSERT INTO `web_brand_model` VALUES (1221005, 2, 'VIVOX20A', 'VIVOX20A', 122);
INSERT INTO `web_brand_model` VALUES (1221006, 2, 'VIVOX9', 'VIVOX9', 122);
INSERT INTO `web_brand_model` VALUES (1221007, 2, 'VIVOY67A', 'VIVOY67A', 122);
INSERT INTO `web_brand_model` VALUES (1221008, 2, 'VIVOY67', 'VIVOY67', 122);
INSERT INTO `web_brand_model` VALUES (1221009, 2, 'VIVOX7PLUS', 'VIVOX7PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221010, 2, 'VIVOY66L', 'VIVOY66L', 122);
INSERT INTO `web_brand_model` VALUES (1221011, 2, 'VIVOV3MAXA', 'VIVOV3MAXA', 122);
INSERT INTO `web_brand_model` VALUES (1221012, 2, 'VIVOY85A', 'VIVOY85A', 122);
INSERT INTO `web_brand_model` VALUES (1221013, 2, 'VIVOY67L', 'VIVOY67L', 122);
INSERT INTO `web_brand_model` VALUES (1221014, 2, 'VIVOY55A', 'VIVOY55A', 122);
INSERT INTO `web_brand_model` VALUES (1221015, 2, 'VIVOX6D', 'VIVOX6D', 122);
INSERT INTO `web_brand_model` VALUES (1221016, 2, 'VIVOY23L', 'VIVOY23L', 122);
INSERT INTO `web_brand_model` VALUES (1221017, 2, 'VIVOX20', 'VIVOX20', 122);
INSERT INTO `web_brand_model` VALUES (1221018, 2, 'V1813A', 'V1813A', 122);
INSERT INTO `web_brand_model` VALUES (1221019, 2, 'VIVOX6A', 'VIVOX6A', 122);
INSERT INTO `web_brand_model` VALUES (1221020, 2, 'VIVOX9S', 'VIVOX9S', 122);
INSERT INTO `web_brand_model` VALUES (1221021, 2, 'VIVOX9PLUS', 'VIVOX9PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221022, 2, 'V1809A', 'V1809A', 122);
INSERT INTO `web_brand_model` VALUES (1221023, 2, 'VIVOY55', 'VIVOY55', 122);
INSERT INTO `web_brand_model` VALUES (1221024, 2, 'VIVOX21', 'VIVOX21', 122);
INSERT INTO `web_brand_model` VALUES (1221025, 2, 'VIVOX6SA', 'VIVOX6SA', 122);
INSERT INTO `web_brand_model` VALUES (1221026, 2, 'VIVOY35', 'VIVOY35', 122);
INSERT INTO `web_brand_model` VALUES (1221027, 2, 'VIVOV3MA', 'VIVOV3MA', 122);
INSERT INTO `web_brand_model` VALUES (1221028, 2, 'VIVOX21UDA', 'VIVOX21UDA', 122);
INSERT INTO `web_brand_model` VALUES (1221029, 2, 'VIVOY55L', 'VIVOY55L', 122);
INSERT INTO `web_brand_model` VALUES (1221030, 2, 'V1816A', 'V1816A', 122);
INSERT INTO `web_brand_model` VALUES (1221031, 2, 'VIVOY83A', 'VIVOY83A', 122);
INSERT INTO `web_brand_model` VALUES (1221032, 2, 'VJVJ_V21(X21S)', 'VJVJ_V21(X21S)', 122);
INSERT INTO `web_brand_model` VALUES (1221033, 2, 'VIVOY31A', 'VIVOY31A', 122);
INSERT INTO `web_brand_model` VALUES (1221034, 2, 'VIVOX5L', 'VIVOX5L', 122);
INSERT INTO `web_brand_model` VALUES (1221035, 2, 'V1818CA', 'V1818CA', 122);
INSERT INTO `web_brand_model` VALUES (1221036, 2, 'VIVOY71A', 'VIVOY71A', 122);
INSERT INTO `web_brand_model` VALUES (1221037, 2, 'VIVOY66IA', 'VIVOY66IA', 122);
INSERT INTO `web_brand_model` VALUES (1221038, 2, 'V1732A', 'V1732A', 122);
INSERT INTO `web_brand_model` VALUES (1221039, 2, 'VIVOX5PROD', 'VIVOX5PROD', 122);
INSERT INTO `web_brand_model` VALUES (1221040, 2, 'VIVOX5SL', 'VIVOX5SL', 122);
INSERT INTO `web_brand_model` VALUES (1221041, 2, 'VIVK_X20', 'VIVK_X20', 122);
INSERT INTO `web_brand_model` VALUES (1221042, 2, 'V1818A', 'V1818A', 122);
INSERT INTO `web_brand_model` VALUES (1221043, 2, 'VIVOX5M', 'VIVOX5M', 122);
INSERT INTO `web_brand_model` VALUES (1221044, 2, 'VIVOY27', 'VIVOY27', 122);
INSERT INTO `web_brand_model` VALUES (1221045, 2, 'VIVOX3L', 'VIVOX3L', 122);
INSERT INTO `web_brand_model` VALUES (1221046, 2, 'VIVOX21IA', 'VIVOX21IA', 122);
INSERT INTO `web_brand_model` VALUES (1221047, 2, 'X7', 'X7', 122);
INSERT INTO `web_brand_model` VALUES (1221048, 2, 'VIVOX9L', 'VIVOX9L', 122);
INSERT INTO `web_brand_model` VALUES (1221049, 2, 'VIVOY75A', 'VIVOY75A', 122);
INSERT INTO `web_brand_model` VALUES (1221050, 2, 'VIVOY31', 'VIVOY31', 122);
INSERT INTO `web_brand_model` VALUES (1221051, 2, 'VIVOX6PLUSD', 'VIVOX6PLUSD', 122);
INSERT INTO `web_brand_model` VALUES (1221052, 2, 'VIVOX9I', 'VIVOX9I', 122);
INSERT INTO `web_brand_model` VALUES (1221053, 2, 'VIVOZ1', 'VIVOZ1', 122);
INSERT INTO `web_brand_model` VALUES (1221054, 2, 'VIVOY53', 'VIVOY53', 122);
INSERT INTO `web_brand_model` VALUES (1221055, 2, 'VIVOY85', 'VIVOY85', 122);
INSERT INTO `web_brand_model` VALUES (1221056, 2, 'VIVOY79A', 'VIVOY79A', 122);
INSERT INTO `web_brand_model` VALUES (1221057, 2, 'VIVOY35A', 'VIVOY35A', 122);
INSERT INTO `web_brand_model` VALUES (1221058, 2, 'VIVOV3', 'VIVOV3', 122);
INSERT INTO `web_brand_model` VALUES (1221059, 2, 'VIVOY13L', 'VIVOY13L', 122);
INSERT INTO `web_brand_model` VALUES (1221060, 2, 'VIVOY37', 'VIVOY37', 122);
INSERT INTO `web_brand_model` VALUES (1221061, 2, 'VIVOX9SPLUS', 'VIVOX9SPLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221062, 2, 'VIVOY66I', 'VIVOY66I', 122);
INSERT INTO `web_brand_model` VALUES (1221063, 2, 'V21(X21S)', 'V21(X21S)', 122);
INSERT INTO `web_brand_model` VALUES (1221064, 2, 'X20_X20', 'X20_X20', 122);
INSERT INTO `web_brand_model` VALUES (1221065, 2, 'V9', 'V9', 122);
INSERT INTO `web_brand_model` VALUES (1221066, 2, 'VIVOX9SL', 'VIVOX9SL', 122);
INSERT INTO `web_brand_model` VALUES (1221067, 2, 'X5', 'X5', 122);
INSERT INTO `web_brand_model` VALUES (1221068, 2, 'VIVOXPLAY5A', 'VIVOXPLAY5A', 122);
INSERT INTO `web_brand_model` VALUES (1221069, 2, 'VIVOY71', 'VIVOY71', 122);
INSERT INTO `web_brand_model` VALUES (1221070, 2, 'VIVOX20PLUSA', 'VIVOX20PLUSA', 122);
INSERT INTO `web_brand_model` VALUES (1221071, 2, 'VIVOY75', 'VIVOY75', 122);
INSERT INTO `web_brand_model` VALUES (1221072, 2, 'V15(R17)', 'V15(R17)', 122);
INSERT INTO `web_brand_model` VALUES (1221073, 2, 'VIVOY83', 'VIVOY83', 122);
INSERT INTO `web_brand_model` VALUES (1221074, 2, 'VIVOY51TL', 'VIVOY51TL', 122);
INSERT INTO `web_brand_model` VALUES (1221075, 2, 'V1732T', 'V1732T', 122);
INSERT INTO `web_brand_model` VALUES (1221076, 2, 'VIVOZ1I', 'VIVOZ1I', 122);
INSERT INTO `web_brand_model` VALUES (1221077, 2, 'VIVOY53L', 'VIVOY53L', 122);
INSERT INTO `web_brand_model` VALUES (1221078, 2, 'VIVOY913', 'VIVOY913', 122);
INSERT INTO `web_brand_model` VALUES (1221079, 2, 'V1818CT', 'V1818CT', 122);
INSERT INTO `web_brand_model` VALUES (1221080, 2, 'VIVOXPLAY3S', 'VIVOXPLAY3S', 122);
INSERT INTO `web_brand_model` VALUES (1221081, 2, 'V1813BT', 'V1813BT', 122);
INSERT INTO `web_brand_model` VALUES (1221082, 2, 'VIVOX6PLUSA', 'VIVOX6PLUSA', 122);
INSERT INTO `web_brand_model` VALUES (1221083, 2, 'V1813T', 'V1813T', 122);
INSERT INTO `web_brand_model` VALUES (1221084, 2, 'VIVOY79', 'VIVOY79', 122);
INSERT INTO `web_brand_model` VALUES (1221085, 2, 'VIVOY33', 'VIVOY33', 122);
INSERT INTO `web_brand_model` VALUES (1221086, 2, 'VIVOXPLAY6', 'VIVOXPLAY6', 122);
INSERT INTO `web_brand_model` VALUES (1221087, 2, 'VIVOX6SPLUSD', 'VIVOX6SPLUSD', 122);
INSERT INTO `web_brand_model` VALUES (1221088, 2, 'VIVOX5V', 'VIVOX5V', 122);
INSERT INTO `web_brand_model` VALUES (1221089, 2, 'VIVONEXA', 'VIVONEXA', 122);
INSERT INTO `web_brand_model` VALUES (1221090, 2, 'VIVOY13IL', 'VIVOY13IL', 122);
INSERT INTO `web_brand_model` VALUES (1221091, 2, 'V1809T', 'V1809T', 122);
INSERT INTO `web_brand_model` VALUES (1221092, 2, 'VIVOY29L', 'VIVOY29L', 122);
INSERT INTO `web_brand_model` VALUES (1221093, 2, 'V3', 'V3', 122);
INSERT INTO `web_brand_model` VALUES (1221094, 2, 'VIVOX9SPLUSL', 'VIVOX9SPLUSL', 122);
INSERT INTO `web_brand_model` VALUES (1221095, 2, 'VIVOX21I', 'VIVOX21I', 122);
INSERT INTO `web_brand_model` VALUES (1221096, 2, 'VIVOY923', 'VIVOY923', 122);
INSERT INTO `web_brand_model` VALUES (1221097, 2, 'VIVOY28L', 'VIVOY28L', 122);
INSERT INTO `web_brand_model` VALUES (1221098, 2, 'V1816T', 'V1816T', 122);
INSERT INTO `web_brand_model` VALUES (1221099, 2, 'VIVOX6L', 'VIVOX6L', 122);
INSERT INTO `web_brand_model` VALUES (1221100, 2, 'VIVOX5MAX ', 'VIVOX5MAX ', 122);
INSERT INTO `web_brand_model` VALUES (1221101, 2, 'V1818T', 'V1818T', 122);
INSERT INTO `web_brand_model` VALUES (1221102, 2, 'VIVOX9PLUSL', 'VIVOX9PLUSL', 122);
INSERT INTO `web_brand_model` VALUES (1221103, 2, 'VIVOX510T', 'VIVOX510T', 122);
INSERT INTO `web_brand_model` VALUES (1221104, 2, 'VIVOX710L', 'VIVOX710L', 122);
INSERT INTO `web_brand_model` VALUES (1221105, 2, 'VIVOX20PLUS', 'VIVOX20PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221106, 2, 'VJVJ_V21', 'VJVJ_V21', 122);
INSERT INTO `web_brand_model` VALUES (1221107, 2, 'XPLAY5A', 'XPLAY5A', 122);
INSERT INTO `web_brand_model` VALUES (1221108, 2, 'VIVOX3V', 'VIVOX3V', 122);
INSERT INTO `web_brand_model` VALUES (1221109, 2, 'VIVOY18L', 'VIVOY18L', 122);
INSERT INTO `web_brand_model` VALUES (1221110, 2, 'V1814A', 'V1814A', 122);
INSERT INTO `web_brand_model` VALUES (1221111, 2, 'VIVOX6SPLUSA', 'VIVOX6SPLUSA', 122);
INSERT INTO `web_brand_model` VALUES (1221112, 2, 'VIVOY17T', 'VIVOY17T', 122);
INSERT INTO `web_brand_model` VALUES (1221113, 2, 'VIVOY613F', 'VIVOY613F', 122);
INSERT INTO `web_brand_model` VALUES (1221114, 2, 'VIVOX7L', 'VIVOX7L', 122);
INSERT INTO `web_brand_model` VALUES (1221115, 2, 'VIVOY927', 'VIVOY927', 122);
INSERT INTO `web_brand_model` VALUES (1221116, 2, 'VIVOY22IL', 'VIVOY22IL', 122);
INSERT INTO `web_brand_model` VALUES (1221117, 2, 'VIVOX3T', 'VIVOX3T', 122);
INSERT INTO `web_brand_model` VALUES (1221118, 2, 'VIVOY37A', 'VIVOY37A', 122);
INSERT INTO `web_brand_model` VALUES (1221119, 2, 'VIVOY13', 'VIVOY13', 122);
INSERT INTO `web_brand_model` VALUES (1221120, 2, 'V2', 'V2', 122);
INSERT INTO `web_brand_model` VALUES (1221121, 2, 'XPLAY', 'XPLAY', 122);
INSERT INTO `web_brand_model` VALUES (1221122, 2, 'VIVOX5PROV', 'VIVOX5PROV', 122);
INSERT INTO `web_brand_model` VALUES (1221123, 2, 'V51', 'V51', 122);
INSERT INTO `web_brand_model` VALUES (1221124, 2, 'VIVOY627', 'VIVOY627', 122);
INSERT INTO `web_brand_model` VALUES (1221125, 2, 'VIVOY937', 'VIVOY937', 122);
INSERT INTO `web_brand_model` VALUES (1221126, 2, 'VIVOX3F', 'VIVOX3F', 122);
INSERT INTO `web_brand_model` VALUES (1221127, 2, 'VIVOX5MAXV', 'VIVOX5MAXV', 122);
INSERT INTO `web_brand_model` VALUES (1221128, 2, 'VIVOX6PLUSL', 'VIVOX6PLUSL', 122);
INSERT INTO `web_brand_model` VALUES (1221129, 2, 'VIVOY53N', 'VIVOY53N', 122);
INSERT INTO `web_brand_model` VALUES (1221130, 2, 'VIVOV3MAX', 'VIVOV3MAX', 122);
INSERT INTO `web_brand_model` VALUES (1221131, 2, 'VIVONEXS', 'VIVONEXS', 122);
INSERT INTO `web_brand_model` VALUES (1221132, 2, 'VIVOX21UD', 'VIVOX21UD', 122);
INSERT INTO `web_brand_model` VALUES (1221133, 2, 'VIVOXPLAY6L', 'VIVOXPLAY6L', 122);
INSERT INTO `web_brand_model` VALUES (1221134, 2, 'VIVOX5MAXL', 'VIVOX5MAXL', 122);
INSERT INTO `web_brand_model` VALUES (1221135, 2, 'VIVOY623', 'VIVOY623', 122);
INSERT INTO `web_brand_model` VALUES (1221136, 2, 'VIVOY22L', 'VIVOY22L', 122);
INSERT INTO `web_brand_model` VALUES (1221137, 2, 'VIVOY75S', 'VIVOY75S', 122);
INSERT INTO `web_brand_model` VALUES (1221138, 2, 'VIVOX5MAXS', 'VIVOX5MAXS', 122);
INSERT INTO `web_brand_model` VALUES (1221139, 2, 'VIVOX20PLUSUD', 'VIVOX20PLUSUD', 122);
INSERT INTO `web_brand_model` VALUES (1221140, 2, 'VIVOY928', 'VIVOY928', 122);
INSERT INTO `web_brand_model` VALUES (1221141, 2, 'VIVOY69A', 'VIVOY69A', 122);
INSERT INTO `web_brand_model` VALUES (1221142, 2, 'VIVOY20T', 'VIVOY20T', 122);
INSERT INTO `web_brand_model` VALUES (1221143, 2, 'VIVOX3SW', 'VIVOX3SW', 122);
INSERT INTO `web_brand_model` VALUES (1221144, 2, 'VIVO X20A', 'VIVO X20A', 122);
INSERT INTO `web_brand_model` VALUES (1221145, 2, 'VIVO X9PLUS', 'VIVO X9PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221146, 2, 'VIVO X9', 'VIVO X9', 122);
INSERT INTO `web_brand_model` VALUES (1221147, 2, 'VIVONEX', 'VIVONEX', 122);
INSERT INTO `web_brand_model` VALUES (1221148, 2, 'VIVOV3MAXL', 'VIVOV3MAXL', 122);
INSERT INTO `web_brand_model` VALUES (1221149, 2, 'VIVOY15T', 'VIVOY15T', 122);
INSERT INTO `web_brand_model` VALUES (1221150, 2, 'VIVOY613', 'VIVOY613', 122);
INSERT INTO `web_brand_model` VALUES (1221151, 2, 'VIVO X21A', 'VIVO X21A', 122);
INSERT INTO `web_brand_model` VALUES (1221152, 2, 'VIVOX7PLUSL', 'VIVOX7PLUSL', 122);
INSERT INTO `web_brand_model` VALUES (1221153, 2, 'VIVOS7I(T)', 'VIVOS7I(T)', 122);
INSERT INTO `web_brand_model` VALUES (1221154, 2, 'VIVOXPLAY', 'VIVOXPLAY', 122);
INSERT INTO `web_brand_model` VALUES (1221155, 2, 'VIVOY13T', 'VIVOY13T', 122);
INSERT INTO `web_brand_model` VALUES (1221156, 2, 'VIVOX1ST', 'VIVOX1ST', 122);
INSERT INTO `web_brand_model` VALUES (1221157, 2, 'VIVOX710F', 'VIVOX710F', 122);
INSERT INTO `web_brand_model` VALUES (1221158, 2, 'VIVO Z1', 'VIVO Z1', 122);
INSERT INTO `web_brand_model` VALUES (1221159, 2, 'VIVOY51N', 'VIVOY51N', 122);
INSERT INTO `web_brand_model` VALUES (1221160, 2, 'VIVO Y66', 'VIVO Y66', 122);
INSERT INTO `web_brand_model` VALUES (1221161, 2, 'VIVOY51E', 'VIVOY51E', 122);
INSERT INTO `web_brand_model` VALUES (1221162, 2, 'VIVOY11', 'VIVOY11', 122);
INSERT INTO `web_brand_model` VALUES (1221163, 2, 'VIVOV3A', 'VIVOV3A', 122);
INSERT INTO `web_brand_model` VALUES (1221164, 2, 'V7', 'V7', 122);
INSERT INTO `web_brand_model` VALUES (1221165, 2, 'VIVO Y31A', 'VIVO Y31A', 122);
INSERT INTO `web_brand_model` VALUES (1221166, 2, 'VIVOV3L', 'VIVOV3L', 122);
INSERT INTO `web_brand_model` VALUES (1221167, 2, 'VIVOY35L', 'VIVOY35L', 122);
INSERT INTO `web_brand_model` VALUES (1221168, 2, 'VIVOY19T', 'VIVOY19T', 122);
INSERT INTO `web_brand_model` VALUES (1221169, 2, 'VIVOX5PROL', 'VIVOX5PROL', 122);
INSERT INTO `web_brand_model` VALUES (1221170, 2, 'VIVO1606', 'VIVO1606', 122);
INSERT INTO `web_brand_model` VALUES (1221171, 2, 'VIVOX6S', 'VIVOX6S', 122);
INSERT INTO `web_brand_model` VALUES (1221172, 2, 'VIVOY17W', 'VIVOY17W', 122);
INSERT INTO `web_brand_model` VALUES (1221173, 2, 'VIVO1723', 'VIVO1723', 122);
INSERT INTO `web_brand_model` VALUES (1221174, 2, 'VIVOY11T', 'VIVOY11T', 122);
INSERT INTO `web_brand_model` VALUES (1221175, 2, 'VIVO1707', 'VIVO1707', 122);
INSERT INTO `web_brand_model` VALUES (1221176, 2, 'VIVO X9S', 'VIVO X9S', 122);
INSERT INTO `web_brand_model` VALUES (1221177, 2, 'VIVOY11IT', 'VIVOY11IT', 122);
INSERT INTO `web_brand_model` VALUES (1221178, 2, 'VIVOS7T', 'VIVOS7T', 122);
INSERT INTO `web_brand_model` VALUES (1221179, 2, 'VIVO X9S PLUS', 'VIVO X9S PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221180, 2, 'VIVO Y85', 'VIVO Y85', 122);
INSERT INTO `web_brand_model` VALUES (1221181, 2, 'VIVO1804', 'VIVO1804', 122);
INSERT INTO `web_brand_model` VALUES (1221182, 2, 'VIVOY628', 'VIVOY628', 122);
INSERT INTO `web_brand_model` VALUES (1221183, 2, 'VIVO1601', 'VIVO1601', 122);
INSERT INTO `web_brand_model` VALUES (1221184, 2, 'VIVOS9', 'VIVOS9', 122);
INSERT INTO `web_brand_model` VALUES (1221185, 2, 'VIVO X7', 'VIVO X7', 122);
INSERT INTO `web_brand_model` VALUES (1221186, 2, 'VIVO Y23L', 'VIVO Y23L', 122);
INSERT INTO `web_brand_model` VALUES (1221187, 2, 'VIVO Y67', 'VIVO Y67', 122);
INSERT INTO `web_brand_model` VALUES (1221188, 2, 'VIVO Y75A', 'VIVO Y75A', 122);
INSERT INTO `web_brand_model` VALUES (1221189, 2, 'VIVOXPLAY5S', 'VIVOXPLAY5S', 122);
INSERT INTO `web_brand_model` VALUES (1221190, 2, 'VIVOX6SPLUS', 'VIVOX6SPLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221191, 2, 'VIVOX1', 'VIVOX1', 122);
INSERT INTO `web_brand_model` VALUES (1221192, 2, 'VIVOY13I', 'VIVOY13I', 122);
INSERT INTO `web_brand_model` VALUES (1221193, 2, 'VIVO X9I', 'VIVO X9I', 122);
INSERT INTO `web_brand_model` VALUES (1221194, 2, 'VIVOY11IW', 'VIVOY11IW', 122);
INSERT INTO `web_brand_model` VALUES (1221195, 2, 'VIVO1716', 'VIVO1716', 122);
INSERT INTO `web_brand_model` VALUES (1221196, 2, 'VIVO X21I A', 'VIVO X21I A', 122);
INSERT INTO `web_brand_model` VALUES (1221197, 2, 'VIVOY622', 'VIVOY622', 122);
INSERT INTO `web_brand_model` VALUES (1221198, 2, 'VIVO X5M', 'VIVO X5M', 122);
INSERT INTO `web_brand_model` VALUES (1221199, 2, 'VIVO X6D', 'VIVO X6D', 122);
INSERT INTO `web_brand_model` VALUES (1221200, 2, 'VIVOS11T', 'VIVOS11T', 122);
INSERT INTO `web_brand_model` VALUES (1221201, 2, 'VIVOY33L', 'VIVOY33L', 122);
INSERT INTO `web_brand_model` VALUES (1221202, 2, 'VIVOZ3', 'VIVOZ3', 122);
INSERT INTO `web_brand_model` VALUES (1221203, 2, 'VIVO X3T', 'VIVO X3T', 122);
INSERT INTO `web_brand_model` VALUES (1221204, 2, 'VIVO1805', 'VIVO1805', 122);
INSERT INTO `web_brand_model` VALUES (1221205, 2, 'VIVO X6PLUS A', 'VIVO X6PLUS A', 122);
INSERT INTO `web_brand_model` VALUES (1221206, 2, 'VIVOX23', 'VIVOX23', 122);
INSERT INTO `web_brand_model` VALUES (1221207, 2, 'VIVO Y67A', 'VIVO Y67A', 122);
INSERT INTO `web_brand_model` VALUES (1221208, 2, 'VIVO Y13L', 'VIVO Y13L', 122);
INSERT INTO `web_brand_model` VALUES (1221209, 2, 'VIVO Y85A', 'VIVO Y85A', 122);
INSERT INTO `web_brand_model` VALUES (1221210, 2, 'VIVO1808', 'VIVO1808', 122);
INSERT INTO `web_brand_model` VALUES (1221211, 2, 'VIVO1812', 'VIVO1812', 122);
INSERT INTO `web_brand_model` VALUES (1221212, 2, 'VIVO1820', 'VIVO1820', 122);
INSERT INTO `web_brand_model` VALUES (1221213, 2, 'VIVOY55N', 'VIVOY55N', 122);
INSERT INTO `web_brand_model` VALUES (1221214, 2, 'VIVO Y923', 'VIVO Y923', 122);
INSERT INTO `web_brand_model` VALUES (1221215, 2, 'VIVO1806', 'VIVO1806', 122);
INSERT INTO `web_brand_model` VALUES (1221216, 2, 'VIVO XPLAY6', 'VIVO XPLAY6', 122);
INSERT INTO `web_brand_model` VALUES (1221217, 2, 'VIVO Y83', 'VIVO Y83', 122);
INSERT INTO `web_brand_model` VALUES (1221218, 2, 'VIVO1718', 'VIVO1718', 122);
INSERT INTO `web_brand_model` VALUES (1221219, 2, 'VIVOX1S', 'VIVOX1S', 122);
INSERT INTO `web_brand_model` VALUES (1221220, 2, 'VIVOY37L', 'VIVOY37L', 122);
INSERT INTO `web_brand_model` VALUES (1221221, 2, 'VIVO Y66L', 'VIVO Y66L', 122);
INSERT INTO `web_brand_model` VALUES (1221222, 2, 'VIVO1713', 'VIVO1713', 122);
INSERT INTO `web_brand_model` VALUES (1221223, 2, 'VIVOX520F', 'VIVOX520F', 122);
INSERT INTO `web_brand_model` VALUES (1221224, 2, 'VIVO Y18L', 'VIVO Y18L', 122);
INSERT INTO `web_brand_model` VALUES (1221225, 2, 'VIVO1609', 'VIVO1609', 122);
INSERT INTO `web_brand_model` VALUES (1221226, 2, 'VIVO Y51A', 'VIVO Y51A', 122);
INSERT INTO `web_brand_model` VALUES (1221227, 2, 'VIVOX5ML', 'VIVOX5ML', 122);
INSERT INTO `web_brand_model` VALUES (1221228, 2, 'VIVO X5L', 'VIVO X5L', 122);
INSERT INTO `web_brand_model` VALUES (1221229, 2, 'VIVO Y66I A', 'VIVO Y66I A', 122);
INSERT INTO `web_brand_model` VALUES (1221230, 2, 'VIVO1818', 'VIVO1818', 122);
INSERT INTO `web_brand_model` VALUES (1221231, 2, 'VIVO Y13', 'VIVO Y13', 122);
INSERT INTO `web_brand_model` VALUES (1221232, 2, 'VIVO Y19T', 'VIVO Y19T', 122);
INSERT INTO `web_brand_model` VALUES (1221233, 2, 'VIVO1811', 'VIVO1811', 122);
INSERT INTO `web_brand_model` VALUES (1221234, 2, 'VIVOY3T', 'VIVOY3T', 122);
INSERT INTO `web_brand_model` VALUES (1221235, 2, 'VIVO X7PLUS', 'VIVO X7PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221236, 2, 'VIVO Y613', 'VIVO Y613', 122);
INSERT INTO `web_brand_model` VALUES (1221237, 2, 'VIVO_VIVO', 'VIVO_VIVO', 122);
INSERT INTO `web_brand_model` VALUES (1221238, 2, 'VIVO1603', 'VIVO1603', 122);
INSERT INTO `web_brand_model` VALUES (1221239, 2, 'VIVO1807', 'VIVO1807', 122);
INSERT INTO `web_brand_model` VALUES (1221240, 2, 'VIVO1819', 'VIVO1819', 122);
INSERT INTO `web_brand_model` VALUES (1221241, 2, 'VIVO X21', 'VIVO X21', 122);
INSERT INTO `web_brand_model` VALUES (1221242, 2, 'VIVO X6PLUS D', 'VIVO X6PLUS D', 122);
INSERT INTO `web_brand_model` VALUES (1221243, 2, 'VIVO Y67L', 'VIVO Y67L', 122);
INSERT INTO `web_brand_model` VALUES (1221244, 2, 'VIVO1610', 'VIVO1610', 122);
INSERT INTO `web_brand_model` VALUES (1221245, 2, 'VIVO Y83A', 'VIVO Y83A', 122);
INSERT INTO `web_brand_model` VALUES (1221246, 2, 'VIVOY15', 'VIVOY15', 122);
INSERT INTO `web_brand_model` VALUES (1221247, 2, 'VIVOY15S', 'VIVOY15S', 122);
INSERT INTO `web_brand_model` VALUES (1221248, 2, 'VIVOY21', 'VIVOY21', 122);
INSERT INTO `web_brand_model` VALUES (1221249, 2, 'VIVOY22', 'VIVOY22', 122);
INSERT INTO `web_brand_model` VALUES (1221250, 2, 'VIVO NEX A', 'VIVO NEX A', 122);
INSERT INTO `web_brand_model` VALUES (1221251, 2, 'VIVO X3L', 'VIVO X3L', 122);
INSERT INTO `web_brand_model` VALUES (1221252, 2, 'VIVO Y13IL', 'VIVO Y13IL', 122);
INSERT INTO `web_brand_model` VALUES (1221253, 2, 'VIVO Y55A', 'VIVO Y55A', 122);
INSERT INTO `web_brand_model` VALUES (1221254, 2, 'VIVO Y66I', 'VIVO Y66I', 122);
INSERT INTO `web_brand_model` VALUES (1221255, 2, 'VIVO1816', 'VIVO1816', 122);
INSERT INTO `web_brand_model` VALUES (1221256, 2, 'VIVOS9T', 'VIVOS9T', 122);
INSERT INTO `web_brand_model` VALUES (1221257, 2, 'VIVO X9S L', 'VIVO X9S L', 122);
INSERT INTO `web_brand_model` VALUES (1221258, 2, 'VIVO Y11IW', 'VIVO Y11IW', 122);
INSERT INTO `web_brand_model` VALUES (1221259, 2, 'VIVO Y55L', 'VIVO Y55L', 122);
INSERT INTO `web_brand_model` VALUES (1221260, 2, 'VIVOX5F', 'VIVOX5F', 122);
INSERT INTO `web_brand_model` VALUES (1221261, 2, 'VIVO Y79', 'VIVO Y79', 122);
INSERT INTO `web_brand_model` VALUES (1221262, 2, 'VIVO1719', 'VIVO1719', 122);
INSERT INTO `web_brand_model` VALUES (1221263, 2, 'VIVO1725', 'VIVO1725', 122);
INSERT INTO `web_brand_model` VALUES (1221264, 2, 'VIVO1726', 'VIVO1726', 122);
INSERT INTO `web_brand_model` VALUES (1221265, 2, 'VIVOS12', 'VIVOS12', 122);
INSERT INTO `web_brand_model` VALUES (1221266, 2, 'VIVO 1723', 'VIVO 1723', 122);
INSERT INTO `web_brand_model` VALUES (1221267, 2, 'VIVO S7I(T)', 'VIVO S7I(T)', 122);
INSERT INTO `web_brand_model` VALUES (1221268, 2, 'VIVO1611', 'VIVO1611', 122);
INSERT INTO `web_brand_model` VALUES (1221269, 2, 'VIVO1814', 'VIVO1814', 122);
INSERT INTO `web_brand_model` VALUES (1221270, 2, 'VIVOE1T', 'VIVOE1T', 122);
INSERT INTO `web_brand_model` VALUES (1221271, 2, 'VIVOS7', 'VIVOS7', 122);
INSERT INTO `web_brand_model` VALUES (1221272, 2, 'VIVOXL3PLUS', 'VIVOXL3PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221273, 2, '4G _VIVOX6PLUS', '4G _VIVOX6PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221274, 2, 'VIVO X20', 'VIVO X20', 122);
INSERT INTO `web_brand_model` VALUES (1221275, 2, 'VIVO X21I', 'VIVO X21I', 122);
INSERT INTO `web_brand_model` VALUES (1221276, 2, 'VIVO X6 PLUS', 'VIVO X6 PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221277, 2, 'VIVO X6S A', 'VIVO X6S A', 122);
INSERT INTO `web_brand_model` VALUES (1221278, 2, 'VIVO X6SPLUS D', 'VIVO X6SPLUS D', 122);
INSERT INTO `web_brand_model` VALUES (1221279, 2, 'VIVO Y27', 'VIVO Y27', 122);
INSERT INTO `web_brand_model` VALUES (1221280, 2, 'VIVO Y55', 'VIVO Y55', 122);
INSERT INTO `web_brand_model` VALUES (1221281, 2, 'VIVO Y613F', 'VIVO Y613F', 122);
INSERT INTO `web_brand_model` VALUES (1221282, 2, 'VIVO Z1I', 'VIVO Z1I', 122);
INSERT INTO `web_brand_model` VALUES (1221283, 2, 'VIVOS3', 'VIVOS3', 122);
INSERT INTO `web_brand_model` VALUES (1221284, 2, 'VIVOXSHOT', 'VIVOXSHOT', 122);
INSERT INTO `web_brand_model` VALUES (1221285, 2, '4G_VIVO', '4G_VIVO', 122);
INSERT INTO `web_brand_model` VALUES (1221286, 2, 'MEETUU_VIVO', 'MEETUU_VIVO', 122);
INSERT INTO `web_brand_model` VALUES (1221287, 2, 'VIVO X9L', 'VIVO X9L', 122);
INSERT INTO `web_brand_model` VALUES (1221288, 2, 'VIVO Y17T', 'VIVO Y17T', 122);
INSERT INTO `web_brand_model` VALUES (1221289, 2, 'VIVO Y35A', 'VIVO Y35A', 122);
INSERT INTO `web_brand_model` VALUES (1221290, 2, 'VIVO1724', 'VIVO1724', 122);
INSERT INTO `web_brand_model` VALUES (1221291, 2, 'VIVOS6T', 'VIVOS6T', 122);
INSERT INTO `web_brand_model` VALUES (1221292, 2, 'VIVO Y22L', 'VIVO Y22L', 122);
INSERT INTO `web_brand_model` VALUES (1221293, 2, 'VIVO Y28L', 'VIVO Y28L', 122);
INSERT INTO `web_brand_model` VALUES (1221294, 2, 'VIVO Y69A', 'VIVO Y69A', 122);
INSERT INTO `web_brand_model` VALUES (1221295, 2, 'VIVO Y71A', 'VIVO Y71A', 122);
INSERT INTO `web_brand_model` VALUES (1221296, 2, 'VIVO Y79A', 'VIVO Y79A', 122);
INSERT INTO `web_brand_model` VALUES (1221297, 2, 'VIVO Y913', 'VIVO Y913', 122);
INSERT INTO `web_brand_model` VALUES (1221298, 2, 'VIVO1606A', 'VIVO1606A', 122);
INSERT INTO `web_brand_model` VALUES (1221299, 2, 'VIVO X5MAX+', 'VIVO X5MAX+', 122);
INSERT INTO `web_brand_model` VALUES (1221300, 2, 'VIVO X6A', 'VIVO X6A', 122);
INSERT INTO `web_brand_model` VALUES (1221301, 2, 'VIVO XPLAY5A', 'VIVO XPLAY5A', 122);
INSERT INTO `web_brand_model` VALUES (1221302, 2, 'VIVO Y51', 'VIVO Y51', 122);
INSERT INTO `web_brand_model` VALUES (1221303, 2, 'VIVO1714', 'VIVO1714', 122);
INSERT INTO `web_brand_model` VALUES (1221304, 2, 'VIVO1721', 'VIVO1721', 122);
INSERT INTO `web_brand_model` VALUES (1221305, 2, 'VIVO1801', 'VIVO1801', 122);
INSERT INTO `web_brand_model` VALUES (1221306, 2, 'VIVO1817', 'VIVO1817', 122);
INSERT INTO `web_brand_model` VALUES (1221307, 2, 'VIVOE3', 'VIVOE3', 122);
INSERT INTO `web_brand_model` VALUES (1221308, 2, 'VIVOIQOO', 'VIVOIQOO', 122);
INSERT INTO `web_brand_model` VALUES (1221309, 2, 'VIVOXPLAY5L', 'VIVOXPLAY5L', 122);
INSERT INTO `web_brand_model` VALUES (1221310, 2, 'VIVO NEX', 'VIVO NEX', 122);
INSERT INTO `web_brand_model` VALUES (1221311, 2, 'VIVO S11T', 'VIVO S11T', 122);
INSERT INTO `web_brand_model` VALUES (1221312, 2, 'VIVO V3M A', 'VIVO V3M A', 122);
INSERT INTO `web_brand_model` VALUES (1221313, 2, 'VIVO X21UD A', 'VIVO X21UD A', 122);
INSERT INTO `web_brand_model` VALUES (1221314, 2, 'VIVO X510T', 'VIVO X510T', 122);
INSERT INTO `web_brand_model` VALUES (1221315, 2, 'VIVO Y11T', 'VIVO Y11T', 122);
INSERT INTO `web_brand_model` VALUES (1221316, 2, 'VIVO Y33', 'VIVO Y33', 122);
INSERT INTO `web_brand_model` VALUES (1221317, 2, 'VIVO Y75', 'VIVO Y75', 122);
INSERT INTO `web_brand_model` VALUES (1221318, 2, 'VIVO_VIVOX20', 'VIVO_VIVOX20', 122);
INSERT INTO `web_brand_model` VALUES (1221319, 2, 'VIVO1727', 'VIVO1727', 122);
INSERT INTO `web_brand_model` VALUES (1221320, 2, 'VIVO5MINI', 'VIVO5MINI', 122);
INSERT INTO `web_brand_model` VALUES (1221321, 2, 'VIVOA1602', 'VIVOA1602', 122);
INSERT INTO `web_brand_model` VALUES (1221322, 2, 'VIVOPD1524B', 'VIVOPD1524B', 122);
INSERT INTO `web_brand_model` VALUES (1221323, 2, 'VIVOS6', 'VIVOS6', 122);
INSERT INTO `web_brand_model` VALUES (1221324, 2, 'VIVOZ3X', 'VIVOZ3X', 122);
INSERT INTO `web_brand_model` VALUES (1221325, 2, '4G _VIVOZ1', '4G _VIVOZ1', 122);
INSERT INTO `web_brand_model` VALUES (1221326, 2, 'VIVO S7T', 'VIVO S7T', 122);
INSERT INTO `web_brand_model` VALUES (1221327, 2, 'VIVO S9', 'VIVO S9', 122);
INSERT INTO `web_brand_model` VALUES (1221328, 2, 'VIVO X5S L', 'VIVO X5S L', 122);
INSERT INTO `web_brand_model` VALUES (1221329, 2, 'VIVO X6SPLUS A', 'VIVO X6SPLUS A', 122);
INSERT INTO `web_brand_model` VALUES (1221330, 2, 'VIVO X9S PLUS L', 'VIVO X9S PLUS L', 122);
INSERT INTO `web_brand_model` VALUES (1221331, 2, 'VIVO Y11', 'VIVO Y11', 122);
INSERT INTO `web_brand_model` VALUES (1221332, 2, 'VIVO Y11I T', 'VIVO Y11I T', 122);
INSERT INTO `web_brand_model` VALUES (1221333, 2, 'VIVO Y53L', 'VIVO Y53L', 122);
INSERT INTO `web_brand_model` VALUES (1221334, 2, 'VIVO Y622', 'VIVO Y622', 122);
INSERT INTO `web_brand_model` VALUES (1221335, 2, 'VIVO Y75S', 'VIVO Y75S', 122);
INSERT INTO `web_brand_model` VALUES (1221336, 2, 'VIVOE5', 'VIVOE5', 122);
INSERT INTO `web_brand_model` VALUES (1221337, 2, 'VIVOONE', 'VIVOONE', 122);
INSERT INTO `web_brand_model` VALUES (1221338, 2, 'VIVOONEPLUS', 'VIVOONEPLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221339, 2, 'VIVOV1', 'VIVOV1', 122);
INSERT INTO `web_brand_model` VALUES (1221340, 2, 'VIVOX1W', 'VIVOX1W', 122);
INSERT INTO `web_brand_model` VALUES (1221341, 2, 'VIVOX3S', 'VIVOX3S', 122);
INSERT INTO `web_brand_model` VALUES (1221342, 2, 'VIVOX5', 'VIVOX5', 122);
INSERT INTO `web_brand_model` VALUES (1221343, 2, 'VIVOX510W', 'VIVOX510W', 122);
INSERT INTO `web_brand_model` VALUES (1221344, 2, 'VIVOX520L', 'VIVOX520L', 122);
INSERT INTO `web_brand_model` VALUES (1221345, 2, 'VIVO-X9', 'VIVO-X9', 122);
INSERT INTO `web_brand_model` VALUES (1221346, 2, 'VIVOXI', 'VIVOXI', 122);
INSERT INTO `web_brand_model` VALUES (1221347, 2, 'VIVOXL4', 'VIVOXL4', 122);
INSERT INTO `web_brand_model` VALUES (1221348, 2, 'VIVOXL4PLUS', 'VIVOXL4PLUS', 122);
INSERT INTO `web_brand_model` VALUES (1221349, 2, 'VIVOY28', 'VIVOY28', 122);
INSERT INTO `web_brand_model` VALUES (1221350, 2, 'VIVO Y31', 'VIVO Y31', 122);
INSERT INTO `web_brand_model` VALUES (1231000, 2, 'REDMINOTE3', 'REDMINOTE3', 123);
INSERT INTO `web_brand_model` VALUES (1231001, 2, 'F5', 'F5', 123);
INSERT INTO `web_brand_model` VALUES (1231002, 2, 'REDMINOTE4X', 'REDMINOTE4X', 123);
INSERT INTO `web_brand_model` VALUES (1231003, 2, 'REDMINOTE4', 'REDMINOTE4', 123);
INSERT INTO `web_brand_model` VALUES (1231004, 2, 'REDMI5PLUS', 'REDMI5PLUS', 123);
INSERT INTO `web_brand_model` VALUES (1231005, 2, 'MI6', 'MI6', 123);
INSERT INTO `web_brand_model` VALUES (1231006, 2, 'REDMINOTE2', 'REDMINOTE2', 123);
INSERT INTO `web_brand_model` VALUES (1231007, 2, 'REDMI3S', 'REDMI3S', 123);
INSERT INTO `web_brand_model` VALUES (1231008, 2, 'MI4LTE', 'MI4LTE', 123);
INSERT INTO `web_brand_model` VALUES (1231009, 2, 'HMNOTE1LTE', 'HMNOTE1LTE', 123);
INSERT INTO `web_brand_model` VALUES (1231010, 2, 'MI8', 'MI8', 123);
INSERT INTO `web_brand_model` VALUES (1231011, 2, 'REDMINOTE5A', 'REDMINOTE5A', 123);
INSERT INTO `web_brand_model` VALUES (1231012, 2, 'REDMI4A', 'REDMI4A', 123);
INSERT INTO `web_brand_model` VALUES (1231013, 2, 'MI5X', 'MI5X', 123);
INSERT INTO `web_brand_model` VALUES (1231014, 2, 'REDMI4X', 'REDMI4X', 123);
INSERT INTO `web_brand_model` VALUES (1231015, 2, 'MIMAX2', 'MIMAX2', 123);
INSERT INTO `web_brand_model` VALUES (1231016, 2, 'HM2A', 'HM2A', 123);
INSERT INTO `web_brand_model` VALUES (1231017, 2, 'REDMI3', 'REDMI3', 123);
INSERT INTO `web_brand_model` VALUES (1231018, 2, 'MINOTELTE', 'MINOTELTE', 123);
INSERT INTO `web_brand_model` VALUES (1231019, 2, 'M5NOTE', 'M5NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231020, 2, 'HMNOTE1S', 'HMNOTE1S', 123);
INSERT INTO `web_brand_model` VALUES (1231021, 2, 'MI6X', 'MI6X', 123);
INSERT INTO `web_brand_model` VALUES (1231022, 2, 'REDMINOTE5', 'REDMINOTE5', 123);
INSERT INTO `web_brand_model` VALUES (1231023, 2, 'MIMAX', 'MIMAX', 123);
INSERT INTO `web_brand_model` VALUES (1231024, 2, 'M6NOTE', 'M6NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231025, 2, 'M5', 'M5', 123);
INSERT INTO `web_brand_model` VALUES (1231026, 2, 'MINOTE3', 'MINOTE3', 123);
INSERT INTO `web_brand_model` VALUES (1231027, 2, 'REDMI6A', 'REDMI6A', 123);
INSERT INTO `web_brand_model` VALUES (1231028, 2, 'REDMI5A', 'REDMI5A', 123);
INSERT INTO `web_brand_model` VALUES (1231029, 2, 'MI5', 'MI5', 123);
INSERT INTO `web_brand_model` VALUES (1231030, 2, 'M6SPLUS', 'M6SPLUS', 123);
INSERT INTO `web_brand_model` VALUES (1231031, 2, 'MIX2', 'MIX2', 123);
INSERT INTO `web_brand_model` VALUES (1231032, 2, 'M2NOTE', 'M2NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231033, 2, 'REDMI6', 'REDMI6', 123);
INSERT INTO `web_brand_model` VALUES (1231034, 2, 'MI-4C', 'MI-4C', 123);
INSERT INTO `web_brand_model` VALUES (1231035, 2, 'M3NOTE', 'M3NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231036, 2, 'MIYU_MIYUR11S', 'MIYU_MIYUR11S', 123);
INSERT INTO `web_brand_model` VALUES (1231037, 2, 'REDMINOTE7', 'REDMINOTE7', 123);
INSERT INTO `web_brand_model` VALUES (1231038, 2, 'MI8LITE', 'MI8LITE', 123);
INSERT INTO `web_brand_model` VALUES (1231039, 2, 'MIX', 'MIX', 123);
INSERT INTO `web_brand_model` VALUES (1231040, 2, 'MI8SE', 'MI8SE', 123);
INSERT INTO `web_brand_model` VALUES (1231041, 2, 'REDMI5', 'REDMI5', 123);
INSERT INTO `web_brand_model` VALUES (1231042, 2, 'MI9', 'MI9', 123);
INSERT INTO `web_brand_model` VALUES (1231043, 2, 'REDMI3X', 'REDMI3X', 123);
INSERT INTO `web_brand_model` VALUES (1231044, 2, 'REDMI6PRO', 'REDMI6PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231045, 2, 'MIX2S', 'MIX2S', 123);
INSERT INTO `web_brand_model` VALUES (1231046, 2, 'MI5SPLUS', 'MI5SPLUS', 123);
INSERT INTO `web_brand_model` VALUES (1231047, 2, 'REDMI4', 'REDMI4', 123);
INSERT INTO `web_brand_model` VALUES (1231048, 2, 'HMNOTE1LTETD', 'HMNOTE1LTETD', 123);
INSERT INTO `web_brand_model` VALUES (1231049, 2, 'HM1S', 'HM1S', 123);
INSERT INTO `web_brand_model` VALUES (1231050, 2, 'MI5S', 'MI5S', 123);
INSERT INTO `web_brand_model` VALUES (1231051, 2, 'MI2S', 'MI2S', 123);
INSERT INTO `web_brand_model` VALUES (1231052, 2, 'REDMI', 'REDMI', 123);
INSERT INTO `web_brand_model` VALUES (1231053, 2, 'MI3', 'MI3', 123);
INSERT INTO `web_brand_model` VALUES (1231054, 2, 'MI4S', 'MI4S', 123);
INSERT INTO `web_brand_model` VALUES (1231055, 2, 'MIMAX3', 'MIMAX3', 123);
INSERT INTO `web_brand_model` VALUES (1231056, 2, 'MI', 'MI', 123);
INSERT INTO `web_brand_model` VALUES (1231057, 2, 'DIM_DIMI8', 'DIM_DIMI8', 123);
INSERT INTO `web_brand_model` VALUES (1231058, 2, 'REDMIPRO', 'REDMIPRO', 123);
INSERT INTO `web_brand_model` VALUES (1231059, 2, 'REDMINOTE7PRO', 'REDMINOTE7PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231060, 2, 'HMNOTE1TD', 'HMNOTE1TD', 123);
INSERT INTO `web_brand_model` VALUES (1231061, 2, 'MI2', 'MI2', 123);
INSERT INTO `web_brand_model` VALUES (1231062, 2, 'MI2SC', 'MI2SC', 123);
INSERT INTO `web_brand_model` VALUES (1231063, 2, 'M1NOTE', 'M1NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231064, 2, 'MIX3', 'MIX3', 123);
INSERT INTO `web_brand_model` VALUES (1231065, 2, 'MINOTEPRO', 'MINOTEPRO', 123);
INSERT INTO `web_brand_model` VALUES (1231066, 2, 'MI3W', 'MI3W', 123);
INSERT INTO `web_brand_model` VALUES (1231067, 2, 'MINOTE2', 'MINOTE2', 123);
INSERT INTO `web_brand_model` VALUES (1231068, 2, 'REDMIS2', 'REDMIS2', 123);
INSERT INTO `web_brand_model` VALUES (1231069, 2, 'MI8UD', 'MI8UD', 123);
INSERT INTO `web_brand_model` VALUES (1231070, 2, 'MI4W', 'MI4W', 123);
INSERT INTO `web_brand_model` VALUES (1231071, 2, 'MIPLAY', 'MIPLAY', 123);
INSERT INTO `web_brand_model` VALUES (1231072, 2, 'REDMI7', 'REDMI7', 123);
INSERT INTO `web_brand_model` VALUES (1231073, 2, 'HMNOTE1LTEW', 'HMNOTE1LTEW', 123);
INSERT INTO `web_brand_model` VALUES (1231074, 2, 'HMNOTE1W', 'HMNOTE1W', 123);
INSERT INTO `web_brand_model` VALUES (1231075, 2, 'XIAOMI', 'XIAOMI', 123);
INSERT INTO `web_brand_model` VALUES (1231076, 2, 'REDMI NOTE 4X', 'REDMI NOTE 4X', 123);
INSERT INTO `web_brand_model` VALUES (1231077, 2, 'XIAOMIGUO', 'XIAOMIGUO', 123);
INSERT INTO `web_brand_model` VALUES (1231078, 2, 'REDMI NOTE 5', 'REDMI NOTE 5', 123);
INSERT INTO `web_brand_model` VALUES (1231079, 2, 'REDMI NOTE 7', 'REDMI NOTE 7', 123);
INSERT INTO `web_brand_model` VALUES (1231080, 2, 'M1816', 'M1816', 123);
INSERT INTO `web_brand_model` VALUES (1231081, 2, 'MI 6X', 'MI 6X', 123);
INSERT INTO `web_brand_model` VALUES (1231082, 2, 'HM NOTE 1S', 'HM NOTE 1S', 123);
INSERT INTO `web_brand_model` VALUES (1231083, 2, 'XIAOMIMI5', 'XIAOMIMI5', 123);
INSERT INTO `web_brand_model` VALUES (1231084, 2, 'XIAOMIMI5S', 'XIAOMIMI5S', 123);
INSERT INTO `web_brand_model` VALUES (1231085, 2, 'XIAOMIMIX2', 'XIAOMIMIX2', 123);
INSERT INTO `web_brand_model` VALUES (1231086, 2, 'XIAOMIMIX3', 'XIAOMIMIX3', 123);
INSERT INTO `web_brand_model` VALUES (1231087, 2, 'REDMI 6A', 'REDMI 6A', 123);
INSERT INTO `web_brand_model` VALUES (1231088, 2, 'XIAOMI8', 'XIAOMI8', 123);
INSERT INTO `web_brand_model` VALUES (1231089, 2, 'XIAOMIHM4', 'XIAOMIHM4', 123);
INSERT INTO `web_brand_model` VALUES (1231090, 2, 'XIAOMIMI5C', 'XIAOMIMI5C', 123);
INSERT INTO `web_brand_model` VALUES (1231091, 2, 'XIAOMIMI5SPLUS', 'XIAOMIMI5SPLUS', 123);
INSERT INTO `web_brand_model` VALUES (1231092, 2, 'XIAOMIHMNOTE4', 'XIAOMIHMNOTE4', 123);
INSERT INTO `web_brand_model` VALUES (1231093, 2, 'REDMI NOTE 5A', 'REDMI NOTE 5A', 123);
INSERT INTO `web_brand_model` VALUES (1231094, 2, 'HM NOTE 1LTE', 'HM NOTE 1LTE', 123);
INSERT INTO `web_brand_model` VALUES (1231095, 2, 'M6 NOTE', 'M6 NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231096, 2, 'XIAOMIMIX', 'XIAOMIMIX', 123);
INSERT INTO `web_brand_model` VALUES (1231097, 2, 'MI NOTE 3', 'MI NOTE 3', 123);
INSERT INTO `web_brand_model` VALUES (1231098, 2, 'XIAOMI6', 'XIAOMI6', 123);
INSERT INTO `web_brand_model` VALUES (1231099, 2, 'REDMI 5 PLUS', 'REDMI 5 PLUS', 123);
INSERT INTO `web_brand_model` VALUES (1231100, 2, 'XIAOMIMAX3', 'XIAOMIMAX3', 123);
INSERT INTO `web_brand_model` VALUES (1231101, 2, 'MIX3THEPALACEMUSEUMEDITION', 'MIX3THEPALACEMUSEUMEDITION', 123);
INSERT INTO `web_brand_model` VALUES (1231102, 2, 'XIAOMI8SE', 'XIAOMI8SE', 123);
INSERT INTO `web_brand_model` VALUES (1231103, 2, 'XIAOMIHMNOTE5', 'XIAOMIHMNOTE5', 123);
INSERT INTO `web_brand_model` VALUES (1231104, 2, 'REDMI NOTE 3', 'REDMI NOTE 3', 123);
INSERT INTO `web_brand_model` VALUES (1231105, 2, 'XIAOMIMI6', 'XIAOMIMI6', 123);
INSERT INTO `web_brand_model` VALUES (1231106, 2, 'XIAOMIHM4A', 'XIAOMIHM4A', 123);
INSERT INTO `web_brand_model` VALUES (1231107, 2, 'MINOTE', 'MINOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231108, 2, 'REDMI NOTE 4', 'REDMI NOTE 4', 123);
INSERT INTO `web_brand_model` VALUES (1231109, 2, 'XIAOMIHM4X', 'XIAOMIHM4X', 123);
INSERT INTO `web_brand_model` VALUES (1231110, 2, 'XIAOMIHMNOTE4X', 'XIAOMIHMNOTE4X', 123);
INSERT INTO `web_brand_model` VALUES (1231111, 2, 'M5 NOTE', 'M5 NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231112, 2, 'XIAOMIMIX2S', 'XIAOMIMIX2S', 123);
INSERT INTO `web_brand_model` VALUES (1231113, 2, 'REDMI 4A', 'REDMI 4A', 123);
INSERT INTO `web_brand_model` VALUES (1231114, 2, 'REDMI 5A', 'REDMI 5A', 123);
INSERT INTO `web_brand_model` VALUES (1231115, 2, 'REDMINOTE6PRO', 'REDMINOTE6PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231116, 2, 'XIAOMIMAX2', 'XIAOMIMAX2', 123);
INSERT INTO `web_brand_model` VALUES (1231117, 2, 'XIAOMIMINOTE2', 'XIAOMIMINOTE2', 123);
INSERT INTO `web_brand_model` VALUES (1231118, 2, 'REDMI 6 PRO', 'REDMI 6 PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231119, 2, 'REDMINOTE5APRIME', 'REDMINOTE5APRIME', 123);
INSERT INTO `web_brand_model` VALUES (1231120, 2, 'REDMI 7', 'REDMI 7', 123);
INSERT INTO `web_brand_model` VALUES (1231121, 2, 'HMNOTELTE', 'HMNOTELTE', 123);
INSERT INTO `web_brand_model` VALUES (1231122, 2, 'REDMI NOTE 7 PRO', 'REDMI NOTE 7 PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231123, 2, 'REDMI PRO', 'REDMI PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231124, 2, 'REDMINOTE22015712', 'REDMINOTE22015712', 123);
INSERT INTO `web_brand_model` VALUES (1231125, 2, 'MI NOTE 2', 'MI NOTE 2', 123);
INSERT INTO `web_brand_model` VALUES (1231126, 2, 'M2 NOTE', 'M2 NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231127, 2, 'M3 NOTE', 'M3 NOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231128, 2, 'HMNOTE3', 'HMNOTE3', 123);
INSERT INTO `web_brand_model` VALUES (1231129, 2, 'REDMINOTE5PRO', 'REDMINOTE5PRO', 123);
INSERT INTO `web_brand_model` VALUES (1231130, 2, 'REDMI NOTE 2', 'REDMI NOTE 2', 123);
INSERT INTO `web_brand_model` VALUES (1231131, 2, 'REDMI2', 'REDMI2', 123);
INSERT INTO `web_brand_model` VALUES (1231132, 2, 'MNOTE', 'MNOTE', 123);
INSERT INTO `web_brand_model` VALUES (1231133, 2, 'REDMI 4', 'REDMI 4', 123);
INSERT INTO `web_brand_model` VALUES (1231134, 2, 'REDMI 5', 'REDMI 5', 123);
INSERT INTO `web_brand_model` VALUES (1231135, 2, 'REDMI S2', 'REDMI S2', 123);
INSERT INTO `web_brand_model` VALUES (1231136, 2, 'REDMI4PRIME', 'REDMI4PRIME', 123);
INSERT INTO `web_brand_model` VALUES (1231137, 2, 'REDMI5S', 'REDMI5S', 123);
INSERT INTO `web_brand_model` VALUES (1231138, 2, 'REDMIY1', 'REDMIY1', 123);
INSERT INTO `web_brand_model` VALUES (1231139, 2, 'HM NOTE 1LTETD', 'HM NOTE 1LTETD', 123);
INSERT INTO `web_brand_model` VALUES (1231140, 2, 'HM NOTE 1LTEW', 'HM NOTE 1LTEW', 123);
INSERT INTO `web_brand_model` VALUES (1231141, 2, 'REDMI32015811', 'REDMI32015811', 123);
INSERT INTO `web_brand_model` VALUES (1231142, 2, 'REDMINOTE1S', 'REDMINOTE1S', 123);
INSERT INTO `web_brand_model` VALUES (1231143, 2, 'REDMINOTE3YIDONG', 'REDMINOTE3YIDONG', 123);
INSERT INTO `web_brand_model` VALUES (1231144, 2, 'REDMI-NOTE4X', 'REDMI-NOTE4X', 123);
INSERT INTO `web_brand_model` VALUES (1231145, 2, 'REDMIY2', 'REDMIY2', 123);
INSERT INTO `web_brand_model` VALUES (1231146, 2, 'XIAOMI_MI4S', 'XIAOMI_MI4S', 123);
INSERT INTO `web_brand_model` VALUES (1231147, 2, 'XIAOMI5X', 'XIAOMI5X', 123);
INSERT INTO `web_brand_model` VALUES (1251000, 2, 'ZTEBA611T', 'ZTEBA611T', 125);
INSERT INTO `web_brand_model` VALUES (1251001, 2, 'ZTEBA510', 'ZTEBA510', 125);
INSERT INTO `web_brand_model` VALUES (1251002, 2, 'ZTEBA610T', 'ZTEBA610T', 125);
INSERT INTO `web_brand_model` VALUES (1251003, 2, 'ZTEBA910', 'ZTEBA910', 125);
INSERT INTO `web_brand_model` VALUES (1251004, 2, 'ZTEBA601', 'ZTEBA601', 125);
INSERT INTO `web_brand_model` VALUES (1251005, 2, 'ZTEC880U', 'ZTEC880U', 125);
INSERT INTO `web_brand_model` VALUES (1251006, 2, 'ZTEBA611C', 'ZTEBA611C', 125);
INSERT INTO `web_brand_model` VALUES (1251007, 2, 'ZTEBA520', 'ZTEBA520', 125);
INSERT INTO `web_brand_model` VALUES (1251008, 2, 'ZTEC880A', 'ZTEC880A', 125);
INSERT INTO `web_brand_model` VALUES (1251009, 2, 'ZTEQ529T', 'ZTEQ529T', 125);
INSERT INTO `web_brand_model` VALUES (1251010, 2, 'ZTEC880S', 'ZTEC880S', 125);
INSERT INTO `web_brand_model` VALUES (1251011, 2, 'ZTEBA610C', 'ZTEBA610C', 125);
INSERT INTO `web_brand_model` VALUES (1251012, 2, 'ZTEBA910T', 'ZTEBA910T', 125);
INSERT INTO `web_brand_model` VALUES (1251013, 2, 'ZTEBA603', 'ZTEBA603', 125);
INSERT INTO `web_brand_model` VALUES (1251014, 2, 'ZTEB2015', 'ZTEB2015', 125);
INSERT INTO `web_brand_model` VALUES (1251015, 2, 'ZTEBV0710', 'ZTEBV0710', 125);
INSERT INTO `web_brand_model` VALUES (1251016, 2, 'ZTEQ529C', 'ZTEQ529C', 125);
INSERT INTO `web_brand_model` VALUES (1251017, 2, 'ZTEBV0720', 'ZTEBV0720', 125);
INSERT INTO `web_brand_model` VALUES (1251018, 2, 'ZTEBA602', 'ZTEBA602', 125);
INSERT INTO `web_brand_model` VALUES (1251019, 2, 'ZTEC880D', 'ZTEC880D', 125);
INSERT INTO `web_brand_model` VALUES (1251020, 2, 'ZTEBV0730', 'ZTEBV0730', 125);
INSERT INTO `web_brand_model` VALUES (1251021, 2, 'ZTEA2015', 'ZTEA2015', 125);
INSERT INTO `web_brand_model` VALUES (1251022, 2, 'ZTEC2016', 'ZTEC2016', 125);
INSERT INTO `web_brand_model` VALUES (1251023, 2, 'ZTEBV0701', 'ZTEBV0701', 125);
INSERT INTO `web_brand_model` VALUES (1251024, 2, 'ZTEV0840', 'ZTEV0840', 125);
INSERT INTO `web_brand_model` VALUES (1251025, 2, 'ZTEA2017', 'ZTEA2017', 125);
INSERT INTO `web_brand_model` VALUES (1251026, 2, 'ZTEBV0710T', 'ZTEBV0710T', 125);
INSERT INTO `web_brand_model` VALUES (1251027, 2, 'ZTEA0616', 'ZTEA0616', 125);
INSERT INTO `web_brand_model` VALUES (1251028, 2, 'ZTEG720T', 'ZTEG720T', 125);
INSERT INTO `web_brand_model` VALUES (1251029, 2, 'ZTEQ5-T', 'ZTEQ5-T', 125);
INSERT INTO `web_brand_model` VALUES (1251030, 2, 'ZTE', 'ZTE', 125);
INSERT INTO `web_brand_model` VALUES (1251031, 2, 'ZTEGRANDSIILTE', 'ZTEGRANDSIILTE', 125);
INSERT INTO `web_brand_model` VALUES (1251032, 2, 'ZTEQ519T', 'ZTEQ519T', 125);
INSERT INTO `web_brand_model` VALUES (1251033, 2, 'ZTEG718C', 'ZTEG718C', 125);
INSERT INTO `web_brand_model` VALUES (1251034, 2, 'ZTEB880', 'ZTEB880', 125);
INSERT INTO `web_brand_model` VALUES (1251035, 2, 'ZTEV0721', 'ZTEV0721', 125);
INSERT INTO `web_brand_model` VALUES (1251036, 2, 'ZTES2010', 'ZTES2010', 125);
INSERT INTO `web_brand_model` VALUES (1251037, 2, 'ZTEG719C', 'ZTEG719C', 125);
INSERT INTO `web_brand_model` VALUES (1251038, 2, 'ZTEQ7', 'ZTEQ7', 125);
INSERT INTO `web_brand_model` VALUES (1251039, 2, 'ZTEQ806T', 'ZTEQ806T', 125);
INSERT INTO `web_brand_model` VALUES (1251040, 2, 'ZTEC2017', 'ZTEC2017', 125);
INSERT INTO `web_brand_model` VALUES (1251041, 2, 'ZTEA880', 'ZTEA880', 125);
INSERT INTO `web_brand_model` VALUES (1251042, 2, 'ZTES2014', 'ZTES2014', 125);
INSERT INTO `web_brand_model` VALUES (1251043, 2, 'ZTEG720C', 'ZTEG720C', 125);
INSERT INTO `web_brand_model` VALUES (1251044, 2, 'ZTEQ302C', 'ZTEQ302C', 125);
INSERT INTO `web_brand_model` VALUES (1251045, 2, 'ZTEA2018', 'ZTEA2018', 125);
INSERT INTO `web_brand_model` VALUES (1251046, 2, 'ZTEBA602T', 'ZTEBA602T', 125);
INSERT INTO `web_brand_model` VALUES (1251047, 2, 'ZTES2004', 'ZTES2004', 125);
INSERT INTO `web_brand_model` VALUES (1251048, 2, 'ZTEV0920', 'ZTEV0920', 125);
INSERT INTO `web_brand_model` VALUES (1251049, 2, 'ZTEA530', 'ZTEA530', 125);
INSERT INTO `web_brand_model` VALUES (1251050, 2, 'ZTEGEEKII4G', 'ZTEGEEKII4G', 125);
INSERT INTO `web_brand_model` VALUES (1251051, 2, 'ZTEN939SC', 'ZTEN939SC', 125);
INSERT INTO `web_brand_model` VALUES (1251052, 2, 'ZTEV0900', 'ZTEV0900', 125);
INSERT INTO `web_brand_model` VALUES (1251053, 2, 'ZTEBV0720T', 'ZTEBV0720T', 125);
INSERT INTO `web_brand_model` VALUES (1251054, 2, 'ZTEBV0870', 'ZTEBV0870', 125);
INSERT INTO `web_brand_model` VALUES (1251055, 2, 'ZTEQ802T', 'ZTEQ802T', 125);
INSERT INTO `web_brand_model` VALUES (1251056, 2, 'ZTEA2019PRO', 'ZTEA2019PRO', 125);
INSERT INTO `web_brand_model` VALUES (1251057, 2, 'ZTEQ529E', 'ZTEQ529E', 125);
INSERT INTO `web_brand_model` VALUES (1251058, 2, 'ZTEA0622', 'ZTEA0622', 125);
INSERT INTO `web_brand_model` VALUES (1251059, 2, 'ZTESTAR', 'ZTESTAR', 125);
INSERT INTO `web_brand_model` VALUES (1251060, 2, 'ZTEG717C', 'ZTEG717C', 125);
INSERT INTO `web_brand_model` VALUES (1251061, 2, 'ZTEQ505T', 'ZTEQ505T', 125);
INSERT INTO `web_brand_model` VALUES (1251062, 2, 'ZTEQ7-C', 'ZTEQ7-C', 125);
INSERT INTO `web_brand_model` VALUES (1251063, 2, 'ZTE BA601', 'ZTE BA601', 125);
INSERT INTO `web_brand_model` VALUES (1251064, 2, 'ZTEBV0800', 'ZTEBV0800', 125);
INSERT INTO `web_brand_model` VALUES (1251065, 2, 'ZTE BA510', 'ZTE BA510', 125);
INSERT INTO `web_brand_model` VALUES (1251066, 2, 'ZTEBA601N', 'ZTEBA601N', 125);
INSERT INTO `web_brand_model` VALUES (1251067, 2, 'ZTEM901C', 'ZTEM901C', 125);
INSERT INTO `web_brand_model` VALUES (1251068, 2, 'ZTEN928DT', 'ZTEN928DT', 125);
INSERT INTO `web_brand_model` VALUES (1251069, 2, 'ZTEA606', 'ZTEA606', 125);
INSERT INTO `web_brand_model` VALUES (1251070, 2, 'ZTEV818', 'ZTEV818', 125);
INSERT INTO `web_brand_model` VALUES (1251071, 2, 'ZTEV967S', 'ZTEV967S', 125);
INSERT INTO `web_brand_model` VALUES (1251072, 2, 'ZTEQ801L', 'ZTEQ801L', 125);
INSERT INTO `web_brand_model` VALUES (1251073, 2, 'ZTE-Q2SC', 'ZTE-Q2SC', 125);
INSERT INTO `web_brand_model` VALUES (1251074, 2, 'ZTEU795', 'ZTEU795', 125);
INSERT INTO `web_brand_model` VALUES (1251075, 2, 'ZTEA0620', 'ZTEA0620', 125);
INSERT INTO `web_brand_model` VALUES (1251076, 2, 'ZTEA0722', 'ZTEA0722', 125);
INSERT INTO `web_brand_model` VALUES (1251077, 2, 'ZTEU817', 'ZTEU817', 125);
INSERT INTO `web_brand_model` VALUES (1251078, 2, 'ZTEQ207T', 'ZTEQ207T', 125);
INSERT INTO `web_brand_model` VALUES (1251079, 2, 'ZTEQ301C', 'ZTEQ301C', 125);
INSERT INTO `web_brand_model` VALUES (1251080, 2, 'ZTE Q529T', 'ZTE Q529T', 125);
INSERT INTO `web_brand_model` VALUES (1251081, 2, 'ZTEQ801U', 'ZTEQ801U', 125);
INSERT INTO `web_brand_model` VALUES (1251082, 2, 'ZTE Q529C', 'ZTE Q529C', 125);
INSERT INTO `web_brand_model` VALUES (1251083, 2, 'ZTEN939ST', 'ZTEN939ST', 125);
INSERT INTO `web_brand_model` VALUES (1251084, 2, 'ZTEQ507T', 'ZTEQ507T', 125);
INSERT INTO `web_brand_model` VALUES (1251085, 2, 'ZTEU807', 'ZTEU807', 125);
INSERT INTO `web_brand_model` VALUES (1251086, 2, 'ZTE Q505T', 'ZTE Q505T', 125);
INSERT INTO `web_brand_model` VALUES (1251087, 2, 'ZTEE3', 'ZTEE3', 125);
INSERT INTO `web_brand_model` VALUES (1251088, 2, 'ZTEN909', 'ZTEN909', 125);
INSERT INTO `web_brand_model` VALUES (1251089, 2, 'ZTEQ509T', 'ZTEQ509T', 125);
INSERT INTO `web_brand_model` VALUES (1251090, 2, 'ZTES2002', 'ZTES2002', 125);
INSERT INTO `web_brand_model` VALUES (1251091, 2, 'ZTEA520S', 'ZTEA520S', 125);
INSERT INTO `web_brand_model` VALUES (1251092, 2, 'ZTEN818', 'ZTEN818', 125);
INSERT INTO `web_brand_model` VALUES (1251093, 2, 'ZTEA2020PRO', 'ZTEA2020PRO', 125);
INSERT INTO `web_brand_model` VALUES (1251094, 2, 'ZTEQ503U', 'ZTEQ503U', 125);
INSERT INTO `web_brand_model` VALUES (1251095, 2, 'ZTEU956', 'ZTEU956', 125);
INSERT INTO `web_brand_model` VALUES (1251096, 2, 'ZTEA2016', 'ZTEA2016', 125);
INSERT INTO `web_brand_model` VALUES (1251097, 2, 'ZTEQ701C', 'ZTEQ701C', 125);
INSERT INTO `web_brand_model` VALUES (1251098, 2, 'ZTES158', 'ZTES158', 125);
INSERT INTO `web_brand_model` VALUES (1251099, 2, 'ZTEU809', 'ZTEU809', 125);
INSERT INTO `web_brand_model` VALUES (1251100, 2, 'ZTE Q802T', 'ZTE Q802T', 125);
INSERT INTO `web_brand_model` VALUES (1251101, 2, 'ZTEA2017G', 'ZTEA2017G', 125);
INSERT INTO `web_brand_model` VALUES (1251102, 2, 'ZTEN919', 'ZTEN919', 125);
INSERT INTO `web_brand_model` VALUES (1251103, 2, 'ZTEQ802C', 'ZTEQ802C', 125);
INSERT INTO `web_brand_model` VALUES (1251104, 2, 'ZTEV1000', 'ZTEV1000', 125);
INSERT INTO `web_brand_model` VALUES (1251105, 2, 'ZTEV889S', 'ZTEV889S', 125);
INSERT INTO `web_brand_model` VALUES (1251106, 2, 'ZTE BA601N', 'ZTE BA601N', 125);
INSERT INTO `web_brand_model` VALUES (1251107, 2, 'ZTE Q503U', 'ZTE Q503U', 125);
INSERT INTO `web_brand_model` VALUES (1251108, 2, 'ZTE Q509T', 'ZTE Q509T', 125);
INSERT INTO `web_brand_model` VALUES (1251109, 2, 'ZTEN880F', 'ZTEN880F', 125);
INSERT INTO `web_brand_model` VALUES (1251110, 2, 'ZTEN881E', 'ZTEN881E', 125);
INSERT INTO `web_brand_model` VALUES (1251111, 2, 'ZTEQ2S-T', 'ZTEQ2S-T', 125);
INSERT INTO `web_brand_model` VALUES (1251112, 2, 'ZTEQ5-C', 'ZTEQ5-C', 125);
INSERT INTO `web_brand_model` VALUES (1251113, 2, 'ZTEQ802D', 'ZTEQ802D', 125);
INSERT INTO `web_brand_model` VALUES (1251114, 2, 'ZTEU818', 'ZTEU818', 125);
INSERT INTO `web_brand_model` VALUES (1251115, 2, 'ZTEU879', 'ZTEU879', 125);
INSERT INTO `web_brand_model` VALUES (1251116, 2, 'ZTEU880F1', 'ZTEU880F1', 125);
INSERT INTO `web_brand_model` VALUES (1251117, 2, 'ZTEBV0850', 'ZTEBV0850', 125);
INSERT INTO `web_brand_model` VALUES (1251118, 2, 'ZTEN5S', 'ZTEN5S', 125);
INSERT INTO `web_brand_model` VALUES (1251119, 2, 'ZTEN799D', 'ZTEN799D', 125);
INSERT INTO `web_brand_model` VALUES (1251120, 2, 'ZTEQ501T', 'ZTEQ501T', 125);
INSERT INTO `web_brand_model` VALUES (1251121, 2, 'ZTEQ705U', 'ZTEQ705U', 125);
INSERT INTO `web_brand_model` VALUES (1251122, 2, 'ZTES2005', 'ZTES2005', 125);
INSERT INTO `web_brand_model` VALUES (1251123, 2, 'ZTEU5S', 'ZTEU5S', 125);
INSERT INTO `web_brand_model` VALUES (1251124, 2, 'ZTEU880E', 'ZTEU880E', 125);
INSERT INTO `web_brand_model` VALUES (1251125, 2, 'ZTEV955', 'ZTEV955', 125);
INSERT INTO `web_brand_model` VALUES (1251126, 2, 'ZTE G718C', 'ZTE G718C', 125);
INSERT INTO `web_brand_model` VALUES (1251127, 2, 'ZTEBLADEA520', 'ZTEBLADEA520', 125);
INSERT INTO `web_brand_model` VALUES (1251128, 2, 'ZTEBLADEV0800', 'ZTEBLADEV0800', 125);
INSERT INTO `web_brand_model` VALUES (1251129, 2, 'ZTEN5', 'ZTEN5', 125);
INSERT INTO `web_brand_model` VALUES (1251130, 2, 'ZTEP', 'ZTEP', 125);
INSERT INTO `web_brand_model` VALUES (1251131, 2, 'ZTEU5', 'ZTEU5', 125);
INSERT INTO `web_brand_model` VALUES (1251132, 2, 'ZTEU819', 'ZTEU819', 125);
INSERT INTO `web_brand_model` VALUES (1251133, 2, 'ZTEV889D', 'ZTEV889D', 125);
INSERT INTO `web_brand_model` VALUES (1251134, 2, 'ZTEV988', 'ZTEV988', 125);
INSERT INTO `web_brand_model` VALUES (1251135, 2, 'ZTE N919', 'ZTE N919', 125);
INSERT INTO `web_brand_model` VALUES (1251136, 2, 'ZTE Q501U', 'ZTE Q501U', 125);
INSERT INTO `web_brand_model` VALUES (1251137, 2, 'ZTEA2019GPRO', 'ZTEA2019GPRO', 125);
INSERT INTO `web_brand_model` VALUES (1251138, 2, 'ZTEBA620', 'ZTEBA620', 125);
INSERT INTO `web_brand_model` VALUES (1251139, 2, 'ZTEBLADEL5', 'ZTEBLADEL5', 125);
INSERT INTO `web_brand_model` VALUES (1251140, 2, 'ZTEBLADEV0720', 'ZTEBLADEV0720', 125);
INSERT INTO `web_brand_model` VALUES (1251141, 2, 'ZTEBLADEV770', 'ZTEBLADEV770', 125);
INSERT INTO `web_brand_model` VALUES (1251142, 2, 'ZTEGRANDS', 'ZTEGRANDS', 125);
INSERT INTO `web_brand_model` VALUES (1251143, 2, 'ZTEN798 ', 'ZTEN798 ', 125);
INSERT INTO `web_brand_model` VALUES (1251144, 2, 'ZTEN881F', 'ZTEN881F', 125);
INSERT INTO `web_brand_model` VALUES (1251145, 2, 'ZTEN980', 'ZTEN980', 125);
INSERT INTO `web_brand_model` VALUES (1251146, 2, 'ZTEQ508U', 'ZTEQ508U', 125);
INSERT INTO `web_brand_model` VALUES (1251147, 2, 'ZTET815', 'ZTET815', 125);
INSERT INTO `web_brand_model` VALUES (1251148, 2, 'ZTEU807N', 'ZTEU807N', 125);
INSERT INTO `web_brand_model` VALUES (1251149, 2, 'ZTEU950', 'ZTEU950', 125);
INSERT INTO `web_brand_model` VALUES (1251150, 2, 'ZTEU960E', 'ZTEU960E', 125);
INSERT INTO `web_brand_model` VALUES (1251151, 2, 'ZTEU9815', 'ZTEU9815', 125);
INSERT INTO `web_brand_model` VALUES (1251152, 2, 'ZTEV889F', 'ZTEV889F', 125);
INSERT INTO `web_brand_model` VALUES (1251153, 2, 'ZTEV890', 'ZTEV890', 125);
INSERT INTO `web_brand_model` VALUES (1251154, 2, 'ZTEV970', 'ZTEV970', 125);
INSERT INTO `web_brand_model` VALUES (1251155, 2, 'ZTEV975', 'ZTEV975', 125);
INSERT INTO `web_brand_model` VALUES (1251156, 2, 'ZTE A0616', 'ZTE A0616', 125);
INSERT INTO `web_brand_model` VALUES (1251157, 2, 'ZTE A2017', 'ZTE A2017', 125);
INSERT INTO `web_brand_model` VALUES (1251158, 2, 'ZTE A2019 PRO', 'ZTE A2019 PRO', 125);
INSERT INTO `web_brand_model` VALUES (1251159, 2, 'ZTE Q302C', 'ZTE Q302C', 125);
INSERT INTO `web_brand_model` VALUES (1251160, 2, 'ZTE U807', 'ZTE U807', 125);
INSERT INTO `web_brand_model` VALUES (1251161, 2, 'ZTE V967S', 'ZTE V967S', 125);
INSERT INTO `web_brand_model` VALUES (1251162, 2, 'ZTE_ZTEBA610T', 'ZTE_ZTEBA610T', 125);
INSERT INTO `web_brand_model` VALUES (1251163, 2, 'ZTEB2017G', 'ZTEB2017G', 125);
INSERT INTO `web_brand_model` VALUES (1251164, 2, 'ZTEBLADEA610', 'ZTEBLADEA610', 125);
INSERT INTO `web_brand_model` VALUES (1251165, 2, 'ZTEBLADEA910', 'ZTEBLADEA910', 125);
INSERT INTO `web_brand_model` VALUES (1251166, 2, 'ZTEBLADEHN', 'ZTEBLADEHN', 125);
INSERT INTO `web_brand_model` VALUES (1251167, 2, 'ZTEBLADEV0710', 'ZTEBLADEV0710', 125);
INSERT INTO `web_brand_model` VALUES (1251168, 2, 'ZTE-CN760', 'ZTE-CN760', 125);
INSERT INTO `web_brand_model` VALUES (1251169, 2, 'ZTEG601U', 'ZTEG601U', 125);
INSERT INTO `web_brand_model` VALUES (1251170, 2, 'ZTEGRANDSII', 'ZTEGRANDSII', 125);
INSERT INTO `web_brand_model` VALUES (1251171, 2, 'ZTEIF1', 'ZTEIF1', 125);
INSERT INTO `web_brand_model` VALUES (1251172, 2, 'ZTEKISIIMAX', 'ZTEKISIIMAX', 125);
INSERT INTO `web_brand_model` VALUES (1251173, 2, 'ZTEN5L', 'ZTEN5L', 125);
INSERT INTO `web_brand_model` VALUES (1251174, 2, 'ZTEN880G', 'ZTEN880G', 125);
INSERT INTO `web_brand_model` VALUES (1251175, 2, 'ZTEN900', 'ZTEN900', 125);
INSERT INTO `web_brand_model` VALUES (1251176, 2, 'ZTEN919D', 'ZTEN919D', 125);
INSERT INTO `web_brand_model` VALUES (1251177, 2, 'ZTEN970', 'ZTEN970', 125);
INSERT INTO `web_brand_model` VALUES (1251178, 2, 'ZTEN983', 'ZTEN983', 125);
INSERT INTO `web_brand_model` VALUES (1251179, 2, 'ZTENX503A', 'ZTENX503A', 125);
INSERT INTO `web_brand_model` VALUES (1251180, 2, 'ZTEQ810T', 'ZTEQ810T', 125);
INSERT INTO `web_brand_model` VALUES (1251181, 2, 'ZTETECH', 'ZTETECH', 125);
INSERT INTO `web_brand_model` VALUES (1251182, 2, 'ZTEU889', 'ZTEU889', 125);
INSERT INTO `web_brand_model` VALUES (1251183, 2, 'ZTEU930', 'ZTEU930', 125);
INSERT INTO `web_brand_model` VALUES (1251184, 2, 'ZTEU930HD', 'ZTEU930HD', 125);
INSERT INTO `web_brand_model` VALUES (1251185, 2, 'ZTEU960S3', 'ZTEU960S3', 125);
INSERT INTO `web_brand_model` VALUES (1251186, 2, 'ZTEU968', 'ZTEU968', 125);
INSERT INTO `web_brand_model` VALUES (1251187, 2, 'ZTEV889M', 'ZTEV889M', 125);
INSERT INTO `web_brand_model` VALUES (1251188, 2, 'ZTEV987', 'ZTEV987', 125);
INSERT INTO `web_brand_model` VALUES (1261000, 2, 'LG_4G', 'LG_4G', 126);
INSERT INTO `web_brand_model` VALUES (1261001, 2, 'LG-US998', 'LG-US998', 126);
INSERT INTO `web_brand_model` VALUES (1261002, 2, 'LGM-G600L', 'LGM-G600L', 126);
INSERT INTO `web_brand_model` VALUES (1261003, 2, 'LG-H811', 'LG-H811', 126);
INSERT INTO `web_brand_model` VALUES (1261004, 2, 'LG_8S', 'LG_8S', 126);
INSERT INTO `web_brand_model` VALUES (1261005, 2, 'LG-D858', 'LG-D858', 126);
INSERT INTO `web_brand_model` VALUES (1261006, 2, 'LG-H990', 'LG-H990', 126);
INSERT INTO `web_brand_model` VALUES (1261007, 2, 'LG-H868', 'LG-H868', 126);
INSERT INTO `web_brand_model` VALUES (1261008, 2, 'LG-D838', 'LG-D838', 126);
INSERT INTO `web_brand_model` VALUES (1261009, 2, 'LG-H961N', 'LG-H961N', 126);
INSERT INTO `web_brand_model` VALUES (1261010, 2, 'LG-F700L', 'LG-F700L', 126);
INSERT INTO `web_brand_model` VALUES (1261011, 2, 'LG-H930', 'LG-H930', 126);
INSERT INTO `web_brand_model` VALUES (1261012, 2, 'LG-H860', 'LG-H860', 126);
INSERT INTO `web_brand_model` VALUES (1261013, 2, 'LG-D802', 'LG-D802', 126);
INSERT INTO `web_brand_model` VALUES (1261014, 2, 'LG-M250', 'LG-M250', 126);
INSERT INTO `web_brand_model` VALUES (1261015, 2, 'LG-H870DS', 'LG-H870DS', 126);
INSERT INTO `web_brand_model` VALUES (1261016, 2, 'LG-D958', 'LG-D958', 126);
INSERT INTO `web_brand_model` VALUES (1261017, 2, 'LG-D857', 'LG-D857', 126);
INSERT INTO `web_brand_model` VALUES (1261018, 2, 'LG-M700', 'LG-M700', 126);
INSERT INTO `web_brand_model` VALUES (1261019, 2, 'LG-D858HK', 'LG-D858HK', 126);
INSERT INTO `web_brand_model` VALUES (1261020, 2, 'LG-H818', 'LG-H818', 126);
INSERT INTO `web_brand_model` VALUES (1261021, 2, 'LG-D859', 'LG-D859', 126);
INSERT INTO `web_brand_model` VALUES (1261022, 2, 'LG-F800L', 'LG-F800L', 126);
INSERT INTO `web_brand_model` VALUES (1261023, 2, 'LGUS992', 'LGUS992', 126);
INSERT INTO `web_brand_model` VALUES (1261024, 2, 'LG-H830', 'LG-H830', 126);
INSERT INTO `web_brand_model` VALUES (1261025, 2, 'LGM-V300S', 'LGM-V300S', 126);
INSERT INTO `web_brand_model` VALUES (1261026, 2, 'LG-F700K', 'LG-F700K', 126);
INSERT INTO `web_brand_model` VALUES (1261027, 2, 'LGT32', 'LGT32', 126);
INSERT INTO `web_brand_model` VALUES (1261028, 2, 'LGLS990', 'LGLS990', 126);
INSERT INTO `web_brand_model` VALUES (1261029, 2, 'LGM-G600S', 'LGM-G600S', 126);
INSERT INTO `web_brand_model` VALUES (1261030, 2, 'LG-H848', 'LG-H848', 126);
INSERT INTO `web_brand_model` VALUES (1261031, 2, 'LG-D800', 'LG-D800', 126);
INSERT INTO `web_brand_model` VALUES (1261032, 2, 'LGM-X320K', 'LGM-X320K', 126);
INSERT INTO `web_brand_model` VALUES (1261033, 2, 'LG-H873', 'LG-H873', 126);
INSERT INTO `web_brand_model` VALUES (1261034, 2, 'LG-F800S', 'LG-F800S', 126);
INSERT INTO `web_brand_model` VALUES (1261035, 2, 'LGM-V300K', 'LGM-V300K', 126);
INSERT INTO `web_brand_model` VALUES (1261036, 2, 'LG-H968', 'LG-H968', 126);
INSERT INTO `web_brand_model` VALUES (1261037, 2, 'LG-K535', 'LG-K535', 126);
INSERT INTO `web_brand_model` VALUES (1261038, 2, 'LGM-G600K', 'LGM-G600K', 126);
INSERT INTO `web_brand_model` VALUES (1261039, 2, 'LG-F200K', 'LG-F200K', 126);
INSERT INTO `web_brand_model` VALUES (1261040, 2, 'LG-F460L', 'LG-F460L', 126);
INSERT INTO `web_brand_model` VALUES (1261041, 2, 'LG-F700S', 'LG-F700S', 126);
INSERT INTO `web_brand_model` VALUES (1261042, 2, 'LG_A8', 'LG_A8', 126);
INSERT INTO `web_brand_model` VALUES (1261043, 2, 'LG-D722', 'LG-D722', 126);
INSERT INTO `web_brand_model` VALUES (1261044, 2, 'LG-F320K', 'LG-F320K', 126);
INSERT INTO `web_brand_model` VALUES (1261045, 2, 'LG-F350L', 'LG-F350L', 126);
INSERT INTO `web_brand_model` VALUES (1261046, 2, 'LG-F400L', 'LG-F400L', 126);
INSERT INTO `web_brand_model` VALUES (1261047, 2, 'LG-F500L', 'LG-F500L', 126);
INSERT INTO `web_brand_model` VALUES (1261048, 2, 'LG-F670L', 'LG-F670L', 126);
INSERT INTO `web_brand_model` VALUES (1261049, 2, 'LG-F770S', 'LG-F770S', 126);
INSERT INTO `web_brand_model` VALUES (1261050, 2, 'LG-H540', 'LG-H540', 126);
INSERT INTO `web_brand_model` VALUES (1261051, 2, 'LGM-K120L', 'LGM-K120L', 126);
INSERT INTO `web_brand_model` VALUES (1261052, 2, 'LGM-X600L', 'LGM-X600L', 126);
INSERT INTO `web_brand_model` VALUES (1261053, 2, 'LG-D693TR', 'LG-D693TR', 126);
INSERT INTO `web_brand_model` VALUES (1261054, 2, 'LG-F320S', 'LG-F320S', 126);
INSERT INTO `web_brand_model` VALUES (1261055, 2, 'LG-K350', 'LG-K350', 126);
INSERT INTO `web_brand_model` VALUES (1261056, 2, 'LG-K430', 'LG-K430', 126);
INSERT INTO `web_brand_model` VALUES (1261057, 2, 'LGL22', 'LGL22', 126);
INSERT INTO `web_brand_model` VALUES (1261058, 2, 'LG-P705', 'LG-P705', 126);
INSERT INTO `web_brand_model` VALUES (1261059, 2, 'LGT31', 'LGT31', 126);
INSERT INTO `web_brand_model` VALUES (1261060, 2, 'LG-V521', 'LG-V521', 126);
INSERT INTO `web_brand_model` VALUES (1261061, 2, 'LG-D690', 'LG-D690', 126);
INSERT INTO `web_brand_model` VALUES (1261062, 2, 'LG-D950', 'LG-D950', 126);
INSERT INTO `web_brand_model` VALUES (1261063, 2, 'LG-H901', 'LG-H901', 126);
INSERT INTO `web_brand_model` VALUES (1261064, 2, 'LGLS992', 'LGLS992', 126);
INSERT INTO `web_brand_model` VALUES (1261065, 2, 'LG-D693N', 'LG-D693N', 126);
INSERT INTO `web_brand_model` VALUES (1261066, 2, 'LG-D855', 'LG-D855', 126);
INSERT INTO `web_brand_model` VALUES (1261067, 2, 'LG-F240S', 'LG-F240S', 126);
INSERT INTO `web_brand_model` VALUES (1261068, 2, 'LG-H932', 'LG-H932', 126);
INSERT INTO `web_brand_model` VALUES (1261069, 2, 'LGLK430', 'LGLK430', 126);
INSERT INTO `web_brand_model` VALUES (1261070, 2, 'LG-P530L', 'LG-P530L', 126);
INSERT INTO `web_brand_model` VALUES (1261071, 2, 'LG-V520', 'LG-V520', 126);
INSERT INTO `web_brand_model` VALUES (1261072, 2, 'LG-AS993', 'LG-AS993', 126);
INSERT INTO `web_brand_model` VALUES (1261073, 2, 'LG-AS998', 'LG-AS998', 126);
INSERT INTO `web_brand_model` VALUES (1261074, 2, 'LG-F160', 'LG-F160', 126);
INSERT INTO `web_brand_model` VALUES (1261075, 2, 'LG-F160K', 'LG-F160K', 126);
INSERT INTO `web_brand_model` VALUES (1261076, 2, 'LG-F350S', 'LG-F350S', 126);
INSERT INTO `web_brand_model` VALUES (1261077, 2, 'LG-F400K', 'LG-F400K', 126);
INSERT INTO `web_brand_model` VALUES (1261078, 2, 'LG-F510S', 'LG-F510S', 126);
INSERT INTO `web_brand_model` VALUES (1261079, 2, 'LG-F600K', 'LG-F600K', 126);
INSERT INTO `web_brand_model` VALUES (1261080, 2, 'LG-H831', 'LG-H831', 126);
INSERT INTO `web_brand_model` VALUES (1261081, 2, 'LG-H850', 'LG-H850', 126);
INSERT INTO `web_brand_model` VALUES (1261082, 2, 'LG-H990DS', 'LG-H990DS', 126);
INSERT INTO `web_brand_model` VALUES (1261083, 2, 'LGTD-X8L', 'LGTD-X8L', 126);
INSERT INTO `web_brand_model` VALUES (1261084, 2, 'LGUS997', 'LGUS997', 126);
INSERT INTO `web_brand_model` VALUES (1261085, 2, 'LG-V930', 'LG-V930', 126);
INSERT INTO `web_brand_model` VALUES (1261086, 2, 'LG-F300L', 'LG-F300L', 126);
INSERT INTO `web_brand_model` VALUES (1261087, 2, 'LG-F350K', 'LG-F350K', 126);
INSERT INTO `web_brand_model` VALUES (1261088, 2, 'LG-F560K', 'LG-F560K', 126);
INSERT INTO `web_brand_model` VALUES (1261089, 2, 'LG-F570S', 'LG-F570S', 126);
INSERT INTO `web_brand_model` VALUES (1261090, 2, 'LG-F600S', 'LG-F600S', 126);
INSERT INTO `web_brand_model` VALUES (1261091, 2, 'LG-H631', 'LG-H631', 126);
INSERT INTO `web_brand_model` VALUES (1261092, 2, 'LG-H778', 'LG-H778', 126);
INSERT INTO `web_brand_model` VALUES (1261093, 2, 'LG-H788N', 'LG-H788N', 126);
INSERT INTO `web_brand_model` VALUES (1261094, 2, 'LG-H812', 'LG-H812', 126);
INSERT INTO `web_brand_model` VALUES (1261095, 2, 'LG-H815', 'LG-H815', 126);
INSERT INTO `web_brand_model` VALUES (1261096, 2, 'LG-H820', 'LG-H820', 126);
INSERT INTO `web_brand_model` VALUES (1261097, 2, 'LGLS665', 'LGLS665', 126);
INSERT INTO `web_brand_model` VALUES (1261098, 2, 'LGLS676', 'LGLS676', 126);
INSERT INTO `web_brand_model` VALUES (1261099, 2, 'LG-LS980', 'LG-LS980', 126);
INSERT INTO `web_brand_model` VALUES (1261100, 2, 'LG-LS997', 'LG-LS997', 126);
INSERT INTO `web_brand_model` VALUES (1261101, 2, 'LGMP260', 'LGMP260', 126);
INSERT INTO `web_brand_model` VALUES (1261102, 2, 'LGV32', 'LGV32', 126);
INSERT INTO `web_brand_model` VALUES (1261103, 2, 'LGC660', 'LGC660', 126);
INSERT INTO `web_brand_model` VALUES (1261104, 2, 'LG-F200S', 'LG-F200S', 126);
INSERT INTO `web_brand_model` VALUES (1261105, 2, 'LG-F240L', 'LG-F240L', 126);
INSERT INTO `web_brand_model` VALUES (1261106, 2, 'LG-F340S', 'LG-F340S', 126);
INSERT INTO `web_brand_model` VALUES (1261107, 2, 'LG-F620K', 'LG-F620K', 126);
INSERT INTO `web_brand_model` VALUES (1261108, 2, 'LG-F620L', 'LG-F620L', 126);
INSERT INTO `web_brand_model` VALUES (1261109, 2, 'LG-H788SG', 'LG-H788SG', 126);
INSERT INTO `web_brand_model` VALUES (1261110, 2, 'LG-K580', 'LG-K580', 126);
INSERT INTO `web_brand_model` VALUES (1261111, 2, 'LGM-X600S', 'LGM-X600S', 126);
INSERT INTO `web_brand_model` VALUES (1261112, 2, 'LGM-X800L', 'LGM-X800L', 126);
INSERT INTO `web_brand_model` VALUES (1261113, 2, 'LG-US996', 'LG-US996', 126);
INSERT INTO `web_brand_model` VALUES (1261114, 2, 'LGV34', 'LGV34', 126);
INSERT INTO `web_brand_model` VALUES (1261115, 2, 'LG-X165G', 'LG-X165G', 126);
INSERT INTO `web_brand_model` VALUES (1261116, 2, 'LG_G2', 'LG_G2', 126);
INSERT INTO `web_brand_model` VALUES (1261117, 2, 'LG_M2', 'LG_M2', 126);
INSERT INTO `web_brand_model` VALUES (1261118, 2, 'LG-D380', 'LG-D380', 126);
INSERT INTO `web_brand_model` VALUES (1261119, 2, 'LG-D410', 'LG-D410', 126);
INSERT INTO `web_brand_model` VALUES (1261120, 2, 'LG-E985T', 'LG-E985T', 126);
INSERT INTO `web_brand_model` VALUES (1261121, 2, 'LG-E988', 'LG-E988', 126);
INSERT INTO `web_brand_model` VALUES (1261122, 2, 'LG-F160L', 'LG-F160L', 126);
INSERT INTO `web_brand_model` VALUES (1261123, 2, 'LG-F180L', 'LG-F180L', 126);
INSERT INTO `web_brand_model` VALUES (1261124, 2, 'LG-F200', 'LG-F200', 126);
INSERT INTO `web_brand_model` VALUES (1261125, 2, 'LG-F260S', 'LG-F260S', 126);
INSERT INTO `web_brand_model` VALUES (1261126, 2, 'LG-F300S', 'LG-F300S', 126);
INSERT INTO `web_brand_model` VALUES (1261127, 2, 'LG-F310LR', 'LG-F310LR', 126);
INSERT INTO `web_brand_model` VALUES (1261128, 2, 'LG-F320L', 'LG-F320L', 126);
INSERT INTO `web_brand_model` VALUES (1261129, 2, 'LG-F400S', 'LG-F400S', 126);
INSERT INTO `web_brand_model` VALUES (1261130, 2, 'LG-F600L', 'LG-F600L', 126);
INSERT INTO `web_brand_model` VALUES (1261131, 2, 'LG-F750K', 'LG-F750K', 126);
INSERT INTO `web_brand_model` VALUES (1261132, 2, 'LG-F800K', 'LG-F800K', 126);
INSERT INTO `web_brand_model` VALUES (1261133, 2, 'LG-H500', 'LG-H500', 126);
INSERT INTO `web_brand_model` VALUES (1261134, 2, 'LG-H502', 'LG-H502', 126);
INSERT INTO `web_brand_model` VALUES (1261135, 2, 'LG-H522', 'LG-H522', 126);
INSERT INTO `web_brand_model` VALUES (1261136, 2, 'LG-H635A', 'LG-H635A', 126);
INSERT INTO `web_brand_model` VALUES (1261137, 2, 'LG-H735', 'LG-H735', 126);
INSERT INTO `web_brand_model` VALUES (1261138, 2, 'LG-H871S', 'LG-H871S', 126);
INSERT INTO `web_brand_model` VALUES (1261139, 2, 'LG-H933', 'LG-H933', 126);
INSERT INTO `web_brand_model` VALUES (1261140, 2, 'LG-H961AN', 'LG-H961AN', 126);
INSERT INTO `web_brand_model` VALUES (1261141, 2, 'LG-K220', 'LG-K220', 126);
INSERT INTO `web_brand_model` VALUES (1261142, 2, 'LG-K520', 'LG-K520', 126);
INSERT INTO `web_brand_model` VALUES (1261143, 2, 'LG-K530', 'LG-K530', 126);
INSERT INTO `web_brand_model` VALUES (1261144, 2, 'LGLS755', 'LGLS755', 126);
INSERT INTO `web_brand_model` VALUES (1261145, 2, 'LGLS775', 'LGLS775', 126);
INSERT INTO `web_brand_model` VALUES (1261146, 2, 'LG-LS995', 'LG-LS995', 126);
INSERT INTO `web_brand_model` VALUES (1261147, 2, 'LG-LS998', 'LG-LS998', 126);
INSERT INTO `web_brand_model` VALUES (1261148, 2, 'LGLU6200', 'LGLU6200', 126);
INSERT INTO `web_brand_model` VALUES (1261149, 2, 'LG-M703', 'LG-M703', 126);
INSERT INTO `web_brand_model` VALUES (1261150, 2, 'LGM-X320L', 'LGM-X320L', 126);
INSERT INTO `web_brand_model` VALUES (1261151, 2, 'LG-P705G', 'LG-P705G', 126);
INSERT INTO `web_brand_model` VALUES (1261152, 2, 'LGV31', 'LGV31', 126);
INSERT INTO `web_brand_model` VALUES (1261153, 2, 'LG-V522', 'LG-V522', 126);
INSERT INTO `web_brand_model` VALUES (1261154, 2, 'LG-X230', 'LG-X230', 126);
INSERT INTO `web_brand_model` VALUES (1261155, 2, 'LG-X240', 'LG-X240', 126);
INSERT INTO `web_brand_model` VALUES (1261156, 2, 'LG188A', 'LG188A', 126);
INSERT INTO `web_brand_model` VALUES (1261157, 2, 'LG-D335', 'LG-D335', 126);
INSERT INTO `web_brand_model` VALUES (1261158, 2, 'LG-D486', 'LG-D486', 126);
INSERT INTO `web_brand_model` VALUES (1261159, 2, 'LG-D722J', 'LG-D722J', 126);
INSERT INTO `web_brand_model` VALUES (1261160, 2, 'LGD802', 'LGD802', 126);
INSERT INTO `web_brand_model` VALUES (1261161, 2, 'LG-D852', 'LG-D852', 126);
INSERT INTO `web_brand_model` VALUES (1261162, 2, 'LGD855', 'LGD855', 126);
INSERT INTO `web_brand_model` VALUES (1261163, 2, 'LG-D856', 'LG-D856', 126);
INSERT INTO `web_brand_model` VALUES (1261164, 2, 'LGE986', 'LGE986', 126);
INSERT INTO `web_brand_model` VALUES (1261165, 2, 'LG-F200L', 'LG-F200L', 126);
INSERT INTO `web_brand_model` VALUES (1261166, 2, 'LG-F300K', 'LG-F300K', 126);
INSERT INTO `web_brand_model` VALUES (1261167, 2, 'LG-F320', 'LG-F320', 126);
INSERT INTO `web_brand_model` VALUES (1261168, 2, 'LG-F340L', 'LG-F340L', 126);
INSERT INTO `web_brand_model` VALUES (1261169, 2, 'LG-F410S', 'LG-F410S', 126);
INSERT INTO `web_brand_model` VALUES (1261170, 2, 'LG-F460K', 'LG-F460K', 126);
INSERT INTO `web_brand_model` VALUES (1261171, 2, 'LG-F460S', 'LG-F460S', 126);
INSERT INTO `web_brand_model` VALUES (1261172, 2, 'LG-F520L', 'LG-F520L', 126);
INSERT INTO `web_brand_model` VALUES (1261173, 2, 'LG-F670S', 'LG-F670S', 126);
INSERT INTO `web_brand_model` VALUES (1261174, 2, 'LG-F740L', 'LG-F740L', 126);
INSERT INTO `web_brand_model` VALUES (1261175, 2, 'LG-H630D', 'LG-H630D', 126);
INSERT INTO `web_brand_model` VALUES (1261176, 2, 'LG-H636', 'LG-H636', 126);
INSERT INTO `web_brand_model` VALUES (1261177, 2, 'LG-H788', 'LG-H788', 126);
INSERT INTO `web_brand_model` VALUES (1261178, 2, 'LG-H819', 'LG-H819', 126);
INSERT INTO `web_brand_model` VALUES (1261179, 2, 'LG-H845', 'LG-H845', 126);
INSERT INTO `web_brand_model` VALUES (1261180, 2, 'LG-H870', 'LG-H870', 126);
INSERT INTO `web_brand_model` VALUES (1261181, 2, 'LG-H871', 'LG-H871', 126);
INSERT INTO `web_brand_model` VALUES (1261182, 2, 'LG-K120', 'LG-K120', 126);
INSERT INTO `web_brand_model` VALUES (1261183, 2, 'LG-K410', 'LG-K410', 126);
INSERT INTO `web_brand_model` VALUES (1261184, 2, 'LG-K557', 'LG-K557', 126);
INSERT INTO `web_brand_model` VALUES (1261185, 2, 'LG-K600', 'LG-K600', 126);
INSERT INTO `web_brand_model` VALUES (1261186, 2, 'LGL23', 'LGL23', 126);
INSERT INTO `web_brand_model` VALUES (1261187, 2, 'LGL24', 'LGL24', 126);
INSERT INTO `web_brand_model` VALUES (1261188, 2, 'LGL44VL', 'LGL44VL', 126);
INSERT INTO `web_brand_model` VALUES (1261189, 2, 'LG-LG870', 'LG-LG870', 126);
INSERT INTO `web_brand_model` VALUES (1261190, 2, 'LGLS740', 'LGLS740', 126);
INSERT INTO `web_brand_model` VALUES (1261191, 2, 'LGLS770', 'LGLS770', 126);
INSERT INTO `web_brand_model` VALUES (1261192, 2, 'LGLS991', 'LGLS991', 126);
INSERT INTO `web_brand_model` VALUES (1261193, 2, 'LG-LS993', 'LG-LS993', 126);
INSERT INTO `web_brand_model` VALUES (1261194, 2, 'LGLS996', 'LGLS996', 126);
INSERT INTO `web_brand_model` VALUES (1261195, 2, 'LGM', 'LGM', 126);
INSERT INTO `web_brand_model` VALUES (1261196, 2, 'LG-M150', 'LG-M150', 126);
INSERT INTO `web_brand_model` VALUES (1261197, 2, 'LG-M151', 'LG-M151', 126);
INSERT INTO `web_brand_model` VALUES (1261198, 2, 'LG-M153', 'LG-M153', 126);
INSERT INTO `web_brand_model` VALUES (1261199, 2, 'LG-M327', 'LG-M327', 126);
INSERT INTO `web_brand_model` VALUES (1261200, 2, 'LG-M400', 'LG-M400', 126);
INSERT INTO `web_brand_model` VALUES (1261201, 2, 'LG-M430', 'LG-M430', 126);
INSERT INTO `web_brand_model` VALUES (1261202, 2, 'LGMS428', 'LGMS428', 126);
INSERT INTO `web_brand_model` VALUES (1261203, 2, 'LG-P875', 'LG-P875', 126);
INSERT INTO `web_brand_model` VALUES (1261204, 2, 'LG-P880', 'LG-P880', 126);
INSERT INTO `web_brand_model` VALUES (1261205, 2, 'LGP970', 'LGP970', 126);
INSERT INTO `web_brand_model` VALUES (1261206, 2, 'LGP990', 'LGP990', 126);
INSERT INTO `web_brand_model` VALUES (1261207, 2, 'LG-P999', 'LG-P999', 126);
INSERT INTO `web_brand_model` VALUES (1261208, 2, 'LG-Q710AL', 'LG-Q710AL', 126);
INSERT INTO `web_brand_model` VALUES (1261209, 2, 'LG-SU660', 'LG-SU660', 126);
INSERT INTO `web_brand_model` VALUES (1261210, 2, 'LGT01', 'LGT01', 126);
INSERT INTO `web_brand_model` VALUES (1261211, 2, 'LGUS990', 'LGUS990', 126);
INSERT INTO `web_brand_model` VALUES (1261212, 2, 'LG-V410', 'LG-V410', 126);
INSERT INTO `web_brand_model` VALUES (1261213, 2, 'LG-V480', 'LG-V480', 126);
INSERT INTO `web_brand_model` VALUES (1261214, 2, 'LG-V530', 'LG-V530', 126);
INSERT INTO `web_brand_model` VALUES (1261215, 2, 'LG-VS450PP', 'LG-VS450PP', 126);
INSERT INTO `web_brand_model` VALUES (1271000, 2, 'XIAOLAJIAO_20170608S', 'XIAOLAJIAO_20170608S', 127);
INSERT INTO `web_brand_model` VALUES (1271001, 2, 'XIAOLAJIAO_20170829D', 'XIAOLAJIAO_20170829D', 127);
INSERT INTO `web_brand_model` VALUES (1271002, 2, 'XIAOLAJIAO_4A', 'XIAOLAJIAO_4A', 127);
INSERT INTO `web_brand_model` VALUES (1271003, 2, 'XIAOLAJIAO_20170605Q', 'XIAOLAJIAO_20170605Q', 127);
INSERT INTO `web_brand_model` VALUES (1271004, 2, '20170608S', '20170608S', 127);
INSERT INTO `web_brand_model` VALUES (1271005, 2, '20170829D', '20170829D', 127);
INSERT INTO `web_brand_model` VALUES (1271006, 2, 'XIAOLAJIAO_20170829M', 'XIAOLAJIAO_20170829M', 127);
INSERT INTO `web_brand_model` VALUES (1271007, 2, 'XIAOLAJIAO_20180208Q', 'XIAOLAJIAO_20180208Q', 127);
INSERT INTO `web_brand_model` VALUES (1271008, 2, '20170605Q', '20170605Q', 127);
INSERT INTO `web_brand_model` VALUES (1271009, 2, 'XIAOLAJIAO_20181225', 'XIAOLAJIAO_20181225', 127);
INSERT INTO `web_brand_model` VALUES (1271010, 2, 'XIAOLAJIAO_20180102Q', 'XIAOLAJIAO_20180102Q', 127);
INSERT INTO `web_brand_model` VALUES (1271011, 2, 'XIAOLAJIAO_LA-V11', 'XIAOLAJIAO_LA-V11', 127);
INSERT INTO `web_brand_model` VALUES (1271012, 2, '20180208Q', '20180208Q', 127);
INSERT INTO `web_brand_model` VALUES (1271013, 2, '20170829M', '20170829M', 127);
INSERT INTO `web_brand_model` VALUES (1271014, 2, 'XIAOLAJIAO_20180101M', 'XIAOLAJIAO_20180101M', 127);
INSERT INTO `web_brand_model` VALUES (1271015, 2, 'XIAOLAJIAO_LA-S11', 'XIAOLAJIAO_LA-S11', 127);
INSERT INTO `web_brand_model` VALUES (1271016, 2, 'XIAOLAJIAO_20180111S', 'XIAOLAJIAO_20180111S', 127);
INSERT INTO `web_brand_model` VALUES (1271017, 2, '20181225', '20181225', 127);
INSERT INTO `web_brand_model` VALUES (1271018, 2, '20180102Q', '20180102Q', 127);
INSERT INTO `web_brand_model` VALUES (1271019, 2, 'LA-V11', 'LA-V11', 127);
INSERT INTO `web_brand_model` VALUES (1271020, 2, 'XIAOLAJIAO_20161220', 'XIAOLAJIAO_20161220', 127);
INSERT INTO `web_brand_model` VALUES (1271021, 2, 'XIAOLAJIAO_20180322D', 'XIAOLAJIAO_20180322D', 127);
INSERT INTO `web_brand_model` VALUES (1271022, 2, 'LA-S11', 'LA-S11', 127);
INSERT INTO `web_brand_model` VALUES (1271023, 2, 'XIAOLAJIAO_20170711', 'XIAOLAJIAO_20170711', 127);
INSERT INTO `web_brand_model` VALUES (1271024, 2, '20180111S', '20180111S', 127);
INSERT INTO `web_brand_model` VALUES (1271025, 2, 'LA-S31', 'LA-S31', 127);
INSERT INTO `web_brand_model` VALUES (1271026, 2, 'LA-S35', 'LA-S35', 127);
INSERT INTO `web_brand_model` VALUES (1271027, 2, 'XIAOLAJIAO_20160926Q', 'XIAOLAJIAO_20160926Q', 127);
INSERT INTO `web_brand_model` VALUES (1271028, 2, 'LA', 'LA', 127);
INSERT INTO `web_brand_model` VALUES (1271029, 2, 'XIAOLAJIAO_4X', 'XIAOLAJIAO_4X', 127);
INSERT INTO `web_brand_model` VALUES (1271030, 2, 'XIAOLAJIAO', 'XIAOLAJIAO', 127);
INSERT INTO `web_brand_model` VALUES (1271031, 2, 'XIAOLAJIAOS3', 'XIAOLAJIAOS3', 127);
INSERT INTO `web_brand_model` VALUES (1271032, 2, 'XIAOLAJIAOS2', 'XIAOLAJIAOS2', 127);
INSERT INTO `web_brand_model` VALUES (1271033, 2, 'XIAOLAJIAO_20170520Q', 'XIAOLAJIAO_20170520Q', 127);
INSERT INTO `web_brand_model` VALUES (1271034, 2, 'XIAOLAJIAO_HLJS6', 'XIAOLAJIAO_HLJS6', 127);
INSERT INTO `web_brand_model` VALUES (1281000, 2, 'K-TOUCH_K-TOUCHX11', 'K-TOUCH_K-TOUCHX11', 128);
INSERT INTO `web_brand_model` VALUES (1281001, 2, 'K-TOUCH X11', 'K-TOUCH X11', 128);
INSERT INTO `web_brand_model` VALUES (1281002, 2, '4G _K-TOUCH8818', '4G _K-TOUCH8818', 128);
INSERT INTO `web_brand_model` VALUES (1281003, 2, '4G_K-TOUCHX11', '4G_K-TOUCHX11', 128);
INSERT INTO `web_brand_model` VALUES (1281004, 2, 'K-TOUCH 8818', 'K-TOUCH 8818', 128);
INSERT INTO `web_brand_model` VALUES (1281005, 2, '2A', '2A', 128);
INSERT INTO `web_brand_model` VALUES (1281006, 2, 'K-TOUCH_K-TOUCHX15', 'K-TOUCH_K-TOUCHX15', 128);
INSERT INTO `web_brand_model` VALUES (1281007, 2, 'K-TOUCH X15', 'K-TOUCH X15', 128);
INSERT INTO `web_brand_model` VALUES (1281008, 2, 'V5', 'V5', 128);
INSERT INTO `web_brand_model` VALUES (1281009, 2, 'K-TOUCH2A', 'K-TOUCH2A', 128);
INSERT INTO `web_brand_model` VALUES (1281010, 2, 'K-TOUCHH2', 'K-TOUCHH2', 128);
INSERT INTO `web_brand_model` VALUES (1281011, 2, 'TOUCH', 'TOUCH', 128);
INSERT INTO `web_brand_model` VALUES (1281012, 2, 'K-TOUCHX11', 'K-TOUCHX11', 128);
INSERT INTO `web_brand_model` VALUES (1281013, 2, 'K-TOUCHX21', 'K-TOUCHX21', 128);
INSERT INTO `web_brand_model` VALUES (1281014, 2, 'K-TOUCHK5', 'K-TOUCHK5', 128);
INSERT INTO `web_brand_model` VALUES (1281015, 2, 'K-TOUCH8818', 'K-TOUCH8818', 128);
INSERT INTO `web_brand_model` VALUES (1281016, 2, 'K-TOUCHTOUCH3', 'K-TOUCHTOUCH3', 128);
INSERT INTO `web_brand_model` VALUES (1281017, 2, 'K-TOUCHX1', 'K-TOUCHX1', 128);
INSERT INTO `web_brand_model` VALUES (1281018, 2, 'K-TOUCHX6', 'K-TOUCHX6', 128);
INSERT INTO `web_brand_model` VALUES (1281019, 2, 'K-TOUCHX7', 'K-TOUCHX7', 128);
INSERT INTO `web_brand_model` VALUES (1281020, 2, 'K-TOUCHL920', 'K-TOUCHL920', 128);
INSERT INTO `web_brand_model` VALUES (1281021, 2, 'K-TOUCHM1S', 'K-TOUCHM1S', 128);
INSERT INTO `web_brand_model` VALUES (1281022, 2, 'K-TOUCHSERIES', 'K-TOUCHSERIES', 128);
INSERT INTO `web_brand_model` VALUES (1281023, 2, 'K-TOUCHX9', 'K-TOUCHX9', 128);
INSERT INTO `web_brand_model` VALUES (1281024, 2, 'K-TOUCHTOUCH2C', 'K-TOUCHTOUCH2C', 128);
INSERT INTO `web_brand_model` VALUES (1281025, 2, 'K-TOUCHK6', 'K-TOUCHK6', 128);
INSERT INTO `web_brand_model` VALUES (1281026, 2, 'K-TOUCH TOU CH 2', 'K-TOUCH TOU CH 2', 128);
INSERT INTO `web_brand_model` VALUES (1281027, 2, 'SIGNATURETOUCH', 'SIGNATURETOUCH', 128);
INSERT INTO `web_brand_model` VALUES (1281028, 2, 'K-TOUCH8848', 'K-TOUCH8848', 128);
INSERT INTO `web_brand_model` VALUES (1281029, 2, 'K-TOUCHK1', 'K-TOUCHK1', 128);
INSERT INTO `web_brand_model` VALUES (1281030, 2, 'K-TOUCHK6_K-TOUCHK6', 'K-TOUCHK6_K-TOUCHK6', 128);
INSERT INTO `web_brand_model` VALUES (1281031, 2, 'K-TOUCHE8', 'K-TOUCHE8', 128);
INSERT INTO `web_brand_model` VALUES (1281032, 2, 'K-TOUCHTOUCH2', 'K-TOUCHTOUCH2', 128);
INSERT INTO `web_brand_model` VALUES (1281033, 2, 'K-TOUCHX15', 'K-TOUCHX15', 128);
INSERT INTO `web_brand_model` VALUES (1281034, 2, 'K-TOUCHM3SPLUS', 'K-TOUCHM3SPLUS', 128);
INSERT INTO `web_brand_model` VALUES (1281035, 2, 'TOUCHL', 'TOUCHL', 128);
INSERT INTO `web_brand_model` VALUES (1281036, 2, 'K-TOUCHT619', 'K-TOUCHT619', 128);
INSERT INTO `web_brand_model` VALUES (1281037, 2, 'K-TOUCHC5', 'K-TOUCHC5', 128);
INSERT INTO `web_brand_model` VALUES (1281038, 2, 'K-TOUCHL930I', 'K-TOUCHL930I', 128);
INSERT INTO `web_brand_model` VALUES (1281039, 2, 'K-TOUCHT90', 'K-TOUCHT90', 128);
INSERT INTO `web_brand_model` VALUES (1281040, 2, 'K-TOUCHW88', 'K-TOUCHW88', 128);
INSERT INTO `web_brand_model` VALUES (1281041, 2, 'ONETOUCH4015A', 'ONETOUCH4015A', 128);
INSERT INTO `web_brand_model` VALUES (1281042, 2, 'TOUCH01A', 'TOUCH01A', 128);
INSERT INTO `web_brand_model` VALUES (1281043, 2, 'K-TOUCH TOU CH3', 'K-TOUCH TOU CH3', 128);
INSERT INTO `web_brand_model` VALUES (1281044, 2, 'K-TOUCHKIS7', 'K-TOUCHKIS7', 128);
INSERT INTO `web_brand_model` VALUES (1281045, 2, 'K-TOUCHL810', 'K-TOUCHL810', 128);
INSERT INTO `web_brand_model` VALUES (1281046, 2, 'K-TOUCHW95', 'K-TOUCHW95', 128);
INSERT INTO `web_brand_model` VALUES (1281047, 2, 'ALCATELONETOUCHP320X', 'ALCATELONETOUCHP320X', 128);
INSERT INTO `web_brand_model` VALUES (1281048, 2, 'K-TOUCH S5', 'K-TOUCH S5', 128);
INSERT INTO `web_brand_model` VALUES (1281049, 2, 'K-TOUCHH7', 'K-TOUCHH7', 128);
INSERT INTO `web_brand_model` VALUES (1281050, 2, 'K-TOUCHTOUCH3ES', 'K-TOUCHTOUCH3ES', 128);
INSERT INTO `web_brand_model` VALUES (1281051, 2, 'K-TOUCHTOUCH3W', 'K-TOUCHTOUCH3W', 128);
INSERT INTO `web_brand_model` VALUES (1281052, 2, 'K-TOUCHU83T', 'K-TOUCHU83T', 128);
INSERT INTO `web_brand_model` VALUES (1281053, 2, 'K-TOUCHW70', 'K-TOUCHW70', 128);
INSERT INTO `web_brand_model` VALUES (1281054, 2, 'K-TOUCHX27', 'K-TOUCHX27', 128);
INSERT INTO `web_brand_model` VALUES (1281055, 2, 'ALCATELONETOUCH5037X', 'ALCATELONETOUCH5037X', 128);
INSERT INTO `web_brand_model` VALUES (1281056, 2, 'ALCATELONETOUCH7040A', 'ALCATELONETOUCH7040A', 128);
INSERT INTO `web_brand_model` VALUES (1281057, 2, 'ALCATELONETOUCH7042A', 'ALCATELONETOUCH7042A', 128);
INSERT INTO `web_brand_model` VALUES (1281058, 2, 'ALCATELONETOUCH7047D', 'ALCATELONETOUCH7047D', 128);
INSERT INTO `web_brand_model` VALUES (1281059, 2, 'ALCATELONETOUCHFIERCE', 'ALCATELONETOUCHFIERCE', 128);
INSERT INTO `web_brand_model` VALUES (1281060, 2, 'K-TOUCHC666T', 'K-TOUCHC666T', 128);
INSERT INTO `web_brand_model` VALUES (1281061, 2, 'K-TOUCHE6', 'K-TOUCHE6', 128);
INSERT INTO `web_brand_model` VALUES (1281062, 2, 'K-TOUCHE619', 'K-TOUCHE619', 128);
INSERT INTO `web_brand_model` VALUES (1281063, 2, 'K-TOUCHE806', 'K-TOUCHE806', 128);
INSERT INTO `web_brand_model` VALUES (1281064, 2, 'K-TOUCHK3', 'K-TOUCHK3', 128);
INSERT INTO `web_brand_model` VALUES (1281065, 2, 'K-TOUCHKIS3W', 'K-TOUCHKIS3W', 128);
INSERT INTO `web_brand_model` VALUES (1281066, 2, 'K-TOUCHKIS4', 'K-TOUCHKIS4', 128);
INSERT INTO `web_brand_model` VALUES (1281067, 2, 'K-TOUCHM1', 'K-TOUCHM1', 128);
INSERT INTO `web_brand_model` VALUES (1281068, 2, 'K-TOUCHM6', 'K-TOUCHM6', 128);
INSERT INTO `web_brand_model` VALUES (1281069, 2, 'K-TOUCHS5', 'K-TOUCHS5', 128);
INSERT INTO `web_brand_model` VALUES (1281070, 2, 'K-TOUCHT6', 'K-TOUCHT6', 128);
INSERT INTO `web_brand_model` VALUES (1281071, 2, 'K-TOUCHT780', 'K-TOUCHT780', 128);
INSERT INTO `web_brand_model` VALUES (1281072, 2, 'K-TOUCHT91', 'K-TOUCHT91', 128);
INSERT INTO `web_brand_model` VALUES (1281073, 2, 'K-TOUCHT93', 'K-TOUCHT93', 128);
INSERT INTO `web_brand_model` VALUES (1281074, 2, 'K-TOUCHTOUCH5', 'K-TOUCHTOUCH5', 128);
INSERT INTO `web_brand_model` VALUES (1281075, 2, 'K-TOUCHW619', 'K-TOUCHW619', 128);
INSERT INTO `web_brand_model` VALUES (1281076, 2, 'K-TOUCHW700 ', 'K-TOUCHW700 ', 128);
INSERT INTO `web_brand_model` VALUES (1061004, 2, 'HTC Flyer', 'HTC Flyer', 106);
INSERT INTO `web_brand_model` VALUES (1061005, 2, 'PG41200', 'PG41200', 106);
INSERT INTO `web_brand_model` VALUES (1061006, 2, 'HTC_P515E', 'HTC_P515E', 106);
INSERT INTO `web_brand_model` VALUES (1061007, 2, 'HTC_X515E', 'HTC_X515E', 106);
INSERT INTO `web_brand_model` VALUES (1061008, 2, 'HTC Incredible E S715e', 'HTC Incredible E S715e', 106);
INSERT INTO `web_brand_model` VALUES (1061009, 2, 'HTC One X9 dual sim', 'HTC One X9 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061010, 2, 'ADR6325', 'ADR6325', 106);
INSERT INTO `web_brand_model` VALUES (1061011, 2, 'HTC_0P3P5', 'HTC_0P3P5', 106);
INSERT INTO `web_brand_model` VALUES (1061012, 2, 'HTC_0P4E2', 'HTC_0P4E2', 106);
INSERT INTO `web_brand_model` VALUES (1061013, 2, 'HTC 0P9C8', 'HTC 0P9C8', 106);
INSERT INTO `web_brand_model` VALUES (1061014, 2, 'HTC Desire 816 dual sim', 'HTC Desire 816 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061015, 2, 'HTC_0PFJ50', 'HTC_0PFJ50', 106);
INSERT INTO `web_brand_model` VALUES (1061016, 2, 'HTC 0PK72', 'HTC 0PK72', 106);
INSERT INTO `web_brand_model` VALUES (1061017, 2, 'HTC One M9PLUS', 'HTC One M9PLUS', 106);
INSERT INTO `web_brand_model` VALUES (1061018, 2, 'HTC 10', 'HTC 10', 106);
INSERT INTO `web_brand_model` VALUES (1061019, 2, 'HTC 10 Lifestyle', 'HTC 10 Lifestyle', 106);
INSERT INTO `web_brand_model` VALUES (1061020, 2, 'HTC 2PS63', 'HTC 2PS63', 106);
INSERT INTO `web_brand_model` VALUES (1061021, 2, 'HTC M10u', 'HTC M10u', 106);
INSERT INTO `web_brand_model` VALUES (1061022, 2, 'HTC 10', 'HTC 10', 106);
INSERT INTO `web_brand_model` VALUES (1061023, 2, 'HTC 2PS6200', 'HTC 2PS6200', 106);
INSERT INTO `web_brand_model` VALUES (1061024, 2, 'HTC M10h', 'HTC M10h', 106);
INSERT INTO `web_brand_model` VALUES (1061025, 2, 'HTC_M10h', 'HTC_M10h', 106);
INSERT INTO `web_brand_model` VALUES (1061026, 2, 'HTV32', 'HTV32', 106);
INSERT INTO `web_brand_model` VALUES (1061027, 2, '2PS64', '2PS64', 106);
INSERT INTO `web_brand_model` VALUES (1061028, 2, 'HTC 10', 'HTC 10', 106);
INSERT INTO `web_brand_model` VALUES (1061029, 2, 'HTC6545LVW', 'HTC6545LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061030, 2, 'MSM8996 for arm64', 'MSM8996 for arm64', 106);
INSERT INTO `web_brand_model` VALUES (1061031, 2, 'HTC 10 evo', 'HTC 10 evo', 106);
INSERT INTO `web_brand_model` VALUES (1061032, 2, 'HTC_M10f', 'HTC_M10f', 106);
INSERT INTO `web_brand_model` VALUES (1061033, 2, 'HTC 10 evo', 'HTC 10 evo', 106);
INSERT INTO `web_brand_model` VALUES (1061034, 2, 'HTC Desire 500 dual sim', 'HTC Desire 500 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061035, 2, 'HTC 601e', 'HTC 601e', 106);
INSERT INTO `web_brand_model` VALUES (1061036, 2, 'HTC 606w', 'HTC 606w', 106);
INSERT INTO `web_brand_model` VALUES (1061037, 2, 'HTC Desire 600', 'HTC Desire 600', 106);
INSERT INTO `web_brand_model` VALUES (1061038, 2, 'HTC Desire 600 dual sim', 'HTC Desire 600 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061039, 2, 'HTC PO49120', 'HTC PO49120', 106);
INSERT INTO `web_brand_model` VALUES (1061040, 2, 'HTC 608t', 'HTC 608t', 106);
INSERT INTO `web_brand_model` VALUES (1061041, 2, 'HTC 609d', 'HTC 609d', 106);
INSERT INTO `web_brand_model` VALUES (1061042, 2, 'HTC 6160', 'HTC 6160', 106);
INSERT INTO `web_brand_model` VALUES (1061043, 2, 'HTC 619d', 'HTC 619d', 106);
INSERT INTO `web_brand_model` VALUES (1061044, 2, 'HTC_7060', 'HTC_7060', 106);
INSERT INTO `web_brand_model` VALUES (1061045, 2, '710C', '710C', 106);
INSERT INTO `web_brand_model` VALUES (1061046, 2, 'HTC 802d', 'HTC 802d', 106);
INSERT INTO `web_brand_model` VALUES (1061047, 2, 'HTC 803e', 'HTC 803e', 106);
INSERT INTO `web_brand_model` VALUES (1061048, 2, 'HTC 8060', 'HTC 8060', 106);
INSERT INTO `web_brand_model` VALUES (1061049, 2, 'HTC 8088', 'HTC 8088', 106);
INSERT INTO `web_brand_model` VALUES (1061050, 2, 'HTC 809d', 'HTC 809d', 106);
INSERT INTO `web_brand_model` VALUES (1061051, 2, 'HTC 8160', 'HTC 8160', 106);
INSERT INTO `web_brand_model` VALUES (1061052, 2, 'HTC 901e', 'HTC 901e', 106);
INSERT INTO `web_brand_model` VALUES (1061053, 2, 'HTC 801e', 'HTC 801e', 106);
INSERT INTO `web_brand_model` VALUES (1061054, 2, 'HTC 802w', 'HTC 802w', 106);
INSERT INTO `web_brand_model` VALUES (1061055, 2, 'HTC 9088', 'HTC 9088', 106);
INSERT INTO `web_brand_model` VALUES (1061056, 2, 'HTC 919d', 'HTC 919d', 106);
INSERT INTO `web_brand_model` VALUES (1061057, 2, 'HTC_A510c', 'HTC_A510c', 106);
INSERT INTO `web_brand_model` VALUES (1061058, 2, 'ADR6330VW', 'ADR6330VW', 106);
INSERT INTO `web_brand_model` VALUES (1061059, 2, 'ADR6425LVW', 'ADR6425LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061060, 2, 'HTC EVARE_UL', 'HTC EVARE_UL', 106);
INSERT INTO `web_brand_model` VALUES (1061061, 2, 'HTC One X+', 'HTC One X+', 106);
INSERT INTO `web_brand_model` VALUES (1061062, 2, 'HTC Amaze 4G', 'HTC Amaze 4G', 106);
INSERT INTO `web_brand_model` VALUES (1061063, 2, 'HTC Ruby', 'HTC Ruby', 106);
INSERT INTO `web_brand_model` VALUES (1061064, 2, 'HTC_Amaze_4G', 'HTC_Amaze_4G', 106);
INSERT INTO `web_brand_model` VALUES (1061065, 2, 'HTC Aria', 'HTC Aria', 106);
INSERT INTO `web_brand_model` VALUES (1061066, 2, 'HTC Aria A6380', 'HTC Aria A6380', 106);
INSERT INTO `web_brand_model` VALUES (1061067, 2, 'HTC Gratia A6380', 'HTC Gratia A6380', 106);
INSERT INTO `web_brand_model` VALUES (1061068, 2, 'HTC Liberty', 'HTC Liberty', 106);
INSERT INTO `web_brand_model` VALUES (1061069, 2, 'HTC Butterfly', 'HTC Butterfly', 106);
INSERT INTO `web_brand_model` VALUES (1061070, 2, 'HTC DLX_U', 'HTC DLX_U', 106);
INSERT INTO `web_brand_model` VALUES (1061071, 2, 'HTC X920e', 'HTC X920e', 106);
INSERT INTO `web_brand_model` VALUES (1061072, 2, 'HTC Butterfly', 'HTC Butterfly', 106);
INSERT INTO `web_brand_model` VALUES (1061073, 2, 'HTC DLXUB1', 'HTC DLXUB1', 106);
INSERT INTO `web_brand_model` VALUES (1061074, 2, 'HTC Butterfly 2', 'HTC Butterfly 2', 106);
INSERT INTO `web_brand_model` VALUES (1061075, 2, 'HTC_B810x', 'HTC_B810x', 106);
INSERT INTO `web_brand_model` VALUES (1061076, 2, 'HTC_B830x', 'HTC_B830x', 106);
INSERT INTO `web_brand_model` VALUES (1061077, 2, 'HTC Butterfly s', 'HTC Butterfly s', 106);
INSERT INTO `web_brand_model` VALUES (1061078, 2, 'HTC_Butterfly_s_901s', 'HTC_Butterfly_s_901s', 106);
INSERT INTO `web_brand_model` VALUES (1061079, 2, 'HTC 9060', 'HTC 9060', 106);
INSERT INTO `web_brand_model` VALUES (1061080, 2, 'HTC ChaCha A810b', 'HTC ChaCha A810b', 106);
INSERT INTO `web_brand_model` VALUES (1061081, 2, 'HTC ChaCha A810e', 'HTC ChaCha A810e', 106);
INSERT INTO `web_brand_model` VALUES (1061082, 2, 'HTC ChaChaCha A810e', 'HTC ChaChaCha A810e', 106);
INSERT INTO `web_brand_model` VALUES (1061083, 2, 'HTC Status', 'HTC Status', 106);
INSERT INTO `web_brand_model` VALUES (1061084, 2, 'HTC D10w', 'HTC D10w', 106);
INSERT INTO `web_brand_model` VALUES (1061085, 2, 'HTC D316d', 'HTC D316d', 106);
INSERT INTO `web_brand_model` VALUES (1061086, 2, 'HTC D610t', 'HTC D610t', 106);
INSERT INTO `web_brand_model` VALUES (1061087, 2, 'HTC D626t', 'HTC D626t', 106);
INSERT INTO `web_brand_model` VALUES (1061088, 2, 'HTC Desire 626 dual sim', 'HTC Desire 626 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061089, 2, 'HTC_D626q', 'HTC_D626q', 106);
INSERT INTO `web_brand_model` VALUES (1061090, 2, 'HTC D626t', 'HTC D626t', 106);
INSERT INTO `web_brand_model` VALUES (1061091, 2, 'HTC_D628u', 'HTC_D628u', 106);
INSERT INTO `web_brand_model` VALUES (1061092, 2, 'HTC D728w', 'HTC D728w', 106);
INSERT INTO `web_brand_model` VALUES (1061093, 2, 'HTC Desire 728 dual sim', 'HTC Desire 728 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061094, 2, 'HTC_D728x', 'HTC_D728x', 106);
INSERT INTO `web_brand_model` VALUES (1061095, 2, 'HTC D816d', 'HTC D816d', 106);
INSERT INTO `web_brand_model` VALUES (1061096, 2, 'HTC_D816d', 'HTC_D816d', 106);
INSERT INTO `web_brand_model` VALUES (1061097, 2, 'HTC D816e', 'HTC D816e', 106);
INSERT INTO `web_brand_model` VALUES (1061098, 2, 'HTC D816h', 'HTC D816h', 106);
INSERT INTO `web_brand_model` VALUES (1061099, 2, 'HTC D816t', 'HTC D816t', 106);
INSERT INTO `web_brand_model` VALUES (1061100, 2, 'HTC D816v', 'HTC D816v', 106);
INSERT INTO `web_brand_model` VALUES (1061101, 2, 'HTC D816w', 'HTC D816w', 106);
INSERT INTO `web_brand_model` VALUES (1061102, 2, 'HTC D820mt', 'HTC D820mt', 106);
INSERT INTO `web_brand_model` VALUES (1061103, 2, 'HTC_D820f', 'HTC_D820f', 106);
INSERT INTO `web_brand_model` VALUES (1061104, 2, 'HTC D820t', 'HTC D820t', 106);
INSERT INTO `web_brand_model` VALUES (1061105, 2, 'HTC D820u', 'HTC D820u', 106);
INSERT INTO `web_brand_model` VALUES (1061106, 2, 'HTC_D820u', 'HTC_D820u', 106);
INSERT INTO `web_brand_model` VALUES (1061107, 2, 'HTC_D820ts', 'HTC_D820ts', 106);
INSERT INTO `web_brand_model` VALUES (1061108, 2, 'HTC_D820ys', 'HTC_D820ys', 106);
INSERT INTO `web_brand_model` VALUES (1061109, 2, 'HTC_D820ys', 'HTC_D820ys', 106);
INSERT INTO `web_brand_model` VALUES (1061110, 2, 'HTC D826t', 'HTC D826t', 106);
INSERT INTO `web_brand_model` VALUES (1061111, 2, 'HTC6435LRA', 'HTC6435LRA', 106);
INSERT INTO `web_brand_model` VALUES (1061112, 2, 'ADR6410LRA', 'ADR6410LRA', 106);
INSERT INTO `web_brand_model` VALUES (1061113, 2, 'ADR6410LVW', 'ADR6410LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061114, 2, 'ADR6410OM', 'ADR6410OM', 106);
INSERT INTO `web_brand_model` VALUES (1061115, 2, 'HTC Desire', 'HTC Desire', 106);
INSERT INTO `web_brand_model` VALUES (1061116, 2, 'X06HT', 'X06HT', 106);
INSERT INTO `web_brand_model` VALUES (1061117, 2, 'PB99400', 'PB99400', 106);
INSERT INTO `web_brand_model` VALUES (1061118, 2, 'HTC 2PZS1', 'HTC 2PZS1', 106);
INSERT INTO `web_brand_model` VALUES (1061119, 2, 'HTC Desire 10 compact', 'HTC Desire 10 compact', 106);
INSERT INTO `web_brand_model` VALUES (1061120, 2, 'a37dj dugl', 'a37dj dugl', 106);
INSERT INTO `web_brand_model` VALUES (1061121, 2, 'HTC Desire 10 lifestyle', 'HTC Desire 10 lifestyle', 106);
INSERT INTO `web_brand_model` VALUES (1061122, 2, 'HTC Desire 10 lifestyle', 'HTC Desire 10 lifestyle', 106);
INSERT INTO `web_brand_model` VALUES (1061123, 2, 'HTC_D10u', 'HTC_D10u', 106);
INSERT INTO `web_brand_model` VALUES (1061124, 2, 'HTC Desire 10 lifestyle', 'HTC Desire 10 lifestyle', 106);
INSERT INTO `web_brand_model` VALUES (1061125, 2, 'HTC Desire 10 pro', 'HTC Desire 10 pro', 106);
INSERT INTO `web_brand_model` VALUES (1061126, 2, 'HTC Desire 10 pro', 'HTC Desire 10 pro', 106);
INSERT INTO `web_brand_model` VALUES (1061127, 2, 'HTC_D10i', 'HTC_D10i', 106);
INSERT INTO `web_brand_model` VALUES (1061128, 2, 'HTC 2PYA3', 'HTC 2PYA3', 106);
INSERT INTO `web_brand_model` VALUES (1061129, 2, 'HTC Desire 10 pro', 'HTC Desire 10 pro', 106);
INSERT INTO `web_brand_model` VALUES (1061130, 2, 'HTC 2Q5V1', 'HTC 2Q5V1', 106);
INSERT INTO `web_brand_model` VALUES (1061131, 2, 'HTC Desire 12', 'HTC Desire 12', 106);
INSERT INTO `web_brand_model` VALUES (1061132, 2, 'HTC 2Q5V200', 'HTC 2Q5V200', 106);
INSERT INTO `web_brand_model` VALUES (1061133, 2, 'HTC Desire 12 (2Q5V200)', 'HTC Desire 12 (2Q5V200)', 106);
INSERT INTO `web_brand_model` VALUES (1061134, 2, 'HTC 2Q5W1', 'HTC 2Q5W1', 106);
INSERT INTO `web_brand_model` VALUES (1061135, 2, 'HTC 2Q5W2', 'HTC 2Q5W2', 106);
INSERT INTO `web_brand_model` VALUES (1061136, 2, 'HTC Desire 12+', 'HTC Desire 12+', 106);
INSERT INTO `web_brand_model` VALUES (1061137, 2, 'HTC ZQ5W10000', 'HTC ZQ5W10000', 106);
INSERT INTO `web_brand_model` VALUES (1061138, 2, 'HTC Desire 12+', 'HTC Desire 12+', 106);
INSERT INTO `web_brand_model` VALUES (1061139, 2, 'HTC 2Q721', 'HTC 2Q721', 106);
INSERT INTO `web_brand_model` VALUES (1061140, 2, 'HTC Desire 12s', 'HTC Desire 12s', 106);
INSERT INTO `web_brand_model` VALUES (1061141, 2, 'HTC Desire 200', 'HTC Desire 200', 106);
INSERT INTO `web_brand_model` VALUES (1061142, 2, 'HTC_Desire_200', 'HTC_Desire_200', 106);
INSERT INTO `web_brand_model` VALUES (1061143, 2, 'HTC Desire 210 dual sim', 'HTC Desire 210 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061144, 2, 'HTC 301e', 'HTC 301e', 106);
INSERT INTO `web_brand_model` VALUES (1061145, 2, 'HTC Desire 300', 'HTC Desire 300', 106);
INSERT INTO `web_brand_model` VALUES (1061146, 2, 'HTC_0P6A1', 'HTC_0P6A1', 106);
INSERT INTO `web_brand_model` VALUES (1061147, 2, 'HTC_Desire_300', 'HTC_Desire_300', 106);
INSERT INTO `web_brand_model` VALUES (1061148, 2, 'HTC D310w', 'HTC D310w', 106);
INSERT INTO `web_brand_model` VALUES (1061149, 2, 'HTC Desire 310 dual sim', 'HTC Desire 310 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061150, 2, 'HTC Desire 310', 'HTC Desire 310', 106);
INSERT INTO `web_brand_model` VALUES (1061151, 2, 'HTC_D310n', 'HTC_D310n', 106);
INSERT INTO `web_brand_model` VALUES (1061152, 2, 'HTC_V1', 'HTC_V1', 106);
INSERT INTO `web_brand_model` VALUES (1061153, 2, 'HTC 0PF11', 'HTC 0PF11', 106);
INSERT INTO `web_brand_model` VALUES (1061154, 2, 'HTC 0PF120', 'HTC 0PF120', 106);
INSERT INTO `web_brand_model` VALUES (1061155, 2, 'HTC Desire 320', 'HTC Desire 320', 106);
INSERT INTO `web_brand_model` VALUES (1061156, 2, 'HTC 2PNT1', 'HTC 2PNT1', 106);
INSERT INTO `web_brand_model` VALUES (1061157, 2, 'HTC Desire 326G dual sim', 'HTC Desire 326G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061158, 2, 'HTC Desire 500', 'HTC Desire 500', 106);
INSERT INTO `web_brand_model` VALUES (1061159, 2, 'HTC_Desire_500', 'HTC_Desire_500', 106);
INSERT INTO `web_brand_model` VALUES (1061160, 2, 'HTC 5060', 'HTC 5060', 106);
INSERT INTO `web_brand_model` VALUES (1061161, 2, 'HTC Desire 500 dual sim', 'HTC Desire 500 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061162, 2, 'HTC Desire 501', 'HTC Desire 501', 106);
INSERT INTO `web_brand_model` VALUES (1061163, 2, 'HTC_603h', 'HTC_603h', 106);
INSERT INTO `web_brand_model` VALUES (1061164, 2, 'HTC Desire 501 dual sim', 'HTC Desire 501 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061165, 2, 'HTC 5088', 'HTC 5088', 106);
INSERT INTO `web_brand_model` VALUES (1061166, 2, '0PCV1', '0PCV1', 106);
INSERT INTO `web_brand_model` VALUES (1061167, 2, 'HTC 0PCV20', 'HTC 0PCV20', 106);
INSERT INTO `web_brand_model` VALUES (1061168, 2, 'HTC Desire 510', 'HTC Desire 510', 106);
INSERT INTO `web_brand_model` VALUES (1061169, 2, 'HTC_0PCV2', 'HTC_0PCV2', 106);
INSERT INTO `web_brand_model` VALUES (1061170, 2, 'HTC Desire 510', 'HTC Desire 510', 106);
INSERT INTO `web_brand_model` VALUES (1061171, 2, 'HTC Desire 512', 'HTC Desire 512', 106);
INSERT INTO `web_brand_model` VALUES (1061172, 2, 'HTC D516d', 'HTC D516d', 106);
INSERT INTO `web_brand_model` VALUES (1061173, 2, 'HTC D516t', 'HTC D516t', 106);
INSERT INTO `web_brand_model` VALUES (1061174, 2, 'HTC C2', 'HTC C2', 106);
INSERT INTO `web_brand_model` VALUES (1061175, 2, 'HTC D516w', 'HTC D516w', 106);
INSERT INTO `web_brand_model` VALUES (1061176, 2, 'HTC V2', 'HTC V2', 106);
INSERT INTO `web_brand_model` VALUES (1061177, 2, 'HTC Desire 516 dual sim', 'HTC Desire 516 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061178, 2, 'HTC Desire 516 dual sim', 'HTC Desire 516 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061179, 2, 'HTC V2', 'HTC V2', 106);
INSERT INTO `web_brand_model` VALUES (1061180, 2, 'HTC 0PGQ1', 'HTC 0PGQ1', 106);
INSERT INTO `web_brand_model` VALUES (1061181, 2, 'HTC 0PM31', 'HTC 0PM31', 106);
INSERT INTO `web_brand_model` VALUES (1061182, 2, 'HTC Desire 526', 'HTC Desire 526', 106);
INSERT INTO `web_brand_model` VALUES (1061183, 2, 'HTCD100LVW', 'HTCD100LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061184, 2, 'HTCD100LVWPP', 'HTCD100LVWPP', 106);
INSERT INTO `web_brand_model` VALUES (1061185, 2, 'HTC 0PL41', 'HTC 0PL41', 106);
INSERT INTO `web_brand_model` VALUES (1061186, 2, 'HTC 0PL4100', 'HTC 0PL4100', 106);
INSERT INTO `web_brand_model` VALUES (1061187, 2, 'HTC Desire 526G dual sim', 'HTC Desire 526G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061188, 2, 'HTC Desire 526GPLUS dual sim', 'HTC Desire 526GPLUS dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061189, 2, 'HTC_D526h', 'HTC_D526h', 106);
INSERT INTO `web_brand_model` VALUES (1061190, 2, 'HTC 0PL41', 'HTC 0PL41', 106);
INSERT INTO `web_brand_model` VALUES (1061191, 2, 'HTC Desire 526G', 'HTC Desire 526G', 106);
INSERT INTO `web_brand_model` VALUES (1061192, 2, 'HTC 2PST1', 'HTC 2PST1', 106);
INSERT INTO `web_brand_model` VALUES (1061193, 2, 'HTC 2PST2', 'HTC 2PST2', 106);
INSERT INTO `web_brand_model` VALUES (1061194, 2, 'HTC Desire 530', 'HTC Desire 530', 106);
INSERT INTO `web_brand_model` VALUES (1061195, 2, 'HTC_D530u', 'HTC_D530u', 106);
INSERT INTO `web_brand_model` VALUES (1061196, 2, 'HTC 2PST3', 'HTC 2PST3', 106);
INSERT INTO `web_brand_model` VALUES (1061197, 2, 'HTC Desire 530', 'HTC Desire 530', 106);
INSERT INTO `web_brand_model` VALUES (1061198, 2, 'HTCD160LVW', 'HTCD160LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061199, 2, 'HTCD160LVWPP', 'HTCD160LVWPP', 106);
INSERT INTO `web_brand_model` VALUES (1061200, 2, 'HTC Desire 550', 'HTC Desire 550', 106);
INSERT INTO `web_brand_model` VALUES (1061201, 2, 'HTC Desire 555', 'HTC Desire 555', 106);
INSERT INTO `web_brand_model` VALUES (1061202, 2, 'HTC Desire 600', 'HTC Desire 600', 106);
INSERT INTO `web_brand_model` VALUES (1061203, 2, 'HTC Desire 600 dual sim', 'HTC Desire 600 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061204, 2, 'HTC 609d', 'HTC 609d', 106);
INSERT INTO `web_brand_model` VALUES (1061205, 2, 'HTC Desire 600c dual sim', 'HTC Desire 600c dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061206, 2, 'HTC Desire 601', 'HTC Desire 601', 106);
INSERT INTO `web_brand_model` VALUES (1061207, 2, 'HTC_0P4E2', 'HTC_0P4E2', 106);
INSERT INTO `web_brand_model` VALUES (1061208, 2, 'HTC Desire 601', 'HTC Desire 601', 106);
INSERT INTO `web_brand_model` VALUES (1061209, 2, 'HTC0P4E1', 'HTC0P4E1', 106);
INSERT INTO `web_brand_model` VALUES (1061210, 2, 'HTC Desire 601 dual sim', 'HTC Desire 601 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061211, 2, 'HTC 606w', 'HTC 606w', 106);
INSERT INTO `web_brand_model` VALUES (1061212, 2, 'HTC 609d', 'HTC 609d', 106);
INSERT INTO `web_brand_model` VALUES (1061213, 2, 'HTC Desire 610', 'HTC Desire 610', 106);
INSERT INTO `web_brand_model` VALUES (1061214, 2, 'HTC_0P9O2', 'HTC_0P9O2', 106);
INSERT INTO `web_brand_model` VALUES (1061215, 2, 'HTC_D610x', 'HTC_D610x', 106);
INSERT INTO `web_brand_model` VALUES (1061216, 2, 'HTC Desire 610', 'HTC Desire 610', 106);
INSERT INTO `web_brand_model` VALUES (1061217, 2, 'HTC 0P9O30', 'HTC 0P9O30', 106);
INSERT INTO `web_brand_model` VALUES (1061218, 2, 'HTC Desire 612', 'HTC Desire 612', 106);
INSERT INTO `web_brand_model` VALUES (1061219, 2, 'HTC D616w', 'HTC D616w', 106);
INSERT INTO `web_brand_model` VALUES (1061220, 2, 'HTC Desire 616 dual sim', 'HTC Desire 616 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061221, 2, 'HTC V3', 'HTC V3', 106);
INSERT INTO `web_brand_model` VALUES (1061222, 2, 'HTC 0PE64', 'HTC 0PE64', 106);
INSERT INTO `web_brand_model` VALUES (1061223, 2, 'HTC Desire 620', 'HTC Desire 620', 106);
INSERT INTO `web_brand_model` VALUES (1061224, 2, 'HTC_D620u', 'HTC_D620u', 106);
INSERT INTO `web_brand_model` VALUES (1061225, 2, 'HTC 0PE65', 'HTC 0PE65', 106);
INSERT INTO `web_brand_model` VALUES (1061226, 2, 'HTC Desire 620G dual sim', 'HTC Desire 620G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061227, 2, 'HTC_D620h', 'HTC_D620h', 106);
INSERT INTO `web_brand_model` VALUES (1061228, 2, 'HTC D626d', 'HTC D626d', 106);
INSERT INTO `web_brand_model` VALUES (1061229, 2, 'HTCD200LVW', 'HTCD200LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061230, 2, 'HTCD200LVWPP', 'HTCD200LVWPP', 106);
INSERT INTO `web_brand_model` VALUES (1061231, 2, 'HTC Desire 626', 'HTC Desire 626', 106);
INSERT INTO `web_brand_model` VALUES (1061232, 2, 'HTC_D626x', 'HTC_D626x', 106);
INSERT INTO `web_brand_model` VALUES (1061233, 2, 'HTC_D630x', 'HTC_D630x', 106);
INSERT INTO `web_brand_model` VALUES (1061234, 2, 'HTC Desire 626', 'HTC Desire 626', 106);
INSERT INTO `web_brand_model` VALUES (1061235, 2, 'HTC_0PKX2', 'HTC_0PKX2', 106);
INSERT INTO `web_brand_model` VALUES (1061236, 2, 'HTC Desire 626 dual sim', 'HTC Desire 626 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061237, 2, 'HTC 0PM11', 'HTC 0PM11', 106);
INSERT INTO `web_brand_model` VALUES (1061238, 2, 'HTC Desire 626G dual sim', 'HTC Desire 626G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061239, 2, 'HTC Desire 626GPLUS dual sim', 'HTC Desire 626GPLUS dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061240, 2, 'HTC_D626ph', 'HTC_D626ph', 106);
INSERT INTO `web_brand_model` VALUES (1061241, 2, 'HTC Desire 625', 'HTC Desire 625', 106);
INSERT INTO `web_brand_model` VALUES (1061242, 2, 'HTC Desire 626s', 'HTC Desire 626s', 106);
INSERT INTO `web_brand_model` VALUES (1061243, 2, 'HTC Desire 626s', 'HTC Desire 626s', 106);
INSERT INTO `web_brand_model` VALUES (1061244, 2, '0PM92', '0PM92', 106);
INSERT INTO `web_brand_model` VALUES (1061245, 2, 'HTC 0PM92', 'HTC 0PM92', 106);
INSERT INTO `web_brand_model` VALUES (1061246, 2, 'HTC Desire 626s', 'HTC Desire 626s', 106);
INSERT INTO `web_brand_model` VALUES (1061247, 2, 'HTC Desire 628', 'HTC Desire 628', 106);
INSERT INTO `web_brand_model` VALUES (1061248, 2, 'HTC Desire 628 dual sim', 'HTC Desire 628 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061249, 2, 'HTC 2PST5', 'HTC 2PST5', 106);
INSERT INTO `web_brand_model` VALUES (1061250, 2, 'HTC Desire 630 dual sim', 'HTC Desire 630 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061251, 2, 'HTC 2PYR1', 'HTC 2PYR1', 106);
INSERT INTO `web_brand_model` VALUES (1061252, 2, 'HTC Desire 650', 'HTC Desire 650', 106);
INSERT INTO `web_brand_model` VALUES (1061253, 2, 'HTC_D650h', 'HTC_D650h', 106);
INSERT INTO `web_brand_model` VALUES (1061254, 2, 'A37 DUGL', 'A37 DUGL', 106);
INSERT INTO `web_brand_model` VALUES (1061255, 2, 'HTC Desire 650 dual sim', 'HTC Desire 650 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061256, 2, 'HTC Desire 700 dual sim', 'HTC Desire 700 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061257, 2, 'HTC Desire 700 dual sim', 'HTC Desire 700 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061258, 2, 'HTC_709d', 'HTC_709d', 106);
INSERT INTO `web_brand_model` VALUES (1061259, 2, 'HTC_7060', 'HTC_7060', 106);
INSERT INTO `web_brand_model` VALUES (1061260, 2, 'HTC 7088', 'HTC 7088', 106);
INSERT INTO `web_brand_model` VALUES (1061261, 2, 'HTC 709d', 'HTC 709d', 106);
INSERT INTO `web_brand_model` VALUES (1061262, 2, 'HTC 2PQ84', 'HTC 2PQ84', 106);
INSERT INTO `web_brand_model` VALUES (1061263, 2, 'HTC Desire 728', 'HTC Desire 728', 106);
INSERT INTO `web_brand_model` VALUES (1061264, 2, 'HTC Desire 728 dual sim', 'HTC Desire 728 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061265, 2, 'HTC 2PQ83', 'HTC 2PQ83', 106);
INSERT INTO `web_brand_model` VALUES (1061266, 2, 'HTC Desire 728G dual sim', 'HTC Desire 728G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061267, 2, 'HTC Desire 816', 'HTC Desire 816', 106);
INSERT INTO `web_brand_model` VALUES (1061268, 2, 'HTC Desire 816', 'HTC Desire 816', 106);
INSERT INTO `web_brand_model` VALUES (1061269, 2, 'HTC_0P9C2', 'HTC_0P9C2', 106);
INSERT INTO `web_brand_model` VALUES (1061270, 2, 'HTC_D816x', 'HTC_D816x', 106);
INSERT INTO `web_brand_model` VALUES (1061271, 2, 'HTC Desire 816 dual sim', 'HTC Desire 816 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061272, 2, 'HTC Desire 816 dual sim', 'HTC Desire 816 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061273, 2, 'HTC Desire 816G dual sim', 'HTC Desire 816G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061274, 2, 'HTC Desire 816G dual sim', 'HTC Desire 816G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061275, 2, 'HTC D816h', 'HTC D816h', 106);
INSERT INTO `web_brand_model` VALUES (1061276, 2, 'HTC Desire 816G dual sim', 'HTC Desire 816G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061277, 2, 'HTC 0PFJ4', 'HTC 0PFJ4', 106);
INSERT INTO `web_brand_model` VALUES (1061278, 2, 'HTC Desire 820', 'HTC Desire 820', 106);
INSERT INTO `web_brand_model` VALUES (1061279, 2, 'HTC Desire 820 dual sim', 'HTC Desire 820 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061280, 2, 'HTC Desire 820G PLUS dual sim', 'HTC Desire 820G PLUS dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061281, 2, 'HTC Desire 820G dual sim', 'HTC Desire 820G dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061282, 2, 'HTC_D820pi', 'HTC_D820pi', 106);
INSERT INTO `web_brand_model` VALUES (1061283, 2, 'HTC Desire 820q dual sim', 'HTC Desire 820q dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061284, 2, 'HTC D820ts', 'HTC D820ts', 106);
INSERT INTO `web_brand_model` VALUES (1061285, 2, 'HTC D820us', 'HTC D820us', 106);
INSERT INTO `web_brand_model` VALUES (1061286, 2, 'HTC Desire 820s dual sim', 'HTC Desire 820s dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061287, 2, 'HTC Desire 820s dual sim', 'HTC Desire 820s dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061288, 2, 'HTC 2PUK2', 'HTC 2PUK2', 106);
INSERT INTO `web_brand_model` VALUES (1061289, 2, 'HTC Desire 825', 'HTC Desire 825', 106);
INSERT INTO `web_brand_model` VALUES (1061290, 2, 'HTC_D825u', 'HTC_D825u', 106);
INSERT INTO `web_brand_model` VALUES (1061291, 2, 'HTC 2PUK1', 'HTC 2PUK1', 106);
INSERT INTO `web_brand_model` VALUES (1061292, 2, 'HTC Desire 825 dual sim', 'HTC Desire 825 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061293, 2, 'HTC D826w', 'HTC D826w', 106);
INSERT INTO `web_brand_model` VALUES (1061294, 2, 'HTC D826d', 'HTC D826d', 106);
INSERT INTO `web_brand_model` VALUES (1061295, 2, 'HTC_D826y', 'HTC_D826y', 106);
INSERT INTO `web_brand_model` VALUES (1061296, 2, 'HTC D826t', 'HTC D826t', 106);
INSERT INTO `web_brand_model` VALUES (1061297, 2, 'HTC Desire 826 dual sim', 'HTC Desire 826 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061298, 2, 'HTC Desire 826 dual sim', 'HTC Desire 826 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061299, 2, 'HTC D828w', 'HTC D828w', 106);
INSERT INTO `web_brand_model` VALUES (1061300, 2, 'HTC_D828x', 'HTC_D828x', 106);
INSERT INTO `web_brand_model` VALUES (1061301, 2, 'HTC 2PRE4', 'HTC 2PRE4', 106);
INSERT INTO `web_brand_model` VALUES (1061302, 2, 'HTC Desire 828', 'HTC Desire 828', 106);
INSERT INTO `web_brand_model` VALUES (1061303, 2, 'HTC_D828g', 'HTC_D828g', 106);
INSERT INTO `web_brand_model` VALUES (1061304, 2, 'HTC Desire 828 dual sim', 'HTC Desire 828 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061305, 2, 'HTC 2PRE2', 'HTC 2PRE2', 106);
INSERT INTO `web_brand_model` VALUES (1061306, 2, 'HTC Desire 828 dual sim', 'HTC Desire 828 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061307, 2, 'HTC Desire 830', 'HTC Desire 830', 106);
INSERT INTO `web_brand_model` VALUES (1061308, 2, 'HTC_D830x', 'HTC_D830x', 106);
INSERT INTO `web_brand_model` VALUES (1061309, 2, 'HTC 2PVD1', 'HTC 2PVD1', 106);
INSERT INTO `web_brand_model` VALUES (1061310, 2, 'HTC D830u', 'HTC D830u', 106);
INSERT INTO `web_brand_model` VALUES (1061311, 2, 'HTC Desire 830 dual sim', 'HTC Desire 830 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061312, 2, 'HTC Desire C', 'HTC Desire C', 106);
INSERT INTO `web_brand_model` VALUES (1061313, 2, 'HTC Desire C', 'HTC Desire C', 106);
INSERT INTO `web_brand_model` VALUES (1061314, 2, 'HTC D626w', 'HTC D626w', 106);
INSERT INTO `web_brand_model` VALUES (1061315, 2, 'HTC D820mt', 'HTC D820mt', 106);
INSERT INTO `web_brand_model` VALUES (1061316, 2, 'HTC D820mu', 'HTC D820mu', 106);
INSERT INTO `web_brand_model` VALUES (1061317, 2, 'HTC D826d', 'HTC D826d', 106);
INSERT INTO `web_brand_model` VALUES (1061318, 2, 'HTC 0PFH2', 'HTC 0PFH2', 106);
INSERT INTO `web_brand_model` VALUES (1061319, 2, 'HTC Desire EYE', 'HTC Desire EYE', 106);
INSERT INTO `web_brand_model` VALUES (1061320, 2, 'HTC_M910x', 'HTC_M910x', 106);
INSERT INTO `web_brand_model` VALUES (1061321, 2, 'HTC 0PFH11', 'HTC 0PFH11', 106);
INSERT INTO `web_brand_model` VALUES (1061322, 2, 'HTC Desire EYE', 'HTC Desire EYE', 106);
INSERT INTO `web_brand_model` VALUES (1061323, 2, 'HTC Desire Eye', 'HTC Desire Eye', 106);
INSERT INTO `web_brand_model` VALUES (1061324, 2, '001HT', '001HT', 106);
INSERT INTO `web_brand_model` VALUES (1061325, 2, 'Desire HD', 'Desire HD', 106);
INSERT INTO `web_brand_model` VALUES (1061326, 2, 'HTC Desire HD A9191', 'HTC Desire HD A9191', 106);
INSERT INTO `web_brand_model` VALUES (1061327, 2, 'Inspire HD', 'Inspire HD', 106);
INSERT INTO `web_brand_model` VALUES (1061328, 2, 'Desire L by HTC', 'Desire L by HTC', 106);
INSERT INTO `web_brand_model` VALUES (1061329, 2, 'HTC Desire L dual sim', 'HTC Desire L dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061330, 2, 'HTC Desire P', 'HTC Desire P', 106);
INSERT INTO `web_brand_model` VALUES (1061331, 2, 'HTC Desire S', 'HTC Desire S', 106);
INSERT INTO `web_brand_model` VALUES (1061332, 2, 'HTC Desire SV', 'HTC Desire SV', 106);
INSERT INTO `web_brand_model` VALUES (1061333, 2, 'HTC Desire Q', 'HTC Desire Q', 106);
INSERT INTO `web_brand_model` VALUES (1061334, 2, 'HTC Desire U', 'HTC Desire U', 106);
INSERT INTO `web_brand_model` VALUES (1061335, 2, 'HTC Desire U dual sim', 'HTC Desire U dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061336, 2, 'HTC Desire V', 'HTC Desire V', 106);
INSERT INTO `web_brand_model` VALUES (1061337, 2, 'HTC PROMIN_U', 'HTC PROMIN_U', 106);
INSERT INTO `web_brand_model` VALUES (1061338, 2, 'HTC PRO_DS', 'HTC PRO_DS', 106);
INSERT INTO `web_brand_model` VALUES (1061339, 2, 'HTC T327w', 'HTC T327w', 106);
INSERT INTO `web_brand_model` VALUES (1061340, 2, 'HTC T328w', 'HTC T328w', 106);
INSERT INTO `web_brand_model` VALUES (1061341, 2, 'HTC Desire VC', 'HTC Desire VC', 106);
INSERT INTO `web_brand_model` VALUES (1061342, 2, 'HTC Desire VC T328d', 'HTC Desire VC T328d', 106);
INSERT INTO `web_brand_model` VALUES (1061343, 2, 'HTC PRO_DD', 'HTC PRO_DD', 106);
INSERT INTO `web_brand_model` VALUES (1061344, 2, 'HTC T328d', 'HTC T328d', 106);
INSERT INTO `web_brand_model` VALUES (1061345, 2, 'HTC Desire X', 'HTC Desire X', 106);
INSERT INTO `web_brand_model` VALUES (1061346, 2, 'HTC POO_U', 'HTC POO_U', 106);
INSERT INTO `web_brand_model` VALUES (1061347, 2, 'HTC Desire X dual sim', 'HTC Desire X dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061348, 2, 'HTC Desire XC dual sim', 'HTC Desire XC dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061349, 2, 'HTC_Desire_320', 'HTC_Desire_320', 106);
INSERT INTO `web_brand_model` VALUES (1061350, 2, 'HTC 0PKX2', 'HTC 0PKX2', 106);
INSERT INTO `web_brand_model` VALUES (1061351, 2, 'HTC Desire 626', 'HTC Desire 626', 106);
INSERT INTO `web_brand_model` VALUES (1061352, 2, 'HTC 0PM912', 'HTC 0PM912', 106);
INSERT INTO `web_brand_model` VALUES (1061353, 2, 'HTC Desire 626', 'HTC Desire 626', 106);
INSERT INTO `web_brand_model` VALUES (1061354, 2, 'HTC Desire 816G', 'HTC Desire 816G', 106);
INSERT INTO `web_brand_model` VALUES (1061355, 2, 'HTC 2PST1', 'HTC 2PST1', 106);
INSERT INTO `web_brand_model` VALUES (1061356, 2, 'HTC Desire 530', 'HTC Desire 530', 106);
INSERT INTO `web_brand_model` VALUES (1061357, 2, 'HTC6435LRA', 'HTC6435LRA', 106);
INSERT INTO `web_brand_model` VALUES (1061358, 2, 'HTC6435LVW', 'HTC6435LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061359, 2, 'Eris', 'Eris', 106);
INSERT INTO `web_brand_model` VALUES (1061360, 2, 'Pulse', 'Pulse', 106);
INSERT INTO `web_brand_model` VALUES (1061361, 2, 'ADR6300', 'ADR6300', 106);
INSERT INTO `web_brand_model` VALUES (1061362, 2, 'HTC E9pt', 'HTC E9pt', 106);
INSERT INTO `web_brand_model` VALUES (1061363, 2, 'HTC E9pw', 'HTC E9pw', 106);
INSERT INTO `web_brand_model` VALUES (1061364, 2, 'HTC_E9pw', 'HTC_E9pw', 106);
INSERT INTO `web_brand_model` VALUES (1061365, 2, 'HTC E9t', 'HTC E9t', 106);
INSERT INTO `web_brand_model` VALUES (1061366, 2, 'HTC E9w', 'HTC E9w', 106);
INSERT INTO `web_brand_model` VALUES (1061367, 2, 'HTC_E9x', 'HTC_E9x', 106);
INSERT INTO `web_brand_model` VALUES (1061368, 2, 'HTCEVOV4G', 'HTCEVOV4G', 106);
INSERT INTO `web_brand_model` VALUES (1061369, 2, 'PG86100', 'PG86100', 106);
INSERT INTO `web_brand_model` VALUES (1061370, 2, 'ISW12HT', 'ISW12HT', 106);
INSERT INTO `web_brand_model` VALUES (1061371, 2, 'HTC EVO 3D X515a', 'HTC EVO 3D X515a', 106);
INSERT INTO `web_brand_model` VALUES (1061372, 2, 'HTC EVO 3D X515m', 'HTC EVO 3D X515m', 106);
INSERT INTO `web_brand_model` VALUES (1061373, 2, 'HTC Inspire 3D', 'HTC Inspire 3D', 106);
INSERT INTO `web_brand_model` VALUES (1061374, 2, 'EVO', 'EVO', 106);
INSERT INTO `web_brand_model` VALUES (1061375, 2, 'EVO', 'EVO', 106);
INSERT INTO `web_brand_model` VALUES (1061376, 2, 'PG06100', 'PG06100', 106);
INSERT INTO `web_brand_model` VALUES (1061377, 2, 'EXODUS 1', 'EXODUS 1', 106);
INSERT INTO `web_brand_model` VALUES (1061378, 2, 'EXODUS 1', 'EXODUS 1', 106);
INSERT INTO `web_brand_model` VALUES (1061379, 2, 'PC36100', 'PC36100', 106);
INSERT INTO `web_brand_model` VALUES (1061380, 2, 'HTC Explorer', 'HTC Explorer', 106);
INSERT INTO `web_brand_model` VALUES (1061381, 2, 'HTC Explorer A310b', 'HTC Explorer A310b', 106);
INSERT INTO `web_brand_model` VALUES (1061382, 2, 'HTC Explorer A310e', 'HTC Explorer A310e', 106);
INSERT INTO `web_brand_model` VALUES (1061383, 2, 'HTC Flyer', 'HTC Flyer', 106);
INSERT INTO `web_brand_model` VALUES (1061384, 2, 'HTC Flyer P510e', 'HTC Flyer P510e', 106);
INSERT INTO `web_brand_model` VALUES (1061385, 2, 'HTC Flyer P511e', 'HTC Flyer P511e', 106);
INSERT INTO `web_brand_model` VALUES (1061386, 2, 'HTC Flyer P512', 'HTC Flyer P512', 106);
INSERT INTO `web_brand_model` VALUES (1061387, 2, 'HTC_Flyer_P512_NA', 'HTC_Flyer_P512_NA', 106);
INSERT INTO `web_brand_model` VALUES (1061388, 2, 'HTC Dream', 'HTC Dream', 106);
INSERT INTO `web_brand_model` VALUES (1061389, 2, 'HTC Vision', 'HTC Vision', 106);
INSERT INTO `web_brand_model` VALUES (1061390, 2, 'T-Mobile G2', 'T-Mobile G2', 106);
INSERT INTO `web_brand_model` VALUES (1061391, 2, 'HTC 10 evo', 'HTC 10 evo', 106);
INSERT INTO `web_brand_model` VALUES (1061392, 2, 'HTC 5G Hub', 'HTC 5G Hub', 106);
INSERT INTO `web_brand_model` VALUES (1061393, 2, 'HTC 5G Hub', 'HTC 5G Hub', 106);
INSERT INTO `web_brand_model` VALUES (1061394, 2, 'HTC 5G Hub', 'HTC 5G Hub', 106);
INSERT INTO `web_brand_model` VALUES (1061395, 2, '2Q8L10000', '2Q8L10000', 106);
INSERT INTO `web_brand_model` VALUES (1061396, 2, 'HTC Desire 19s', 'HTC Desire 19s', 106);
INSERT INTO `web_brand_model` VALUES (1061397, 2, 'HTC Desire 610', 'HTC Desire 610', 106);
INSERT INTO `web_brand_model` VALUES (1061398, 2, 'HTC 2PVG2', 'HTC 2PVG2', 106);
INSERT INTO `web_brand_model` VALUES (1061399, 2, 'HTC Desire 628 dual sim', 'HTC Desire 628 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061400, 2, '2Q74100', '2Q74100', 106);
INSERT INTO `web_brand_model` VALUES (1061401, 2, 'HTC Desire 19+', 'HTC Desire 19+', 106);
INSERT INTO `web_brand_model` VALUES (1061402, 2, 'HTC One', 'HTC One', 106);
INSERT INTO `web_brand_model` VALUES (1061403, 2, 'HTC One mini', 'HTC One mini', 106);
INSERT INTO `web_brand_model` VALUES (1061404, 2, 'HTC 2PZC100', 'HTC 2PZC100', 106);
INSERT INTO `web_brand_model` VALUES (1061405, 2, 'HTC 2Q4R400', 'HTC 2Q4R400', 106);
INSERT INTO `web_brand_model` VALUES (1061406, 2, 'HTC 2Q4R300', 'HTC 2Q4R300', 106);
INSERT INTO `web_brand_model` VALUES (1061407, 2, 'HTC 2Q4R400', 'HTC 2Q4R400', 106);
INSERT INTO `web_brand_model` VALUES (1061408, 2, 'HTC 2Q4R1', 'HTC 2Q4R1', 106);
INSERT INTO `web_brand_model` VALUES (1061409, 2, 'HTC 2Q4R100', 'HTC 2Q4R100', 106);
INSERT INTO `web_brand_model` VALUES (1061410, 2, 'HTC U11 EYEs', 'HTC U11 EYEs', 106);
INSERT INTO `web_brand_model` VALUES (1061411, 2, 'HTC U11 life', 'HTC U11 life', 106);
INSERT INTO `web_brand_model` VALUES (1061412, 2, 'HTC U11 Life', 'HTC U11 Life', 106);
INSERT INTO `web_brand_model` VALUES (1061413, 2, 'HTC U11 life', 'HTC U11 life', 106);
INSERT INTO `web_brand_model` VALUES (1061414, 2, 'HTC 2Q4D200', 'HTC 2Q4D200', 106);
INSERT INTO `web_brand_model` VALUES (1061415, 2, 'HTC U11 plus', 'HTC U11 plus', 106);
INSERT INTO `web_brand_model` VALUES (1061416, 2, 'HTC_2Q4D100', 'HTC_2Q4D100', 106);
INSERT INTO `web_brand_model` VALUES (1061417, 2, 'HTC 2Q7A100', 'HTC 2Q7A100', 106);
INSERT INTO `web_brand_model` VALUES (1061418, 2, 'HTC Wildfire X', 'HTC Wildfire X', 106);
INSERT INTO `web_brand_model` VALUES (1061419, 2, 'HTC6435LVW', 'HTC6435LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061420, 2, 'HTC 919d', 'HTC 919d', 106);
INSERT INTO `web_brand_model` VALUES (1061421, 2, 'HTC331ZLVW', 'HTC331ZLVW', 106);
INSERT INTO `web_brand_model` VALUES (1061422, 2, 'HTC331ZLVWPP', 'HTC331ZLVWPP', 106);
INSERT INTO `web_brand_model` VALUES (1061423, 2, 'HTC Acquire', 'HTC Acquire', 106);
INSERT INTO `web_brand_model` VALUES (1061424, 2, 'HTC EVO Design C715e', 'HTC EVO Design C715e', 106);
INSERT INTO `web_brand_model` VALUES (1061425, 2, 'HTC Hero S', 'HTC Hero S', 106);
INSERT INTO `web_brand_model` VALUES (1061426, 2, 'HTC Kingdom', 'HTC Kingdom', 106);
INSERT INTO `web_brand_model` VALUES (1061427, 2, 'HTCEVODesign4G', 'HTCEVODesign4G', 106);
INSERT INTO `web_brand_model` VALUES (1061428, 2, 'PH44100', 'PH44100', 106);
INSERT INTO `web_brand_model` VALUES (1061429, 2, 'HTC6600LVW', 'HTC6600LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061430, 2, 'HTL23', 'HTL23', 106);
INSERT INTO `web_brand_model` VALUES (1061431, 2, 'HTV31', 'HTV31', 106);
INSERT INTO `web_brand_model` VALUES (1061432, 2, 'ERA G2 Touch', 'ERA G2 Touch', 106);
INSERT INTO `web_brand_model` VALUES (1061433, 2, 'HTC Hero', 'HTC Hero', 106);
INSERT INTO `web_brand_model` VALUES (1061434, 2, 'T-Mobile G2 Touch', 'T-Mobile G2 Touch', 106);
INSERT INTO `web_brand_model` VALUES (1061435, 2, 'T-Mobile_G2_Touch', 'T-Mobile_G2_Touch', 106);
INSERT INTO `web_brand_model` VALUES (1061436, 2, 'dopod A6288', 'dopod A6288', 106);
INSERT INTO `web_brand_model` VALUES (1061437, 2, 'HERO200', 'HERO200', 106);
INSERT INTO `web_brand_model` VALUES (1061438, 2, 'ISW13HT', 'ISW13HT', 106);
INSERT INTO `web_brand_model` VALUES (1061439, 2, 'ADR6350', 'ADR6350', 106);
INSERT INTO `web_brand_model` VALUES (1061440, 2, 'HTC IncredibleS S710d', 'HTC IncredibleS S710d', 106);
INSERT INTO `web_brand_model` VALUES (1061441, 2, 'HTC Incredible S', 'HTC Incredible S', 106);
INSERT INTO `web_brand_model` VALUES (1061442, 2, 'HTC_S710E', 'HTC_S710E', 106);
INSERT INTO `web_brand_model` VALUES (1061443, 2, 'HTL21', 'HTL21', 106);
INSERT INTO `web_brand_model` VALUES (1061444, 2, 'HTL22', 'HTL22', 106);
INSERT INTO `web_brand_model` VALUES (1061445, 2, 'HTC J Z321e', 'HTC J Z321e', 106);
INSERT INTO `web_brand_model` VALUES (1061446, 2, 'HTX21', 'HTX21', 106);
INSERT INTO `web_brand_model` VALUES (1061447, 2, 'HTC Legend', 'HTC Legend', 106);
INSERT INTO `web_brand_model` VALUES (1061448, 2, 'HTC 10', 'HTC 10', 106);
INSERT INTO `web_brand_model` VALUES (1061449, 2, 'HTC M8si', 'HTC M8si', 106);
INSERT INTO `web_brand_model` VALUES (1061450, 2, 'HTC M8t', 'HTC M8t', 106);
INSERT INTO `web_brand_model` VALUES (1061451, 2, 'HTC One M9', 'HTC One M9', 106);
INSERT INTO `web_brand_model` VALUES (1061452, 2, 'HTC M9e', 'HTC M9e', 106);
INSERT INTO `web_brand_model` VALUES (1061453, 2, 'HTC One M9_Prime Camera Edition', 'HTC One M9_Prime Camera Edition', 106);
INSERT INTO `web_brand_model` VALUES (1061454, 2, 'HTC One M9s', 'HTC One M9s', 106);
INSERT INTO `web_brand_model` VALUES (1061455, 2, 'HTC_M9e', 'HTC_M9e', 106);
INSERT INTO `web_brand_model` VALUES (1061456, 2, 'HTC M9et', 'HTC M9et', 106);
INSERT INTO `web_brand_model` VALUES (1061457, 2, 'HTC M9ew', 'HTC M9ew', 106);
INSERT INTO `web_brand_model` VALUES (1061458, 2, 'HTC_M9ew', 'HTC_M9ew', 106);
INSERT INTO `web_brand_model` VALUES (1061459, 2, 'HTC M9pw', 'HTC M9pw', 106);
INSERT INTO `web_brand_model` VALUES (1061460, 2, 'HTC M9pw', 'HTC M9pw', 106);
INSERT INTO `web_brand_model` VALUES (1061461, 2, 'HTC_M9px', 'HTC_M9px', 106);
INSERT INTO `web_brand_model` VALUES (1061462, 2, 'HTC M9w', 'HTC M9w', 106);
INSERT INTO `web_brand_model` VALUES (1061463, 2, 'Nexus 9', 'Nexus 9', 106);
INSERT INTO `web_brand_model` VALUES (1061464, 2, 'Nexus 9', 'Nexus 9', 106);
INSERT INTO `web_brand_model` VALUES (1061465, 2, 'Nexus One', 'Nexus One', 106);
INSERT INTO `web_brand_model` VALUES (1061466, 2, 'HTC One dual sim', 'HTC One dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061467, 2, 'HTC One M8s', 'HTC One M8s', 106);
INSERT INTO `web_brand_model` VALUES (1061468, 2, 'HTC_0PKV1', 'HTC_0PKV1', 106);
INSERT INTO `web_brand_model` VALUES (1061469, 2, 'HTC One S', 'HTC One S', 106);
INSERT INTO `web_brand_model` VALUES (1061470, 2, 'HTC K2_U', 'HTC K2_U', 106);
INSERT INTO `web_brand_model` VALUES (1061471, 2, 'HTC One SV', 'HTC One SV', 106);
INSERT INTO `web_brand_model` VALUES (1061472, 2, 'HTC One SV', 'HTC One SV', 106);
INSERT INTO `web_brand_model` VALUES (1061473, 2, 'HTC 801e', 'HTC 801e', 106);
INSERT INTO `web_brand_model` VALUES (1061474, 2, 'HTC One', 'HTC One', 106);
INSERT INTO `web_brand_model` VALUES (1061475, 2, 'HTC One 801e', 'HTC One 801e', 106);
INSERT INTO `web_brand_model` VALUES (1061476, 2, 'HTC_PN071', 'HTC_PN071', 106);
INSERT INTO `web_brand_model` VALUES (1061477, 2, 'HTC 802t', 'HTC 802t', 106);
INSERT INTO `web_brand_model` VALUES (1061478, 2, 'HTC 802t 16GB', 'HTC 802t 16GB', 106);
INSERT INTO `web_brand_model` VALUES (1061479, 2, 'HTC 802w', 'HTC 802w', 106);
INSERT INTO `web_brand_model` VALUES (1061480, 2, 'HTC One dual sim', 'HTC One dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061481, 2, 'HTC 802d', 'HTC 802d', 106);
INSERT INTO `web_brand_model` VALUES (1061482, 2, 'HTC One dual 802d', 'HTC One dual 802d', 106);
INSERT INTO `web_brand_model` VALUES (1061483, 2, 'HTC One dual sim', 'HTC One dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061484, 2, 'HTC One', 'HTC One', 106);
INSERT INTO `web_brand_model` VALUES (1061485, 2, 'HTCONE', 'HTCONE', 106);
INSERT INTO `web_brand_model` VALUES (1061486, 2, 'HTC One', 'HTC One', 106);
INSERT INTO `web_brand_model` VALUES (1061487, 2, 'HTC6500LVW', 'HTC6500LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061488, 2, 'HTC M8Sd', 'HTC M8Sd', 106);
INSERT INTO `web_brand_model` VALUES (1061489, 2, 'HTC M8St', 'HTC M8St', 106);
INSERT INTO `web_brand_model` VALUES (1061490, 2, 'HTC One_E8', 'HTC One_E8', 106);
INSERT INTO `web_brand_model` VALUES (1061491, 2, 'HTC One_E8', 'HTC One_E8', 106);
INSERT INTO `web_brand_model` VALUES (1061492, 2, 'HTC_M8Sx', 'HTC_M8Sx', 106);
INSERT INTO `web_brand_model` VALUES (1061493, 2, '0PAJ5', '0PAJ5', 106);
INSERT INTO `web_brand_model` VALUES (1061494, 2, 'HTC One_E8 dual sim', 'HTC One_E8 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061495, 2, 'HTC_M8Sy', 'HTC_M8Sy', 106);
INSERT INTO `web_brand_model` VALUES (1061496, 2, 'HTC 0PAJ4', 'HTC 0PAJ4', 106);
INSERT INTO `web_brand_model` VALUES (1061497, 2, 'HTC M8Sd', 'HTC M8Sd', 106);
INSERT INTO `web_brand_model` VALUES (1061498, 2, 'HTC One_E8 dual sim', 'HTC One_E8 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061499, 2, 'HTC M8St', 'HTC M8St', 106);
INSERT INTO `web_brand_model` VALUES (1061500, 2, 'HTC M8Sw', 'HTC M8Sw', 106);
INSERT INTO `web_brand_model` VALUES (1061501, 2, 'HTC M8Ss', 'HTC M8Ss', 106);
INSERT INTO `web_brand_model` VALUES (1061502, 2, 'HTC 0P6B900', 'HTC 0P6B900', 106);
INSERT INTO `web_brand_model` VALUES (1061503, 2, 'HTC One_M8 Eye', 'HTC One_M8 Eye', 106);
INSERT INTO `web_brand_model` VALUES (1061504, 2, 'HTC 0P6B9', 'HTC 0P6B9', 106);
INSERT INTO `web_brand_model` VALUES (1061505, 2, 'HTC One_M8 Eye', 'HTC One_M8 Eye', 106);
INSERT INTO `web_brand_model` VALUES (1061506, 2, 'HTC M8w', 'HTC M8w', 106);
INSERT INTO `web_brand_model` VALUES (1061507, 2, 'HTC One_M8', 'HTC One_M8', 106);
INSERT INTO `web_brand_model` VALUES (1061508, 2, 'HTC_0P6B', 'HTC_0P6B', 106);
INSERT INTO `web_brand_model` VALUES (1061509, 2, 'HTC_0P6B6', 'HTC_0P6B6', 106);
INSERT INTO `web_brand_model` VALUES (1061510, 2, 'HTC_M8x', 'HTC_M8x', 106);
INSERT INTO `web_brand_model` VALUES (1061511, 2, 'HTC One_M8 dual sim', 'HTC One_M8 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061512, 2, 'HTC M8d', 'HTC M8d', 106);
INSERT INTO `web_brand_model` VALUES (1061513, 2, '831C', '831C', 106);
INSERT INTO `web_brand_model` VALUES (1061514, 2, 'HTC One_M8', 'HTC One_M8', 106);
INSERT INTO `web_brand_model` VALUES (1061515, 2, 'HTC6525LVW', 'HTC6525LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061516, 2, 'HTC M8e', 'HTC M8e', 106);
INSERT INTO `web_brand_model` VALUES (1061517, 2, 'HTC One 801e', 'HTC One 801e', 106);
INSERT INTO `web_brand_model` VALUES (1061518, 2, 'HTC One 801s', 'HTC One 801s', 106);
INSERT INTO `web_brand_model` VALUES (1061519, 2, 'HTC A9w', 'HTC A9w', 106);
INSERT INTO `web_brand_model` VALUES (1061520, 2, 'HTC One A9', 'HTC One A9', 106);
INSERT INTO `web_brand_model` VALUES (1061521, 2, 'HTC_A9u', 'HTC_A9u', 106);
INSERT INTO `web_brand_model` VALUES (1061522, 2, 'HTC One A9', 'HTC One A9', 106);
INSERT INTO `web_brand_model` VALUES (1061523, 2, '2PQ93', '2PQ93', 106);
INSERT INTO `web_brand_model` VALUES (1061524, 2, 'HTC 2PWD1', 'HTC 2PWD1', 106);
INSERT INTO `web_brand_model` VALUES (1061525, 2, 'HTC One A9s', 'HTC One A9s', 106);
INSERT INTO `web_brand_model` VALUES (1061526, 2, 'HTC_A9sx', 'HTC_A9sx', 106);
INSERT INTO `web_brand_model` VALUES (1061527, 2, 'HTC 2PWD2', 'HTC 2PWD2', 106);
INSERT INTO `web_brand_model` VALUES (1061528, 2, 'HTC One A9s', 'HTC One A9s', 106);
INSERT INTO `web_brand_model` VALUES (1061529, 2, 'HTC One dual 802d', 'HTC One dual 802d', 106);
INSERT INTO `web_brand_model` VALUES (1061530, 2, 'HTC One dual sim', 'HTC One dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061531, 2, 'HTC_M8Sd', 'HTC_M8Sd', 106);
INSERT INTO `web_brand_model` VALUES (1061532, 2, 'HTC 0PL31', 'HTC 0PL31', 106);
INSERT INTO `web_brand_model` VALUES (1061533, 2, 'HTC One E9 dual sim', 'HTC One E9 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061534, 2, 'HTC One E9PLUS dual sim', 'HTC One E9PLUS dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061535, 2, 'HTC D826sw', 'HTC D826sw', 106);
INSERT INTO `web_brand_model` VALUES (1061536, 2, 'HTC One E9s dual sim', 'HTC One E9s dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061537, 2, 'HTC_E9sx', 'HTC_E9sx', 106);
INSERT INTO `web_brand_model` VALUES (1061538, 2, 'HTC One', 'HTC One', 106);
INSERT INTO `web_brand_model` VALUES (1061539, 2, 'HTC M8Et', 'HTC M8Et', 106);
INSERT INTO `web_brand_model` VALUES (1061540, 2, 'HTC M8Ew', 'HTC M8Ew', 106);
INSERT INTO `web_brand_model` VALUES (1061541, 2, '0PJA10', '0PJA10', 106);
INSERT INTO `web_brand_model` VALUES (1061542, 2, 'HTC 0PJA10', 'HTC 0PJA10', 106);
INSERT INTO `web_brand_model` VALUES (1061543, 2, 'HTC One M9', 'HTC One M9', 106);
INSERT INTO `web_brand_model` VALUES (1061544, 2, 'HTC_0PJA10', 'HTC_0PJA10', 106);
INSERT INTO `web_brand_model` VALUES (1061545, 2, 'HTC_M9u', 'HTC_M9u', 106);
INSERT INTO `web_brand_model` VALUES (1061546, 2, 'HTC One M9', 'HTC One M9', 106);
INSERT INTO `web_brand_model` VALUES (1061547, 2, 'HTC One M9', 'HTC One M9', 106);
INSERT INTO `web_brand_model` VALUES (1061548, 2, '0PJA2', '0PJA2', 106);
INSERT INTO `web_brand_model` VALUES (1061549, 2, 'HTC One M9', 'HTC One M9', 106);
INSERT INTO `web_brand_model` VALUES (1061550, 2, 'HTC6535LRA', 'HTC6535LRA', 106);
INSERT INTO `web_brand_model` VALUES (1061551, 2, 'HTC6535LVW', 'HTC6535LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061552, 2, 'HTC 0PK71', 'HTC 0PK71', 106);
INSERT INTO `web_brand_model` VALUES (1061553, 2, 'HTC M9pt', 'HTC M9pt', 106);
INSERT INTO `web_brand_model` VALUES (1061554, 2, 'HTC One M9PLUS', 'HTC One M9PLUS', 106);
INSERT INTO `web_brand_model` VALUES (1061555, 2, 'HTC_M9pw', 'HTC_M9pw', 106);
INSERT INTO `web_brand_model` VALUES (1061556, 2, 'HTC 0PK71', 'HTC 0PK71', 106);
INSERT INTO `web_brand_model` VALUES (1061557, 2, 'HTC One M9PLUS_Prime Camera Edition', 'HTC One M9PLUS_Prime Camera Edition', 106);
INSERT INTO `web_brand_model` VALUES (1061558, 2, 'HTC One M9PLUS', 'HTC One M9PLUS', 106);
INSERT INTO `web_brand_model` VALUES (1061559, 2, 'HTC 0PLA1', 'HTC 0PLA1', 106);
INSERT INTO `web_brand_model` VALUES (1061560, 2, 'HTC One ME dual sim', 'HTC One ME dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061561, 2, 'HTC One S', 'HTC One S', 106);
INSERT INTO `web_brand_model` VALUES (1061562, 2, 'HTC VLE_U', 'HTC VLE_U', 106);
INSERT INTO `web_brand_model` VALUES (1061563, 2, 'HTC One S', 'HTC One S', 106);
INSERT INTO `web_brand_model` VALUES (1061564, 2, 'HTC Z560e', 'HTC Z560e', 106);
INSERT INTO `web_brand_model` VALUES (1061565, 2, 'HTC One S Special Edition', 'HTC One S Special Edition', 106);
INSERT INTO `web_brand_model` VALUES (1061566, 2, 'HTC 2PRG100', 'HTC 2PRG100', 106);
INSERT INTO `web_brand_model` VALUES (1061567, 2, 'HTC One S9', 'HTC One S9', 106);
INSERT INTO `web_brand_model` VALUES (1061568, 2, 'HTC_S9u', 'HTC_S9u', 106);
INSERT INTO `web_brand_model` VALUES (1061569, 2, 'HTC One SC', 'HTC One SC', 106);
INSERT INTO `web_brand_model` VALUES (1061570, 2, 'HTC One SC T528d', 'HTC One SC T528d', 106);
INSERT INTO `web_brand_model` VALUES (1061571, 2, 'C525c', 'C525c', 106);
INSERT INTO `web_brand_model` VALUES (1061572, 2, 'HTC One SV', 'HTC One SV', 106);
INSERT INTO `web_brand_model` VALUES (1061573, 2, 'HTC K2_UL', 'HTC K2_UL', 106);
INSERT INTO `web_brand_model` VALUES (1061574, 2, 'HTC One SV', 'HTC One SV', 106);
INSERT INTO `web_brand_model` VALUES (1061575, 2, 'HTC One SV', 'HTC One SV', 106);
INSERT INTO `web_brand_model` VALUES (1061576, 2, 'HTC One SV BLK', 'HTC One SV BLK', 106);
INSERT INTO `web_brand_model` VALUES (1061577, 2, 'HTC One V', 'HTC One V', 106);
INSERT INTO `web_brand_model` VALUES (1061578, 2, 'HTC ONE V', 'HTC ONE V', 106);
INSERT INTO `web_brand_model` VALUES (1061579, 2, 'HTC One V', 'HTC One V', 106);
INSERT INTO `web_brand_model` VALUES (1061580, 2, 'HTC One VX', 'HTC One VX', 106);
INSERT INTO `web_brand_model` VALUES (1061581, 2, 'HTC One X', 'HTC One X', 106);
INSERT INTO `web_brand_model` VALUES (1061582, 2, 'HTC S720e', 'HTC S720e', 106);
INSERT INTO `web_brand_model` VALUES (1061583, 2, 'HTC One X', 'HTC One X', 106);
INSERT INTO `web_brand_model` VALUES (1061584, 2, 'HTC One X+', 'HTC One X+', 106);
INSERT INTO `web_brand_model` VALUES (1061585, 2, 'HTC One X+', 'HTC One X+', 106);
INSERT INTO `web_brand_model` VALUES (1061586, 2, 'HTC 2PXH1', 'HTC 2PXH1', 106);
INSERT INTO `web_brand_model` VALUES (1061587, 2, 'HTC One X10', 'HTC One X10', 106);
INSERT INTO `web_brand_model` VALUES (1061588, 2, 'HTC 2PXH2', 'HTC 2PXH2', 106);
INSERT INTO `web_brand_model` VALUES (1061589, 2, 'HTC One X10', 'HTC One X10', 106);
INSERT INTO `web_brand_model` VALUES (1061590, 2, 'HTC_X10u', 'HTC_X10u', 106);
INSERT INTO `web_brand_model` VALUES (1061591, 2, 'HTC 2PXH3', 'HTC 2PXH3', 106);
INSERT INTO `web_brand_model` VALUES (1061592, 2, 'HTC 2PS5200', 'HTC 2PS5200', 106);
INSERT INTO `web_brand_model` VALUES (1061593, 2, 'HTC One X9 dual sim', 'HTC One X9 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061594, 2, 'HTC X9u', 'HTC X9u', 106);
INSERT INTO `web_brand_model` VALUES (1061595, 2, 'HTC_X9u', 'HTC_X9u', 106);
INSERT INTO `web_brand_model` VALUES (1061596, 2, 'HTC One X', 'HTC One X', 106);
INSERT INTO `web_brand_model` VALUES (1061597, 2, 'HTC One XL', 'HTC One XL', 106);
INSERT INTO `web_brand_model` VALUES (1061598, 2, 'HTC_One_XL', 'HTC_One_XL', 106);
INSERT INTO `web_brand_model` VALUES (1061599, 2, 'HTC EVA_UTL', 'HTC EVA_UTL', 106);
INSERT INTO `web_brand_model` VALUES (1061600, 2, 'HTC One max', 'HTC One max', 106);
INSERT INTO `web_brand_model` VALUES (1061601, 2, 'HTC_One_max', 'HTC_One_max', 106);
INSERT INTO `web_brand_model` VALUES (1061602, 2, 'HTC0P3P7', 'HTC0P3P7', 106);
INSERT INTO `web_brand_model` VALUES (1061603, 2, 'HTC One mini', 'HTC One mini', 106);
INSERT INTO `web_brand_model` VALUES (1061604, 2, 'HTC One mini', 'HTC One mini', 106);
INSERT INTO `web_brand_model` VALUES (1061605, 2, 'HTC_One_mini_601e', 'HTC_One_mini_601e', 106);
INSERT INTO `web_brand_model` VALUES (1061606, 2, 'HTC_PO582', 'HTC_PO582', 106);
INSERT INTO `web_brand_model` VALUES (1061607, 2, 'HTC One mini 2', 'HTC One mini 2', 106);
INSERT INTO `web_brand_model` VALUES (1061608, 2, 'HTC_M8MINx', 'HTC_M8MINx', 106);
INSERT INTO `web_brand_model` VALUES (1061609, 2, 'HTC_One_mini_2', 'HTC_One_mini_2', 106);
INSERT INTO `web_brand_model` VALUES (1061610, 2, 'HTC_One_mini_601e', 'HTC_One_mini_601e', 106);
INSERT INTO `web_brand_model` VALUES (1061611, 2, 'HTC6515LVW', 'HTC6515LVW', 106);
INSERT INTO `web_brand_model` VALUES (1061612, 2, 'HTC One_E8', 'HTC One_E8', 106);
INSERT INTO `web_brand_model` VALUES (1061613, 2, 'HTC One X', 'HTC One X', 106);
INSERT INTO `web_brand_model` VALUES (1061614, 2, 'HTC PO091', 'HTC PO091', 106);
INSERT INTO `web_brand_model` VALUES (1061615, 2, 'HTC PG09410', 'HTC PG09410', 106);
INSERT INTO `web_brand_model` VALUES (1061616, 2, 'HTC-P715a', 'HTC-P715a', 106);
INSERT INTO `web_brand_model` VALUES (1061617, 2, 'HTC Rhyme S510b', 'HTC Rhyme S510b', 106);
INSERT INTO `web_brand_model` VALUES (1061618, 2, 'HTC S720e', 'HTC S720e', 106);
INSERT INTO `web_brand_model` VALUES (1061619, 2, 'HTC Salsa C510b', 'HTC Salsa C510b', 106);
INSERT INTO `web_brand_model` VALUES (1061620, 2, 'HTC Salsa C510e', 'HTC Salsa C510e', 106);
INSERT INTO `web_brand_model` VALUES (1061621, 2, 'HTC Sensation', 'HTC Sensation', 106);
INSERT INTO `web_brand_model` VALUES (1061622, 2, 'HTC Sensation 4G', 'HTC Sensation 4G', 106);
INSERT INTO `web_brand_model` VALUES (1061623, 2, 'HTC Sensation XE with Beats Audio', 'HTC Sensation XE with Beats Audio', 106);
INSERT INTO `web_brand_model` VALUES (1061624, 2, 'HTC Sensation XE with Beats Audio Z715a', 'HTC Sensation XE with Beats Audio Z715a', 106);
INSERT INTO `web_brand_model` VALUES (1061625, 2, 'HTC Sensation XE with Beats Audio Z715e', 'HTC Sensation XE with Beats Audio Z715e', 106);
INSERT INTO `web_brand_model` VALUES (1061626, 2, 'HTC Sensation Z710a', 'HTC Sensation Z710a', 106);
INSERT INTO `web_brand_model` VALUES (1061627, 2, 'HTC Sensation Z710e', 'HTC Sensation Z710e', 106);
INSERT INTO `web_brand_model` VALUES (1061628, 2, 'HTC-Z710a', 'HTC-Z710a', 106);
INSERT INTO `web_brand_model` VALUES (1061629, 2, 'HTC Sensation XL with Beats Audio X315b', 'HTC Sensation XL with Beats Audio X315b', 106);
INSERT INTO `web_brand_model` VALUES (1061630, 2, 'HTC Sensation XL with Beats Audio X315e', 'HTC Sensation XL with Beats Audio X315e', 106);
INSERT INTO `web_brand_model` VALUES (1061631, 2, 'HTC-X315E', 'HTC-X315E', 106);
INSERT INTO `web_brand_model` VALUES (1061632, 2, 'Sensation XL with Beats Audio', 'Sensation XL with Beats Audio', 106);
INSERT INTO `web_brand_model` VALUES (1061633, 2, 'HTC T329d', 'HTC T329d', 106);
INSERT INTO `web_brand_model` VALUES (1061634, 2, 'HTC Desire L dual sim', 'HTC Desire L dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061635, 2, 'HTC 2PQ910', 'HTC 2PQ910', 106);
INSERT INTO `web_brand_model` VALUES (1061636, 2, 'ADR6400L', 'ADR6400L', 106);
INSERT INTO `web_brand_model` VALUES (1061637, 2, 'HTC Mecha', 'HTC Mecha', 106);
INSERT INTO `web_brand_model` VALUES (1061638, 2, 'HTC U Play', 'HTC U Play', 106);
INSERT INTO `web_brand_model` VALUES (1061639, 2, 'HTC_U-2u', 'HTC_U-2u', 106);
INSERT INTO `web_brand_model` VALUES (1061640, 2, 'HTC 2PZM3', 'HTC 2PZM3', 106);
INSERT INTO `web_brand_model` VALUES (1061641, 2, 'HTC U Play', 'HTC U Play', 106);
INSERT INTO `web_brand_model` VALUES (1061642, 2, 'HTC 2PWD1', 'HTC 2PWD1', 106);
INSERT INTO `web_brand_model` VALUES (1061643, 2, 'HTC U-1w', 'HTC U-1w', 106);
INSERT INTO `web_brand_model` VALUES (1061644, 2, 'HTC U Ultra', 'HTC U Ultra', 106);
INSERT INTO `web_brand_model` VALUES (1061645, 2, 'HTC_U-1u', 'HTC_U-1u', 106);
INSERT INTO `web_brand_model` VALUES (1061646, 2, 'HTC 2PZF1', 'HTC 2PZF1', 106);
INSERT INTO `web_brand_model` VALUES (1061647, 2, 'HTC U Ultra', 'HTC U Ultra', 106);
INSERT INTO `web_brand_model` VALUES (1061648, 2, 'HTC U-3w', 'HTC U-3w', 106);
INSERT INTO `web_brand_model` VALUES (1061649, 2, 'HTC U11', 'HTC U11', 106);
INSERT INTO `web_brand_model` VALUES (1061650, 2, 'HTC_U-3u', 'HTC_U-3u', 106);
INSERT INTO `web_brand_model` VALUES (1061651, 2, 'HTC 2PZC100', 'HTC 2PZC100', 106);
INSERT INTO `web_brand_model` VALUES (1061652, 2, 'HTC U11', 'HTC U11', 106);
INSERT INTO `web_brand_model` VALUES (1061653, 2, '601HT', '601HT', 106);
INSERT INTO `web_brand_model` VALUES (1061654, 2, 'HTC U11', 'HTC U11', 106);
INSERT INTO `web_brand_model` VALUES (1061655, 2, 'HTV33', 'HTV33', 106);
INSERT INTO `web_brand_model` VALUES (1061656, 2, '2PZC5', '2PZC5', 106);
INSERT INTO `web_brand_model` VALUES (1061657, 2, 'HTC U11', 'HTC U11', 106);
INSERT INTO `web_brand_model` VALUES (1061658, 2, 'HTC U11 Life', 'HTC U11 Life', 106);
INSERT INTO `web_brand_model` VALUES (1061659, 2, 'HTC U11 life', 'HTC U11 life', 106);
INSERT INTO `web_brand_model` VALUES (1061660, 2, 'HTC 2Q55300', 'HTC 2Q55300', 106);
INSERT INTO `web_brand_model` VALUES (1061661, 2, 'HTC 2Q6E1', 'HTC 2Q6E1', 106);
INSERT INTO `web_brand_model` VALUES (1061662, 2, 'HTC U12 life', 'HTC U12 life', 106);
INSERT INTO `web_brand_model` VALUES (1061663, 2, 'HTC 2Q551', 'HTC 2Q551', 106);
INSERT INTO `web_brand_model` VALUES (1061664, 2, 'HTC 2Q551+', 'HTC 2Q551+', 106);
INSERT INTO `web_brand_model` VALUES (1061665, 2, 'HTC 2Q55100', 'HTC 2Q55100', 106);
INSERT INTO `web_brand_model` VALUES (1061666, 2, 'HTC U12+', 'HTC U12+', 106);
INSERT INTO `web_brand_model` VALUES (1061667, 2, 'HTC 2Q552', 'HTC 2Q552', 106);
INSERT INTO `web_brand_model` VALUES (1061668, 2, 'HTC U12+', 'HTC U12+', 106);
INSERT INTO `web_brand_model` VALUES (1061669, 2, 'HTC U12+', 'HTC U12+', 106);
INSERT INTO `web_brand_model` VALUES (1061670, 2, 'HTC PH39100', 'HTC PH39100', 106);
INSERT INTO `web_brand_model` VALUES (1061671, 2, 'HTC Raider X710e', 'HTC Raider X710e', 106);
INSERT INTO `web_brand_model` VALUES (1061672, 2, 'HTC Velocity 4G', 'HTC Velocity 4G', 106);
INSERT INTO `web_brand_model` VALUES (1061673, 2, 'HTC Velocity 4G X710s', 'HTC Velocity 4G X710s', 106);
INSERT INTO `web_brand_model` VALUES (1061674, 2, 'HTC-X710a', 'HTC-X710a', 106);
INSERT INTO `web_brand_model` VALUES (1061675, 2, 'HTC WF5w', 'HTC WF5w', 106);
INSERT INTO `web_brand_model` VALUES (1061676, 2, 'HTC Wildfire', 'HTC Wildfire', 106);
INSERT INTO `web_brand_model` VALUES (1061677, 2, 'HTC Bee', 'HTC Bee', 106);
INSERT INTO `web_brand_model` VALUES (1061678, 2, 'HTC Wildfire', 'HTC Wildfire', 106);
INSERT INTO `web_brand_model` VALUES (1061679, 2, 'Wildfire E', 'Wildfire E', 106);
INSERT INTO `web_brand_model` VALUES (1061680, 2, 'Wildfire E1', 'Wildfire E1', 106);
INSERT INTO `web_brand_model` VALUES (1061681, 2, 'Wildfire E1 Plus', 'Wildfire E1 Plus', 106);
INSERT INTO `web_brand_model` VALUES (1061682, 2, 'HTC Wildfire S', 'HTC Wildfire S', 106);
INSERT INTO `web_brand_model` VALUES (1061683, 2, 'HTC Wildfire S A510b', 'HTC Wildfire S A510b', 106);
INSERT INTO `web_brand_model` VALUES (1061684, 2, 'HTC Wildfire S A510e', 'HTC Wildfire S A510e', 106);
INSERT INTO `web_brand_model` VALUES (1061685, 2, 'HTC-A510a', 'HTC-A510a', 106);
INSERT INTO `web_brand_model` VALUES (1061686, 2, 'HTC Wildfire S A515c', 'HTC Wildfire S A515c', 106);
INSERT INTO `web_brand_model` VALUES (1061687, 2, 'HTC-PG762', 'HTC-PG762', 106);
INSERT INTO `web_brand_model` VALUES (1061688, 2, 'USCCADR6230US', 'USCCADR6230US', 106);
INSERT INTO `web_brand_model` VALUES (1061689, 2, 'X2-HT', 'X2-HT', 106);
INSERT INTO `web_brand_model` VALUES (1061690, 2, 'HTC Desire 400 dual sim', 'HTC Desire 400 dual sim', 106);
INSERT INTO `web_brand_model` VALUES (1061691, 2, 'HTC 608t', 'HTC 608t', 106);
INSERT INTO `web_brand_model` VALUES (1061692, 2, 'HTC Desire 610', 'HTC Desire 610', 106);
INSERT INTO `web_brand_model` VALUES (1061693, 2, 'HTC Desire X', 'HTC Desire X', 106);
INSERT INTO `web_brand_model` VALUES (1061694, 2, 'HTC first', 'HTC first', 106);
INSERT INTO `web_brand_model` VALUES (1061695, 2, 'HTC Magic', 'HTC Magic', 106);
INSERT INTO `web_brand_model` VALUES (1061696, 2, 'T-Mobile myTouch 3G', 'T-Mobile myTouch 3G', 106);
INSERT INTO `web_brand_model` VALUES (1061697, 2, 'T-Mobile myTouch 3G Slide', 'T-Mobile myTouch 3G Slide', 106);
INSERT INTO `web_brand_model` VALUES (1061698, 2, 'HTC Glacier', 'HTC Glacier', 106);
INSERT INTO `web_brand_model` VALUES (1061699, 2, 'HTC Panache', 'HTC Panache', 106);
INSERT INTO `web_brand_model` VALUES (1061700, 2, 'myTouch_4G_Slide', 'myTouch_4G_Slide', 106);
INSERT INTO `web_brand_model` VALUES (1161259, 2, '1100', '1100', 116);
INSERT INTO `web_brand_model` VALUES (1161260, 2, '1105', '1105', 116);
INSERT INTO `web_brand_model` VALUES (1161261, 2, '1107', '1107', 116);
INSERT INTO `web_brand_model` VALUES (1161262, 2, '1201', '1201', 116);
INSERT INTO `web_brand_model` VALUES (1161263, 2, '1206', '1206', 116);
INSERT INTO `web_brand_model` VALUES (1161264, 2, '3000', '3000', 116);
INSERT INTO `web_brand_model` VALUES (1161265, 2, '3001', '3001', 116);
INSERT INTO `web_brand_model` VALUES (1161266, 2, '3005', '3005', 116);
INSERT INTO `web_brand_model` VALUES (1161267, 2, '3006', '3006', 116);
INSERT INTO `web_brand_model` VALUES (1161268, 2, '3007', '3007', 116);
INSERT INTO `web_brand_model` VALUES (1161269, 2, '3008', '3008', 116);
INSERT INTO `web_brand_model` VALUES (1161270, 2, 'A11', 'A11', 116);
INSERT INTO `web_brand_model` VALUES (1161271, 2, 'PCHM10', 'PCHM10', 116);
INSERT INTO `web_brand_model` VALUES (1161272, 2, 'PCHT10', 'PCHT10', 116);
INSERT INTO `web_brand_model` VALUES (1161273, 2, 'A11f', 'A11f', 116);
INSERT INTO `web_brand_model` VALUES (1161274, 2, 'PCHM00', 'PCHM00', 116);
INSERT INTO `web_brand_model` VALUES (1161275, 2, 'A11t', 'A11t', 116);
INSERT INTO `web_brand_model` VALUES (1161276, 2, 'A11w', 'A11w', 116);
INSERT INTO `web_brand_model` VALUES (1161277, 2, 'PCHM30', 'PCHM30', 116);
INSERT INTO `web_brand_model` VALUES (1161278, 2, 'PCHT30', 'PCHT30', 116);
INSERT INTO `web_brand_model` VALUES (1161279, 2, 'A31t', 'A31t', 116);
INSERT INTO `web_brand_model` VALUES (1161280, 2, 'A1601', 'A1601', 116);
INSERT INTO `web_brand_model` VALUES (1161281, 2, 'A1601fw', 'A1601fw', 116);
INSERT INTO `web_brand_model` VALUES (1161282, 2, 'A1601fw', 'A1601fw', 116);
INSERT INTO `web_brand_model` VALUES (1161283, 2, 'A1603', 'A1603', 116);
INSERT INTO `web_brand_model` VALUES (1161284, 2, 'CPH1923', 'CPH1923', 116);
INSERT INTO `web_brand_model` VALUES (1161285, 2, 'CPH1837', 'CPH1837', 116);
INSERT INTO `web_brand_model` VALUES (1161286, 2, 'A31c', 'A31c', 116);
INSERT INTO `web_brand_model` VALUES (1161287, 2, 'A31u', 'A31u', 116);
INSERT INTO `web_brand_model` VALUES (1161288, 2, 'A33', 'A33', 116);
INSERT INTO `web_brand_model` VALUES (1161289, 2, 'A33f', 'A33f', 116);
INSERT INTO `web_brand_model` VALUES (1161290, 2, 'A33fw', 'A33fw', 116);
INSERT INTO `web_brand_model` VALUES (1161291, 2, 'A33fw', 'A33fw', 116);
INSERT INTO `web_brand_model` VALUES (1161292, 2, 'OPPO A33m', 'OPPO A33m', 116);
INSERT INTO `web_brand_model` VALUES (1161293, 2, 'A33t', 'A33t', 116);
INSERT INTO `web_brand_model` VALUES (1161294, 2, 'A33w', 'A33w', 116);
INSERT INTO `web_brand_model` VALUES (1161295, 2, 'OPPO A35', 'OPPO A35', 116);
INSERT INTO `web_brand_model` VALUES (1161296, 2, 'OPPO A37', 'OPPO A37', 116);
INSERT INTO `web_brand_model` VALUES (1161297, 2, 'OPPO A37m', 'OPPO A37m', 116);
INSERT INTO `web_brand_model` VALUES (1161298, 2, 'A37f', 'A37f', 116);
INSERT INTO `web_brand_model` VALUES (1161299, 2, 'A37fw', 'A37fw', 116);
INSERT INTO `web_brand_model` VALUES (1161300, 2, 'A37fw', 'A37fw', 116);
INSERT INTO `web_brand_model` VALUES (1161301, 2, 'A37fw', 'A37fw', 116);
INSERT INTO `web_brand_model` VALUES (1161302, 2, 'A37f', 'A37f', 116);
INSERT INTO `web_brand_model` VALUES (1161303, 2, 'OPPO A37m', 'OPPO A37m', 116);
INSERT INTO `web_brand_model` VALUES (1161304, 2, 'OPPO A37t', 'OPPO A37t', 116);
INSERT INTO `web_brand_model` VALUES (1161305, 2, 'OPPO A37tm', 'OPPO A37tm', 116);
INSERT INTO `web_brand_model` VALUES (1161306, 2, 'OPPO A39', 'OPPO A39', 116);
INSERT INTO `web_brand_model` VALUES (1161307, 2, 'OPPO A39m', 'OPPO A39m', 116);
INSERT INTO `web_brand_model` VALUES (1161308, 2, 'OPPO A39t', 'OPPO A39t', 116);
INSERT INTO `web_brand_model` VALUES (1161309, 2, 'OPPO A39tm', 'OPPO A39tm', 116);
INSERT INTO `web_brand_model` VALUES (1161310, 2, 'CPH1803', 'CPH1803', 116);
INSERT INTO `web_brand_model` VALUES (1161311, 2, 'CPH1853', 'CPH1853', 116);
INSERT INTO `web_brand_model` VALUES (1161312, 2, 'PADM00', 'PADM00', 116);
INSERT INTO `web_brand_model` VALUES (1161313, 2, 'PADT00', 'PADT00', 116);
INSERT INTO `web_brand_model` VALUES (1161314, 2, 'CPH1809', 'CPH1809', 116);
INSERT INTO `web_brand_model` VALUES (1161315, 2, 'CPH1931', 'CPH1931', 116);
INSERT INTO `web_brand_model` VALUES (1161316, 2, 'CPH1933', 'CPH1933', 116);
INSERT INTO `web_brand_model` VALUES (1161317, 2, 'CPH1943', 'CPH1943', 116);
INSERT INTO `web_brand_model` VALUES (1161318, 2, 'Lava A51', 'Lava A51', 116);
INSERT INTO `web_brand_model` VALUES (1161319, 2, 'A51f', 'A51f', 116);
INSERT INTO `web_brand_model` VALUES (1161320, 2, 'A51f', 'A51f', 116);
INSERT INTO `web_brand_model` VALUES (1161321, 2, 'A51kc', 'A51kc', 116);
INSERT INTO `web_brand_model` VALUES (1161322, 2, 'A51w', 'A51w', 116);
INSERT INTO `web_brand_model` VALUES (1161323, 2, 'CPH2061', 'CPH2061', 116);
INSERT INTO `web_brand_model` VALUES (1161324, 2, 'CPH2069', 'CPH2069', 116);
INSERT INTO `web_brand_model` VALUES (1161325, 2, 'PDAM10', 'PDAM10', 116);
INSERT INTO `web_brand_model` VALUES (1161326, 2, 'OPPO A53', 'OPPO A53', 116);
INSERT INTO `web_brand_model` VALUES (1161327, 2, 'A53f', 'A53f', 116);
INSERT INTO `web_brand_model` VALUES (1161328, 2, 'A53fw', 'A53fw', 116);
INSERT INTO `web_brand_model` VALUES (1161329, 2, 'OPPO A53m', 'OPPO A53m', 116);
INSERT INTO `web_brand_model` VALUES (1161330, 2, 'A53w', 'A53w', 116);
INSERT INTO `web_brand_model` VALUES (1161331, 2, 'OPPO A57t', 'OPPO A57t', 116);
INSERT INTO `web_brand_model` VALUES (1161332, 2, 'OPPO A57t', 'OPPO A57t', 116);
INSERT INTO `web_brand_model` VALUES (1161333, 2, 'OPPO A59', 'OPPO A59', 116);
INSERT INTO `web_brand_model` VALUES (1161334, 2, 'OPPO A59m', 'OPPO A59m', 116);
INSERT INTO `web_brand_model` VALUES (1161335, 2, 'OPPO A59s', 'OPPO A59s', 116);
INSERT INTO `web_brand_model` VALUES (1161336, 2, 'OPPO A59m', 'OPPO A59m', 116);
INSERT INTO `web_brand_model` VALUES (1161337, 2, 'OPPO A59st', 'OPPO A59st', 116);
INSERT INTO `web_brand_model` VALUES (1161338, 2, 'OPPO A59t', 'OPPO A59t', 116);
INSERT INTO `web_brand_model` VALUES (1161339, 2, 'OPPO A59tm', 'OPPO A59tm', 116);
INSERT INTO `web_brand_model` VALUES (1161340, 2, 'CPH1901', 'CPH1901', 116);
INSERT INTO `web_brand_model` VALUES (1161341, 2, 'CPH1905', 'CPH1905', 116);
INSERT INTO `web_brand_model` VALUES (1161342, 2, 'CPH2067', 'CPH2067', 116);
INSERT INTO `web_brand_model` VALUES (1161343, 2, 'OPPO A73t', 'OPPO A73t', 116);
INSERT INTO `web_brand_model` VALUES (1161344, 2, 'OPPO A73t', 'OPPO A73t', 116);
INSERT INTO `web_brand_model` VALUES (1161345, 2, 'OPPO A77t', 'OPPO A77t', 116);
INSERT INTO `web_brand_model` VALUES (1161346, 2, 'OPPO A79k', 'OPPO A79k', 116);
INSERT INTO `web_brand_model` VALUES (1161347, 2, 'OPPO A79kt', 'OPPO A79kt', 116);
INSERT INTO `web_brand_model` VALUES (1161348, 2, 'OPPO A79t', 'OPPO A79t', 116);
INSERT INTO `web_brand_model` VALUES (1161349, 2, 'OPPO A79t', 'OPPO A79t', 116);
INSERT INTO `web_brand_model` VALUES (1161350, 2, 'PCDT00', 'PCDT00', 116);
INSERT INTO `web_brand_model` VALUES (1161351, 2, 'PBBM00', 'PBBM00', 116);
INSERT INTO `web_brand_model` VALUES (1161352, 2, 'OPPO A83t', 'OPPO A83t', 116);
INSERT INTO `web_brand_model` VALUES (1161353, 2, 'CPH1937', 'CPH1937', 116);
INSERT INTO `web_brand_model` VALUES (1161354, 2, 'CPH1941', 'CPH1941', 116);
INSERT INTO `web_brand_model` VALUES (1161355, 2, 'PCAM10', 'PCAM10', 116);
INSERT INTO `web_brand_model` VALUES (1161356, 2, 'PCAT10', 'PCAT10', 116);
INSERT INTO `web_brand_model` VALUES (1161357, 2, 'PCPM00', 'PCPM00', 116);
INSERT INTO `web_brand_model` VALUES (1161358, 2, 'CPH2059', 'CPH2059', 116);
INSERT INTO `web_brand_model` VALUES (1161359, 2, 'PCEM00', 'PCEM00', 116);
INSERT INTO `web_brand_model` VALUES (1161360, 2, 'PCET00', 'PCET00', 116);
INSERT INTO `web_brand_model` VALUES (1161361, 2, 'CPH1920', 'CPH1920', 116);
INSERT INTO `web_brand_model` VALUES (1161362, 2, 'CPH1903', 'CPH1903', 116);
INSERT INTO `web_brand_model` VALUES (1161363, 2, 'CPH1705fw', 'CPH1705fw', 116);
INSERT INTO `web_brand_model` VALUES (1161364, 2, 'CPH1605', 'CPH1605', 116);
INSERT INTO `web_brand_model` VALUES (1161365, 2, 'OPPO CPH1605', 'OPPO CPH1605', 116);
INSERT INTO `web_brand_model` VALUES (1161366, 2, 'CPH1605fw', 'CPH1605fw', 116);
INSERT INTO `web_brand_model` VALUES (1161367, 2, 'CPH1609', 'CPH1609', 116);
INSERT INTO `web_brand_model` VALUES (1161368, 2, 'CPH1609fw', 'CPH1609fw', 116);
INSERT INTO `web_brand_model` VALUES (1161369, 2, 'CPH1613', 'CPH1613', 116);
INSERT INTO `web_brand_model` VALUES (1161370, 2, 'CPH1613fw', 'CPH1613fw', 116);
INSERT INTO `web_brand_model` VALUES (1161371, 2, 'CPH1701', 'CPH1701', 116);
INSERT INTO `web_brand_model` VALUES (1161372, 2, 'CPH1701fw', 'CPH1701fw', 116);
INSERT INTO `web_brand_model` VALUES (1161373, 2, 'CPH1705', 'CPH1705', 116);
INSERT INTO `web_brand_model` VALUES (1161374, 2, 'CPH1707', 'CPH1707', 116);
INSERT INTO `web_brand_model` VALUES (1161375, 2, 'CPH1707fw', 'CPH1707fw', 116);
INSERT INTO `web_brand_model` VALUES (1161376, 2, 'CPH1715', 'CPH1715', 116);
INSERT INTO `web_brand_model` VALUES (1161377, 2, 'CPH1717', 'CPH1717', 116);
INSERT INTO `web_brand_model` VALUES (1161378, 2, 'CPH1719', 'CPH1719', 116);
INSERT INTO `web_brand_model` VALUES (1161379, 2, 'CPH1721', 'CPH1721', 116);
INSERT INTO `web_brand_model` VALUES (1161380, 2, 'CPH1723', 'CPH1723', 116);
INSERT INTO `web_brand_model` VALUES (1161381, 2, 'CPH1725', 'CPH1725', 116);
INSERT INTO `web_brand_model` VALUES (1161382, 2, 'CPH1727', 'CPH1727', 116);
INSERT INTO `web_brand_model` VALUES (1161383, 2, 'CPH1729', 'CPH1729', 116);
INSERT INTO `web_brand_model` VALUES (1161384, 2, 'CPH1801', 'CPH1801', 116);
INSERT INTO `web_brand_model` VALUES (1161385, 2, 'CPH1803', 'CPH1803', 116);
INSERT INTO `web_brand_model` VALUES (1161386, 2, 'CPH1805', 'CPH1805', 116);
INSERT INTO `web_brand_model` VALUES (1161387, 2, 'CPH1807', 'CPH1807', 116);
INSERT INTO `web_brand_model` VALUES (1161388, 2, 'CPH1808', 'CPH1808', 116);
INSERT INTO `web_brand_model` VALUES (1161389, 2, 'CPH1827', 'CPH1827', 116);
INSERT INTO `web_brand_model` VALUES (1161390, 2, 'CPH1851', 'CPH1851', 116);
INSERT INTO `web_brand_model` VALUES (1161391, 2, 'CPH1853', 'CPH1853', 116);
INSERT INTO `web_brand_model` VALUES (1161392, 2, 'CPH1893', 'CPH1893', 116);
INSERT INTO `web_brand_model` VALUES (1161393, 2, 'CPH1893', 'CPH1893', 116);
INSERT INTO `web_brand_model` VALUES (1161394, 2, 'CPH1903', 'CPH1903', 116);
INSERT INTO `web_brand_model` VALUES (1161395, 2, 'CPH1909', 'CPH1909', 116);
INSERT INTO `web_brand_model` VALUES (1161396, 2, 'CPH1911', 'CPH1911', 116);
INSERT INTO `web_brand_model` VALUES (1161397, 2, 'CPH1913', 'CPH1913', 116);
INSERT INTO `web_brand_model` VALUES (1161398, 2, 'CPH1915', 'CPH1915', 116);
INSERT INTO `web_brand_model` VALUES (1161399, 2, 'CPH1969', 'CPH1969', 116);
INSERT INTO `web_brand_model` VALUES (1161400, 2, 'CPH1987', 'CPH1987', 116);
INSERT INTO `web_brand_model` VALUES (1161401, 2, 'F1f', 'F1f', 116);
INSERT INTO `web_brand_model` VALUES (1161402, 2, 'F1fw', 'F1fw', 116);
INSERT INTO `web_brand_model` VALUES (1161403, 2, 'F1w', 'F1w', 116);
INSERT INTO `web_brand_model` VALUES (1161404, 2, 'F1f', 'F1f', 116);
INSERT INTO `web_brand_model` VALUES (1161405, 2, 'F1fw', 'F1fw', 116);
INSERT INTO `web_brand_model` VALUES (1161406, 2, 'F1f', 'F1f', 116);
INSERT INTO `web_brand_model` VALUES (1161407, 2, 'F1w', 'F1w', 116);
INSERT INTO `web_brand_model` VALUES (1161408, 2, 'CPH1819', 'CPH1819', 116);
INSERT INTO `web_brand_model` VALUES (1161409, 2, 'CPH1821', 'CPH1821', 116);
INSERT INTO `web_brand_model` VALUES (1161410, 2, 'CPH1823', 'CPH1823', 116);
INSERT INTO `web_brand_model` VALUES (1161411, 2, 'CPH1825', 'CPH1825', 116);
INSERT INTO `web_brand_model` VALUES (1161412, 2, 'CPH1881', 'CPH1881', 116);
INSERT INTO `web_brand_model` VALUES (1161413, 2, 'X909', 'X909', 116);
INSERT INTO `web_brand_model` VALUES (1161414, 2, 'CPH1871', 'CPH1871', 116);
INSERT INTO `web_brand_model` VALUES (1161415, 2, 'CPH1875', 'CPH1875', 116);
INSERT INTO `web_brand_model` VALUES (1161416, 2, 'PAFM00', 'PAFM00', 116);
INSERT INTO `web_brand_model` VALUES (1161417, 2, 'PAFT00', 'PAFT00', 116);
INSERT INTO `web_brand_model` VALUES (1161418, 2, 'PAHM00', 'PAHM00', 116);
INSERT INTO `web_brand_model` VALUES (1161419, 2, 'CPH2023', 'CPH2023', 116);
INSERT INTO `web_brand_model` VALUES (1161420, 2, 'CPH2025', 'CPH2025', 116);
INSERT INTO `web_brand_model` VALUES (1161421, 2, 'PDEM30', 'PDEM30', 116);
INSERT INTO `web_brand_model` VALUES (1161422, 2, 'PDEM10', 'PDEM10', 116);
INSERT INTO `web_brand_model` VALUES (1161423, 2, 'PDET10', 'PDET10', 116);
INSERT INTO `web_brand_model` VALUES (1161424, 2, 'X909', 'X909', 116);
INSERT INTO `web_brand_model` VALUES (1161425, 2, 'X909T', 'X909T', 116);
INSERT INTO `web_brand_model` VALUES (1161426, 2, 'PCGM00', 'PCGM00', 116);
INSERT INTO `web_brand_model` VALUES (1161427, 2, 'PCGT00', 'PCGT00', 116);
INSERT INTO `web_brand_model` VALUES (1161428, 2, 'CPH1955', 'CPH1955', 116);
INSERT INTO `web_brand_model` VALUES (1161429, 2, 'PCNM00', 'PCNM00', 116);
INSERT INTO `web_brand_model` VALUES (1161430, 2, 'N1', 'N1', 116);
INSERT INTO `web_brand_model` VALUES (1161431, 2, 'N5111', 'N5111', 116);
INSERT INTO `web_brand_model` VALUES (1161432, 2, 'N5116', 'N5116', 116);
INSERT INTO `web_brand_model` VALUES (1161433, 2, 'N1T', 'N1T', 116);
INSERT INTO `web_brand_model` VALUES (1161434, 2, 'N1W', 'N1W', 116);
INSERT INTO `web_brand_model` VALUES (1161435, 2, 'N5206', 'N5206', 116);
INSERT INTO `web_brand_model` VALUES (1161436, 2, 'N5209', 'N5209', 116);
INSERT INTO `web_brand_model` VALUES (1161437, 2, 'N5110', 'N5110', 116);
INSERT INTO `web_brand_model` VALUES (1161438, 2, 'N5117', 'N5117', 116);
INSERT INTO `web_brand_model` VALUES (1161439, 2, 'R1011', 'R1011', 116);
INSERT INTO `web_brand_model` VALUES (1161440, 2, 'R1011', 'R1011', 116);
INSERT INTO `web_brand_model` VALUES (1161441, 2, 'OPPO R11t', 'OPPO R11t', 116);
INSERT INTO `web_brand_model` VALUES (1161442, 2, 'OPPO R11 Plus', 'OPPO R11 Plus', 116);
INSERT INTO `web_brand_model` VALUES (1161443, 2, 'OPPO R11 Plusk', 'OPPO R11 Plusk', 116);
INSERT INTO `web_brand_model` VALUES (1161444, 2, 'OPPO R11 Pluskt', 'OPPO R11 Pluskt', 116);
INSERT INTO `web_brand_model` VALUES (1161445, 2, 'OPPO R11 Plust', 'OPPO R11 Plust', 116);
INSERT INTO `web_brand_model` VALUES (1161446, 2, 'OPPO R11s', 'OPPO R11s', 116);
INSERT INTO `web_brand_model` VALUES (1161447, 2, 'OPPO R11s Plus', 'OPPO R11s Plus', 116);
INSERT INTO `web_brand_model` VALUES (1161448, 2, 'OPPO R11s Plust', 'OPPO R11s Plust', 116);
INSERT INTO `web_brand_model` VALUES (1161449, 2, 'OPPO R11st', 'OPPO R11st', 116);
INSERT INTO `web_brand_model` VALUES (1161450, 2, 'CPH1835', 'CPH1835', 116);
INSERT INTO `web_brand_model` VALUES (1161451, 2, 'CPH1831', 'CPH1831', 116);
INSERT INTO `web_brand_model` VALUES (1161452, 2, 'CPH1833', 'CPH1833', 116);
INSERT INTO `web_brand_model` VALUES (1161453, 2, 'PAAT00', 'PAAT00', 116);
INSERT INTO `web_brand_model` VALUES (1161454, 2, 'CPH1879', 'CPH1879', 116);
INSERT INTO `web_brand_model` VALUES (1161455, 2, 'CPH1877', 'CPH1877', 116);
INSERT INTO `web_brand_model` VALUES (1161456, 2, 'R6006', 'R6006', 116);
INSERT INTO `web_brand_model` VALUES (1161457, 2, 'R7kf', 'R7kf', 116);
INSERT INTO `web_brand_model` VALUES (1161458, 2, 'R7Plus', 'R7Plus', 116);
INSERT INTO `web_brand_model` VALUES (1161459, 2, 'R7plusf', 'R7plusf', 116);
INSERT INTO `web_brand_model` VALUES (1161460, 2, 'R7Plusm', 'R7Plusm', 116);
INSERT INTO `web_brand_model` VALUES (1161461, 2, 'R7plusf', 'R7plusf', 116);
INSERT INTO `web_brand_model` VALUES (1161462, 2, 'R7Plust', 'R7Plust', 116);
INSERT INTO `web_brand_model` VALUES (1161463, 2, 'R7c', 'R7c', 116);
INSERT INTO `web_brand_model` VALUES (1161464, 2, 'R7f', 'R7f', 116);
INSERT INTO `web_brand_model` VALUES (1161465, 2, 'R7g', 'R7g', 116);
INSERT INTO `web_brand_model` VALUES (1161466, 2, 'R7kc', 'R7kc', 116);
INSERT INTO `web_brand_model` VALUES (1161467, 2, 'R7kf', 'R7kf', 116);
INSERT INTO `web_brand_model` VALUES (1161468, 2, 'R7kt', 'R7kt', 116);
INSERT INTO `web_brand_model` VALUES (1161469, 2, 'OPPO R7s', 'OPPO R7s', 116);
INSERT INTO `web_brand_model` VALUES (1161470, 2, 'R7s', 'R7s', 116);
INSERT INTO `web_brand_model` VALUES (1161471, 2, 'OPPO R7sPlus', 'OPPO R7sPlus', 116);
INSERT INTO `web_brand_model` VALUES (1161472, 2, 'R7sf', 'R7sf', 116);
INSERT INTO `web_brand_model` VALUES (1161473, 2, 'R7sf', 'R7sf', 116);
INSERT INTO `web_brand_model` VALUES (1161474, 2, 'R7sm', 'R7sm', 116);
INSERT INTO `web_brand_model` VALUES (1161475, 2, 'R7st', 'R7st', 116);
INSERT INTO `web_brand_model` VALUES (1161476, 2, 'R7t', 'R7t', 116);
INSERT INTO `web_brand_model` VALUES (1161477, 2, 'R8001', 'R8001', 116);
INSERT INTO `web_brand_model` VALUES (1161478, 2, 'R8006', 'R8006', 116);
INSERT INTO `web_brand_model` VALUES (1161479, 2, 'R815', 'R815', 116);
INSERT INTO `web_brand_model` VALUES (1161480, 2, 'R819', 'R819', 116);
INSERT INTO `web_brand_model` VALUES (1161481, 2, 'R8201', 'R8201', 116);
INSERT INTO `web_brand_model` VALUES (1161482, 2, 'R821', 'R821', 116);
INSERT INTO `web_brand_model` VALUES (1161483, 2, 'R823T', 'R823T', 116);
INSERT INTO `web_brand_model` VALUES (1161484, 2, 'R829T', 'R829T', 116);
INSERT INTO `web_brand_model` VALUES (1161485, 2, 'R831', 'R831', 116);
INSERT INTO `web_brand_model` VALUES (1161486, 2, 'R831K', 'R831K', 116);
INSERT INTO `web_brand_model` VALUES (1161487, 2, 'R831L', 'R831L', 116);
INSERT INTO `web_brand_model` VALUES (1161488, 2, 'OPPO R9', 'OPPO R9', 116);
INSERT INTO `web_brand_model` VALUES (1161489, 2, 'OPPO R9km', 'OPPO R9km', 116);
INSERT INTO `web_brand_model` VALUES (1161490, 2, 'OPPO R9m', 'OPPO R9m', 116);
INSERT INTO `web_brand_model` VALUES (1161491, 2, 'OPPO R9tm', 'OPPO R9tm', 116);
INSERT INTO `web_brand_model` VALUES (1161492, 2, 'OPPO R9 Plusm A', 'OPPO R9 Plusm A', 116);
INSERT INTO `web_brand_model` VALUES (1161493, 2, 'OPPO R9 Plustm A', 'OPPO R9 Plustm A', 116);
INSERT INTO `web_brand_model` VALUES (1161494, 2, 'OPPO R9 Plus A', 'OPPO R9 Plus A', 116);
INSERT INTO `web_brand_model` VALUES (1161495, 2, 'X9079', 'X9079', 116);
INSERT INTO `web_brand_model` VALUES (1161496, 2, 'OPPO R9 Plusm A', 'OPPO R9 Plusm A', 116);
INSERT INTO `web_brand_model` VALUES (1161497, 2, 'OPPO R9 Plustm A', 'OPPO R9 Plustm A', 116);
INSERT INTO `web_brand_model` VALUES (1161498, 2, 'OPPO R9 Plusm A', 'OPPO R9 Plusm A', 116);
INSERT INTO `web_brand_model` VALUES (1161499, 2, 'OPPO R9 Plust A', 'OPPO R9 Plust A', 116);
INSERT INTO `web_brand_model` VALUES (1161500, 2, 'OPPO R9 Plustm A', 'OPPO R9 Plustm A', 116);
INSERT INTO `web_brand_model` VALUES (1161501, 2, 'OPPO R9k', 'OPPO R9k', 116);
INSERT INTO `web_brand_model` VALUES (1161502, 2, 'OPPO R9km', 'OPPO R9km', 116);
INSERT INTO `web_brand_model` VALUES (1161503, 2, 'OPPO R9m', 'OPPO R9m', 116);
INSERT INTO `web_brand_model` VALUES (1161504, 2, 'OPPO R9tm', 'OPPO R9tm', 116);
INSERT INTO `web_brand_model` VALUES (1161505, 2, 'OPPO R9km', 'OPPO R9km', 116);
INSERT INTO `web_brand_model` VALUES (1161506, 2, 'OPPO R9m', 'OPPO R9m', 116);
INSERT INTO `web_brand_model` VALUES (1161507, 2, 'CPH1607', 'CPH1607', 116);
INSERT INTO `web_brand_model` VALUES (1161508, 2, 'CPH1607fw', 'CPH1607fw', 116);
INSERT INTO `web_brand_model` VALUES (1161509, 2, 'OPPO R9s', 'OPPO R9s', 116);
INSERT INTO `web_brand_model` VALUES (1161510, 2, 'CPH1611', 'CPH1611', 116);
INSERT INTO `web_brand_model` VALUES (1161511, 2, 'OPPO R9s Plus', 'OPPO R9s Plus', 116);
INSERT INTO `web_brand_model` VALUES (1161512, 2, 'OPPO R9s Plust', 'OPPO R9s Plust', 116);
INSERT INTO `web_brand_model` VALUES (1161513, 2, 'OPPO R9sPlus', 'OPPO R9sPlus', 116);
INSERT INTO `web_brand_model` VALUES (1161514, 2, 'OPPO R9sk', 'OPPO R9sk', 116);
INSERT INTO `web_brand_model` VALUES (1161515, 2, 'OPPO R9skt', 'OPPO R9skt', 116);
INSERT INTO `web_brand_model` VALUES (1161516, 2, 'OPPO R9st', 'OPPO R9st', 116);
INSERT INTO `web_brand_model` VALUES (1161517, 2, 'OPPO R9t', 'OPPO R9t', 116);
INSERT INTO `web_brand_model` VALUES (1161518, 2, 'OPPO R9tm', 'OPPO R9tm', 116);
INSERT INTO `web_brand_model` VALUES (1161519, 2, 'CPH1917', 'CPH1917', 116);
INSERT INTO `web_brand_model` VALUES (1161520, 2, 'CPH1917', 'CPH1917', 116);
INSERT INTO `web_brand_model` VALUES (1161521, 2, 'CPH1921', 'CPH1921', 116);
INSERT INTO `web_brand_model` VALUES (1161522, 2, 'CPH1919', 'CPH1919', 116);
INSERT INTO `web_brand_model` VALUES (1161523, 2, 'CPH1919RU', 'CPH1919RU', 116);
INSERT INTO `web_brand_model` VALUES (1161524, 2, 'CPH1919', 'CPH1919', 116);
INSERT INTO `web_brand_model` VALUES (1161525, 2, 'CPH1921', 'CPH1921', 116);
INSERT INTO `web_brand_model` VALUES (1161526, 2, 'PCCM00', 'PCCM00', 116);
INSERT INTO `web_brand_model` VALUES (1161527, 2, 'PCCT00', 'PCCT00', 116);
INSERT INTO `web_brand_model` VALUES (1161528, 2, 'CPH1907', 'CPH1907', 116);
INSERT INTO `web_brand_model` VALUES (1161529, 2, 'PCKM00', 'PCKM00', 116);
INSERT INTO `web_brand_model` VALUES (1161530, 2, 'CPH1983', 'CPH1983', 116);
INSERT INTO `web_brand_model` VALUES (1161531, 2, 'PCLM10', 'PCLM10', 116);
INSERT INTO `web_brand_model` VALUES (1161532, 2, 'CPH1979', 'CPH1979', 116);
INSERT INTO `web_brand_model` VALUES (1161533, 2, 'CPH1979', 'CPH1979', 116);
INSERT INTO `web_brand_model` VALUES (1161534, 2, 'PCDM10', 'PCDM10', 116);
INSERT INTO `web_brand_model` VALUES (1161535, 2, 'PCDT10', 'PCDT10', 116);
INSERT INTO `web_brand_model` VALUES (1161536, 2, 'PCAM00', 'PCAM00', 116);
INSERT INTO `web_brand_model` VALUES (1161537, 2, 'PCAT00', 'PCAT00', 116);
INSERT INTO `web_brand_model` VALUES (1161538, 2, 'CPH1945', 'CPH1945', 116);
INSERT INTO `web_brand_model` VALUES (1161539, 2, 'CPH1951', 'CPH1951', 116);
INSERT INTO `web_brand_model` VALUES (1161540, 2, 'PCKM80', 'PCKM80', 116);
INSERT INTO `web_brand_model` VALUES (1161541, 2, 'CPH2043', 'CPH2043', 116);
INSERT INTO `web_brand_model` VALUES (1161542, 2, 'PDCM00', 'PDCM00', 116);
INSERT INTO `web_brand_model` VALUES (1161543, 2, 'CPH2035', 'CPH2035', 116);
INSERT INTO `web_brand_model` VALUES (1161544, 2, 'CPH2036', 'CPH2036', 116);
INSERT INTO `web_brand_model` VALUES (1161545, 2, 'CPH2037', 'CPH2037', 116);
INSERT INTO `web_brand_model` VALUES (1161546, 2, 'PCRM00', 'PCRM00', 116);
INSERT INTO `web_brand_model` VALUES (1161547, 2, 'PCLM50', 'PCLM50', 116);
INSERT INTO `web_brand_model` VALUES (1161548, 2, 'U3', 'U3', 116);
INSERT INTO `web_brand_model` VALUES (1161549, 2, 'U707', 'U707', 116);
INSERT INTO `web_brand_model` VALUES (1161550, 2, 'U707T', 'U707T', 116);
INSERT INTO `web_brand_model` VALUES (1161551, 2, 'U708', 'U708', 116);
INSERT INTO `web_brand_model` VALUES (1161552, 2, 'U705W', 'U705W', 116);
INSERT INTO `web_brand_model` VALUES (1161553, 2, 'U705T', 'U705T', 116);
INSERT INTO `web_brand_model` VALUES (1161554, 2, 'X9000', 'X9000', 116);
INSERT INTO `web_brand_model` VALUES (1161555, 2, 'X9006', 'X9006', 116);
INSERT INTO `web_brand_model` VALUES (1161556, 2, 'X9009', 'X9009', 116);
INSERT INTO `web_brand_model` VALUES (1161557, 2, 'X9009fw', 'X9009fw', 116);
INSERT INTO `web_brand_model` VALUES (1161558, 2, 'X9070', 'X9070', 116);
INSERT INTO `web_brand_model` VALUES (1161559, 2, 'X9076', 'X9076', 116);
INSERT INTO `web_brand_model` VALUES (1161560, 2, 'X9077', 'X9077', 116);
INSERT INTO `web_brand_model` VALUES (1161561, 2, 'X9077', 'X9077', 116);
INSERT INTO `web_brand_model` VALUES (1161562, 2, 'X9079', 'X9079', 116);
INSERT INTO `web_brand_model` VALUES (1161563, 2, 'X909', 'X909', 116);
INSERT INTO `web_brand_model` VALUES (1161564, 2, 'X909', 'X909', 116);
INSERT INTO `web_brand_model` VALUES (1161565, 2, 'X909T', 'X909T', 116);
INSERT INTO `web_brand_model` VALUES (1161566, 2, 'CPH1859', 'CPH1859', 116);
INSERT INTO `web_brand_model` VALUES (1161567, 2, 'CPH1861', 'CPH1861', 116);
INSERT INTO `web_brand_model` VALUES (1161568, 2, 'RMX1805', 'RMX1805', 116);
INSERT INTO `web_brand_model` VALUES (1161569, 2, 'RMX1809', 'RMX1809', 116);
INSERT INTO `web_brand_model` VALUES (1161570, 2, 'RMX1803', 'RMX1803', 116);
INSERT INTO `web_brand_model` VALUES (1161571, 2, 'RMX1807', 'RMX1807', 116);
INSERT INTO `web_brand_model` VALUES (1161572, 2, 'RMX1821', 'RMX1821', 116);
INSERT INTO `web_brand_model` VALUES (1161573, 2, 'RMX1822', 'RMX1822', 116);
INSERT INTO `web_brand_model` VALUES (1161574, 2, 'RMX1825', 'RMX1825', 116);
INSERT INTO `web_brand_model` VALUES (1161575, 2, 'RMX1853', 'RMX1853', 116);
INSERT INTO `web_brand_model` VALUES (1161576, 2, 'RMX1827', 'RMX1827', 116);
INSERT INTO `web_brand_model` VALUES (1161577, 2, 'RMX1911', 'RMX1911', 116);
INSERT INTO `web_brand_model` VALUES (1161578, 2, 'RMX1941', 'RMX1941', 116);
INSERT INTO `web_brand_model` VALUES (1161579, 2, 'RMX1942', 'RMX1942', 116);
INSERT INTO `web_brand_model` VALUES (1161580, 2, 'RMX1943', 'RMX1943', 116);
INSERT INTO `web_brand_model` VALUES (1161581, 2, 'RMX1945', 'RMX1945', 116);
INSERT INTO `web_brand_model` VALUES (1161582, 2, 'RMX1831', 'RMX1831', 116);
INSERT INTO `web_brand_model` VALUES (1161583, 2, 'RMX1833', 'RMX1833', 116);
INSERT INTO `web_brand_model` VALUES (1161584, 2, 'RMX1901', 'RMX1901', 116);
INSERT INTO `web_brand_model` VALUES (1161585, 2, 'RMX2051', 'RMX2051', 116);
INSERT INTO `web_brand_model` VALUES (1161586, 2, 'RMX1851', 'RMX1851', 116);
INSERT INTO `web_brand_model` VALUES (1201080, 2, 'BeyondTV', 'BeyondTV', 120);
INSERT INTO `web_brand_model` VALUES (1201081, 2, 'BeyondTV2', 'BeyondTV2', 120);
INSERT INTO `web_brand_model` VALUES (1201082, 2, 'BeyondTV5', 'BeyondTV5', 120);
INSERT INTO `web_brand_model` VALUES (1201083, 2, '5199I', '5199I', 120);
INSERT INTO `web_brand_model` VALUES (1201084, 2, '5033E', '5033E', 120);
INSERT INTO `web_brand_model` VALUES (1201085, 2, 'movo_la', 'movo_la', 120);
INSERT INTO `web_brand_model` VALUES (1201086, 2, 'movo', 'movo', 120);
INSERT INTO `web_brand_model` VALUES (1201087, 2, '8182', '8182', 120);
INSERT INTO `web_brand_model` VALUES (1201088, 2, '8167', '8167', 120);
INSERT INTO `web_brand_model` VALUES (1201089, 2, 'BPL TV', 'BPL TV', 120);
INSERT INTO `web_brand_model` VALUES (1201090, 2, 'MICROMAX TV', 'MICROMAX TV', 120);
INSERT INTO `web_brand_model` VALUES (1201091, 2, 'PANASONIC TV', 'PANASONIC TV', 120);
INSERT INTO `web_brand_model` VALUES (1201092, 2, 'Percee TV', 'Percee TV', 120);
INSERT INTO `web_brand_model` VALUES (1201093, 2, 'SANYO TV', 'SANYO TV', 120);
INSERT INTO `web_brand_model` VALUES (1201094, 2, 'Percee TV', 'Percee TV', 120);
INSERT INTO `web_brand_model` VALUES (1201095, 2, '5086D', '5086D', 120);
INSERT INTO `web_brand_model` VALUES (1201096, 2, '5186D', '5186D', 120);
INSERT INTO `web_brand_model` VALUES (1201097, 2, 'Percee TV', 'Percee TV', 120);
INSERT INTO `web_brand_model` VALUES (1201098, 2, 'T799B', 'T799B', 120);
INSERT INTO `web_brand_model` VALUES (1201099, 2, 'T799H', 'T799H', 120);
INSERT INTO `web_brand_model` VALUES (1201100, 2, 'T770B', 'T770B', 120);
INSERT INTO `web_brand_model` VALUES (1201101, 2, 'T770H', 'T770H', 120);
INSERT INTO `web_brand_model` VALUES (1201102, 2, '5152D', '5152D', 120);
INSERT INTO `web_brand_model` VALUES (1201103, 2, '5153A', '5153A', 120);
INSERT INTO `web_brand_model` VALUES (1201104, 2, '5153K', '5153K', 120);
INSERT INTO `web_brand_model` VALUES (1201105, 2, '5158A', '5158A', 120);
INSERT INTO `web_brand_model` VALUES (1201106, 2, '5148I', '5148I', 120);
INSERT INTO `web_brand_model` VALUES (1201107, 2, '5124J', '5124J', 120);
INSERT INTO `web_brand_model` VALUES (1201108, 2, '5130I', '5130I', 120);
INSERT INTO `web_brand_model` VALUES (1201109, 2, '5130J', '5130J', 120);
INSERT INTO `web_brand_model` VALUES (1201110, 2, '5128A', '5128A', 120);
INSERT INTO `web_brand_model` VALUES (1201111, 2, '5128Y', '5128Y', 120);
INSERT INTO `web_brand_model` VALUES (1201112, 2, '5133A', '5133A', 120);
INSERT INTO `web_brand_model` VALUES (1201113, 2, '5102I', '5102I', 120);
INSERT INTO `web_brand_model` VALUES (1201114, 2, '5102M', '5102M', 120);
INSERT INTO `web_brand_model` VALUES (1201115, 2, '5159A', '5159A', 120);
INSERT INTO `web_brand_model` VALUES (1201116, 2, '5159J', '5159J', 120);
INSERT INTO `web_brand_model` VALUES (1201117, 2, '5101A', '5101A', 120);
INSERT INTO `web_brand_model` VALUES (1201118, 2, '5101J', '5101J', 120);
INSERT INTO `web_brand_model` VALUES (1201119, 2, '5107G', '5107G', 120);
INSERT INTO `web_brand_model` VALUES (1201120, 2, '5107J', '5107J', 120);
INSERT INTO `web_brand_model` VALUES (1201121, 2, 'T780H', 'T780H', 120);
INSERT INTO `web_brand_model` VALUES (1201122, 2, 'T780H', 'T780H', 120);
INSERT INTO `web_brand_model` VALUES (1201123, 2, '5161A', '5161A', 120);
INSERT INTO `web_brand_model` VALUES (1201124, 2, '5161K', '5161K', 120);
INSERT INTO `web_brand_model` VALUES (1201125, 2, '5186A', '5186A', 120);
INSERT INTO `web_brand_model` VALUES (1201126, 2, '5148A', '5148A', 120);
INSERT INTO `web_brand_model` VALUES (1201127, 2, '5129A', '5129A', 120);
INSERT INTO `web_brand_model` VALUES (1201128, 2, '5129Y', '5129Y', 120);
INSERT INTO `web_brand_model` VALUES (1201129, 2, '8093', '8093', 120);
INSERT INTO `web_brand_model` VALUES (1201130, 2, 'UnionTV', 'UnionTV', 120);
INSERT INTO `web_brand_model` VALUES (1221351, 2, 'vivo 1601', 'vivo 1601', 122);
INSERT INTO `web_brand_model` VALUES (1221352, 2, 'vivo 1713', 'vivo 1713', 122);
INSERT INTO `web_brand_model` VALUES (1221353, 2, 'vivo 1609', 'vivo 1609', 122);
INSERT INTO `web_brand_model` VALUES (1221354, 2, 'I1927', 'I1927', 122);
INSERT INTO `web_brand_model` VALUES (1221355, 2, 'I1928', 'I1928', 122);
INSERT INTO `web_brand_model` VALUES (1221356, 2, 'vivo NEX A', 'vivo NEX A', 122);
INSERT INTO `web_brand_model` VALUES (1221357, 2, 'vivo Y13iL', 'vivo Y13iL', 122);
INSERT INTO `web_brand_model` VALUES (1221358, 2, 'vivo Y923', 'vivo Y923', 122);
INSERT INTO `web_brand_model` VALUES (1221359, 2, 'vivo PD1612', 'vivo PD1612', 122);
INSERT INTO `web_brand_model` VALUES (1221360, 2, 'vivo Y67', 'vivo Y67', 122);
INSERT INTO `web_brand_model` VALUES (1221361, 2, 'vivo Y71A', 'vivo Y71A', 122);
INSERT INTO `web_brand_model` VALUES (1221362, 2, 'vivo V1', 'vivo V1', 122);
INSERT INTO `web_brand_model` VALUES (1221363, 2, 'V1730EA', 'V1730EA', 122);
INSERT INTO `web_brand_model` VALUES (1221364, 2, 'V1731CA', 'V1731CA', 122);
INSERT INTO `web_brand_model` VALUES (1221365, 2, 'V1813BA', 'V1813BA', 122);
INSERT INTO `web_brand_model` VALUES (1221366, 2, 'V1821A', 'V1821A', 122);
INSERT INTO `web_brand_model` VALUES (1221367, 2, 'V1824A', 'V1824A', 122);
INSERT INTO `web_brand_model` VALUES (1221368, 2, 'V1829A', 'V1829A', 122);
INSERT INTO `web_brand_model` VALUES (1221369, 2, 'V1836A', 'V1836A', 122);
INSERT INTO `web_brand_model` VALUES (1221370, 2, 'V1838A', 'V1838A', 122);
INSERT INTO `web_brand_model` VALUES (1221371, 2, 'V1901A', 'V1901A', 122);
INSERT INTO `web_brand_model` VALUES (1221372, 2, 'V1911A', 'V1911A', 122);
INSERT INTO `web_brand_model` VALUES (1221373, 2, 'V1913A', 'V1913A', 122);
INSERT INTO `web_brand_model` VALUES (1221374, 2, 'V1914A', 'V1914A', 122);
INSERT INTO `web_brand_model` VALUES (1221375, 2, 'V1916A', 'V1916A', 122);
INSERT INTO `web_brand_model` VALUES (1221376, 2, 'V1921A', 'V1921A', 122);
INSERT INTO `web_brand_model` VALUES (1221377, 2, 'V1922A', 'V1922A', 122);
INSERT INTO `web_brand_model` VALUES (1221378, 2, 'V1923A', 'V1923A', 122);
INSERT INTO `web_brand_model` VALUES (1221379, 2, 'V1924A', 'V1924A', 122);
INSERT INTO `web_brand_model` VALUES (1221380, 2, 'V1926', 'V1926', 122);
INSERT INTO `web_brand_model` VALUES (1221381, 2, 'V1928A', 'V1928A', 122);
INSERT INTO `web_brand_model` VALUES (1221382, 2, 'V1930A', 'V1930A', 122);
INSERT INTO `web_brand_model` VALUES (1221383, 2, 'V1932A', 'V1932A', 122);
INSERT INTO `web_brand_model` VALUES (1221384, 2, 'V1934A', 'V1934A', 122);
INSERT INTO `web_brand_model` VALUES (1221385, 2, 'V1936A', 'V1936A', 122);
INSERT INTO `web_brand_model` VALUES (1221386, 2, 'V1936AL', 'V1936AL', 122);
INSERT INTO `web_brand_model` VALUES (1221387, 2, 'V1938T', 'V1938T', 122);
INSERT INTO `web_brand_model` VALUES (1221388, 2, 'V1938CT', 'V1938CT', 122);
INSERT INTO `web_brand_model` VALUES (1221389, 2, 'V1941A', 'V1941A', 122);
INSERT INTO `web_brand_model` VALUES (1221390, 2, 'V1945A', 'V1945A', 122);
INSERT INTO `web_brand_model` VALUES (1221391, 2, 'V1950A', 'V1950A', 122);
INSERT INTO `web_brand_model` VALUES (1221392, 2, 'V1955A', 'V1955A', 122);
INSERT INTO `web_brand_model` VALUES (1221393, 2, 'V1962A', 'V1962A', 122);
INSERT INTO `web_brand_model` VALUES (1221394, 2, 'V1963A', 'V1963A', 122);
INSERT INTO `web_brand_model` VALUES (1221395, 2, 'V1965A', 'V1965A', 122);
INSERT INTO `web_brand_model` VALUES (1221396, 2, 'V1981A', 'V1981A', 122);
INSERT INTO `web_brand_model` VALUES (1221397, 2, 'vivo Y37', 'vivo Y37', 122);
INSERT INTO `web_brand_model` VALUES (1221398, 2, 'vivo V3', 'vivo V3', 122);
INSERT INTO `web_brand_model` VALUES (1221399, 2, 'vivo V3', 'vivo V3', 122);
INSERT INTO `web_brand_model` VALUES (1221400, 2, 'vivo V3Lite', 'vivo V3Lite', 122);
INSERT INTO `web_brand_model` VALUES (1221401, 2, 'vivo PD1524B', 'vivo PD1524B', 122);
INSERT INTO `web_brand_model` VALUES (1221402, 2, 'vivo V3Max', 'vivo V3Max', 122);
INSERT INTO `web_brand_model` VALUES (1221403, 2, 'vivo V3Max+ A', 'vivo V3Max+ A', 122);
INSERT INTO `web_brand_model` VALUES (1221404, 2, 'vivo PD1523A', 'vivo PD1523A', 122);
INSERT INTO `web_brand_model` VALUES (1221405, 2, 'vivo V5Plus', 'vivo V5Plus', 122);
INSERT INTO `web_brand_model` VALUES (1221406, 2, 'vivo 1727', 'vivo 1727', 122);
INSERT INTO `web_brand_model` VALUES (1221407, 2, 'vivo 1723', 'vivo 1723', 122);
INSERT INTO `web_brand_model` VALUES (1221408, 2, 'vivo 1851', 'vivo 1851', 122);
INSERT INTO `web_brand_model` VALUES (1221409, 2, 'vivo X5', 'vivo X5', 122);
INSERT INTO `web_brand_model` VALUES (1221410, 2, 'vivo X5M', 'vivo X5M', 122);
INSERT INTO `web_brand_model` VALUES (1221411, 2, 'vivo X5Max', 'vivo X5Max', 122);
INSERT INTO `web_brand_model` VALUES (1221412, 2, 'vivo X5Max S', 'vivo X5Max S', 122);
INSERT INTO `web_brand_model` VALUES (1221413, 2, 'vivo X5MaxV', 'vivo X5MaxV', 122);
INSERT INTO `web_brand_model` VALUES (1221414, 2, 'vivo X5Pro', 'vivo X5Pro', 122);
INSERT INTO `web_brand_model` VALUES (1221415, 2, 'vivo X5Pro D', 'vivo X5Pro D', 122);
INSERT INTO `web_brand_model` VALUES (1221416, 2, 'vivo X5Pro V', 'vivo X5Pro V', 122);
INSERT INTO `web_brand_model` VALUES (1221417, 2, 'vivo PD1415A', 'vivo PD1415A', 122);
INSERT INTO `web_brand_model` VALUES (1221418, 2, 'vivo X6D', 'vivo X6D', 122);
INSERT INTO `web_brand_model` VALUES (1221419, 2, 'vivo PD1515A', 'vivo PD1515A', 122);
INSERT INTO `web_brand_model` VALUES (1221420, 2, 'vivo PD1501D', 'vivo PD1501D', 122);
INSERT INTO `web_brand_model` VALUES (1221421, 2, 'vivo X6S A', 'vivo X6S A', 122);
INSERT INTO `web_brand_model` VALUES (1221422, 2, 'vivo PD1515BA', 'vivo PD1515BA', 122);
INSERT INTO `web_brand_model` VALUES (1221423, 2, 'vivo X7', 'vivo X7', 122);
INSERT INTO `web_brand_model` VALUES (1221424, 2, 'vivo X7Plus', 'vivo X7Plus', 122);
INSERT INTO `web_brand_model` VALUES (1221425, 2, 'vivo X9', 'vivo X9', 122);
INSERT INTO `web_brand_model` VALUES (1221426, 2, 'vivo X9i', 'vivo X9i', 122);
INSERT INTO `web_brand_model` VALUES (1221427, 2, 'vivo PD1522A', 'vivo PD1522A', 122);
INSERT INTO `web_brand_model` VALUES (1221428, 2, 'vivo Xplay5A', 'vivo Xplay5A', 122);
INSERT INTO `web_brand_model` VALUES (1221429, 2, 'vivo Xplay6', 'vivo Xplay6', 122);
INSERT INTO `web_brand_model` VALUES (1221430, 2, 'vivo Y11', 'vivo Y11', 122);
INSERT INTO `web_brand_model` VALUES (1221431, 2, 'vivo Y15', 'vivo Y15', 122);
INSERT INTO `web_brand_model` VALUES (1221432, 2, 'vivo Y15S', 'vivo Y15S', 122);
INSERT INTO `web_brand_model` VALUES (1221433, 2, 'vivo 1902', 'vivo 1902', 122);
INSERT INTO `web_brand_model` VALUES (1221434, 2, 'vivo Y21', 'vivo Y21', 122);
INSERT INTO `web_brand_model` VALUES (1221435, 2, 'vivo Y21L', 'vivo Y21L', 122);
INSERT INTO `web_brand_model` VALUES (1221436, 2, 'vivo Y22', 'vivo Y22', 122);
INSERT INTO `web_brand_model` VALUES (1221437, 2, 'vivo Y27', 'vivo Y27', 122);
INSERT INTO `web_brand_model` VALUES (1221438, 2, 'vivo Y28', 'vivo Y28', 122);
INSERT INTO `web_brand_model` VALUES (1221439, 2, 'vivo Y31', 'vivo Y31', 122);
INSERT INTO `web_brand_model` VALUES (1221440, 2, 'vivo Y31', 'vivo Y31', 122);
INSERT INTO `web_brand_model` VALUES (1221441, 2, 'vivo Y31L', 'vivo Y31L', 122);
INSERT INTO `web_brand_model` VALUES (1221442, 2, 'vivo 1707', 'vivo 1707', 122);
INSERT INTO `web_brand_model` VALUES (1221443, 2, 'vivo Y31', 'vivo Y31', 122);
INSERT INTO `web_brand_model` VALUES (1221444, 2, 'vivo Y31i', 'vivo Y31i', 122);
INSERT INTO `web_brand_model` VALUES (1221445, 2, 'vivo Y33', 'vivo Y33', 122);
INSERT INTO `web_brand_model` VALUES (1221446, 2, 'vivo Y35', 'vivo Y35', 122);
INSERT INTO `web_brand_model` VALUES (1221447, 2, 'vivo Y35A', 'vivo Y35A', 122);
INSERT INTO `web_brand_model` VALUES (1221448, 2, 'vivo Y51', 'vivo Y51', 122);
INSERT INTO `web_brand_model` VALUES (1221449, 2, 'vivo Y51A', 'vivo Y51A', 122);
INSERT INTO `web_brand_model` VALUES (1221450, 2, 'vivo 1606', 'vivo 1606', 122);
INSERT INTO `web_brand_model` VALUES (1221451, 2, 'vivo PD1628', 'vivo PD1628', 122);
INSERT INTO `web_brand_model` VALUES (1221452, 2, 'vivo 1603', 'vivo 1603', 122);
INSERT INTO `web_brand_model` VALUES (1221453, 2, 'vivo Y55', 'vivo Y55', 122);
INSERT INTO `web_brand_model` VALUES (1221454, 2, 'vivo 1610', 'vivo 1610', 122);
INSERT INTO `web_brand_model` VALUES (1221455, 2, 'vivo Y66', 'vivo Y66', 122);
INSERT INTO `web_brand_model` VALUES (1221456, 2, 'vivo Y67', 'vivo Y67', 122);
INSERT INTO `web_brand_model` VALUES (1221457, 2, 'vivo 1801', 'vivo 1801', 122);
INSERT INTO `web_brand_model` VALUES (1221458, 2, 'vivo PD1708', 'vivo PD1708', 122);
INSERT INTO `web_brand_model` VALUES (1221459, 2, 'vivo Y79A', 'vivo Y79A', 122);
INSERT INTO `web_brand_model` VALUES (1221460, 2, 'vivo Y937', 'vivo Y937', 122);
INSERT INTO `web_brand_model` VALUES (1221461, 2, 'V1818BA', 'V1818BA', 122);
INSERT INTO `web_brand_model` VALUES (1221462, 2, 'vivo Z1', 'vivo Z1', 122);
INSERT INTO `web_brand_model` VALUES (1221463, 2, 'vivo 1951', 'vivo 1951', 122);
INSERT INTO `web_brand_model` VALUES (1221464, 2, 'vivo 1907', 'vivo 1907', 122);
INSERT INTO `web_brand_model` VALUES (1221465, 2, 'vivo X21i A', 'vivo X21i A', 122);
INSERT INTO `web_brand_model` VALUES (1221466, 2, 'vivo Y75s', 'vivo Y75s', 122);
INSERT INTO `web_brand_model` VALUES (1221467, 2, 'vivo Y85A', 'vivo Y85A', 122);
INSERT INTO `web_brand_model` VALUES (1221468, 2, 'vivo 1611', 'vivo 1611', 122);
INSERT INTO `web_brand_model` VALUES (1221469, 2, 'vivo 1714', 'vivo 1714', 122);
INSERT INTO `web_brand_model` VALUES (1221470, 2, 'vivo 1716', 'vivo 1716', 122);
INSERT INTO `web_brand_model` VALUES (1221471, 2, 'vivo 1718', 'vivo 1718', 122);
INSERT INTO `web_brand_model` VALUES (1221472, 2, 'vivo 1720', 'vivo 1720', 122);
INSERT INTO `web_brand_model` VALUES (1221473, 2, 'vivo 1721', 'vivo 1721', 122);
INSERT INTO `web_brand_model` VALUES (1221474, 2, 'vivo 1723', 'vivo 1723', 122);
INSERT INTO `web_brand_model` VALUES (1221475, 2, 'vivo 1724', 'vivo 1724', 122);
INSERT INTO `web_brand_model` VALUES (1221476, 2, 'vivo 1725', 'vivo 1725', 122);
INSERT INTO `web_brand_model` VALUES (1221477, 2, 'vivo 1726', 'vivo 1726', 122);
INSERT INTO `web_brand_model` VALUES (1221478, 2, 'vivo 1727', 'vivo 1727', 122);
INSERT INTO `web_brand_model` VALUES (1221479, 2, 'vivo 1802', 'vivo 1802', 122);
INSERT INTO `web_brand_model` VALUES (1221480, 2, 'vivo 1803', 'vivo 1803', 122);
INSERT INTO `web_brand_model` VALUES (1221481, 2, 'vivo 1804', 'vivo 1804', 122);
INSERT INTO `web_brand_model` VALUES (1221482, 2, 'vivo 1805', 'vivo 1805', 122);
INSERT INTO `web_brand_model` VALUES (1221483, 2, 'vivo 1806', 'vivo 1806', 122);
INSERT INTO `web_brand_model` VALUES (1221484, 2, 'vivo 1807', 'vivo 1807', 122);
INSERT INTO `web_brand_model` VALUES (1221485, 2, 'vivo 1807', 'vivo 1807', 122);
INSERT INTO `web_brand_model` VALUES (1221486, 2, 'vivo 1808', 'vivo 1808', 122);
INSERT INTO `web_brand_model` VALUES (1221487, 2, 'vivo 1811', 'vivo 1811', 122);
INSERT INTO `web_brand_model` VALUES (1221488, 2, 'vivo 1812', 'vivo 1812', 122);
INSERT INTO `web_brand_model` VALUES (1221489, 2, 'vivo 1813', 'vivo 1813', 122);
INSERT INTO `web_brand_model` VALUES (1221490, 2, 'vivo 1814', 'vivo 1814', 122);
INSERT INTO `web_brand_model` VALUES (1221491, 2, 'vivo 1815', 'vivo 1815', 122);
INSERT INTO `web_brand_model` VALUES (1221492, 2, 'vivo 1816', 'vivo 1816', 122);
INSERT INTO `web_brand_model` VALUES (1221493, 2, 'vivo 1817', 'vivo 1817', 122);
INSERT INTO `web_brand_model` VALUES (1221494, 2, 'vivo 1818', 'vivo 1818', 122);
INSERT INTO `web_brand_model` VALUES (1221495, 2, 'vivo 1818', 'vivo 1818', 122);
INSERT INTO `web_brand_model` VALUES (1221496, 2, 'V1832A', 'V1832A', 122);
INSERT INTO `web_brand_model` VALUES (1221497, 2, 'vivo 1819', 'vivo 1819', 122);
INSERT INTO `web_brand_model` VALUES (1221498, 2, 'vivo 1819', 'vivo 1819', 122);
INSERT INTO `web_brand_model` VALUES (1221499, 2, 'vivo 1820', 'vivo 1820', 122);
INSERT INTO `web_brand_model` VALUES (1221500, 2, 'vivo 1901', 'vivo 1901', 122);
INSERT INTO `web_brand_model` VALUES (1221501, 2, 'vivo 1902', 'vivo 1902', 122);
INSERT INTO `web_brand_model` VALUES (1221502, 2, 'vivo 1904', 'vivo 1904', 122);
INSERT INTO `web_brand_model` VALUES (1221503, 2, 'vivo 1906', 'vivo 1906', 122);
INSERT INTO `web_brand_model` VALUES (1221504, 2, 'vivo 1907', 'vivo 1907', 122);
INSERT INTO `web_brand_model` VALUES (1221505, 2, 'vivo 1907', 'vivo 1907', 122);
INSERT INTO `web_brand_model` VALUES (1221506, 2, 'vivo 1909', 'vivo 1909', 122);
INSERT INTO `web_brand_model` VALUES (1221507, 2, 'vivo 1910', 'vivo 1910', 122);
INSERT INTO `web_brand_model` VALUES (1221508, 2, 'vivo 1910', 'vivo 1910', 122);
INSERT INTO `web_brand_model` VALUES (1221509, 2, 'vivo 1912', 'vivo 1912', 122);
INSERT INTO `web_brand_model` VALUES (1221510, 2, 'vivo 1913', 'vivo 1913', 122);
INSERT INTO `web_brand_model` VALUES (1221511, 2, 'vivo 1914', 'vivo 1914', 122);
INSERT INTO `web_brand_model` VALUES (1221512, 2, 'vivo 1915', 'vivo 1915', 122);
INSERT INTO `web_brand_model` VALUES (1221513, 2, 'vivo 1916', 'vivo 1916', 122);
INSERT INTO `web_brand_model` VALUES (1221514, 2, 'vivo 1917', 'vivo 1917', 122);
INSERT INTO `web_brand_model` VALUES (1221515, 2, 'vivo 1919', 'vivo 1919', 122);
INSERT INTO `web_brand_model` VALUES (1221516, 2, 'vivo 1920', 'vivo 1920', 122);
INSERT INTO `web_brand_model` VALUES (1221517, 2, 'vivo 1921', 'vivo 1921', 122);
INSERT INTO `web_brand_model` VALUES (1221518, 2, 'vivo 1933', 'vivo 1933', 122);
INSERT INTO `web_brand_model` VALUES (1221519, 2, 'vivo 1935', 'vivo 1935', 122);
INSERT INTO `web_brand_model` VALUES (1221520, 2, 'vivo 1937', 'vivo 1937', 122);
INSERT INTO `web_brand_model` VALUES (1221521, 2, 'vivo 1902', 'vivo 1902', 122);
INSERT INTO `web_brand_model` VALUES (1221522, 2, 'vivo 2010', 'vivo 2010', 122);
INSERT INTO `web_brand_model` VALUES (1221523, 2, 'vivo NEX A', 'vivo NEX A', 122);
INSERT INTO `web_brand_model` VALUES (1221524, 2, 'vivo NEX S', 'vivo NEX S', 122);
INSERT INTO `web_brand_model` VALUES (1221525, 2, 'V1831A', 'V1831A', 122);
INSERT INTO `web_brand_model` VALUES (1221526, 2, 'vivo PD1709', 'vivo PD1709', 122);
INSERT INTO `web_brand_model` VALUES (1221527, 2, 'vivo X20A', 'vivo X20A', 122);
INSERT INTO `web_brand_model` VALUES (1221528, 2, 'vivo PD1710', 'vivo PD1710', 122);
INSERT INTO `web_brand_model` VALUES (1221529, 2, 'vivo X20Plus A', 'vivo X20Plus A', 122);
INSERT INTO `web_brand_model` VALUES (1221530, 2, 'vivo PD1721', 'vivo PD1721', 122);
INSERT INTO `web_brand_model` VALUES (1221531, 2, 'vivo X20Plus UD', 'vivo X20Plus UD', 122);
INSERT INTO `web_brand_model` VALUES (1221532, 2, 'vivo X21A', 'vivo X21A', 122);
INSERT INTO `web_brand_model` VALUES (1221533, 2, 'vivo X21UD A', 'vivo X21UD A', 122);
INSERT INTO `web_brand_model` VALUES (1221534, 2, 'vivo X9Plus', 'vivo X9Plus', 122);
INSERT INTO `web_brand_model` VALUES (1221535, 2, 'vivo PD1616B', 'vivo PD1616B', 122);
INSERT INTO `web_brand_model` VALUES (1221536, 2, 'vivo X9s', 'vivo X9s', 122);
INSERT INTO `web_brand_model` VALUES (1221537, 2, 'vivo PD1635', 'vivo PD1635', 122);
INSERT INTO `web_brand_model` VALUES (1221538, 2, 'vivo X9s Plus', 'vivo X9s Plus', 122);
INSERT INTO `web_brand_model` VALUES (1221539, 2, 'vivo 1719', 'vivo 1719', 122);
INSERT INTO `web_brand_model` VALUES (1221540, 2, 'vivo Y66i A', 'vivo Y66i A', 122);
INSERT INTO `web_brand_model` VALUES (1221541, 2, 'vivo Y69A', 'vivo Y69A', 122);
INSERT INTO `web_brand_model` VALUES (1221542, 2, 'vivo Y71A', 'vivo Y71A', 122);
INSERT INTO `web_brand_model` VALUES (1221543, 2, 'vivo Y75A', 'vivo Y75A', 122);
INSERT INTO `web_brand_model` VALUES (1221544, 2, 'vivo Y83A', 'vivo Y83A', 122);
INSERT INTO `web_brand_model` VALUES (1221545, 2, 'vivo Y89', 'vivo Y89', 122);
INSERT INTO `web_brand_model` VALUES (1221546, 2, 'vivo Z1i', 'vivo Z1i', 122);
INSERT INTO `web_brand_model` VALUES (1221547, 2, 'vivo Z3x', 'vivo Z3x', 122);
INSERT INTO `web_brand_model` VALUES (1161587, 2, 'OPG01', 'OPG01', 116);
INSERT INTO `web_brand_model` VALUES (1221548, 2, 'V1990A', 'V1990A', 122);
INSERT INTO `web_brand_model` VALUES (1061701, 2, 'HTC 2Q9J10000', 'HTC 2Q9J10000', 106);
INSERT INTO `web_brand_model` VALUES (1061702, 2, 'HTC Desire 20 Pro', 'HTC Desire 20 Pro', 106);
INSERT INTO `web_brand_model` VALUES (1161588, 2, 'CPH2009', 'CPH2009', 116);
INSERT INTO `web_brand_model` VALUES (1161589, 2, 'CPH2005', 'CPH2005', 116);
INSERT INTO `web_brand_model` VALUES (1161590, 2, 'CPH2009', 'CPH2009', 116);
INSERT INTO `web_brand_model` VALUES (1201131, 2, 'WelcomeTV', 'WelcomeTV', 120);
INSERT INTO `web_brand_model` VALUES (1201132, 2, 'T766H', 'T766H', 120);
INSERT INTO `web_brand_model` VALUES (1201133, 2, 'T766H_EEA', 'T766H_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201134, 2, 'T766U', 'T766U', 120);
INSERT INTO `web_brand_model` VALUES (1201135, 2, 'T766U_EEA', 'T766U_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1221549, 2, 'V1986A', 'V1986A', 122);
INSERT INTO `web_brand_model` VALUES (1161591, 2, 'PDAT10', 'PDAT10', 116);
INSERT INTO `web_brand_model` VALUES (1201136, 2, 'T766H_TR', 'T766H_TR', 120);
INSERT INTO `web_brand_model` VALUES (1201137, 2, 'T766J', 'T766J', 120);
INSERT INTO `web_brand_model` VALUES (1201138, 2, '9048S', '9048S', 120);
INSERT INTO `web_brand_model` VALUES (1221550, 2, 'V1937', 'V1937', 122);
INSERT INTO `web_brand_model` VALUES (1221551, 2, 'vivo 2007', 'vivo 2007', 122);
INSERT INTO `web_brand_model` VALUES (1221552, 2, 'vivo 1938', 'vivo 1938', 122);
INSERT INTO `web_brand_model` VALUES (1221553, 2, 'vivo 1940', 'vivo 1940', 122);
INSERT INTO `web_brand_model` VALUES (1221554, 2, 'vivo 2019', 'vivo 2019', 122);
INSERT INTO `web_brand_model` VALUES (1061703, 2, 'EXODUS 1s', 'EXODUS 1s', 106);
INSERT INTO `web_brand_model` VALUES (1221555, 2, 'V2001A', 'V2001A', 122);
INSERT INTO `web_brand_model` VALUES (1221556, 2, 'V2002A', 'V2002A', 122);
INSERT INTO `web_brand_model` VALUES (1221557, 2, 'V2005A', 'V2005A', 122);
INSERT INTO `web_brand_model` VALUES (1061704, 2, 'Wildfire E2', 'Wildfire E2', 106);
INSERT INTO `web_brand_model` VALUES (1061705, 2, 'Wildfire R70', 'Wildfire R70', 106);
INSERT INTO `web_brand_model` VALUES (1161592, 2, 'A001OP', 'A001OP', 116);
INSERT INTO `web_brand_model` VALUES (1161593, 2, 'A002OP', 'A002OP', 116);
INSERT INTO `web_brand_model` VALUES (1161594, 2, 'CPH2013', 'CPH2013', 116);
INSERT INTO `web_brand_model` VALUES (1201139, 2, 'T766H_RU', 'T766H_RU', 120);
INSERT INTO `web_brand_model` VALUES (1221558, 2, 'V2011A', 'V2011A', 122);
INSERT INTO `web_brand_model` VALUES (1221559, 2, 'V2012A', 'V2012A', 122);
INSERT INTO `web_brand_model` VALUES (1221560, 2, 'vivo 2004', 'vivo 2004', 122);
INSERT INTO `web_brand_model` VALUES (1221561, 2, 'vivo 2006', 'vivo 2006', 122);
INSERT INTO `web_brand_model` VALUES (1221562, 2, 'vivo 2005', 'vivo 2005', 122);
INSERT INTO `web_brand_model` VALUES (1061706, 2, '2Q9J100', '2Q9J100', 106);
INSERT INTO `web_brand_model` VALUES (1201140, 2, 'T790Y', 'T790Y', 120);
INSERT INTO `web_brand_model` VALUES (1201141, 2, 'T782H', 'T782H', 120);
INSERT INTO `web_brand_model` VALUES (1201142, 2, 'T790H', 'T790H', 120);
INSERT INTO `web_brand_model` VALUES (1201143, 2, 'T766A', 'T766A', 120);
INSERT INTO `web_brand_model` VALUES (1201144, 2, '5102P', '5102P', 120);
INSERT INTO `web_brand_model` VALUES (1221563, 2, 'V2019A', 'V2019A', 122);
INSERT INTO `web_brand_model` VALUES (1221564, 2, 'vivo 1929', 'vivo 1929', 122);
INSERT INTO `web_brand_model` VALUES (1221565, 2, 'vivo 2015', 'vivo 2015', 122);
INSERT INTO `web_brand_model` VALUES (1061707, 2, 'Wildfire E Lite', 'Wildfire E Lite', 106);
INSERT INTO `web_brand_model` VALUES (1061708, 2, 'HTC Wildfire E1', 'HTC Wildfire E1', 106);
INSERT INTO `web_brand_model` VALUES (1201145, 2, '8194', '8194', 120);
INSERT INTO `web_brand_model` VALUES (1221566, 2, 'V2023A', 'V2023A', 122);
INSERT INTO `web_brand_model` VALUES (1201146, 2, '5130M', '5130M', 120);
INSERT INTO `web_brand_model` VALUES (1221567, 2, 'V2024', 'V2024', 122);
INSERT INTO `web_brand_model` VALUES (1201147, 2, '5030E_TCL', '5030E_TCL', 120);
INSERT INTO `web_brand_model` VALUES (1201148, 2, '9049L', '9049L', 120);
INSERT INTO `web_brand_model` VALUES (1061709, 2, '2Q9F100', '2Q9F100', 106);
INSERT INTO `web_brand_model` VALUES (1061710, 2, 'HTC U20 5G', 'HTC U20 5G', 106);
INSERT INTO `web_brand_model` VALUES (1201149, 2, 'Smart TV Pro', 'Smart TV Pro', 120);
INSERT INTO `web_brand_model` VALUES (1201150, 2, 'Smart TV Pro', 'Smart TV Pro', 120);
INSERT INTO `web_brand_model` VALUES (1221568, 2, 'V2006', 'V2006', 122);
INSERT INTO `web_brand_model` VALUES (1221569, 2, 'V2024A', 'V2024A', 122);
INSERT INTO `web_brand_model` VALUES (1201151, 2, '4187M', '4187M', 120);
INSERT INTO `web_brand_model` VALUES (1201152, 2, '8094X', '8094X', 120);
INSERT INTO `web_brand_model` VALUES (1201153, 2, '8094T', '8094T', 120);
INSERT INTO `web_brand_model` VALUES (1201154, 2, '9032X', '9032X', 120);
INSERT INTO `web_brand_model` VALUES (1221570, 2, 'V2027', 'V2027', 122);
INSERT INTO `web_brand_model` VALUES (1221571, 2, 'V2028', 'V2028', 122);
INSERT INTO `web_brand_model` VALUES (1221572, 2, 'V2029', 'V2029', 122);
INSERT INTO `web_brand_model` VALUES (1221573, 2, 'V2032', 'V2032', 122);
INSERT INTO `web_brand_model` VALUES (1161595, 2, 'OPPO Watch', 'OPPO Watch', 116);
INSERT INTO `web_brand_model` VALUES (1161596, 2, 'OPPO Watch', 'OPPO Watch', 116);
INSERT INTO `web_brand_model` VALUES (1221574, 2, 'V1930', 'V1930', 122);
INSERT INTO `web_brand_model` VALUES (1221575, 2, 'V2020A', 'V2020A', 122);
INSERT INTO `web_brand_model` VALUES (1221576, 2, 'V2022', 'V2022', 122);
INSERT INTO `web_brand_model` VALUES (1221577, 2, 'V2023', 'V2023', 122);
INSERT INTO `web_brand_model` VALUES (1221578, 2, 'V2025A', 'V2025A', 122);
INSERT INTO `web_brand_model` VALUES (1221579, 2, 'V2026', 'V2026', 122);
INSERT INTO `web_brand_model` VALUES (1221580, 2, 'V2034A', 'V2034A', 122);
INSERT INTO `web_brand_model` VALUES (1221581, 2, 'vivo 2018', 'vivo 2018', 122);
INSERT INTO `web_brand_model` VALUES (1221582, 2, 'V2025', 'V2025', 122);
INSERT INTO `web_brand_model` VALUES (1221583, 2, 'V2031A', 'V2031A', 122);
INSERT INTO `web_brand_model` VALUES (1201155, 2, 'T782P', 'T782P', 120);
INSERT INTO `web_brand_model` VALUES (1201156, 2, '4187U', '4187U', 120);
INSERT INTO `web_brand_model` VALUES (1201157, 2, '5130G', '5130G', 120);
INSERT INTO `web_brand_model` VALUES (1201158, 2, '5130K', '5130K', 120);
INSERT INTO `web_brand_model` VALUES (1161597, 2, 'PDVM00', 'PDVM00', 116);
INSERT INTO `web_brand_model` VALUES (1161598, 2, 'CPH2127', 'CPH2127', 116);
INSERT INTO `web_brand_model` VALUES (1161599, 2, 'CPH2131', 'CPH2131', 116);
INSERT INTO `web_brand_model` VALUES (1161600, 2, 'CPH2133', 'CPH2133', 116);
INSERT INTO `web_brand_model` VALUES (1161601, 2, 'CPH2139', 'CPH2139', 116);
INSERT INTO `web_brand_model` VALUES (1161602, 2, 'CPH2135', 'CPH2135', 116);
INSERT INTO `web_brand_model` VALUES (1161603, 2, 'CPH2121', 'CPH2121', 116);
INSERT INTO `web_brand_model` VALUES (1161604, 2, 'CPH2123', 'CPH2123', 116);
INSERT INTO `web_brand_model` VALUES (1161605, 2, 'CPH2119', 'CPH2119', 116);
INSERT INTO `web_brand_model` VALUES (1161606, 2, 'CPH2065', 'CPH2065', 116);
INSERT INTO `web_brand_model` VALUES (1161607, 2, 'CPH2091', 'CPH2091', 116);
INSERT INTO `web_brand_model` VALUES (1161608, 2, 'CPH2209', 'CPH2209', 116);
INSERT INTO `web_brand_model` VALUES (1161609, 2, 'CPH2125', 'CPH2125', 116);
INSERT INTO `web_brand_model` VALUES (1161610, 2, 'CPH2089', 'CPH2089', 116);
INSERT INTO `web_brand_model` VALUES (1161611, 2, 'CPH2089', 'CPH2089', 116);
INSERT INTO `web_brand_model` VALUES (1201159, 2, '5102K', '5102K', 120);
INSERT INTO `web_brand_model` VALUES (1061711, 2, '2Q9U100', '2Q9U100', 106);
INSERT INTO `web_brand_model` VALUES (1061712, 2, 'HTC Desire 20+', 'HTC Desire 20+', 106);
INSERT INTO `web_brand_model` VALUES (1061713, 2, '2Q9U100', '2Q9U100', 106);
INSERT INTO `web_brand_model` VALUES (1061714, 2, 'HTC Desire 20+', 'HTC Desire 20+', 106);
INSERT INTO `web_brand_model` VALUES (1201160, 2, 'T790B', 'T790B', 120);
INSERT INTO `web_brand_model` VALUES (1201161, 2, '5130E', '5130E', 120);
INSERT INTO `web_brand_model` VALUES (1201162, 2, '5102B', '5102B', 120);
INSERT INTO `web_brand_model` VALUES (1161612, 2, 'PDHM00', 'PDHM00', 116);
INSERT INTO `web_brand_model` VALUES (1161613, 2, 'PDNT00', 'PDNT00', 116);
INSERT INTO `web_brand_model` VALUES (1161614, 2, 'PDNM00', 'PDNM00', 116);
INSERT INTO `web_brand_model` VALUES (1161615, 2, 'PDPM00', 'PDPM00', 116);
INSERT INTO `web_brand_model` VALUES (1161616, 2, 'PDPT00', 'PDPT00', 116);
INSERT INTO `web_brand_model` VALUES (1201163, 2, '9060X', '9060X', 120);
INSERT INTO `web_brand_model` VALUES (1201164, 2, '9060X_EEA', '9060X_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201165, 2, '9061', '9061', 120);
INSERT INTO `web_brand_model` VALUES (1221584, 2, 'V2031EA', 'V2031EA', 122);
INSERT INTO `web_brand_model` VALUES (1221585, 2, 'V2065A', 'V2065A', 122);
INSERT INTO `web_brand_model` VALUES (1221586, 2, 'V2036A', 'V2036A', 122);
INSERT INTO `web_brand_model` VALUES (1201166, 2, '9295G', '9295G', 120);
INSERT INTO `web_brand_model` VALUES (1201167, 2, 'T671H', 'T671H', 120);
INSERT INTO `web_brand_model` VALUES (1201168, 2, '6125F', '6125F', 120);
INSERT INTO `web_brand_model` VALUES (1201169, 2, '9081X', '9081X', 120);
INSERT INTO `web_brand_model` VALUES (1221587, 2, 'V2030', 'V2030', 122);
INSERT INTO `web_brand_model` VALUES (1221588, 2, 'V2042', 'V2042', 122);
INSERT INTO `web_brand_model` VALUES (1221589, 2, 'V2043', 'V2043', 122);
INSERT INTO `web_brand_model` VALUES (1201170, 2, '9295G_EEA', '9295G_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201171, 2, '9296X', '9296X', 120);
INSERT INTO `web_brand_model` VALUES (1201172, 2, '9296X_EEA', '9296X_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201173, 2, 'T671E', 'T671E', 120);
INSERT INTO `web_brand_model` VALUES (1201174, 2, 'T671F', 'T671F', 120);
INSERT INTO `web_brand_model` VALUES (1201175, 2, '6125A', '6125A', 120);
INSERT INTO `web_brand_model` VALUES (1201176, 2, '9288A', '9288A', 120);
INSERT INTO `web_brand_model` VALUES (1201177, 2, '9080G', '9080G', 120);
INSERT INTO `web_brand_model` VALUES (1221590, 2, 'V2031', 'V2031', 122);
INSERT INTO `web_brand_model` VALUES (1221591, 2, 'V2031_21', 'V2031_21', 122);
INSERT INTO `web_brand_model` VALUES (1221592, 2, 'V2035', 'V2035', 122);
INSERT INTO `web_brand_model` VALUES (1221593, 2, 'V2031', 'V2031', 122);
INSERT INTO `web_brand_model` VALUES (1221594, 2, 'V2036', 'V2036', 122);
INSERT INTO `web_brand_model` VALUES (1221595, 2, 'V2099A', 'V2099A', 122);
INSERT INTO `web_brand_model` VALUES (1201178, 2, 'Smart TV', 'Smart TV', 120);
INSERT INTO `web_brand_model` VALUES (1201179, 2, 'T781', 'T781', 120);
INSERT INTO `web_brand_model` VALUES (1201180, 2, 'T810H', 'T810H', 120);
INSERT INTO `web_brand_model` VALUES (1221596, 2, 'V2040', 'V2040', 122);
INSERT INTO `web_brand_model` VALUES (1221597, 2, 'V2040', 'V2040', 122);
INSERT INTO `web_brand_model` VALUES (1161617, 2, 'CPH2159', 'CPH2159', 116);
INSERT INTO `web_brand_model` VALUES (1161618, 2, 'CPH2159', 'CPH2159', 116);
INSERT INTO `web_brand_model` VALUES (1161619, 2, 'PDSM00', 'PDSM00', 116);
INSERT INTO `web_brand_model` VALUES (1161620, 2, 'PDST00', 'PDST00', 116);
INSERT INTO `web_brand_model` VALUES (1221598, 2, 'V2029_PK', 'V2029_PK', 122);
INSERT INTO `web_brand_model` VALUES (1221599, 2, 'V2036_21', 'V2036_21', 122);
INSERT INTO `web_brand_model` VALUES (1221600, 2, 'V2057A', 'V2057A', 122);
INSERT INTO `web_brand_model` VALUES (1221601, 2, 'V2061A', 'V2061A', 122);
INSERT INTO `web_brand_model` VALUES (1061715, 2, 'Wildfire E3', 'Wildfire E3', 106);
INSERT INTO `web_brand_model` VALUES (1061716, 2, '2QAG100', '2QAG100', 106);
INSERT INTO `web_brand_model` VALUES (1061717, 2, 'HTC Desire 21 pro 5G', 'HTC Desire 21 pro 5G', 106);
INSERT INTO `web_brand_model` VALUES (1201181, 2, '6125D', '6125D', 120);
INSERT INTO `web_brand_model` VALUES (1201182, 2, 'T773O', 'T773O', 120);
INSERT INTO `web_brand_model` VALUES (1201183, 2, '9080X', '9080X', 120);
INSERT INTO `web_brand_model` VALUES (1221602, 2, 'V2033', 'V2033', 122);
INSERT INTO `web_brand_model` VALUES (1221603, 2, 'V2034', 'V2034', 122);
INSERT INTO `web_brand_model` VALUES (1221604, 2, 'V2052', 'V2052', 122);
INSERT INTO `web_brand_model` VALUES (1221605, 2, 'V2054', 'V2054', 122);
INSERT INTO `web_brand_model` VALUES (1201184, 2, '9296G', '9296G', 120);
INSERT INTO `web_brand_model` VALUES (1201185, 2, 'T810S', 'T810S', 120);
INSERT INTO `web_brand_model` VALUES (1201186, 2, '6156A', '6156A', 120);
INSERT INTO `web_brand_model` VALUES (1201187, 2, 'A600DL', 'A600DL', 120);
INSERT INTO `web_brand_model` VALUES (1201188, 2, '9060G', '9060G', 120);
INSERT INTO `web_brand_model` VALUES (1221606, 2, 'V2026_21', 'V2026_21', 122);
INSERT INTO `web_brand_model` VALUES (1221607, 2, 'V2037', 'V2037', 122);
INSERT INTO `web_brand_model` VALUES (1221608, 2, 'V2038', 'V2038', 122);
INSERT INTO `web_brand_model` VALUES (1221609, 2, 'V2043_21', 'V2043_21', 122);
INSERT INTO `web_brand_model` VALUES (1221610, 2, 'V2046A', 'V2046A', 122);
INSERT INTO `web_brand_model` VALUES (1221611, 2, 'V2047A', 'V2047A', 122);
INSERT INTO `web_brand_model` VALUES (1221612, 2, 'V2048A', 'V2048A', 122);
INSERT INTO `web_brand_model` VALUES (1221613, 2, 'V2049A', 'V2049A', 122);
INSERT INTO `web_brand_model` VALUES (1221614, 2, 'V2054A', 'V2054A', 122);
INSERT INTO `web_brand_model` VALUES (1221615, 2, 'V2056A', 'V2056A', 122);
INSERT INTO `web_brand_model` VALUES (1221616, 2, 'V2059A', 'V2059A', 122);
INSERT INTO `web_brand_model` VALUES (1221617, 2, 'V2072A', 'V2072A', 122);
INSERT INTO `web_brand_model` VALUES (1201189, 2, '9296X_TR', '9296X_TR', 120);
INSERT INTO `web_brand_model` VALUES (1221618, 2, 'V2055A', 'V2055A', 122);
INSERT INTO `web_brand_model` VALUES (1201190, 2, 'T766S', 'T766S', 120);
INSERT INTO `web_brand_model` VALUES (1201191, 2, '9296G_TR', '9296G_TR', 120);
INSERT INTO `web_brand_model` VALUES (1201192, 2, '6156D', '6156D', 120);
INSERT INTO `web_brand_model` VALUES (1221619, 2, 'V2045', 'V2045', 122);
INSERT INTO `web_brand_model` VALUES (1221620, 2, 'V2046', 'V2046', 122);
INSERT INTO `web_brand_model` VALUES (1201193, 2, 'T774B', 'T774B', 120);
INSERT INTO `web_brand_model` VALUES (1201194, 2, 'T775B', 'T775B', 120);
INSERT INTO `web_brand_model` VALUES (1221621, 2, 'V2039', 'V2039', 122);
INSERT INTO `web_brand_model` VALUES (1221622, 2, 'V2066BA', 'V2066BA', 122);
INSERT INTO `web_brand_model` VALUES (1221623, 2, 'V2068A', 'V2068A', 122);
INSERT INTO `web_brand_model` VALUES (1201195, 2, 'T775H', 'T775H', 120);
INSERT INTO `web_brand_model` VALUES (1201196, 2, '6156H', '6156H', 120);
INSERT INTO `web_brand_model` VALUES (1221624, 2, 'V2047', 'V2047', 122);
INSERT INTO `web_brand_model` VALUES (1221625, 2, 'V2048', 'V2048', 122);
INSERT INTO `web_brand_model` VALUES (1221626, 2, 'V2080A', 'V2080A', 122);
INSERT INTO `web_brand_model` VALUES (1221627, 2, 'vivo 2015_21', 'vivo 2015_21', 122);
INSERT INTO `web_brand_model` VALUES (1161621, 2, 'CPH2203', 'CPH2203', 116);
INSERT INTO `web_brand_model` VALUES (1161622, 2, 'CPH2285', 'CPH2285', 116);
INSERT INTO `web_brand_model` VALUES (1161623, 2, 'CPH2217', 'CPH2217', 116);
INSERT INTO `web_brand_model` VALUES (1161624, 2, 'CPH2205', 'CPH2205', 116);
INSERT INTO `web_brand_model` VALUES (1201197, 2, 'T770K', 'T770K', 120);
INSERT INTO `web_brand_model` VALUES (1201198, 2, '9296G_EEA', '9296G_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201199, 2, '9296G_RU', '9296G_RU', 120);
INSERT INTO `web_brand_model` VALUES (1201200, 2, '9295G_RU', '9295G_RU', 120);
INSERT INTO `web_brand_model` VALUES (1201201, 2, 'T774H', 'T774H', 120);
INSERT INTO `web_brand_model` VALUES (1221628, 2, 'V2041', 'V2041', 122);
INSERT INTO `web_brand_model` VALUES (1221629, 2, 'V2073A', 'V2073A', 122);
INSERT INTO `web_brand_model` VALUES (1221630, 2, 'V2085A', 'V2085A', 122);
INSERT INTO `web_brand_model` VALUES (1161625, 2, 'CPH2219', 'CPH2219', 116);
INSERT INTO `web_brand_model` VALUES (1161626, 2, 'CPH2173', 'CPH2173', 116);
INSERT INTO `web_brand_model` VALUES (1161627, 2, 'PEEM00', 'PEEM00', 116);
INSERT INTO `web_brand_model` VALUES (1161628, 2, 'PEDM00', 'PEDM00', 116);
INSERT INTO `web_brand_model` VALUES (1201202, 2, 'T671O', 'T671O', 120);
INSERT INTO `web_brand_model` VALUES (1221631, 2, 'I2012', 'I2012', 122);
INSERT INTO `web_brand_model` VALUES (1201203, 2, '6125H_RU', '6125H_RU', 120);
INSERT INTO `web_brand_model` VALUES (1201204, 2, '9309X', '9309X', 120);
INSERT INTO `web_brand_model` VALUES (1221632, 2, 'V2061', 'V2061', 122);
INSERT INTO `web_brand_model` VALUES (1221633, 2, 'V2065', 'V2065', 122);
INSERT INTO `web_brand_model` VALUES (1221634, 2, 'V2061', 'V2061', 122);
INSERT INTO `web_brand_model` VALUES (1221635, 2, 'V2108', 'V2108', 122);
INSERT INTO `web_brand_model` VALUES (1221636, 2, 'V2118A', 'V2118A', 122);
INSERT INTO `web_brand_model` VALUES (1221637, 2, 'I2009', 'I2009', 122);
INSERT INTO `web_brand_model` VALUES (1221638, 2, 'V2044', 'V2044', 122);
INSERT INTO `web_brand_model` VALUES (1221639, 2, 'V2066A', 'V2066A', 122);
INSERT INTO `web_brand_model` VALUES (1221640, 2, 'V2106A', 'V2106A', 122);
INSERT INTO `web_brand_model` VALUES (1221641, 2, 'V2106A', 'V2106A', 122);
INSERT INTO `web_brand_model` VALUES (1161629, 2, 'PEMM00', 'PEMM00', 116);
INSERT INTO `web_brand_model` VALUES (1161630, 2, 'PEMT00', 'PEMT00', 116);
INSERT INTO `web_brand_model` VALUES (1161631, 2, 'PEMM20', 'PEMM20', 116);
INSERT INTO `web_brand_model` VALUES (1161632, 2, 'PEMT20', 'PEMT20', 116);
INSERT INTO `web_brand_model` VALUES (1161633, 2, 'PEHM00', 'PEHM00', 116);
INSERT INTO `web_brand_model` VALUES (1161634, 2, 'CPH2207', 'CPH2207', 116);
INSERT INTO `web_brand_model` VALUES (1161635, 2, 'PEFM00', 'PEFM00', 116);
INSERT INTO `web_brand_model` VALUES (1161636, 2, 'PEZM00', 'PEZM00', 116);
INSERT INTO `web_brand_model` VALUES (1161637, 2, 'CPH2145', 'CPH2145', 116);
INSERT INTO `web_brand_model` VALUES (1161638, 2, 'PEXM00', 'PEXM00', 116);
INSERT INTO `web_brand_model` VALUES (1161639, 2, 'CPH2145', 'CPH2145', 116);
INSERT INTO `web_brand_model` VALUES (1161640, 2, 'PDRM00', 'PDRM00', 116);
INSERT INTO `web_brand_model` VALUES (1161641, 2, 'PELM00', 'PELM00', 116);
INSERT INTO `web_brand_model` VALUES (1161642, 2, 'PEGM10', 'PEGM10', 116);
INSERT INTO `web_brand_model` VALUES (1161643, 2, 'PEGT10', 'PEGT10', 116);
INSERT INTO `web_brand_model` VALUES (1161644, 2, 'PEHT00', 'PEHT00', 116);
INSERT INTO `web_brand_model` VALUES (1161645, 2, 'CPH2207', 'CPH2207', 116);
INSERT INTO `web_brand_model` VALUES (1161646, 2, 'CPH2239', 'CPH2239', 116);
INSERT INTO `web_brand_model` VALUES (1161647, 2, 'CPH2071', 'CPH2071', 116);
INSERT INTO `web_brand_model` VALUES (1161648, 2, 'CPH2077', 'CPH2077', 116);
INSERT INTO `web_brand_model` VALUES (1161649, 2, 'CPH2161', 'CPH2161', 116);
INSERT INTO `web_brand_model` VALUES (1161650, 2, 'CPH2179', 'CPH2179', 116);
INSERT INTO `web_brand_model` VALUES (1161651, 2, 'CPH2185', 'CPH2185', 116);
INSERT INTO `web_brand_model` VALUES (1161652, 2, 'CPH2195', 'CPH2195', 116);
INSERT INTO `web_brand_model` VALUES (1161653, 2, 'CPH2197', 'CPH2197', 116);
INSERT INTO `web_brand_model` VALUES (1161654, 2, 'CPH2239', 'CPH2239', 116);
INSERT INTO `web_brand_model` VALUES (1161655, 2, 'CPH2321', 'CPH2321', 116);
INSERT INTO `web_brand_model` VALUES (1161656, 2, 'CPH2197', 'CPH2197', 116);
INSERT INTO `web_brand_model` VALUES (1161657, 2, 'CPH2263', 'CPH2263', 116);
INSERT INTO `web_brand_model` VALUES (1161658, 2, 'OPG02', 'OPG02', 116);
INSERT INTO `web_brand_model` VALUES (1161659, 2, 'A101OP', 'A101OP', 116);
INSERT INTO `web_brand_model` VALUES (1161660, 2, 'CPH2199', 'CPH2199', 116);
INSERT INTO `web_brand_model` VALUES (1161661, 2, 'CPH2211', 'CPH2211', 116);
INSERT INTO `web_brand_model` VALUES (1161662, 2, 'CPH2213', 'CPH2213', 116);
INSERT INTO `web_brand_model` VALUES (1161663, 2, 'CPH2201', 'CPH2201', 116);
INSERT INTO `web_brand_model` VALUES (1221642, 2, 'I2011', 'I2011', 122);
INSERT INTO `web_brand_model` VALUES (1221643, 2, 'V2050', 'V2050', 122);
INSERT INTO `web_brand_model` VALUES (1221644, 2, 'V2066', 'V2066', 122);
INSERT INTO `web_brand_model` VALUES (1221645, 2, 'V2066', 'V2066', 122);
INSERT INTO `web_brand_model` VALUES (1221646, 2, 'V2068', 'V2068', 122);
INSERT INTO `web_brand_model` VALUES (1221647, 2, 'V2069', 'V2069', 122);
INSERT INTO `web_brand_model` VALUES (1221648, 2, 'V2070', 'V2070', 122);
INSERT INTO `web_brand_model` VALUES (1221649, 2, 'V2101', 'V2101', 122);
INSERT INTO `web_brand_model` VALUES (1221650, 2, 'V2102', 'V2102', 122);
INSERT INTO `web_brand_model` VALUES (1161664, 2, 'CPH2241', 'CPH2241', 116);
INSERT INTO `web_brand_model` VALUES (1161665, 2, 'PENM00', 'PENM00', 116);
INSERT INTO `web_brand_model` VALUES (1221651, 2, 'V2053', 'V2053', 122);
INSERT INTO `web_brand_model` VALUES (1221652, 2, 'V2057', 'V2057', 122);
INSERT INTO `web_brand_model` VALUES (1221653, 2, 'V2058', 'V2058', 122);
INSERT INTO `web_brand_model` VALUES (1161666, 2, 'PERM00', 'PERM00', 116);
INSERT INTO `web_brand_model` VALUES (1221654, 2, 'V2055', 'V2055', 122);
INSERT INTO `web_brand_model` VALUES (1221655, 2, 'V2059', 'V2059', 122);
INSERT INTO `web_brand_model` VALUES (1161667, 2, 'CPH2303', 'CPH2303', 116);
INSERT INTO `web_brand_model` VALUES (1161668, 2, 'OPG03', 'OPG03', 116);
INSERT INTO `web_brand_model` VALUES (1221656, 2, 'V2121A', 'V2121A', 122);
INSERT INTO `web_brand_model` VALUES (1221657, 2, 'V2060', 'V2060', 122);
INSERT INTO `web_brand_model` VALUES (1221658, 2, 'V2111A', 'V2111A', 122);
INSERT INTO `web_brand_model` VALUES (1061718, 2, 'HTC A100', 'HTC A100', 106);
INSERT INTO `web_brand_model` VALUES (1161669, 2, 'PECM30', 'PECM30', 116);
INSERT INTO `web_brand_model` VALUES (1161670, 2, 'PECT30', 'PECT30', 116);
INSERT INTO `web_brand_model` VALUES (1201205, 2, 'A1 Alpha 21', 'A1 Alpha 21', 120);
INSERT INTO `web_brand_model` VALUES (1221659, 2, 'V2136A', 'V2136A', 122);
INSERT INTO `web_brand_model` VALUES (1221660, 2, 'V2141A', 'V2141A', 122);
INSERT INTO `web_brand_model` VALUES (1161671, 2, 'CPH21859', 'CPH21859', 116);
INSERT INTO `web_brand_model` VALUES (1161672, 2, 'CPH2235', 'CPH2235', 116);
INSERT INTO `web_brand_model` VALUES (1221661, 2, 'V2069A', 'V2069A', 122);
INSERT INTO `web_brand_model` VALUES (1221662, 2, 'V2104', 'V2104', 122);
INSERT INTO `web_brand_model` VALUES (1221663, 2, 'V2104', 'V2104', 122);
INSERT INTO `web_brand_model` VALUES (1221664, 2, 'V2105', 'V2105', 122);
INSERT INTO `web_brand_model` VALUES (1221665, 2, 'V2123A', 'V2123A', 122);
INSERT INTO `web_brand_model` VALUES (1221666, 2, 'V2130A', 'V2130A', 122);
INSERT INTO `web_brand_model` VALUES (1221667, 2, 'V2131A', 'V2131A', 122);
INSERT INTO `web_brand_model` VALUES (1221668, 2, 'V2143A', 'V2143A', 122);
INSERT INTO `web_brand_model` VALUES (1221669, 2, 'V2145A', 'V2145A', 122);
INSERT INTO `web_brand_model` VALUES (1161673, 2, 'CPH2015', 'CPH2015', 116);
INSERT INTO `web_brand_model` VALUES (1221670, 2, 'I2017', 'I2017', 122);
INSERT INTO `web_brand_model` VALUES (1221671, 2, 'V2109', 'V2109', 122);
INSERT INTO `web_brand_model` VALUES (1221672, 2, 'V2133A', 'V2133A', 122);
INSERT INTO `web_brand_model` VALUES (1221673, 2, 'V2135A', 'V2135A', 122);
INSERT INTO `web_brand_model` VALUES (1221674, 2, 'V2023EA', 'V2023EA', 122);
INSERT INTO `web_brand_model` VALUES (1221675, 2, 'V2110', 'V2110', 122);
INSERT INTO `web_brand_model` VALUES (1221676, 2, 'V2136', 'V2136', 122);
INSERT INTO `web_brand_model` VALUES (1221677, 2, 'V2110', 'V2110', 122);
INSERT INTO `web_brand_model` VALUES (1221678, 2, 'V2111', 'V2111', 122);
INSERT INTO `web_brand_model` VALUES (1221679, 2, 'V2134A', 'V2134A', 122);
INSERT INTO `web_brand_model` VALUES (1061719, 2, 'Wildfire E ultra', 'Wildfire E ultra', 106);
INSERT INTO `web_brand_model` VALUES (1201206, 2, '9309X_TR', '9309X_TR', 120);
INSERT INTO `web_brand_model` VALUES (1221680, 2, 'I2018', 'I2018', 122);
INSERT INTO `web_brand_model` VALUES (1221681, 2, 'V2045A', 'V2045A', 122);
INSERT INTO `web_brand_model` VALUES (1221682, 2, 'V2114', 'V2114', 122);
INSERT INTO `web_brand_model` VALUES (1221683, 2, 'V2148A', 'V2148A', 122);
INSERT INTO `web_brand_model` VALUES (1201207, 2, '8491X', '8491X', 120);
INSERT INTO `web_brand_model` VALUES (1201208, 2, '8491X_EEA', '8491X_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201209, 2, '8491X_TR', '8491X_TR', 120);
INSERT INTO `web_brand_model` VALUES (1201210, 2, '8491XN', '8491XN', 120);
INSERT INTO `web_brand_model` VALUES (1201211, 2, '8491XN_EEA', '8491XN_EEA', 120);
INSERT INTO `web_brand_model` VALUES (1201212, 2, '8491XN_TR', '8491XN_TR', 120);
INSERT INTO `web_brand_model` VALUES (1221684, 2, 'V2113', 'V2113', 122);
INSERT INTO `web_brand_model` VALUES (1221685, 2, 'V2132A', 'V2132A', 122);
INSERT INTO `web_brand_model` VALUES (1201213, 2, '8491X_RU', '8491X_RU', 120);
INSERT INTO `web_brand_model` VALUES (1201214, 2, '8491XN_RU', '8491XN_RU', 120);
INSERT INTO `web_brand_model` VALUES (1201215, 2, '9317G', '9317G', 120);
INSERT INTO `web_brand_model` VALUES (1221686, 2, 'V2129', 'V2129', 122);
INSERT INTO `web_brand_model` VALUES (1161674, 2, 'PECM20', 'PECM20', 116);
INSERT INTO `web_brand_model` VALUES (1161675, 2, 'CPH2223', 'CPH2223', 116);
INSERT INTO `web_brand_model` VALUES (1161676, 2, 'CPH2247', 'CPH2247', 116);
INSERT INTO `web_brand_model` VALUES (1161677, 2, 'CPH2249', 'CPH2249', 116);
INSERT INTO `web_brand_model` VALUES (1161678, 2, 'CPH2251', 'CPH2251', 116);
INSERT INTO `web_brand_model` VALUES (1161679, 2, 'PEQM00', 'PEQM00', 116);
INSERT INTO `web_brand_model` VALUES (1221687, 2, 'V2115A', 'V2115A', 122);
INSERT INTO `web_brand_model` VALUES (1221688, 2, 'V2118', 'V2118', 122);
INSERT INTO `web_brand_model` VALUES (1221689, 2, 'V2120', 'V2120', 122);
INSERT INTO `web_brand_model` VALUES (1221690, 2, 'V2125', 'V2125', 122);
INSERT INTO `web_brand_model` VALUES (1221691, 2, 'V2136GA', 'V2136GA', 122);
INSERT INTO `web_brand_model` VALUES (1161680, 2, 'CPH2137', 'CPH2137', 116);
INSERT INTO `web_brand_model` VALUES (1221692, 2, 'V2009A', 'V2009A', 122);
INSERT INTO `web_brand_model` VALUES (1221693, 2, 'V2134', 'V2134', 122);
INSERT INTO `web_brand_model` VALUES (1221694, 2, 'V2139', 'V2139', 122);
INSERT INTO `web_brand_model` VALUES (1221695, 2, 'V2156A', 'V2156A', 122);
INSERT INTO `web_brand_model` VALUES (1161681, 2, 'PEGM00', 'PEGM00', 116);
INSERT INTO `web_brand_model` VALUES (1161682, 2, 'PEPM00', 'PEPM00', 116);
INSERT INTO `web_brand_model` VALUES (1161683, 2, 'CPH2083', 'CPH2083', 116);
INSERT INTO `web_brand_model` VALUES (1221696, 2, 'V2115', 'V2115', 122);
INSERT INTO `web_brand_model` VALUES (1221697, 2, 'V2116', 'V2116', 122);
INSERT INTO `web_brand_model` VALUES (1161684, 2, 'A102OP', 'A102OP', 116);
INSERT INTO `web_brand_model` VALUES (1161685, 2, 'CPH2309', 'CPH2309', 116);
INSERT INTO `web_brand_model` VALUES (1201216, 2, 'T767H', 'T767H', 120);
INSERT INTO `web_brand_model` VALUES (1161686, 2, 'CPH2237', 'CPH2237', 116);
INSERT INTO `web_brand_model` VALUES (1161687, 2, 'PFCM00', 'PFCM00', 116);
INSERT INTO `web_brand_model` VALUES (1161688, 2, 'PFGM00', 'PFGM00', 116);
INSERT INTO `web_brand_model` VALUES (1221698, 2, 'V2154A', 'V2154A', 122);
INSERT INTO `web_brand_model` VALUES (1061720, 2, 'Wildfire E2 plus', 'Wildfire E2 plus', 106);
INSERT INTO `web_brand_model` VALUES (1161689, 2, 'CPH2001', 'CPH2001', 116);
INSERT INTO `web_brand_model` VALUES (1161690, 2, 'CPH2021', 'CPH2021', 116);
INSERT INTO `web_brand_model` VALUES (1161691, 2, 'PGCM10', 'PGCM10', 116);
INSERT INTO `web_brand_model` VALUES (1161692, 2, 'CPH1938', 'CPH1938', 116);
INSERT INTO `web_brand_model` VALUES (1161693, 2, 'CPH2293', 'CPH2293', 116);
INSERT INTO `web_brand_model` VALUES (1161694, 2, 'PDYM20', 'PDYM20', 116);
INSERT INTO `web_brand_model` VALUES (1161695, 2, 'PDYT20', 'PDYT20', 116);
INSERT INTO `web_brand_model` VALUES (1221699, 2, 'V2131', 'V2131', 122);
INSERT INTO `web_brand_model` VALUES (1221700, 2, 'V2135', 'V2135', 122);
INSERT INTO `web_brand_model` VALUES (1221701, 2, 'V2140A', 'V2140A', 122);
INSERT INTO `web_brand_model` VALUES (1161696, 2, 'CPH2109', 'CPH2109', 116);
INSERT INTO `web_brand_model` VALUES (1161697, 2, 'PFDM00', 'PFDM00', 116);
INSERT INTO `web_brand_model` VALUES (1221702, 2, 'V2102A', 'V2102A', 122);
INSERT INTO `web_brand_model` VALUES (1221703, 2, 'V2124', 'V2124', 122);
INSERT INTO `web_brand_model` VALUES (1221704, 2, 'V2126', 'V2126', 122);
INSERT INTO `web_brand_model` VALUES (1221705, 2, 'V2132', 'V2132', 122);
INSERT INTO `web_brand_model` VALUES (1221706, 2, 'V2146', 'V2146', 122);
INSERT INTO `web_brand_model` VALUES (1221707, 2, 'V2157A', 'V2157A', 122);
INSERT INTO `web_brand_model` VALUES (1221708, 2, 'V2158A', 'V2158A', 122);
INSERT INTO `web_brand_model` VALUES (1161698, 2, 'CPH2113', 'CPH2113', 116);
INSERT INTO `web_brand_model` VALUES (1161699, 2, 'CPH1989', 'CPH1989', 116);
INSERT INTO `web_brand_model` VALUES (1161700, 2, 'CPH2095', 'CPH2095', 116);
INSERT INTO `web_brand_model` VALUES (1161701, 2, 'CPH2269', 'CPH2269', 116);
INSERT INTO `web_brand_model` VALUES (1161702, 2, 'CPH2271', 'CPH2271', 116);
INSERT INTO `web_brand_model` VALUES (1161703, 2, 'CPH2273', 'CPH2273', 116);
INSERT INTO `web_brand_model` VALUES (1161704, 2, 'CPH2275', 'CPH2275', 116);
INSERT INTO `web_brand_model` VALUES (1161705, 2, 'CPH2325', 'CPH2325', 116);
INSERT INTO `web_brand_model` VALUES (1161706, 2, 'PEUM00', 'PEUM00', 116);
INSERT INTO `web_brand_model` VALUES (1161707, 2, 'PEYM00', 'PEYM00', 116);
INSERT INTO `web_brand_model` VALUES (1221709, 2, 'V2171A', 'V2171A', 122);
INSERT INTO `web_brand_model` VALUES (1221710, 2, 'V2172A', 'V2172A', 122);

-- ----------------------------
-- Table structure for web_budget_type
-- ----------------------------
DROP TABLE IF EXISTS `web_budget_type`;
CREATE TABLE `web_budget_type`  (
  `budget_id` int NOT NULL AUTO_INCREMENT COMMENT '预算类型编号',
  `budget_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '预算类型名称',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  PRIMARY KEY (`budget_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_budget_type
-- ----------------------------
INSERT INTO `web_budget_type` VALUES (13, '其它', NULL);
INSERT INTO `web_budget_type` VALUES (14, '滴滴', NULL);
INSERT INTO `web_budget_type` VALUES (15, '穿山甲', NULL);
INSERT INTO `web_budget_type` VALUES (16, '广点通', NULL);
INSERT INTO `web_budget_type` VALUES (17, '360', NULL);
INSERT INTO `web_budget_type` VALUES (18, '百度', NULL);
INSERT INTO `web_budget_type` VALUES (19, '美团', NULL);
INSERT INTO `web_budget_type` VALUES (20, '知乎', NULL);
INSERT INTO `web_budget_type` VALUES (21, '快手', NULL);
INSERT INTO `web_budget_type` VALUES (22, 'ov', NULL);
INSERT INTO `web_budget_type` VALUES (23, '电商聚合', NULL);

-- ----------------------------
-- Table structure for web_channel_abnormal
-- ----------------------------
DROP TABLE IF EXISTS `web_channel_abnormal`;
CREATE TABLE `web_channel_abnormal`  (
  `report_date` int NOT NULL COMMENT '时间',
  `app_id` int NULL DEFAULT NULL COMMENT '应用编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '广告位ID',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道ID',
  `count` int NULL DEFAULT NULL COMMENT '异常数据',
  `abnormal_type` tinyint NULL DEFAULT NULL COMMENT '异常类型：1-超时，2-上报顺序',
  INDEX `un_web_report_channel_01`(`report_date` ASC, `channel_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '渠道异常数据统计' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_channel_abnormal
-- ----------------------------

-- ----------------------------
-- Table structure for web_channel_monitor
-- ----------------------------
DROP TABLE IF EXISTS `web_channel_monitor`;
CREATE TABLE `web_channel_monitor`  (
  `monitor_id` int NOT NULL AUTO_INCREMENT COMMENT '投放链接编号',
  `channel_id` int NOT NULL COMMENT '渠道编号',
  `dsp_id` int NOT NULL COMMENT 'dsp编号',
  `link_id` int NOT NULL COMMENT 'DSP投放链接编号',
  `monitor_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '名称',
  `show_url` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '展示监测链接',
  `clk_url` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '点击监测链接',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '备注',
  `unit_price` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '投放单价',
  `ext` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展参数',
  `is_delete` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否删除 1 表示是，0 表示否',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`monitor_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_channel_monitor
-- ----------------------------

-- ----------------------------
-- Table structure for web_contract_form
-- ----------------------------
DROP TABLE IF EXISTS `web_contract_form`;
CREATE TABLE `web_contract_form`  (
  `contract_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `contract_urls` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件路径，多个以逗号隔开',
  `describe` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注描述',
  `contractor` int NULL DEFAULT NULL COMMENT '合同方（1：上游、2：下游）',
  `contract_subject` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '合同主体',
  `contract_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '合同类型（1:CPM,2:CPD,3:CPA）',
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `nit` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '签订单位',
  `effective_date` int NULL DEFAULT NULL COMMENT '有效日期',
  `expiration_date` int NULL DEFAULT NULL COMMENT '截止日期',
  PRIMARY KEY (`contract_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '合同表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_contract_form
-- ----------------------------

-- ----------------------------
-- Table structure for web_coord_define
-- ----------------------------
DROP TABLE IF EXISTS `web_coord_define`;
CREATE TABLE `web_coord_define`  (
  `time_hour` int NULL DEFAULT NULL COMMENT '数据上报的时间',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `dsp_id` int NULL DEFAULT NULL COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '渠道广告位编号',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT 'DSP广告位编号',
  `sw` int NULL DEFAULT 0 COMMENT '实际告位的宽',
  `sh` int NULL DEFAULT 0 COMMENT '实际告位的高',
  `down_x` int NULL DEFAULT 0 COMMENT '用户按下横坐标替换次数',
  `down_y` int NULL DEFAULT 0 COMMENT '用户按下纵坐标替换次数',
  `up_x` int NULL DEFAULT 0 COMMENT '用户抬起横坐标替换次数',
  `up_y` int NULL DEFAULT 0 COMMENT '用户抬起纵坐标替换次数',
  `mark` int NULL DEFAULT 0 COMMENT '状态标记 0 表示未合并  1 已合并',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `ts` int NULL DEFAULT 0 COMMENT '时间戳替换次数',
  `tss` int NULL DEFAULT 0 COMMENT '毫秒级的时间戳替换次数',
  INDEX `no_web_coord_define_1`(`time_hour` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '记录点击请求链接坐标信息宏替换的次数' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_coord_define
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_app
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_app`;
CREATE TABLE `web_cps_app`  (
  `app_id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `secure_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '安全密钥',
  `app_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '应用名称',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) UNSIGNED ZEROFILL NULL DEFAULT 0,
  PRIMARY KEY (`app_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_app
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_live
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_live`;
CREATE TABLE `web_cps_live`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `room_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '直播间ID',
  `author_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '直播间名称昵称',
  `advertising_price` bigint NULL DEFAULT NULL COMMENT '投放单价',
  `advertising_status` int NULL DEFAULT NULL COMMENT '投放状态默认 0 未投放 1 投放',
  `app_id` int NULL DEFAULT NULL COMMENT '应用ID',
  `author_openid` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '直播间主播open_id',
  `product_category` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '商品类别 ',
  `dy_deeplink` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音deeplink',
  `average_commission_rate` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '平均佣金率',
  `average_gmv` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '场均gmv',
  `fans_num` int NULL DEFAULT 0 COMMENT '粉丝数量',
  `author_pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '主播头像',
  `gender` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '性别 male/ female/ 未知',
  `online_num` int NULL DEFAULT NULL COMMENT '在线人数',
  `start_time` bigint NULL DEFAULT NULL COMMENT '开播时间戳',
  `active_status` int NULL DEFAULT NULL COMMENT '活动状态 0 表示未活动 1 表示在活动',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) UNSIGNED ZEROFILL NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `index_unique_author_name_app_id`(`author_name` ASC, `app_id` ASC) USING BTREE COMMENT '直播间唯一'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_live
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_live_link_info
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_live_link_info`;
CREATE TABLE `web_cps_live_link_info`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `dy_deeplink` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音deep link',
  `dy_zlink` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音zlink',
  `inside_live_id` int NULL DEFAULT NULL COMMENT '内部商品管理中商品ID',
  `external_info` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '扩展信息',
  `app_id` int NULL DEFAULT NULL COMMENT '应用ID',
  `remark` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '备注信息',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) UNSIGNED ZEROFILL NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `inside_live_id`(`inside_live_id` ASC) USING BTREE COMMENT '内部直播ID索引'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_live_link_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_order
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_order`;
CREATE TABLE `web_cps_order`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `order_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单id',
  `app_id` bigint NULL DEFAULT NULL COMMENT '应用id',
  `product_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品id',
  `product_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品名称',
  `author_account` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '直播间达人昵称，仅直播间分销订单才会有该字段',
  `ads_attribution` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算方式, intersect为跨播，directIn为直推',
  `product_img` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商品图片url',
  `total_pay_amount` int NULL DEFAULT NULL COMMENT '总付款金额，单位分',
  `pay_success_time` datetime NULL DEFAULT NULL COMMENT '支付成功时间',
  `refund_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '退款时间',
  `pay_goods_amount` int NULL DEFAULT NULL COMMENT '预估结算金额，单位分。如果有支付优惠，pay_goods_amount会略大于total_pay_amount',
  `estimated_commission` float NULL DEFAULT NULL COMMENT '预估佣金收入，单位分',
  `split_rate` float NULL DEFAULT NULL COMMENT '推广费率，单位万分之一，10代表推广费率为0.10%',
  `after_sales_status` int NULL DEFAULT NULL COMMENT '售后状态，1-空，2-产生退款',
  `flow_point` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'PAY_SUCC:支付完成 REFUND:退款 SETTLE:结算。此状态代表商家确定会结算佣金 CONFIRM: 确认收货',
  `settle_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算时间',
  `confirm_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '确认收货时间',
  `update_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单状态更新时间',
  `estimated_tech_service_fee` int NULL DEFAULT NULL COMMENT '预估技术服务费，为pay_goods_amount*split_rate*0.1。',
  `external_info` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开发者在转链时自己上传的external_info',
  `media_type_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分销类型名称：Live-直播间，ProductDetail-商品详情',
  `order_type` int NULL DEFAULT 0 COMMENT '分销类型 1-商品分销订单，2-直播间分销订单，3-活动类型订单',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_order
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_product
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_product`;
CREATE TABLE `web_cps_product`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `product_id` bigint NULL DEFAULT NULL COMMENT '商品ID',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品标题',
  `shop_id` bigint NULL DEFAULT NULL COMMENT '商铺ID',
  `shop_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商铺名称',
  `advertising_status` int NULL DEFAULT NULL COMMENT '投放状态默认 0 未投放 1 投放',
  `app_id` int NULL DEFAULT NULL COMMENT '应用ID',
  `cover` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品图片可更换',
  `advertising_price` bigint NULL DEFAULT NULL COMMENT '投放单价',
  `dy_deeplink` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音deeplink',
  `price` bigint NULL DEFAULT NULL COMMENT '商品价格',
  `in_stock` int NULL DEFAULT NULL COMMENT '有无库存  0 表示没有 1 表示有',
  `detail_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '商品链接',
  `sales` int NULL DEFAULT NULL COMMENT '商品历史销量',
  `cos_ratio` int NULL DEFAULT NULL COMMENT '分佣比例',
  `cos_fee` int NULL DEFAULT NULL COMMENT '分佣金额',
  `is_kol_product` int NULL DEFAULT NULL COMMENT '是否有达人特殊佣金 0 表示没有 1表示有',
  `active_status` int NULL DEFAULT NULL COMMENT '活动状态 0 表示未活动 1 表示在活动',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) UNSIGNED ZEROFILL NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `index_unique_product_id_app_id`(`product_id` ASC, `app_id` ASC) USING BTREE COMMENT '商品加应用唯一'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_product
-- ----------------------------

-- ----------------------------
-- Table structure for web_cps_product_link_info
-- ----------------------------
DROP TABLE IF EXISTS `web_cps_product_link_info`;
CREATE TABLE `web_cps_product_link_info`  (
  `id` bigint UNSIGNED NOT NULL AUTO_INCREMENT,
  `dy_deeplink` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音deep link',
  `dy_zlink` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '抖音zlink',
  `inside_product_id` int NULL DEFAULT NULL COMMENT '内部商品管理中商品ID',
  `external_info` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '扩展信息',
  `app_id` int NULL DEFAULT NULL COMMENT '应用ID',
  `remark` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint(1) UNSIGNED ZEROFILL NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `inside_product_id`(`inside_product_id` ASC) USING BTREE COMMENT '内部商品ID索引'
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_cps_product_link_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_creative
-- ----------------------------
DROP TABLE IF EXISTS `web_creative`;
CREATE TABLE `web_creative`  (
  `creative_id` int NOT NULL AUTO_INCREMENT COMMENT '广告创意ID',
  `creative_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `time_hour` int NULL DEFAULT NULL COMMENT '日期时间整型',
  `crid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'DSP创意ID， 保证DSP层级下的唯一性，作为竞价时的唯一创意ID',
  `crmd5` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创意md5',
  `slot_id` int NULL DEFAULT NULL COMMENT '渠道广告位ID',
  `dsp_id` int NULL DEFAULT NULL COMMENT '所属DSP',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT 'DSP广告位ID',
  `plan_id` int NULL DEFAULT NULL COMMENT '广告计划ID',
  `creative_type` int NULL DEFAULT NULL COMMENT '创意类型（广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频）',
  `tpid` int NULL DEFAULT NULL COMMENT '模板ID',
  `dp_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'dp地址',
  `creative_set` int NULL DEFAULT 0 COMMENT '创意设置 0-暂停 1-启动 2-删除',
  `content_type` int NULL DEFAULT 1 COMMENT '推广类型（必填，1:链接推广,2:应用推广,3:快应用推广，4deeplink 推广+应用下载）',
  `creative_status` int NULL DEFAULT 0 COMMENT '创意审核 - 0-未审核 1-已通过 2-未通过 ',
  `creative_describe` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创意审核描述',
  `cert` int NULL DEFAULT 0 COMMENT '统一审核状态  0:未审核，1审核通过，2审核不通过 3-部分通过 4-部分拒绝',
  `refuse_reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '统一审核原因',
  `deeplink` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Deeplink',
  `landing_page` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '落地页url (content_type为1、3时必填)',
  `app_pkg` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '应用包名 (content_type为2时必填)',
  `img_url` varchar(2550) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片url (多张图片用\",\"分隔)',
  `video_url` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '视频url',
  `video_size` int NULL DEFAULT NULL COMMENT '视频大小',
  `duration` int NULL DEFAULT NULL COMMENT '视频时长',
  `width` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片宽度(多张图片用\",\"分隔)',
  `height` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片高度(多张图片用\",\"分隔)',
  `img_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片大小(多张图片用\",\"分隔)',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
  `text_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文本描述',
  `brand` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品牌描述',
  `button` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '按钮描述',
  `video_width` tinyint NULL DEFAULT NULL COMMENT '视频宽度',
  `video_height` tinyint NULL DEFAULT NULL COMMENT '视频高度',
  `video_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '视频文件类型',
  `start_time` date NULL DEFAULT NULL COMMENT '创意有效日期',
  `end_time` date NULL DEFAULT NULL COMMENT '创意有效日期',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创意创建日期 默认为当前时间',
  `last_update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '创意最后修改时间',
  PRIMARY KEY (`creative_id`) USING BTREE,
  UNIQUE INDEX `un_web_creative_01`(`creative_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '创意信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_creative
-- ----------------------------

-- ----------------------------
-- Table structure for web_creative_ext
-- ----------------------------
DROP TABLE IF EXISTS `web_creative_ext`;
CREATE TABLE `web_creative_ext`  (
  `creative_id` int NULL DEFAULT NULL COMMENT '广告创意ID',
  `oppo_crid` int NULL DEFAULT NULL COMMENT '创意订单',
  `mei_tu_max_crid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'meiTuMax创意订单',
  INDEX `creative_id`(`creative_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '创意媒体扩展表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_creative_ext
-- ----------------------------

-- ----------------------------
-- Table structure for web_creative_verify
-- ----------------------------
DROP TABLE IF EXISTS `web_creative_verify`;
CREATE TABLE `web_creative_verify`  (
  `verify_id` int NOT NULL AUTO_INCREMENT COMMENT '审核ID',
  `creative_id` int NOT NULL COMMENT '广告创意ID',
  `channel_id` int NULL DEFAULT NULL COMMENT 'adx ID',
  `channel_verify_status` int NOT NULL DEFAULT 0 COMMENT '审核状态 - 0-未审核 1-已通过 2-未通过',
  `verify_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核信息(审核失败原因)',
  `verify_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '审核时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创意创建日期 默认为当前时间',
  `last_update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创意最后修改时间',
  PRIMARY KEY (`verify_id`) USING BTREE,
  UNIQUE INDEX `un_web_creative_verify_01`(`creative_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '创意审核表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_creative_verify
-- ----------------------------

-- ----------------------------
-- Table structure for web_data_merge_log
-- ----------------------------
DROP TABLE IF EXISTS `web_data_merge_log`;
CREATE TABLE `web_data_merge_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `task_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务名称',
  `merge_data_size` int NULL DEFAULT NULL COMMENT '合并数据',
  `biz_state` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT 'UNSYNC' COMMENT '业务状态',
  `time_interval` int NULL DEFAULT 0 COMMENT '时间间隔',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_data_merge_log
-- ----------------------------

-- ----------------------------
-- Table structure for web_dau_config
-- ----------------------------
DROP TABLE IF EXISTS `web_dau_config`;
CREATE TABLE `web_dau_config`  (
  `dau_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一自增主键。',
  `dau_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'dau名称。',
  `dau_num` bigint UNSIGNED NULL DEFAULT 0 COMMENT 'dau个数值。',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间。',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间。',
  `update_by` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最后操作人。',
  `status` int NULL DEFAULT 0 COMMENT '默认0     1 停用',
  `uniform_put` tinyint NULL DEFAULT 1 COMMENT '是否匀速投放0是1否',
  `ignore_qps` tinyint NULL DEFAULT 1 COMMENT '是否无视qps配置0是1否',
  PRIMARY KEY (`dau_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_dau_config
-- ----------------------------

-- ----------------------------
-- Table structure for web_dau_slot_dsp
-- ----------------------------
DROP TABLE IF EXISTS `web_dau_slot_dsp`;
CREATE TABLE `web_dau_slot_dsp`  (
  `dau_id` int NULL DEFAULT NULL COMMENT 'dau ID 唯一的',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT 'dsp 广告位 ID ',
  `status` int NULL DEFAULT 0 COMMENT '默认0   1 删除',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP  ID',
  `dau_proportion` int NULL DEFAULT 0 COMMENT 'dau共享比例。',
  `dau_proportion_num` bigint NULL DEFAULT 0 COMMENT 'dau共享比例数值。',
  `dau_proportion_set` int NULL DEFAULT 0 COMMENT 'dau设置共享比例类型（1.手动，2.自动）'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_dau_slot_dsp
-- ----------------------------

-- ----------------------------
-- Table structure for web_dsp_link
-- ----------------------------
DROP TABLE IF EXISTS `web_dsp_link`;
CREATE TABLE `web_dsp_link`  (
  `link_id` int NOT NULL AUTO_INCREMENT COMMENT '投放链接编号',
  `dsp_id` int NOT NULL COMMENT 'dsp编号',
  `link_platform` tinyint NULL DEFAULT NULL COMMENT '平台：1-Android，2-IOS，3-Android+IOS，4-快应用',
  `link_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '链接名称',
  `link_channel` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '链接渠道号',
  `link_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '投放链接',
  `deeplink` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '唤起链接',
  `link_remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '备注',
  `link_ext` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '扩展字段',
  `report_url` varchar(2550) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上报链接',
  `is_delete` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否删除 1 表示是，0 表示否',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`link_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_dsp_link
-- ----------------------------

-- ----------------------------
-- Table structure for web_fortune_info
-- ----------------------------
DROP TABLE IF EXISTS `web_fortune_info`;
CREATE TABLE `web_fortune_info`  (
  `fortune_id` int NOT NULL AUTO_INCREMENT COMMENT '运势信息唯一id',
  `fortune_grade` int NULL DEFAULT NULL COMMENT '运势等级：1：良、2：中、3：差',
  `fortune_type` int NULL DEFAULT NULL COMMENT '运势类型：1：整体运势、2：事业运势、3：情感运势、4：财运运势、5：健康运势、6：年运势',
  `fortune_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '运势内容',
  `fortune_date` int NULL DEFAULT NULL COMMENT '运势内容年份，如：2022，对应2022年提供内容。',
  PRIMARY KEY (`fortune_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_fortune_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_idea
-- ----------------------------
DROP TABLE IF EXISTS `web_idea`;
CREATE TABLE `web_idea`  (
  `idea_id` int NOT NULL AUTO_INCREMENT COMMENT '创意ID',
  `dsp_id` int NOT NULL COMMENT 'DSP ID',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP 广告位 ID',
  `task_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '任务ID',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'URL 链接（多个链接逗号分割）',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片url (多张图片用\",\"分隔)',
  `idea_type` int NOT NULL COMMENT '创意类型（广告位类型：1-banner，2-开屏，3-插屏，4-原生，5-激励视频）',
  `idea_status` int NOT NULL DEFAULT 1 COMMENT '状态    1  开启   2 禁用  3 删除',
  `landing_page` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '落地页',
  `dp_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT 'DP地址',
  `idea_style` int NOT NULL COMMENT '创意形式  1  图片  2 视频',
  `idea_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题（开屏，插屏没有）',
  `idea_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述（开屏，插屏没有）',
  `width` int NULL DEFAULT NULL COMMENT '素材宽度',
  `height` int NULL DEFAULT NULL COMMENT '素材高度',
  `video_width` int NULL DEFAULT NULL COMMENT '视频宽度',
  `video_height` int NULL DEFAULT NULL COMMENT '视频高度',
  `callback_url` varchar(1500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '回调地址，比如曝光，点击',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `last_update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`idea_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '创意表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_idea
-- ----------------------------

-- ----------------------------
-- Table structure for web_match_info
-- ----------------------------
DROP TABLE IF EXISTS `web_match_info`;
CREATE TABLE `web_match_info`  (
  `match_id` int NOT NULL AUTO_INCREMENT COMMENT '匹配信息唯一编号',
  `match_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '匹配信息内容',
  `match_date` int NULL DEFAULT NULL COMMENT '匹配信息年份信息 如：2022 则对应2022年的信息内容。',
  PRIMARY KEY (`match_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_match_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_channel
-- ----------------------------
DROP TABLE IF EXISTS `web_report_channel`;
CREATE TABLE `web_report_channel`  (
  `report_date` int NOT NULL COMMENT '时间',
  `app_id` int NULL DEFAULT NULL COMMENT '应用编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '广告位ID',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道ID',
  `show_smt` int NULL DEFAULT NULL COMMENT '展示数',
  `clk_smt` int NULL DEFAULT NULL COMMENT '点击数',
  `down_smt` int NULL DEFAULT NULL COMMENT '下载数',
  `income` bigint NULL DEFAULT 0 COMMENT '收入',
  INDEX `un_web_report_channel_01`(`report_date` ASC, `channel_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '渠道报表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_channel
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_channel_slot
-- ----------------------------
DROP TABLE IF EXISTS `web_report_channel_slot`;
CREATE TABLE `web_report_channel_slot`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `win_smt` int NULL DEFAULT 0 COMMENT '竞价量',
  `uni_win_smt` int NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `dp_smt` int NULL DEFAULT 0 COMMENT 'dp点击量',
  `ads_smt` int NULL DEFAULT 0 COMMENT '应用开始下载',
  `ade_smt` int NULL DEFAULT 0 COMMENT '应用开始完成',
  `ais_smt` int NULL DEFAULT 0 COMMENT '应用开始安装',
  `aie_smt` int NULL DEFAULT 0 COMMENT '应用安装完成',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `bid_price` bigint NULL DEFAULT 0 COMMENT '媒体竞价出价,单位0.0000001rmb',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` bigint NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `auction_price` bigint NULL DEFAULT 0 COMMENT '最终拍卖价格,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  `bid_dsp_price` bigint NULL DEFAULT 0 COMMENT 'ADX竞价出价,单位0.0000001rmb',
  `win_price` bigint NULL DEFAULT 0 COMMENT '媒体获胜竞价,单位0.0000001rmb',
  `timeout_number` int NULL DEFAULT 0 COMMENT '超时数',
  `deeplink_number` int NULL DEFAULT 0 COMMENT 'deeplink填充数',
  `time_minute` bigint NULL DEFAULT NULL COMMENT '分钟',
  `dp_clk_smt` int NULL DEFAULT 0 COMMENT 'dp 点击个数',
  `real_req` int NULL DEFAULT 0 COMMENT '渠道真实请求数',
  `real_res` int NULL DEFAULT 0 COMMENT '真实响应给渠道的数',
  INDEX `nm_web_report_mat_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_mat_4`(`slot_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_5`(`time_minute` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_channel_slot
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_clk_behavior
-- ----------------------------
DROP TABLE IF EXISTS `web_report_clk_behavior`;
CREATE TABLE `web_report_clk_behavior`  (
  `time_hour` int NULL DEFAULT NULL COMMENT '数据上报的时间',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `dsp_id` int NULL DEFAULT NULL COMMENT 'DSP编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '渠道广告位编号',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT 'DSP广告位编号',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击次数',
  `regular` int NULL DEFAULT 0 COMMENT '常规点击',
  `swipe` int NULL DEFAULT 0 COMMENT '滑动点击',
  `shake` int NULL DEFAULT 0 COMMENT '摇一摇',
  `custom_gestures` int NULL DEFAULT 0 COMMENT '自定义手势',
  `twist` int NULL DEFAULT 0 COMMENT '扭一扭',
  `erase` int NULL DEFAULT 0 COMMENT '擦除',
  `abnormal` int NULL DEFAULT 0 COMMENT '异常数据',
  UNIQUE INDEX `un_web_report_clk_behavior_2`(`time_hour` ASC, `slot_id` ASC, `dsp_slot_id` ASC) USING BTREE,
  INDEX `no_web_report_clk_behavior_1`(`time_hour` DESC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '点击行为报表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_clk_behavior
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_collect
-- ----------------------------
DROP TABLE IF EXISTS `web_report_collect`;
CREATE TABLE `web_report_collect`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `date_created` int NULL DEFAULT NULL COMMENT '创建日期',
  `report_date` int NULL DEFAULT NULL COMMENT '日期时间',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `settle_way` int NULL DEFAULT NULL COMMENT '结算方式(1:CPM,2:CPD,3:CPA)',
  `already_show_smt` int NULL DEFAULT NULL COMMENT '结算展示',
  `already_clk_smt` int NULL DEFAULT NULL COMMENT '结算点击',
  `already_expenses` bigint NULL DEFAULT NULL COMMENT '结算支出',
  `await_show_smt` int NULL DEFAULT NULL COMMENT '待结展示量',
  `await_clk_smt` int NULL DEFAULT NULL COMMENT '待结点击量',
  `await_expenses` bigint NULL DEFAULT NULL COMMENT '待结支出',
  `ticket_url` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '票据的路径/多个由逗号分割',
  `is_show` int NULL DEFAULT NULL COMMENT '是否展示（0-已展示，1-未展示）',
  `odd` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '快递单号',
  `is_account` int NULL DEFAULT NULL COMMENT '是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `detail_id` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '明细ID',
  `set_show_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作者名称',
  `set_show_time` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`report_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_collect
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_confluence
-- ----------------------------
DROP TABLE IF EXISTS `web_report_confluence`;
CREATE TABLE `web_report_confluence`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `report_date` int NULL DEFAULT NULL COMMENT '日期时间',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `channel_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '渠道名称',
  `show_smt` int NULL DEFAULT NULL COMMENT '展示量',
  `show_smt_expected` int NULL DEFAULT NULL COMMENT '展示量预期 用于修改下载等',
  `clk_smt` int NULL DEFAULT NULL COMMENT '点击量',
  `clk_smt_expected` int NULL DEFAULT NULL COMMENT '点击量预期 用于修改下载等',
  `expenses` bigint NULL DEFAULT NULL COMMENT '结算金额',
  `expenses_expected` bigint NULL DEFAULT NULL COMMENT '结算金额预期 用于修改下载等',
  `is_ticket` int NULL DEFAULT NULL COMMENT '是否开票（0-已开票，1-未开票）',
  `ticket_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '下载票据的路径',
  `is_account` int NULL DEFAULT NULL COMMENT '是否结算（0-已结算，1-未结算）',
  `is_right` int NULL DEFAULT NULL COMMENT '对账状态（0-已对账，1-部分对账，2-未对张)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`report_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_confluence
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_detail
-- ----------------------------
DROP TABLE IF EXISTS `web_report_detail`;
CREATE TABLE `web_report_detail`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '报表编号',
  `report_date` int NULL DEFAULT NULL COMMENT '时间',
  `slot_id` int NULL DEFAULT NULL COMMENT '广告编号',
  `show_smt` int NULL DEFAULT NULL COMMENT '展示数',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT '预算广告位编号',
  `dsp_id` int NULL DEFAULT NULL COMMENT '预算编号',
  `mark` int NULL DEFAULT NULL COMMENT '标识 0-已展示，1-已对账，2-未对账',
  `show_smt_expected` int NULL DEFAULT NULL COMMENT '展示数预期此预期字段用于修改导出等',
  `clk_smt` int NULL DEFAULT NULL COMMENT '点击数',
  `clk_smt_expected` int NULL DEFAULT NULL COMMENT '点击数预期此预期字段用于修改导出等',
  `settle_way` int NULL DEFAULT NULL COMMENT '结算方式(1:CPM,2:CPD,3:CPA)',
  `expenses` bigint NULL DEFAULT 0 COMMENT '支出',
  `expenses_expected` bigint NULL DEFAULT NULL COMMENT '支出预期此预期字段用于修改导出等',
  `remark` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `is_right` int NULL DEFAULT NULL COMMENT '对账状态（0-已展示，1-已对账，2-未对账）',
  `set_show_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作者名称',
  `set_show_time` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`report_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_detail
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_dist
-- ----------------------------
DROP TABLE IF EXISTS `web_report_dist`;
CREATE TABLE `web_report_dist`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `cpc_req_smt` int NULL DEFAULT 0 COMMENT 'cpc 请求量',
  `cpc_res_smt` int NULL DEFAULT 0 COMMENT 'cpc 返回量',
  `app_req_smt` int NULL DEFAULT 0 COMMENT 'app 请求量',
  `app_res_smt` int NULL DEFAULT 0 COMMENT 'app 返回量',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `ads_smt` int NULL DEFAULT 0 COMMENT '应用开始下载',
  `uni_ads_smt` int NULL DEFAULT 0 COMMENT '有效应用开始下载',
  `ade_smt` int NULL DEFAULT 0 COMMENT '应用开始完成',
  `uni_ade_smt` int NULL DEFAULT 0 COMMENT '有效应用开始完成',
  `ais_smt` int NULL DEFAULT 0 COMMENT '应用开始安装',
  `uni_ais_smt` int NULL DEFAULT 0 COMMENT '有效应用开始安装',
  `aie_smt` int NULL DEFAULT 0 COMMENT '应用安装完成',
  `uni_aie_smt` int NULL DEFAULT 0 COMMENT '有效应用安装完成',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` bigint NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  INDEX `nm_web_report_dist_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_dist_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_dist_4`(`slot_id` ASC) USING BTREE,
  INDEX `nm_web_report_dist_3`(`dsp_id` ASC) USING BTREE,
  INDEX `nm_web_report_dist_5`(`dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '应用分发后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_dist
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_finance
-- ----------------------------
DROP TABLE IF EXISTS `web_report_finance`;
CREATE TABLE `web_report_finance`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `corporate_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `time_hour` int NULL DEFAULT NULL COMMENT '生成日期',
  `bill_amount` bigint NULL DEFAULT NULL COMMENT '账单金额',
  `outstanding_amount` bigint NULL DEFAULT NULL COMMENT '未出金额',
  `is_ticket` int NULL DEFAULT NULL COMMENT '是否到票：（0-是，1-否）',
  `is_payment` int NULL DEFAULT 1 COMMENT '是否支付：（0-是，1-否）',
  `payment_date` int NULL DEFAULT NULL COMMENT '支付日期',
  `subject_id` int NULL DEFAULT NULL COMMENT '付款主体',
  `invoice_date` int NULL DEFAULT NULL COMMENT '发票日期',
  `invoice_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发票号码',
  `invoice_content` int NULL DEFAULT NULL COMMENT '发票内容：（0-信息服务费，1-广告发布费，2-技术服务费，3-其他费用）',
  `payment` bigint NULL DEFAULT NULL COMMENT '付款金额',
  `invoice_value` bigint NULL DEFAULT NULL COMMENT '发票金额',
  `business_month` int NULL DEFAULT NULL COMMENT '业务月份',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`report_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_finance
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_ledger
-- ----------------------------
DROP TABLE IF EXISTS `web_report_ledger`;
CREATE TABLE `web_report_ledger`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `report_date` int NULL DEFAULT NULL COMMENT '时间',
  `app_id` int NULL DEFAULT NULL COMMENT '应用编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '广告位ID',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT 'DSP广告位ID',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道ID',
  `dsp_id` int NULL DEFAULT NULL COMMENT 'DSP ID',
  `req_smt` int NULL DEFAULT NULL COMMENT '请求数',
  `res_smt` int NULL DEFAULT NULL COMMENT '返回数',
  `show_smt` int NULL DEFAULT NULL COMMENT '展示数',
  `show_smt_expected` int NULL DEFAULT NULL COMMENT '展示数预期此预期字段用于修改导出等',
  `clk_smt` int NULL DEFAULT NULL COMMENT '点击数',
  `clk_smt_expected` int NULL DEFAULT NULL COMMENT '点击数预期此预期字段用于修改导出等',
  `down_smt` int NULL DEFAULT NULL COMMENT '下载数',
  `down_smt_expected` int NULL DEFAULT NULL COMMENT '下载数预期此预期字段用于修改导出等',
  `income` bigint NULL DEFAULT NULL COMMENT '收入',
  `income_expected` bigint NULL DEFAULT NULL COMMENT '收入预期此预期字段用于修改导出等',
  `expenses` bigint NULL DEFAULT 0 COMMENT '支出',
  `expenses_expected` bigint NULL DEFAULT NULL COMMENT '支出预期此预期字段用于修改导出等',
  `data_sources` int NULL DEFAULT 0 COMMENT '数据来源(0:数据库1:Excel)',
  `is_import` int NULL DEFAULT 0 COMMENT '是否导入(0:否 1:是)',
  `is_show` int NULL DEFAULT 0 COMMENT '是否展示(0:否 1:是)',
  `settle_way` int NULL DEFAULT NULL COMMENT '结算方式(1:CPM,2:CPD,3:CPA)',
  `divided_into` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分成比例',
  `deduction` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '扣量比例',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `set_show_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作者名称',
  `set_show_time` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '设置/展示操作时间',
  `importer_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '导入数据者',
  `importer_time` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '导入数据时间',
  PRIMARY KEY (`report_id`) USING BTREE,
  INDEX `no_adm_report_ledger_1`(`report_date` ASC) USING BTREE,
  INDEX `no_adm_report_ledger_2`(`channel_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '分类账报表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_ledger
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_mat
-- ----------------------------
DROP TABLE IF EXISTS `web_report_mat`;
CREATE TABLE `web_report_mat`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `win_smt` int NULL DEFAULT 0 COMMENT '竞价量',
  `uni_win_smt` int NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `dp_smt` int NULL DEFAULT 0 COMMENT 'dp点击量',
  `ads_smt` int NULL DEFAULT 0 COMMENT '应用开始下载',
  `ade_smt` int NULL DEFAULT 0 COMMENT '应用开始完成',
  `ais_smt` int NULL DEFAULT 0 COMMENT '应用开始安装',
  `aie_smt` int NULL DEFAULT 0 COMMENT '应用安装完成',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `bid_price` bigint NULL DEFAULT 0 COMMENT '媒体竞价出价,单位0.0000001rmb',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` bigint NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `auction_price` bigint NULL DEFAULT 0 COMMENT '最终拍卖价格,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  `bid_dsp_price` bigint NULL DEFAULT 0 COMMENT 'ADX竞价出价,单位0.0000001rmb',
  `win_price` bigint NULL DEFAULT 0 COMMENT '媒体获胜竞价,单位0.0000001rmb',
  `plan_id` int NULL DEFAULT NULL COMMENT '计划编号',
  `creative_id` int NULL DEFAULT NULL COMMENT '创意编号',
  `timeout_number` int NULL DEFAULT 0 COMMENT '超时数',
  `deeplink_number` int NULL DEFAULT 0 COMMENT 'deeplink填充数',
  `dp_clk_smt` int NULL DEFAULT 0 COMMENT 'dp 点击个数',
  `dau_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求数 dsp_slot_id+slot_id',
  `dau_dsp_slot_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求统计 dsp_slot_id',
  `dau_slot_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求统计 slot_id',
  `dau_conf_id` int NULL DEFAULT 0 COMMENT 'DAU 配置ID',
  `effective_res_smt` int NULL DEFAULT 0 COMMENT '有效的填充个数（预算填充的金额 大于 媒体金额和利润之和',
  INDEX `nm_web_report_mat_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_mat_4`(`slot_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_3`(`dsp_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_5`(`dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_mat
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_mat_cpa
-- ----------------------------
DROP TABLE IF EXISTS `web_report_mat_cpa`;
CREATE TABLE `web_report_mat_cpa`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `monitor_id` int NULL DEFAULT 0 COMMENT '渠道 投放链接编号',
  `link_id` int NULL DEFAULT 0 COMMENT 'DSP 投放链接编号',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `uni_win_smt` int NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `activate` int NULL DEFAULT 0 COMMENT '激活',
  `evoke` int NULL DEFAULT 0 COMMENT '唤起',
  `login` int NULL DEFAULT 0 COMMENT '登录',
  `register` int NULL DEFAULT 0 COMMENT '注册',
  `payment` int NULL DEFAULT 0 COMMENT '付费',
  `customer_acquisition` int NULL DEFAULT 0 COMMENT '获客',
  `next_stay` int NULL DEFAULT 0 COMMENT '次留',
  `visits` int NULL DEFAULT 0 COMMENT '访问',
  `authentication` int NULL DEFAULT 0 COMMENT '认证',
  `place_order` int NULL DEFAULT 0 COMMENT '下单',
  `finish_the_order` int NULL DEFAULT 0 COMMENT '完单',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `win_price` bigint NULL DEFAULT 0 COMMENT '媒体获胜竞价,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  INDEX `nm_web_report_mat_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_mat_4`(`link_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_3`(`dsp_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_5`(`monitor_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_mat_cpa
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_mat_cpa_temp
-- ----------------------------
DROP TABLE IF EXISTS `web_report_mat_cpa_temp`;
CREATE TABLE `web_report_mat_cpa_temp`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `monitor_id` int NULL DEFAULT 0 COMMENT '渠道 投放链接编号',
  `link_id` int NULL DEFAULT 0 COMMENT 'DSP 投放链接编号',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `uni_win_smt` int NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `activate` int NULL DEFAULT 0 COMMENT '激活',
  `evoke` int NULL DEFAULT 0 COMMENT '唤起',
  `login` int NULL DEFAULT 0 COMMENT '登录',
  `register` int NULL DEFAULT 0 COMMENT '注册',
  `payment` int NULL DEFAULT 0 COMMENT '付费',
  `customer_acquisition` int NULL DEFAULT 0 COMMENT '获客',
  `next_stay` int NULL DEFAULT 0 COMMENT '次留',
  `visits` int NULL DEFAULT 0 COMMENT '访问',
  `authentication` int NULL DEFAULT 0 COMMENT '认证',
  `place_order` int NULL DEFAULT 0 COMMENT '下单',
  `finish_the_order` int NULL DEFAULT 0 COMMENT '完单',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `win_price` bigint NULL DEFAULT 0 COMMENT '媒体获胜竞价,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX `nm_web_report_mat_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_mat_4`(`link_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_3`(`dsp_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_5`(`monitor_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_mat_cpa_temp
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_mat_temp
-- ----------------------------
DROP TABLE IF EXISTS `web_report_mat_temp`;
CREATE TABLE `web_report_mat_temp`  (
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT 0 COMMENT 'Channel编号',
  `dsp_id` int NULL DEFAULT 0 COMMENT 'DSP编号',
  `app_id` int NULL DEFAULT 0 COMMENT '应用编号',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'DSP 广告位编号',
  `req_smt` int NULL DEFAULT 0 COMMENT '请求量',
  `res_smt` int NULL DEFAULT 0 COMMENT '返回量',
  `win_smt` int NULL DEFAULT 0 COMMENT '竞价量',
  `uni_win_smt` int NULL DEFAULT 0 COMMENT '有效竞价量',
  `show_smt` int NULL DEFAULT 0 COMMENT '展示量',
  `uni_show_smt` int NULL DEFAULT 0 COMMENT '有效展示量',
  `clk_smt` int NULL DEFAULT 0 COMMENT '点击量',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `dp_smt` int NULL DEFAULT 0 COMMENT 'dp点击量',
  `ads_smt` int NULL DEFAULT 0 COMMENT '应用开始下载',
  `ade_smt` int NULL DEFAULT 0 COMMENT '应用开始完成',
  `ais_smt` int NULL DEFAULT 0 COMMENT '应用开始安装',
  `aie_smt` int NULL DEFAULT 0 COMMENT '应用安装完成',
  `req_duration` int NULL DEFAULT NULL COMMENT '请求时长',
  `bid_price` bigint NULL DEFAULT 0 COMMENT '媒体竞价出价,单位0.0000001rmb',
  `base_price` bigint NULL DEFAULT 0 COMMENT 'dsp的基础出价,单位0.0000001rmb',
  `real_bid_price` bigint NULL DEFAULT 0 COMMENT '我们出价给媒体的,单位0.0000001rmb',
  `auction_price` bigint NULL DEFAULT 0 COMMENT '最终拍卖价格,单位0.0000001rmb',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  `bid_dsp_price` bigint NULL DEFAULT 0 COMMENT 'ADX竞价出价,单位0.0000001rmb',
  `win_price` bigint NULL DEFAULT 0 COMMENT '媒体获胜竞价,单位0.0000001rmb',
  `plan_id` int NULL DEFAULT NULL COMMENT '计划编号',
  `creative_id` int NULL DEFAULT NULL COMMENT '创意编号',
  `timeout_number` int NULL DEFAULT 0 COMMENT '超时数',
  `deeplink_number` int NULL DEFAULT 0 COMMENT 'deeplink填充数',
  `time_minute` bigint NULL DEFAULT NULL COMMENT '分钟',
  `dp_clk_smt` int NULL DEFAULT 0 COMMENT 'dp 点击个数',
  `dau_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求数 dsp_slot_id+slot_id',
  `dau_dsp_slot_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求统计 dsp_slot_id',
  `dau_slot_req_smt` int NULL DEFAULT 0 COMMENT 'DAU请求统计 slot_id',
  `dau_conf_id` int NULL DEFAULT 0 COMMENT 'DAU 配置id',
  `effective_res_smt` int NULL DEFAULT 0 COMMENT '有效的填充个数（预算填充的金额 大于 媒体金额和利润之和）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX `nm_web_report_mat_2`(`channel_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_1`(`time_hour` ASC) USING BTREE,
  INDEX `nm_web_report_mat_4`(`slot_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_3`(`dsp_id` ASC) USING BTREE,
  INDEX `nm_web_report_mat_5`(`dsp_slot_id` ASC) USING BTREE,
  INDEX `idx_timeminute`(`time_minute` ASC) USING BTREE,
  INDEX `idx_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '后台报表信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_mat_temp
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_rule
-- ----------------------------
DROP TABLE IF EXISTS `web_report_rule`;
CREATE TABLE `web_report_rule`  (
  `time_hour` int NOT NULL COMMENT '对于请求的时间',
  `req_sum` int NOT NULL COMMENT '总请求数',
  `channel_id` int NOT NULL COMMENT 'Channel编号',
  `dsp_id` int NOT NULL COMMENT 'DSP编号',
  `slot_id` int NOT NULL COMMENT '广告位编号',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP 广告位编号',
  `device_start_sec` int NOT NULL DEFAULT 0 COMMENT 'device_start_sec',
  `device_name_md5` int NOT NULL DEFAULT 0 COMMENT 'device_name_md5',
  `hardware_machine` int NOT NULL DEFAULT 0 COMMENT 'hardware_machine',
  `physical_memory_byte` int NOT NULL DEFAULT 0 COMMENT 'physical_memory_byte',
  `harddisk_size_byte` int NOT NULL DEFAULT 0 COMMENT 'harddisk_size_byte',
  `system_update_sec` int NOT NULL DEFAULT 0 COMMENT 'system_update_sec',
  `hardware_model` int NOT NULL DEFAULT 0 COMMENT 'hardware_model',
  `country` int NOT NULL DEFAULT 0 COMMENT 'country',
  `language` int NOT NULL DEFAULT 0 COMMENT 'language',
  `time_zone` int NOT NULL DEFAULT 0 COMMENT 'time_zone',
  `mango_idfv` int NOT NULL DEFAULT 0 COMMENT 'manggo_idfv',
  `mango_cpu_num` int NOT NULL DEFAULT 0 COMMENT 'manggo_cpu_num',
  `mark` int NOT NULL DEFAULT 0 COMMENT '标记（0：未聚合数据，1：半聚合数据，2：全聚合数据）'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_rule
-- ----------------------------

-- ----------------------------
-- Table structure for web_report_secondhand
-- ----------------------------
DROP TABLE IF EXISTS `web_report_secondhand`;
CREATE TABLE `web_report_secondhand`  (
  `second_hand_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一id',
  `time_hour` int NULL DEFAULT 0 COMMENT '数据对应的上报请求时间(小时)',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号',
  `slot_id` int NULL DEFAULT NULL COMMENT '渠道广告编号',
  `dsp_id` int NULL DEFAULT NULL COMMENT '预算编号',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT '预算广告位编号',
  `number_filters` int NULL DEFAULT NULL COMMENT '秒针过滤数量',
  `req_total` int NULL DEFAULT NULL COMMENT '请求总量',
  `interface_total` int NULL DEFAULT NULL COMMENT '接口调用总量',
  `filter_percentage` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '过滤百分比',
  `mark` int NULL DEFAULT 0 COMMENT '标记',
  PRIMARY KEY (`second_hand_id`) USING BTREE,
  INDEX `no_web_report_secondhand_1`(`time_hour` ASC) USING BTREE COMMENT '时间索引'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '秒针过滤统计表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_report_secondhand
-- ----------------------------

-- ----------------------------
-- Table structure for web_slot_dsp
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_dsp`;
CREATE TABLE `web_slot_dsp`  (
  `dsp_slot_id` int NOT NULL AUTO_INCREMENT COMMENT 'DSP 广告位编号',
  `dsp_id` int NOT NULL COMMENT 'DSP 编号',
  `slot_type_id` int NOT NULL COMMENT 'DSP 广告位类型',
  `dsp_slot_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'DSP 广告位名称',
  `dsp_slot_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT 'DSP 提供广告位id',
  `dsp_slot_ext` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT 'DSP 提供广告位扩展信息',
  `billing_type` tinyint NULL DEFAULT NULL COMMENT 'DSP 广告预算类型',
  `settlement_type` tinyint NULL DEFAULT NULL COMMENT 'DSP 合作模式 0-固价 1-分成 2-竞价',
  `cpm_price` int NULL DEFAULT NULL COMMENT 'DSP CPM价格',
  `max_qps` int NULL DEFAULT NULL COMMENT 'DSP 最大值QPS',
  `is_enable` int NULL DEFAULT NULL COMMENT 'DSP 状态',
  `app_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '应用名称',
  `app_bundle` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '媒体-包名',
  `app_ver` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '媒体-应用版本',
  `budget` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'DSP 上游预算',
  `replace_domain_status` tinyint NOT NULL DEFAULT 0 COMMENT '是否启动替换预算域名，0-否，1-是',
  `evenly_status` tinyint NOT NULL DEFAULT 0 COMMENT '是否启动均匀投放，0-否，1-是',
  `flow_type` tinyint NULL DEFAULT 0 COMMENT '流量类型，1-展示，2-请求',
  `flow_size` int NULL DEFAULT 0 COMMENT '流量值  ',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  `route_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `app_type` int NULL DEFAULT NULL COMMENT '应用类型/设备类型  1- Android    2 - ios    3 - 鸿蒙  4-其他',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `tag` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '标签。 （方便分类查询搜索)',
  `subject_id` int NULL DEFAULT NULL COMMENT '主体id（用于区分属于那个广告主的预算id）',
  PRIMARY KEY (`dsp_slot_id`) USING BTREE,
  INDEX `web_slot_dsp_idx_dsp_id`(`dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'DSP 广告位信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_dsp
-- ----------------------------

-- ----------------------------
-- Table structure for web_slot_flow
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_flow`;
CREATE TABLE `web_slot_flow`  (
  `flow_id` int NOT NULL AUTO_INCREMENT COMMENT '广告流量编号',
  `slot_id` int NOT NULL COMMENT '广告位编号',
  `dsp_slot_id` int NOT NULL COMMENT 'DSP 广告位编号',
  `flow_size` int NOT NULL DEFAULT 0 COMMENT '流量值',
  `second_hand_size` int NOT NULL DEFAULT 0 COMMENT '秒针请求限量',
  `flow_type` int NULL DEFAULT NULL COMMENT '流量类型，1-展示限制，2-请求限制，3-点击限制',
  `channel_bidfloor` int NOT NULL DEFAULT 0 COMMENT '渠道最高价（单位：分）',
  `dsp_bidfloor` int NOT NULL DEFAULT 0 COMMENT 'dsp底价（单位：分）',
  `profit_rate` int NOT NULL DEFAULT 0 COMMENT '利润率，100 表示 100%利润',
  `is_evenly` tinyint NOT NULL DEFAULT 0 COMMENT '是否启动均匀投放，0-否，1-是',
  `rta_status` tinyint NOT NULL DEFAULT 0 COMMENT '是否启动rta投放，0-否，1-是',
  `put_time` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '投放时间(\r\n	比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代)',
  `slot_order` int NOT NULL DEFAULT 1 COMMENT '优先级',
  `start_time` date NULL DEFAULT NULL COMMENT '开始投放时间',
  `end_time` date NULL DEFAULT NULL COMMENT '结束投放时间',
  `divided_into` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '分成比例',
  `deduction` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '1' COMMENT '扣量比例',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '审核未通过理由描述',
  `frequency_control_status` tinyint NOT NULL DEFAULT 0 COMMENT '是否取消频控，0-否，1-是',
  `delivery_status` int NULL DEFAULT 0 COMMENT '投放状态：0-启动，1-停止',
  `request_limits` int NULL DEFAULT NULL COMMENT '请求量限制',
  `sort` int NULL DEFAULT NULL COMMENT '排序0是最底下1是最上层',
  `phone_brand` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机品牌',
  `area_id` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区域编号',
  `specific_area` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '指定区域（多个以‘，’分开）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `handlers` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作者姓名',
  `auto_price` tinyint NOT NULL DEFAULT 0 COMMENT '是否自动提价 0-否 1-是',
  `qps` int NOT NULL DEFAULT 0 COMMENT '限制的qps，0表示不限制',
  `keyword` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '过滤关键字',
  PRIMARY KEY (`flow_id`) USING BTREE,
  UNIQUE INDEX `un_web_slot_flow_1`(`slot_id` ASC, `dsp_slot_id` ASC) USING BTREE,
  INDEX `web_slot_flow_idx_dsp_id`(`dsp_slot_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '广告位流量配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_flow
-- ----------------------------

-- ----------------------------
-- Table structure for web_slot_info
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_info`;
CREATE TABLE `web_slot_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `slot_id` int UNSIGNED NOT NULL COMMENT '广告位编号',
  `app_id` int NOT NULL COMMENT '应用编号',
  `channel_id` int NOT NULL COMMENT '渠道编号',
  `slot_type_id` int NULL DEFAULT NULL COMMENT '广告位类型编号',
  `slot_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '广告名称',
  `slot_desc` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '广告位简介',
  `is_enable` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '广告位状态：0-已审核，1-未通过， 2未审核',
  `is_test` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '是否测试状态：0-否，1-是',
  `slot_type` tinyint NULL DEFAULT NULL COMMENT '广告位类型：1-开屏，2-信息流，3-插屏，4-Banner，5-激励视频',
  `size_id` int NULL DEFAULT NULL COMMENT '广告尺寸',
  `customize_size` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '自定义广告尺寸大小',
  `slot_pv` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '广告访问量',
  `billing_type` tinyint NULL DEFAULT NULL COMMENT '广告计费方式 0-CPM ,1-CPD ,2-CPA',
  `settlement_type` tinyint NULL DEFAULT NULL COMMENT '广告结算方式 0-固价 ，1-分成，2-RTB竞价',
  `low_price` int NULL DEFAULT NULL COMMENT '广告低价',
  `is_dp` tinyint NULL DEFAULT NULL COMMENT '是否支持dp上报',
  `is_download` tinyint NULL DEFAULT NULL COMMENT '是否支持下载',
  `budget` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '预算类型(1-滴滴、2-百度、3-360)',
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '广告截图图片路径',
  `reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '未通过描述备注',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `map_slot_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '映射渠道广告位Id',
  `is_deleted` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '1 表示删除，0 表示未删除。\r',
  `slot_ext` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '广告位扩展信息',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `un_web_slot_info_slot_id_1`(`slot_id` ASC) USING BTREE,
  INDEX `fk_web_slot_info_web_slot_type_2`(`slot_type_id` ASC) USING BTREE,
  INDEX `web_slot_info_idx_slot_id`(`slot_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '广告位信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_slot_plan
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_plan`;
CREATE TABLE `web_slot_plan`  (
  `plan_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `creation_time` int NULL DEFAULT NULL COMMENT '创建时间整数',
  `tpid` int NULL DEFAULT NULL COMMENT '模板编号',
  `dsp_id` int NULL DEFAULT NULL COMMENT '用户dsp编号（投放预算）',
  `dsp_slot_id` int NULL DEFAULT NULL COMMENT '广告dsp编号（对应预算方广告位）',
  `plan_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '计划名称',
  `control_way` int NULL DEFAULT NULL COMMENT '控制方式（0-控制展示量 1-控制点击量 2-控制唤醒量）',
  `daily_weight` int NULL DEFAULT NULL COMMENT '日量级',
  `start_time` date NULL DEFAULT NULL COMMENT '开始投放时间',
  `end_time` date NULL DEFAULT NULL COMMENT '结束投放时间',
  `put_time` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放时间(\r\n	比如定向到周日的16点，17点，29点投放，在周二的8点，9点，10点投放，在MySQL里记录为 “0|(16|17|20)|2(08|09|10)”）,全部用0替代)',
  `is_evenly` int NULL DEFAULT NULL COMMENT '是否均匀投放（0-否 1-是）',
  `model_ids` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投放机型编号(格式：1，2，3，4，5，)',
  `put_way` int NULL DEFAULT NULL COMMENT '投放方式（0-通透 1-定向投放）',
  `test_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '人群包路径',
  `state` int NULL DEFAULT 0 COMMENT '状态（0-暂停 1-开启 2-删除）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`plan_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '广告计划表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_plan
-- ----------------------------

-- ----------------------------
-- Table structure for web_slot_size
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_size`;
CREATE TABLE `web_slot_size`  (
  `size_id` int NOT NULL AUTO_INCREMENT COMMENT '广告尺寸编号',
  `slot_size` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '广告尺寸',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  PRIMARY KEY (`size_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_size
-- ----------------------------
INSERT INTO `web_slot_size` VALUES (1, '720*1280', NULL);
INSERT INTO `web_slot_size` VALUES (2, '640*1136', NULL);
INSERT INTO `web_slot_size` VALUES (3, '750*1334', NULL);
INSERT INTO `web_slot_size` VALUES (4, '828*1472', NULL);
INSERT INTO `web_slot_size` VALUES (5, '1080*1920', NULL);
INSERT INTO `web_slot_size` VALUES (6, '1080*1600', NULL);
INSERT INTO `web_slot_size` VALUES (7, '640*960', NULL);
INSERT INTO `web_slot_size` VALUES (8, '960*640', NULL);
INSERT INTO `web_slot_size` VALUES (9, '720*360', NULL);
INSERT INTO `web_slot_size` VALUES (10, '640*320', NULL);
INSERT INTO `web_slot_size` VALUES (11, '1280*720', NULL);
INSERT INTO `web_slot_size` VALUES (12, '640*360', NULL);
INSERT INTO `web_slot_size` VALUES (13, '750*420', NULL);
INSERT INTO `web_slot_size` VALUES (14, '600*500', NULL);
INSERT INTO `web_slot_size` VALUES (15, '480*320', NULL);
INSERT INTO `web_slot_size` VALUES (16, '456*300', NULL);
INSERT INTO `web_slot_size` VALUES (17, '200*150', NULL);
INSERT INTO `web_slot_size` VALUES (18, '320*210', NULL);
INSERT INTO `web_slot_size` VALUES (19, '300*300', NULL);
INSERT INTO `web_slot_size` VALUES (20, '200*200', NULL);
INSERT INTO `web_slot_size` VALUES (21, '600*600', NULL);
INSERT INTO `web_slot_size` VALUES (22, '640*100', NULL);
INSERT INTO `web_slot_size` VALUES (23, '468*60', NULL);
INSERT INTO `web_slot_size` VALUES (24, '728*90', NULL);

-- ----------------------------
-- Table structure for web_slot_template
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_template`;
CREATE TABLE `web_slot_template`  (
  `tpid` int NOT NULL AUTO_INCREMENT COMMENT '模板ID',
  `slot_id` int NOT NULL COMMENT '渠道广告位ID',
  `channel_id` int NULL DEFAULT NULL COMMENT '渠道编号，如果渠道需要审核就会添加',
  `text_num` int NULL DEFAULT 0 COMMENT '文案数量',
  `text_type` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '文案类型，title/desc/brand，多种类型用逗号分隔',
  `text_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '文字数量(多文用英文逗号隔开，如：100,200,50)',
  `img_num` int NULL DEFAULT 0 COMMENT '图片数量',
  `img_standard` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '图片规格(多个规格用英文逗号隔开，如：300x400,450x500)',
  `img_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '图片大小(多图用英文逗号隔开，如：100,80),单位默认KB,不需要保存单位',
  `img_suffix` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '图片后缀(多图用英文逗号隔开，如：jpg,png),后缀名统一小写',
  `img_proportion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '图片分辨率比例：(1:1)',
  `video_duration` int NULL DEFAULT 0 COMMENT '视频长度(如：15),单位默认s,不需要保存单位',
  `video_standard` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '视频规格(如：1280x720)',
  `video_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '视频大小(如：1024),单位默认KB,不需要保存单位',
  `video_suffix` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '视频后缀(如mp4),后缀名统一小写',
  `video_proportion` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '视频帧分辨率比例:(16:9)',
  `status` int NULL DEFAULT 1 COMMENT '状态：0(禁用)1(启用)',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`tpid`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 82 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '广告位模板规格' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_template
-- ----------------------------
INSERT INTO `web_slot_template` VALUES (1, 2133301, 1023, 2, 'title,brand', '35,18', 1, '640x320', '100', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (2, 2133302, 1023, 2, 'title,brand', '35,18', 1, '320x210', '100', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (3, 2133303, 1023, 2, 'title,brand', '35,18', 1, '1280x720', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (4, 2133304, 1023, 2, 'title,brand', '23,8', 1, '360x640', '50', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (5, 2133305, 1023, 2, '', '', 1, '640x100', '30', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (6, 2133306, 1023, 2, '', '', 1, '600x500', '80', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (7, 2133307, 1023, 2, 'title,brand', '14,8', 1, '640x320', '80', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (8, 2133308, 1023, 2, 'title,brand', '14,8', 1, '320x210', '30', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (9, 2133309, 1023, 2, 'title,brand', '35,18', 1, '1280x720', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (10, 2133310, 1023, 2, '', '', 1, '2340x1080', '300', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (11, 2133311, 1023, 2, '', '', 1, '1080x1920', '300', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 21:44:10');
INSERT INTO `web_slot_template` VALUES (12, 2133301, 1023, 2, 'title,brand', '35,18', 1, '1280x720', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (13, 2133302, 1023, 2, 'title,brand', '35,18', 1, '1280x720', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (14, 2133303, 1023, 2, 'title,brand', '35,18', 1, '1280x720', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (15, 2133304, 1023, 2, 'title,brand', '23,8', 1, '360x640', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (16, 2133305, 1023, 2, 'title,brand', '23,8', 1, '320x210', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (17, 2133306, 1023, 2, 'title,brand', '23,8', 1, '320*210', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (18, 2133307, 1023, 2, 'title,brand', '23,8', 1, '320*210', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (19, 2133308, 1023, 2, 'title,brand', '23,8', 3, '320*210', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (20, 2133309, 1023, 2, 'title,brand', '23,8', 3, '320*210', '150', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (21, 2133310, 1023, 2, 'title,brand', '23,8', 1, '1920x1080', '300', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (22, 2133311, 1023, 2, 'title,brand', '23,8', 1, '1080x1920', '300', 'jpg,jpeg,png', '', 0, '', '', '', '', 1, '2021-10-18 17:00:12');
INSERT INTO `web_slot_template` VALUES (23, 9184503, 1047, 2, 'title,brand', '23,8', 1, '100x100', '30', 'jpg,png,jepg', ' ', 0, ' ', ' ', ' ', ' ', 1, '2022-07-18 12:34:48');
INSERT INTO `web_slot_template` VALUES (24, 9184505, 1047, 2, 'title,brand', '', 1, '100x100', '30', 'jpg,png,jepg', '', 0, '', '', '', '', 1, '2022-07-25 18:55:41');
INSERT INTO `web_slot_template` VALUES (25, 9184506, 1047, 2, 'title,brand', '', 1, '780x1170', '300', 'jpg,png,jepg', '', 0, '', '', '', '', 1, '2022-07-25 18:56:50');
INSERT INTO `web_slot_template` VALUES (26, 9184507, 1047, 2, 'title,brand', '', 1, '1280x720', '300', 'jpg,png,jepg', '', 0, '', '', '', '', 1, '2022-07-25 18:58:19');
INSERT INTO `web_slot_template` VALUES (27, 9184508, 1047, 2, 'title,brand', '', 1, '1280x720', '300', 'jpg,png,jepg', '', 0, '', '', '', '', 1, '2022-07-25 18:59:24');
INSERT INTO `web_slot_template` VALUES (28, 9184704, 1003, 2, 'title,brand', '40,20', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-02-23 15:02:32');
INSERT INTO `web_slot_template` VALUES (29, 9184705, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 11:40:54');
INSERT INTO `web_slot_template` VALUES (30, 9182507, 1003, 0, '', '', 1, '960x540', '300', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:35:55');
INSERT INTO `web_slot_template` VALUES (31, 9182508, 1003, 0, '', '', 1, '720x960', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:37:40');
INSERT INTO `web_slot_template` VALUES (32, 9182509, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:38:41');
INSERT INTO `web_slot_template` VALUES (33, 9182510, 1003, 0, '', '', 1, '1284x1128', '300', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:39:46');
INSERT INTO `web_slot_template` VALUES (34, 9182511, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:40:35');
INSERT INTO `web_slot_template` VALUES (35, 9182512, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:41:23');
INSERT INTO `web_slot_template` VALUES (36, 9182513, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-01 18:42:10');
INSERT INTO `web_slot_template` VALUES (37, 9182602, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:25:22');
INSERT INTO `web_slot_template` VALUES (38, 9182603, 1003, 0, '', '', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:26:06');
INSERT INTO `web_slot_template` VALUES (39, 9182606, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:26:51');
INSERT INTO `web_slot_template` VALUES (40, 9182608, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:27:40');
INSERT INTO `web_slot_template` VALUES (41, 9182609, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:28:14');
INSERT INTO `web_slot_template` VALUES (42, 9182610, 1003, 0, '', '', 1, '1440x1938', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-02 14:28:14');
INSERT INTO `web_slot_template` VALUES (43, 9182521, 1003, 2, 'title,brand', '40,20', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-02-23 15:02:32');
INSERT INTO `web_slot_template` VALUES (44, 9182522, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 17:18:48');
INSERT INTO `web_slot_template` VALUES (45, 9182532, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 18:22:50');
INSERT INTO `web_slot_template` VALUES (46, 9182523, 1003, 0, '', '', 1, '640x960', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:07:11');
INSERT INTO `web_slot_template` VALUES (47, 9182524, 1003, 2, 'title,brand', '40,20', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:22:25');
INSERT INTO `web_slot_template` VALUES (49, 9182528, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:33:36');
INSERT INTO `web_slot_template` VALUES (50, 9182529, 1003, 0, 'title,brand', '80,30', 1, '710x360', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:35:49');
INSERT INTO `web_slot_template` VALUES (51, 9182532, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:40:50');
INSERT INTO `web_slot_template` VALUES (52, 9182533, 1003, 0, '', '', 1, '242x242', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:41:35');
INSERT INTO `web_slot_template` VALUES (53, 9182534, 1003, 2, 'titile,brand', '80,30', 1, '710x360', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:42:47');
INSERT INTO `web_slot_template` VALUES (54, 9182535, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:43:40');
INSERT INTO `web_slot_template` VALUES (55, 9182537, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:46:27');
INSERT INTO `web_slot_template` VALUES (56, 9182538, 1003, 2, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:48:53');
INSERT INTO `web_slot_template` VALUES (57, 9182539, 1003, 2, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:49:53');
INSERT INTO `web_slot_template` VALUES (58, 9182540, 1003, 2, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:50:43');
INSERT INTO `web_slot_template` VALUES (59, 9182611, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:51:34');
INSERT INTO `web_slot_template` VALUES (60, 9182612, 1003, 0, '', '', 1, '640x960', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:53:45');
INSERT INTO `web_slot_template` VALUES (61, 9182615, 1003, 2, 'title,brand', '40,20', 1, '960x540', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:55:27');
INSERT INTO `web_slot_template` VALUES (62, 9182617, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:56:36');
INSERT INTO `web_slot_template` VALUES (63, 9182618, 1003, 0, '', '', 1, '710x360', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:57:17');
INSERT INTO `web_slot_template` VALUES (64, 9182621, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:58:05');
INSERT INTO `web_slot_template` VALUES (65, 9182622, 1003, 0, '', '', 1, '242x242', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 20:59:21');
INSERT INTO `web_slot_template` VALUES (66, 9182623, 1003, 2, 'title,brand', '80,30', 1, '710x360', '100', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:00:26');
INSERT INTO `web_slot_template` VALUES (67, 9182624, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:01:10');
INSERT INTO `web_slot_template` VALUES (68, 9182626, 1003, 0, '', '', 1, '720x1280', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:01:58');
INSERT INTO `web_slot_template` VALUES (69, 9182627, 1003, 0, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:09:38');
INSERT INTO `web_slot_template` VALUES (70, 9182628, 1003, 2, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:10:22');
INSERT INTO `web_slot_template` VALUES (71, 9182629, 1003, 2, 'title,brand', '50,10', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-21 21:11:01');
INSERT INTO `web_slot_template` VALUES (72, 9182525, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (73, 9182613, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (74, 9182530, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (75, 9182619, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (76, 9182526, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (77, 9182614, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:00:20');
INSERT INTO `web_slot_template` VALUES (78, 9182531, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:04:52');
INSERT INTO `web_slot_template` VALUES (79, 9182620, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:04:52');
INSERT INTO `web_slot_template` VALUES (80, 9182616, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:04:52');
INSERT INTO `web_slot_template` VALUES (81, 9182527, 1003, 2, 'title,brand', '100,30', 1, '960x540', '200', 'jpg,png', '', 0, '', '', '', '', 1, '2023-03-22 16:04:52');

-- ----------------------------
-- Table structure for web_slot_type
-- ----------------------------
DROP TABLE IF EXISTS `web_slot_type`;
CREATE TABLE `web_slot_type`  (
  `slot_type_id` int NOT NULL AUTO_INCREMENT COMMENT '广告位编号',
  `slot_type_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '应用编号',
  PRIMARY KEY (`slot_type_id`) USING BTREE,
  INDEX `web_slot_type_idx_slot_id`(`slot_type_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '广告位类型' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_slot_type
-- ----------------------------
INSERT INTO `web_slot_type` VALUES (1, '横幅（banner）');
INSERT INTO `web_slot_type` VALUES (2, '开屏（splashscreen）');
INSERT INTO `web_slot_type` VALUES (3, '插屏（interstitial）');
INSERT INTO `web_slot_type` VALUES (4, '原生（native）');
INSERT INTO `web_slot_type` VALUES (5, '视频（video）');

-- ----------------------------
-- Table structure for web_subject_collect
-- ----------------------------
DROP TABLE IF EXISTS `web_subject_collect`;
CREATE TABLE `web_subject_collect`  (
  `report_id` int NOT NULL AUTO_INCREMENT COMMENT '唯一编号',
  `time_hour` int NULL DEFAULT NULL COMMENT '生成日期',
  `dsp_id` int NULL DEFAULT NULL COMMENT '预算id',
  `subject_id` int NULL DEFAULT NULL COMMENT '主体id',
  `uni_show_smt` int NULL DEFAULT NULL COMMENT '有效展示数',
  `uni_clk_smt` int NULL DEFAULT 0 COMMENT '有效点击量',
  `await_income` bigint NULL DEFAULT NULL COMMENT '待计算收入',
  `already_income` bigint NULL DEFAULT NULL COMMENT '已结算收入',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `is_confirm` int NULL DEFAULT 1 COMMENT '财务是否确认次订单（0：是，1：否）',
  `invoicing_income` bigint NULL DEFAULT NULL COMMENT '发票金额',
  `invoicing_subject` int NULL DEFAULT NULL COMMENT '发票主体',
  `is_invoicing` int NULL DEFAULT 1 COMMENT '是否开票（0：是，1：否）',
  `payment_date` int NULL DEFAULT NULL COMMENT '回款日期',
  `collect_status` int NULL DEFAULT 2 COMMENT '结算状态：（0：已结算，1：部分结算，2：未结算）',
  `invoice_type` int NULL DEFAULT 0 COMMENT '发票类型：（0：信息服务费，1：广告发布费，2：技术服务费）',
  `former_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '广告主主体曾用名',
  PRIMARY KEY (`report_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '主体汇总报表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_subject_collect
-- ----------------------------

-- ----------------------------
-- Table structure for web_subject_info
-- ----------------------------
DROP TABLE IF EXISTS `web_subject_info`;
CREATE TABLE `web_subject_info`  (
  `subject_id` int NOT NULL AUTO_INCREMENT COMMENT '主题唯一编号',
  `subject_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主题名称',
  `contracting_party_id` int NULL DEFAULT NULL COMMENT '跟我们签约主体id',
  `recipient` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收件人',
  `phone_number` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `shipping_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收件地址',
  `billing_items` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票项目',
  `unit_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `identifier` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '识别号',
  `registered_address_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '注册地址及电话',
  `unit_account_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司开户行',
  `unit_bank_account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司银行账号',
  `subject_type` int NOT NULL DEFAULT 1 COMMENT '主题类型（1：结算主体，2：广告主主体，3：渠道主体, 4: 发票主体）',
  `channel_subject` int NULL DEFAULT NULL COMMENT '此字段用于区分渠道添加后对应的信息',
  PRIMARY KEY (`subject_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_subject_info
-- ----------------------------

-- ----------------------------
-- Table structure for web_sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_dict_data`;
CREATE TABLE `web_sys_dict_data`  (
  `dict_code` int NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_dict_data
-- ----------------------------

-- ----------------------------
-- Table structure for web_sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_dict_type`;
CREATE TABLE `web_sys_dict_type`  (
  `dict_id` int NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_dict_type
-- ----------------------------

-- ----------------------------
-- Table structure for web_sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_menu`;
CREATE TABLE `web_sys_menu`  (
  `menu_id` int NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜单名称',
  `parent_id` int NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '组件路径',
  `is_frame` tinyint NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` tinyint NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` tinyint NULL DEFAULT 0 COMMENT '菜单状态（0显示 1隐藏）',
  `menu_status` tinyint NULL DEFAULT 0 COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '权限标识(多个用逗号分隔，如：user:list,user:create)',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` int NULL DEFAULT 0 COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` int NULL DEFAULT 0 COMMENT '更新者',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1605 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_menu
-- ----------------------------
INSERT INTO `web_sys_menu` VALUES (2, '应用管理', 0, 2, 'app', '', 1, 0, 'M', 0, 0, '', 'example', 0, '2021-08-13 11:01:44', 0, '2021-08-13 11:01:44', '');
INSERT INTO `web_sys_menu` VALUES (3, '报表中心', 0, 3, 'report', '', 1, 0, 'M', 0, 0, '', 'dashboard', 0, '2021-08-13 11:01:44', 0, '2021-08-13 11:01:44', '');
INSERT INTO `web_sys_menu` VALUES (4, '渠道管理', 0, 4, 'channel/user', '', 1, 0, 'M', 0, 0, '', 'peoples', 0, '2021-08-13 11:01:44', 0, '2021-11-11 21:02:41', '');
INSERT INTO `web_sys_menu` VALUES (5, 'DSP管理', 0, 5, 'dsp/user', '', 1, 0, 'M', 0, 0, '', 'people', 0, '2021-11-11 20:54:49', 0, '2021-11-11 20:56:49', '');
INSERT INTO `web_sys_menu` VALUES (6, '结算管理', 0, 6, 'finance', '', 1, 0, 'M', 0, 0, '', 'money', 0, '2021-11-11 21:10:00', 0, '2021-11-11 21:11:07', '');
INSERT INTO `web_sys_menu` VALUES (8, '参数截取', 0, 8, 'manage', '', 1, 0, 'M', 0, 0, '', 'dashboard', 0, '2022-03-01 09:56:48', 0, '2022-03-01 11:52:17', '');
INSERT INTO `web_sys_menu` VALUES (12, '合同面板', 0, 12, 'contract', '', 1, 0, 'M', 0, 0, '', 'operation', 0, '2022-08-15 11:14:34', 0, '2022-08-29 11:47:31', '');
INSERT INTO `web_sys_menu` VALUES (14, '权限管理', 0, 13, 'jurisdiction', '', 1, 0, 'M', 0, 0, '', 'operation', 0, '2022-11-04 14:38:30', 0, '2022-11-04 15:19:11', '');
INSERT INTO `web_sys_menu` VALUES (15, '主体信息管理', 0, 14, 'subject', '', 1, 0, 'M', 0, 0, '', 'operation', 0, '2022-11-04 14:38:30', 0, '2023-06-09 18:04:07', '');
INSERT INTO `web_sys_menu` VALUES (100, '渠道广告位管理', 4, 3, 'flow', 'advertise/flow', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-11-11 21:07:26', '');
INSERT INTO `web_sys_menu` VALUES (101, '应用列表', 2, 1, 'list', 'media/app/app', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-12-09 15:01:48', '');
INSERT INTO `web_sys_menu` VALUES (102, '广告位列表', 2, 2, 'slot/list', 'media/app/ad', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-12-09 15:02:02', '');
INSERT INTO `web_sys_menu` VALUES (103, '渠道报表', 3, 1, 'channel', 'report/channel', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 11:33:12', '');
INSERT INTO `web_sys_menu` VALUES (104, '时段报表', 3, 1, 'media/time', 'report/channelTime', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 11:33:12', '');
INSERT INTO `web_sys_menu` VALUES (105, '应用报表', 3, 1, 'media/app', 'report/channelApp', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 11:33:12', '');
INSERT INTO `web_sys_menu` VALUES (106, '广告位报表', 3, 1, 'media/slot', 'report/channelSlot', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 11:33:12', '');
INSERT INTO `web_sys_menu` VALUES (107, 'DSP报表', 3, 2, 'dsp', 'report/dsp', 1, 0, 'C', 0, 0, '', '#', 0, '2021-09-01 16:32:10', 0, '2021-09-01 16:33:20', '');
INSERT INTO `web_sys_menu` VALUES (108, '时段报表', 3, 3, 'channel/time', 'manage/report/AChannelTime', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-10-08 16:28:31', '');
INSERT INTO `web_sys_menu` VALUES (109, 'CPD报表', 3, 4, 'manage/cpd', 'manage/report/cpd', 1, 0, 'C', 0, 0, '', '#', 0, '2021-10-11 20:10:08', 0, '2021-10-11 20:10:32', '');
INSERT INTO `web_sys_menu` VALUES (111, 'DSP管理', 5, 1, 'manage/dsp', 'manage/dsp/dsp', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 20:58:03', 0, '2021-11-11 21:06:31', '');
INSERT INTO `web_sys_menu` VALUES (112, 'DSP广告位管理', 5, 2, 'manage/dsp/ad', 'manage/dsp/ad', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:01:16', 0, '2021-11-11 21:06:34', '');
INSERT INTO `web_sys_menu` VALUES (113, '渠道管理', 4, 1, 'manage/channel/channel', 'manage/channel/channel', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:03:28', 0, '2021-11-11 21:06:36', '');
INSERT INTO `web_sys_menu` VALUES (114, '应用管理', 4, 2, 'manage/channel/app', 'manage/channel/app', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:05:47', 0, '2021-11-11 21:06:38', '');
INSERT INTO `web_sys_menu` VALUES (115, '对账明细', 6, 1, 'manage/account/detail', 'manage/account/detail', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:12:13', 0, '2021-11-11 21:15:13', '');
INSERT INTO `web_sys_menu` VALUES (116, '月度结算（汇总）', 6, 2, 'manage/account/monthly', 'manage/account/monthly', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:12:42', 0, '2022-03-29 19:21:58', '');
INSERT INTO `web_sys_menu` VALUES (117, '结算数据', 6, 3, 'manage/account/statement', 'manage/account/statement', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:13:24', 0, '2021-11-11 21:15:14', '');
INSERT INTO `web_sys_menu` VALUES (118, 'CPD报表', 3, 1, 'cpd', 'media/report/cpd', 1, 0, 'C', 0, 0, '', '#', 0, '2021-12-09 15:51:11', 0, '2021-12-09 15:51:11', '');
INSERT INTO `web_sys_menu` VALUES (122, '对账单', 6, 4, 'manage/account/bill', 'manage/account/bill', 1, 0, 'C', 0, 0, '', 'money', 0, '2022-03-25 18:04:06', 0, '2022-03-25 18:05:42', '');
INSERT INTO `web_sys_menu` VALUES (132, '账号管理', 14, 1, 'administrator', 'jurisdiction/administrator', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-04 14:44:16', 0, '2022-11-23 16:25:53', '');
INSERT INTO `web_sys_menu` VALUES (133, '角色管理', 14, 2, 'role', 'jurisdiction/role', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-04 14:47:37', 0, '2022-11-23 16:35:46', '');
INSERT INTO `web_sys_menu` VALUES (135, '渠道请求报表', 3, 7, 'channelRequest', 'report/channelRequest', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-23 11:22:18', 0, '2022-11-23 11:36:42', '');
INSERT INTO `web_sys_menu` VALUES (137, 'DAU配置', 5, 10, 'manage/dsp/setDau', 'manage/dsp/setDau', 1, 0, 'C', 0, 0, '', '#', 0, '2022-12-05 12:17:32', 0, '2022-12-05 12:18:04', '');
INSERT INTO `web_sys_menu` VALUES (139, '点击行为报表', 3, 7, 'manage/clickAction', 'manage/clickAction', 1, 0, 'C', 0, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-10-08 16:28:31', '');
INSERT INTO `web_sys_menu` VALUES (141, '广告主数据报表', 3, 6, 'manage/reportSubject', 'manage/reportSubject', 1, 0, 'C', 0, 0, '', '#', 0, '2022-06-06 12:03:14', 0, '2022-06-06 12:36:14', '');
INSERT INTO `web_sys_menu` VALUES (142, '广告主月度结算（汇总）', 6, 2, 'manage/channelSubject', 'manage/channelSubject', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:12:42', 0, '2022-03-29 19:21:58', '');
INSERT INTO `web_sys_menu` VALUES (143, '财务数据录入', 6, 2, 'manage/reportFinance', 'manage/reportFinance', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:12:42', 0, '2022-03-29 19:21:58', '');
INSERT INTO `web_sys_menu` VALUES (1000, '新增应用', 2, 1, 'add', 'advertise/app/form', 1, 0, 'C', 1, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 15:07:24', '');
INSERT INTO `web_sys_menu` VALUES (1001, '编辑应用', 2, 2, 'update', 'advertise/app/form', 1, 0, 'C', 1, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 15:07:24', '');
INSERT INTO `web_sys_menu` VALUES (1002, '新增广告位', 2, 3, 'slot/add', 'advertise/channel/form', 1, 0, 'C', 1, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 15:07:24', '');
INSERT INTO `web_sys_menu` VALUES (1003, '编辑广告位', 2, 4, 'slot/update', 'advertise/channel/form', 1, 0, 'C', 1, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-08-13 15:07:24', '');
INSERT INTO `web_sys_menu` VALUES (1004, '广告位配置', 4, 1, 'flow/config', 'advertise/flow/config', 1, 0, 'C', 1, 0, '', '#', 0, '2021-07-13 17:11:08', 0, '2021-11-17 14:52:50', '');
INSERT INTO `web_sys_menu` VALUES (1100, '请求日记', 8, 5, 's', 'manage/paramIntercept/diary', 1, 0, 'C', 0, 0, '', '#', 0, '2022-03-01 09:59:28', 0, '2022-06-09 12:18:22', '');
INSERT INTO `web_sys_menu` VALUES (1101, '响应日记', 8, 6, 'manage/paramIntercept/logBid', 'manage/paramIntercept/logBid', 1, 0, 'C', 0, 0, '', '#', 0, '2022-03-31 15:49:17', 0, '2022-03-31 15:49:17', '');
INSERT INTO `web_sys_menu` VALUES (1102, 'DSP广告位配置', 5, 1, 'manage/dsp/ad/config', 'manage/dsp/ad/config', 1, 0, 'C', 1, 0, '', '#', 0, '2022-07-04 14:10:04', 0, '2022-07-11 10:29:45', '');
INSERT INTO `web_sys_menu` VALUES (1104, 'DSP录入结算', 6, 5, 'manage/account/dspEnterweb_report_mat_temp', 'manage/account/dspEnter', 1, 0, 'C', 0, 0, '', '#', 0, '2022-08-04 10:25:38', 0, '2022-11-23 16:44:45', '');
INSERT INTO `web_sys_menu` VALUES (1105, '数据显示', 8, 6, 'manage/paramIntercept/dataDisplay', 'manage/paramIntercept/dataDisplay', 1, 0, 'C', 0, 0, '', '#', 0, '2022-08-08 10:42:04', 0, '2022-08-08 11:06:23', '');
INSERT INTO `web_sys_menu` VALUES (1200, '合同列表', 12, 1, 'manage/contract', 'manage/contract', 1, 0, 'C', 0, 0, '', '#', 0, '2022-08-29 11:50:01', 0, '2022-08-29 11:50:01', '');
INSERT INTO `web_sys_menu` VALUES (1201, '请求模拟', 8, 8, 'mockReq', 'manage/paramIntercept/mockReq', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-28 11:07:21', 0, '2022-11-28 11:12:02', '');
INSERT INTO `web_sys_menu` VALUES (1500, '主体信息表', 15, 1, 'manage/subject', 'manage/subject', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-28 11:07:21', 0, '2022-11-28 11:12:02', '');
INSERT INTO `web_sys_menu` VALUES (1501, '主体信息表', 15, 2, 'subject', 'subject', 1, 0, 'C', 0, 0, '', '#', 0, '2022-11-28 11:07:21', 0, '2023-11-17 11:43:56', '');
INSERT INTO `web_sys_menu` VALUES (1603, '监测链接管理', 4, 5, 'manage/channel/monitor', 'manage/channel/monitor', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:05:47', 0, '2024-08-02 15:58:25', '');
INSERT INTO `web_sys_menu` VALUES (1604, '应用链接管理', 5, 5, 'manage/dsp/link', 'manage/dsp/link', 1, 0, 'C', 0, 0, '', '#', 0, '2021-11-11 21:05:47', 0, '2021-11-11 21:06:38', '');

-- ----------------------------
-- Table structure for web_sys_role
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_role`;
CREATE TABLE `web_sys_role`  (
  `role_id` int NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '角色权限字符串',
  `role_status` tinyint UNSIGNED NOT NULL COMMENT '角色状态（0停用 1正常）',
  `role_type` tinyint(1) NULL DEFAULT 0 COMMENT '角色类型，1:运营端,2:DSP端,3:渠道端',
  `create_by` int NULL DEFAULT 0 COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` int NULL DEFAULT 0 COMMENT '更新者',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_role
-- ----------------------------
INSERT INTO `web_sys_role` VALUES (1, '超级管理员', 'admin', 1, 1, 0, '2021-07-13 16:40:01', 0, '2022-11-07 16:19:10', '超级管理员');
INSERT INTO `web_sys_role` VALUES (2, '渠道角色', 'channel', 1, 1, 0, '2021-08-13 15:01:30', 0, '2021-08-13 15:01:34', '渠道角色');

-- ----------------------------
-- Table structure for web_sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_role_menu`;
CREATE TABLE `web_sys_role_menu`  (
  `role_id` int NOT NULL COMMENT '角色ID',
  `menu_id` int NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_role_menu
-- ----------------------------
INSERT INTO `web_sys_role_menu` VALUES (1, 3);
INSERT INTO `web_sys_role_menu` VALUES (1, 4);
INSERT INTO `web_sys_role_menu` VALUES (1, 5);
INSERT INTO `web_sys_role_menu` VALUES (1, 6);
INSERT INTO `web_sys_role_menu` VALUES (1, 8);
INSERT INTO `web_sys_role_menu` VALUES (1, 12);
INSERT INTO `web_sys_role_menu` VALUES (1, 14);
INSERT INTO `web_sys_role_menu` VALUES (1, 15);
INSERT INTO `web_sys_role_menu` VALUES (1, 100);
INSERT INTO `web_sys_role_menu` VALUES (1, 103);
INSERT INTO `web_sys_role_menu` VALUES (1, 107);
INSERT INTO `web_sys_role_menu` VALUES (1, 108);
INSERT INTO `web_sys_role_menu` VALUES (1, 109);
INSERT INTO `web_sys_role_menu` VALUES (1, 111);
INSERT INTO `web_sys_role_menu` VALUES (1, 112);
INSERT INTO `web_sys_role_menu` VALUES (1, 113);
INSERT INTO `web_sys_role_menu` VALUES (1, 114);
INSERT INTO `web_sys_role_menu` VALUES (1, 115);
INSERT INTO `web_sys_role_menu` VALUES (1, 116);
INSERT INTO `web_sys_role_menu` VALUES (1, 117);
INSERT INTO `web_sys_role_menu` VALUES (1, 132);
INSERT INTO `web_sys_role_menu` VALUES (1, 133);
INSERT INTO `web_sys_role_menu` VALUES (1, 135);
INSERT INTO `web_sys_role_menu` VALUES (1, 137);
INSERT INTO `web_sys_role_menu` VALUES (1, 139);
INSERT INTO `web_sys_role_menu` VALUES (1, 141);
INSERT INTO `web_sys_role_menu` VALUES (1, 142);
INSERT INTO `web_sys_role_menu` VALUES (1, 143);
INSERT INTO `web_sys_role_menu` VALUES (1, 1004);
INSERT INTO `web_sys_role_menu` VALUES (1, 1100);
INSERT INTO `web_sys_role_menu` VALUES (1, 1101);
INSERT INTO `web_sys_role_menu` VALUES (1, 1102);
INSERT INTO `web_sys_role_menu` VALUES (1, 1104);
INSERT INTO `web_sys_role_menu` VALUES (1, 1105);
INSERT INTO `web_sys_role_menu` VALUES (1, 1200);
INSERT INTO `web_sys_role_menu` VALUES (1, 1201);
INSERT INTO `web_sys_role_menu` VALUES (1, 1500);
INSERT INTO `web_sys_role_menu` VALUES (1, 1603);
INSERT INTO `web_sys_role_menu` VALUES (1, 1604);
INSERT INTO `web_sys_role_menu` VALUES (2, 2);
INSERT INTO `web_sys_role_menu` VALUES (2, 3);
INSERT INTO `web_sys_role_menu` VALUES (2, 6);
INSERT INTO `web_sys_role_menu` VALUES (2, 15);
INSERT INTO `web_sys_role_menu` VALUES (2, 101);
INSERT INTO `web_sys_role_menu` VALUES (2, 102);
INSERT INTO `web_sys_role_menu` VALUES (2, 104);
INSERT INTO `web_sys_role_menu` VALUES (2, 105);
INSERT INTO `web_sys_role_menu` VALUES (2, 106);
INSERT INTO `web_sys_role_menu` VALUES (2, 118);
INSERT INTO `web_sys_role_menu` VALUES (2, 122);
INSERT INTO `web_sys_role_menu` VALUES (2, 1000);
INSERT INTO `web_sys_role_menu` VALUES (2, 1001);
INSERT INTO `web_sys_role_menu` VALUES (2, 1002);
INSERT INTO `web_sys_role_menu` VALUES (2, 1003);
INSERT INTO `web_sys_role_menu` VALUES (2, 1501);

-- ----------------------------
-- Table structure for web_sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `web_sys_user_role`;
CREATE TABLE `web_sys_user_role`  (
  `account_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`account_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_sys_user_role
-- ----------------------------
INSERT INTO `web_sys_user_role` VALUES (1, 1);
INSERT INTO `web_sys_user_role` VALUES (2, 2);

-- ----------------------------
-- Table structure for web_taobao_callback
-- ----------------------------
DROP TABLE IF EXISTS `web_taobao_callback`;
CREATE TABLE `web_taobao_callback`  (
  `time_hour_req` int NOT NULL DEFAULT 0 COMMENT '数据对应的上报(小时)',
  `time_hour_res` int NOT NULL DEFAULT 0 COMMENT '数据回调时间(小时)',
  `adid` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '广告id',
  `app` int NOT NULL DEFAULT 0 COMMENT 'app 1：淘宝；2：天猫；3：闲闲鱼；4：支付宝；5：钉钉；6：躺平；7：淘宝特价版8：考拉海购9：直播读客(点淘)10：饿了么14：飞猪28：盒马',
  `task_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '任务标识(淘宝提供)',
  `material_id` int NOT NULL DEFAULT 0 COMMENT '素材编号',
  `channel` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '渠道标识(淘宝提供)',
  `channel_id` int NULL DEFAULT 0 COMMENT '媒体编号',
  `transform_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '1：激活; 2：新登; 3：唤起  4：AAC首购; 5：唤端 6：首换  7：次日回访; 8：首购',
  `slot_id` int NULL DEFAULT 0 COMMENT '广告位编号',
  `dsp_slot_id` int NULL DEFAULT 0 COMMENT 'dsp 广告位编号',
  `base_price` bigint NULL DEFAULT 0 COMMENT '底价',
  INDEX `dsp_report_ad_callback_1`(`time_hour_req` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '阿里回调信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_taobao_callback
-- ----------------------------

-- ----------------------------
-- Table structure for web_taobao_material
-- ----------------------------
DROP TABLE IF EXISTS `web_taobao_material`;
CREATE TABLE `web_taobao_material`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `material_id` int NOT NULL COMMENT '素材编号',
  `dsp_slot_id` int NOT NULL COMMENT 'dsp广告位',
  `task_id` int NOT NULL COMMENT '任务编号',
  `taobao_slot_id` int NOT NULL COMMENT '淘宝广告位编号',
  `taobao_slot_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '淘宝广告位名称',
  `app` tinyint NULL DEFAULT NULL COMMENT 'app 编号 1：淘宝；\r\n	2：天猫；\r\n	3：闲  ⻥；\r\n	4：⽀付宝；\r\n	5：钉钉；\r\n	6：躺平；\r\n	7：淘宝特价版\r\n	8：考拉海购\r\n	9：直播读客(点淘)\r\n	10：饿了么\r\n	14：⻜猪\r\n	28：盒⻢',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `text_desc` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  `image_urls` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '图片地址，多个逗号分割',
  `landing_page` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '落地页',
  `deep_link` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'deeplink',
  `universal_link` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'universal link',
  `start_time` date NULL DEFAULT NULL COMMENT '开始投放时间',
  `end_time` date NULL DEFAULT NULL COMMENT '结束投放时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '淘宝素材表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_taobao_material
-- ----------------------------

-- ----------------------------
-- Table structure for web_user_account
-- ----------------------------
DROP TABLE IF EXISTS `web_user_account`;
CREATE TABLE `web_user_account`  (
  `account_id` int NOT NULL AUTO_INCREMENT COMMENT '账号编号',
  `account` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '账户',
  `account_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '账号名称',
  `password` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '登录密码',
  `account_type` int NOT NULL COMMENT '账号类型，0表示内部账户(如技术人员、运营等)，1外部账户（如渠道）,2表示外部账户(如DSP)',
  `mailbox` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '邮箱',
  `is_enable` tinyint UNSIGNED NOT NULL DEFAULT 0 COMMENT '账号状态, 0-正常，1-禁用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`account_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '账号表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_user_account
-- ----------------------------
INSERT INTO `web_user_account` VALUES (1, 'shidai', '超级管理员', '$2a$10$yuXckYtGBJl3v7QL9pWfWej2JOOLWlvjaRA.5pRgMpXGgKcrW7Lsu', 0, '', 0, '2021-08-24 19:13:37', '2024-07-29 14:12:50');
INSERT INTO `web_user_account` VALUES (2, 'channel_demo', '渠道演示账号', '$2a$10$yuXckYtGBJl3v7QL9pWfWej2JOOLWlvjaRA.5pRgMpXGgKcrW7Lsu', 1, 'channel_demo@example.com', 0, '2024-11-14 00:00:00', '2024-11-14 00:00:00');

-- ----------------------------
-- Table structure for web_user_channel
-- ----------------------------
DROP TABLE IF EXISTS `web_user_channel`;
CREATE TABLE `web_user_channel`  (
  `channel_id` int NOT NULL AUTO_INCREMENT COMMENT '渠道编号',
  `account_id` int NOT NULL COMMENT '账号编号',
  `channel_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '渠道名称',
  `ekey` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '渠道价格密钥',
  `account_nature` tinyint NOT NULL DEFAULT 1 COMMENT '账号性质，1：企业，2：个人',
  `company_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '公司名称',
  `contact_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '联系人姓名',
  `contact_phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '联系人电话',
  `channel_type` tinyint UNSIGNED NOT NULL COMMENT '渠道类型，1：cpm 2: cpd 3:通用',
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '营业执照的图片存储路径',
  `tax_point` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '预留给渠道人回扣',
  `on_the_order` bigint NULL DEFAULT 1 COMMENT '热度排序',
  `bank_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户名',
  `bank` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `bank_account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '银行账号',
  `subject_id` int NULL DEFAULT NULL COMMENT '主题编号',
  `channel_subject` int NULL DEFAULT NULL COMMENT '渠道主体',
  `uri` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT 'uri',
  `macro_params` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '宏参数',
  PRIMARY KEY (`channel_id`) USING BTREE,
  INDEX `fk_web_user_channel_web_user_account_1`(`account_id` ASC) USING BTREE,
  CONSTRAINT `fk_web_user_channel_web_user_account_1` FOREIGN KEY (`account_id`) REFERENCES `web_user_account` (`account_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '渠道用户信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_user_channel
-- ----------------------------
INSERT INTO `web_user_channel` (`channel_id`, `account_id`, `channel_name`, `ekey`, `account_nature`, `company_name`, `contact_name`, `contact_phone`, `channel_type`, `image_url`, `tax_point`, `on_the_order`, `bank_name`, `bank`, `bank_account`, `subject_id`, `channel_subject`, `uri`, `macro_params`) VALUES (1000, 2, '默认渠道', 'D27861AF0C1B4E569780123456789ABC', 1, '默认渠道有限公司', '张三', '13800000000', 3, '', '0', 1, '默认渠道有限公司', '中国银行深圳科技支行', '6222020200000000000', NULL, NULL, 'default-channel', '');

-- ----------------------------
-- Table structure for web_user_dsp
-- ----------------------------
DROP TABLE IF EXISTS `web_user_dsp`;
CREATE TABLE `web_user_dsp`  (
  `dsp_id` int NOT NULL AUTO_INCREMENT COMMENT 'dsp编号',
  `account_id` int NULL DEFAULT NULL COMMENT '账号编号',
  `dsp_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'dsp名称',
  `dsp_type` tinyint UNSIGNED NULL DEFAULT NULL COMMENT 'dsp类型：1：cpm 2: cpd 3:通用',
  `ekey` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '加密 key',
  `bid_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '竞价链接',
  `price_macro` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '价格替换宏',
  `is_enable` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '账号状态, 0-正常，1-禁用',
  `dsp_threshold` int NULL DEFAULT NULL COMMENT 'QPS阀值',
  `company_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '公司名称',
  `contact_person` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `contact_email` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系邮箱',
  `budget` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包含预算',
  `sort` int NULL DEFAULT 1 COMMENT '自定义排序',
  `on_the_order` bigint NULL DEFAULT 0 COMMENT '热度排序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `replace_domain_status` tinyint NOT NULL DEFAULT 0 COMMENT '是否启动替换预算域名，0-否，1-是',
  `primary_domain_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '预算主域名',
  PRIMARY KEY (`dsp_id`) USING BTREE,
  INDEX `fk_web_user_dsp_web_user_account_1`(`account_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2000 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_user_dsp
-- ----------------------------

-- ----------------------------
-- Table structure for web_user_system
-- ----------------------------
DROP TABLE IF EXISTS `web_user_system`;
CREATE TABLE `web_user_system`  (
  `system_id` int NOT NULL AUTO_INCREMENT COMMENT 'dsp编号',
  `account_id` int NOT NULL COMMENT '账号编号',
  `system_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '系统账号名称',
  PRIMARY KEY (`system_id`) USING BTREE,
  INDEX `fk_web_user_system_web_user_account_1`(`account_id` ASC) USING BTREE,
  CONSTRAINT `fk_web_user_system_web_user_account_1` FOREIGN KEY (`account_id`) REFERENCES `web_user_account` (`account_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3001 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of web_user_system
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_group
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_group`;
CREATE TABLE `xxl_job_group`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `app_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行器AppName',
  `title` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行器名称',
  `address_type` tinyint NOT NULL DEFAULT 0 COMMENT '执行器地址类型：0=自动注册、1=手动录入',
  `address_list` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '执行器地址列表，多地址逗号分隔',
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_group
-- ----------------------------
INSERT INTO `xxl_job_group` VALUES (2, 'adx-admin-executor', 'adx后台执行器', 0, 'http://192.168.0.21:9977/', '2024-08-14 15:17:21');
INSERT INTO `xxl_job_group` VALUES (3, 'adx-rtb-executor', 'rtb执行器', 0, 'http://192.168.0.21:9988/', '2024-08-14 15:17:21');

-- ----------------------------
-- Table structure for xxl_job_info
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_info`;
CREATE TABLE `xxl_job_info`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_group` int NOT NULL COMMENT '执行器主键ID',
  `job_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `add_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  `author` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者',
  `alarm_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '报警邮件',
  `alarm_wei` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '报警企业微信',
  `schedule_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'NONE' COMMENT '调度类型',
  `schedule_conf` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '调度配置，值含义取决于调度类型',
  `misfire_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'DO_NOTHING' COMMENT '调度过期策略',
  `executor_route_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器路由策略',
  `executor_handler` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务handler',
  `executor_param` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务参数',
  `executor_block_strategy` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '阻塞处理策略',
  `executor_timeout` int NOT NULL DEFAULT 0 COMMENT '任务执行超时时间，单位秒',
  `executor_fail_retry_count` int NOT NULL DEFAULT 0 COMMENT '失败重试次数',
  `glue_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'GLUE类型',
  `glue_source` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'GLUE源代码',
  `glue_remark` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GLUE备注',
  `glue_updatetime` datetime NULL DEFAULT NULL COMMENT 'GLUE更新时间',
  `child_jobid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '子任务ID，多个逗号分隔',
  `trigger_status` tinyint NOT NULL DEFAULT 0 COMMENT '调度状态：0-停止，1-运行',
  `trigger_last_time` bigint NOT NULL DEFAULT 0 COMMENT '上次调度时间',
  `trigger_next_time` bigint NOT NULL DEFAULT 0 COMMENT '下次调度时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 109 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_info
-- ----------------------------
INSERT INTO `xxl_job_info` VALUES (3, 2, '监测异常数据', '2022-12-19 17:00:54', '2024-07-11 14:22:12', '沈文芳', '', '', 'CRON', '0 0 4 * * ?', 'DO_NOTHING', 'ROUND', 'cpmWarning', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:00:54', '', 1, 1723492800000, 1723665600000);
INSERT INTO `xxl_job_info` VALUES (5, 2, '检查创意是否要推送给渠道审核', '2022-12-19 17:03:20', '2022-12-29 18:32:39', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'checkCreativePush', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:03:20', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (6, 2, '检查创意渠道审核状态', '2022-12-19 17:04:07', '2022-12-29 18:32:58', '沈文芳', '', '', 'CRON', '0 0/5 * * * ?', 'DO_NOTHING', 'ROUND', 'checkCreativeStatus', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:04:07', '', 1, 1723619700000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (8, 2, '定时一小时合并宏替换次数表中的数据', '2022-12-19 17:09:24', '2022-12-19 17:09:24', '沈文芳', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'ROUND', 'groupCoordDefine', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:09:24', '', 1, 1723619400000, 1723623000000);
INSERT INTO `xxl_job_info` VALUES (10, 2, '修改log_bid表名创建新的log_bid表', '2022-12-19 17:20:33', '2022-12-19 17:20:33', '沈文芳', '', '', 'CRON', '0 0 0 1 * ?', 'DO_NOTHING', 'ROUND', 'replacementReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:20:33', '', 1, 1722441600000, 1725120000000);
INSERT INTO `xxl_job_info` VALUES (11, 2, '录入秒针过滤数据', '2022-12-19 17:22:46', '2022-12-19 17:22:46', '沈文芳', '', '', 'CRON', '0 0/5 * * * ?', 'DO_NOTHING', 'ROUND', 'secondHandReminder', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:22:46', '', 1, 1723619700000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (12, 2, '录入秒针数据并提醒', '2022-12-19 17:29:56', '2022-12-19 17:29:56', '沈文芳', '', '', 'CRON', '0 2 */1 * * ?', 'DO_NOTHING', 'ROUND', 'groupSecondhandAndSecondHandWarning', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:29:56', '', 1, 1723618920000, 1723622520000);
INSERT INTO `xxl_job_info` VALUES (13, 2, '报表数据合并', '2022-12-19 17:31:18', '2022-12-19 18:25:44', '沈文芳', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'ROUND', 'groupReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 17:31:18', '', 1, 1723619400000, 1723623000000);
INSERT INTO `xxl_job_info` VALUES (16, 2, '临时报表数据合并', '2022-12-19 18:28:54', '2022-12-19 18:28:54', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'groupReportMinute', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:28:54', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (17, 2, '请求展示点击同比下滑发送邮件', '2022-12-19 18:30:23', '2022-12-19 18:30:23', '沈文芳', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'ROUND', 'downWarning', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:30:23', '', 1, 1723619400000, 1723623000000);
INSERT INTO `xxl_job_info` VALUES (18, 2, 'CPD报表数据合并', '2022-12-19 18:31:31', '2022-12-19 18:31:31', '沈文芳', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'ROUND', 'groupReportDist', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:31:31', '', 1, 1723619400000, 1723623000000);
INSERT INTO `xxl_job_info` VALUES (19, 2, '聚合结算管理', '2022-12-19 18:33:44', '2022-12-19 18:33:44', '沈文芳', '', '', 'CRON', '0 0 2 * * ?', 'DO_NOTHING', 'ROUND', 'coverData', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:33:44', '', 1, 1723485600000, 1723658400000);
INSERT INTO `xxl_job_info` VALUES (20, 2, '查询首页面板的数据', '2022-12-19 18:36:49', '2023-03-25 16:27:54', '沈文芳', '', '', 'CRON', '0 */10 * * * ?', 'DO_NOTHING', 'ROUND', 'quiryAdminMatHome', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:36:49', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (21, 2, '预警带header广告位', '2022-12-19 18:57:23', '2022-12-19 18:57:23', '沈文芳', '', '', 'CRON', '0 0 * * * ?', 'DO_NOTHING', 'ROUND', 'headerEarlyWarning', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:57:23', '', 1, 1723618800000, 1723622400000);
INSERT INTO `xxl_job_info` VALUES (22, 2, '检查将过期的流量配置邮件提醒', '2022-12-19 18:58:57', '2022-12-19 18:58:57', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'durationOfFlow', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 18:58:57', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (23, 2, '删除7天前请求数据log_bid_req_info', '2022-12-19 19:02:17', '2022-12-19 19:05:32', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'deleteLogBidReqInfo', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:02:17', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (24, 2, '删除7天前响应数据log_bid_req_info', '2022-12-19 19:04:56', '2022-12-19 19:06:24', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'deleteLogBidResInfo', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:04:56', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (25, 2, '统计mat昨日填充率', '2022-12-19 19:08:03', '2022-12-19 19:08:03', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'countFillTheNotice', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:08:03', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (26, 2, '检查流量满额邮件通知', '2022-12-19 19:35:22', '2022-12-19 19:35:22', '沈文芳', '', '', 'CRON', '0 0/10 * * * ?', 'DO_NOTHING', 'ROUND', 'detection', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:35:22', '', 1, 1723619400000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (27, 2, '统计上个月结算数据明细', '2022-12-19 19:37:02', '2022-12-19 19:37:02', '沈文芳', '', '', 'CRON', '0 10 2 10 * ?', 'DO_NOTHING', 'ROUND', 'collect', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:37:02', '', 1, 1723227000000, 1725905400000);
INSERT INTO `xxl_job_info` VALUES (28, 2, '聚合渠道广告位请求报表', '2022-12-19 19:38:40', '2023-05-31 11:28:27', '沈文芳', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'ROUND', 'groupChannelRealReqReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:38:40', '', 1, 1723619400000, 1723623000000);
INSERT INTO `xxl_job_info` VALUES (29, 2, '聚合真实请求报表', '2022-12-19 19:39:37', '2023-05-31 11:28:15', '沈文芳', '', '', 'CRON', '40 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'groupChannelRealReqReportByMinute', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:39:37', '', 1, 1723619800000, 1723619860000);
INSERT INTO `xxl_job_info` VALUES (31, 2, '保存请求日志', '2022-12-19 19:58:34', '2022-12-19 19:58:34', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'consumeReqLog', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:58:34', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (32, 2, '保存响应日志', '2022-12-19 19:59:26', '2022-12-19 19:59:26', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'consumeResLog', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 19:59:26', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (33, 2, '黑名单用户数据', '2022-12-19 20:00:27', '2022-12-19 20:00:27', '沈文芳', '', '', 'CRON', '0 0 9 * * ?', 'DO_NOTHING', 'ROUND', 'loadBlackUser', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 20:00:27', '', 1, 1723510800000, 1723683600000);
INSERT INTO `xxl_job_info` VALUES (34, 2, '滴滴有唤起用户', '2022-12-19 20:01:37', '2023-03-25 16:19:19', '沈文芳', '', '', 'CRON', '0 0 8 * * ?', 'DO_NOTHING', 'ROUND', 'loadDidiDpUser', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-19 20:01:37', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (36, 3, '点击展示统计', '2022-12-20 15:09:50', '2023-03-03 18:36:20', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'consumeReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:09:50', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (37, 3, '请求数统计', '2022-12-20 15:11:14', '2022-12-21 10:39:52', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeReqReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:11:14', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (38, 3, 'DAU请求统计', '2022-12-20 15:12:03', '2022-12-29 16:50:18', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'dauDataSmt', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:12:03', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (39, 3, 'DAU渠道广告位+DSP广告位请求统计', '2022-12-20 15:14:44', '2022-12-20 15:14:44', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'dauDataSmtBySlotDspSlot', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:14:44', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (40, 3, 'DAUDSP广告位请求统计', '2022-12-20 15:16:18', '2022-12-20 15:16:18', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'dauDataSmtByDspSlot', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:16:18', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (41, 3, 'DAU渠道广告位请求统计', '2022-12-20 15:17:51', '2022-12-20 15:17:51', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'dauDataSmtBySlot', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:17:51', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (44, 3, '填充数统计', '2022-12-20 15:25:35', '2022-12-20 15:25:35', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeRepReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:25:35', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (45, 3, '填充时长统计', '2022-12-20 15:26:32', '2022-12-20 15:26:32', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeResDurationReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:26:32', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (46, 3, '超时统计', '2022-12-20 15:27:16', '2022-12-20 15:27:16', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'timeoutReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:27:16', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (47, 3, 'dp连接统计', '2022-12-20 15:28:10', '2022-12-20 15:28:10', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'deeplinkCountReport', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:28:10', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (48, 3, '渠道广告位请求数统计', '2022-12-20 15:30:58', '2022-12-20 15:32:38', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeChannelSlotReqCount', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:30:58', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (49, 3, '渠道广告位响应数统计', '2022-12-20 15:34:28', '2022-12-20 15:34:28', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeChannelSlotResCount', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:34:28', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (50, 3, '清除直客用户频次限制', '2022-12-20 15:37:18', '2022-12-20 15:37:18', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'clearZhikeUserFrequency', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:37:18', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (51, 3, '清除滴滴设置黑名单用户过期时间', '2022-12-20 15:39:14', '2022-12-20 15:39:14', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'clearDiDiBlackUser', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:39:14', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (52, 3, '清除日志统计限制', '2022-12-20 15:40:11', '2022-12-24 20:43:54', '沈文芳', '', '', 'CRON', '0 0 0/1 * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'resetReqLog', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:40:11', '', 1, 1723618800000, 1723622400000);
INSERT INTO `xxl_job_info` VALUES (53, 3, '重置匀速投放限制', '2022-12-20 15:41:08', '2022-12-24 20:43:24', '沈文芳', '', '', 'CRON', '0 0/5 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'resetEvenlySlot', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:41:08', '', 1, 1723619700000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (54, 3, '重置RedisKey', '2022-12-20 15:43:30', '2022-12-20 15:43:30', '沈文芳', '', '', 'CRON', '30 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'clearKey', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:43:30', '', 1, 1723478430000, 1723651230000);
INSERT INTO `xxl_job_info` VALUES (55, 3, '获取宏替换数据', '2022-12-20 15:45:35', '2022-12-20 15:45:35', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'getMacroSubstitution', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 15:45:35', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (56, 3, '获取个推token', '2022-12-20 16:18:33', '2022-12-20 16:18:33', '沈文芳', '', '', 'CRON', '0 0/10 * * * ?', 'DO_NOTHING', 'ROUND', 'initGedengToken', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 16:18:33', '', 1, 1723619400000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (57, 3, '刷新系统内存数据', '2022-12-20 16:38:39', '2022-12-24 20:46:45', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'refrshMemoryData', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 16:38:39', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (58, 3, '线程池监控以及qps每秒的重置信息', '2022-12-20 16:45:25', '2023-05-08 16:35:32', '沈文芳', '', '', 'CRON', '0/1 * * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'threadPoolHealthContributor', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 16:45:25', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (59, 3, '重置投放限制', '2022-12-20 17:00:38', '2022-12-24 20:48:05', '沈文芳', '', '', 'CRON', '0 0/5 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'resetEvenlySlotDsp', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:00:38', '', 1, 1723619700000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (60, 3, '渠道广告位请求量统计到redis', '2022-12-20 17:04:23', '2022-12-24 20:48:54', '沈文芳', '', '', 'CRON', '0/15 * * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeSlotReqStatic', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:04:23', '', 1, 1723619850000, 1723619865000);
INSERT INTO `xxl_job_info` VALUES (61, 3, 'DSP广告位流量已达量', '2022-12-20 17:06:46', '2022-12-24 20:49:31', '沈文芳', '', '', 'CRON', '0/15 * * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeDspSlotReqStatic', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:06:46', '', 1, 1723619850000, 1723619865000);
INSERT INTO `xxl_job_info` VALUES (62, 3, 'DAU删除Redis用户计算存到队列', '2022-12-20 17:15:20', '2023-06-08 19:30:38', '沈文芳', '', '', 'CRON', '0 55 23 * * ?', 'DO_NOTHING', 'ROUND', 'calcRemoveKeyRange', '{\r\n    \"machineNum\": 27\r\n}', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:15:20', '', 1, 1723478100000, 1723650900000);
INSERT INTO `xxl_job_info` VALUES (63, 3, 'DAU删除Redis用户', '2022-12-20 17:17:01', '2023-02-02 15:13:57', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'dauUserClear', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:17:01', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (64, 3, '删除超过7天的统计key', '2022-12-20 17:18:20', '2022-12-20 17:19:01', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'removeDauSmtKey', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:18:20', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (65, 3, '删除统计总量key', '2022-12-20 17:21:22', '2022-12-20 17:21:22', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'removeDauTotalKey', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 17:21:22', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (66, 3, '重置线程池', '2022-12-20 18:03:01', '2022-12-24 20:45:21', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'resetThreadPool', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 18:03:01', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (67, 3, '初始化内存数据', '2022-12-20 18:19:01', '2022-12-24 20:47:09', '沈文芳', '', '', 'CRON', '0 10 0 * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'initData', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2022-12-20 18:19:01', '', 1, 1723479000000, 1723651800000);
INSERT INTO `xxl_job_info` VALUES (69, 3, '删除非匀速投放小时dau', '2023-01-03 14:15:43', '2023-02-20 11:42:51', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'delUniformVelocityKey', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-03 14:15:43', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (70, 3, '计算小时dau', '2023-01-03 14:17:18', '2023-01-04 11:17:39', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'dauDataCalcHourDau', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-03 14:17:18', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (72, 2, '控频-新增限制用户Clickhouse', '2023-01-08 18:29:53', '2024-03-18 13:16:30', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'dspUserReqLimit', '{\"fillFlag\":0,\"limitCount\":10,\"limitDays\":3,\"pageSize\":20000000}', 'DISCARD_LATER', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-08 18:29:53', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (73, 2, '控频-新增限制用户Redis', '2023-01-08 18:31:28', '2024-03-18 13:16:37', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'ROUND', 'dspUserReqLimitToRedis', '{\"pageSize\":30000}', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-08 18:31:28', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (74, 2, '控频-删除限制用户Redis', '2023-01-08 18:32:33', '2024-06-05 10:57:38', '沈文芳', '', '', 'CRON', '0 0 0/2 * * ?', 'DO_NOTHING', 'ROUND', 'dspUserReqUnLimitToRedis', '{\"limitDays\":7,\"pageSize\":100000}', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-08 18:32:33', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (75, 2, '控频-删除限制用户Clickhouse', '2023-01-08 18:37:55', '2024-06-05 10:57:34', '沈文芳', '', '', 'CRON', '0 0 0/2 * * ?', 'DO_NOTHING', 'ROUND', 'dspUserReqUnLimitDel', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-08 18:37:55', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (78, 2, '控频-创建log_dsp_user_req表', '2023-01-20 21:23:15', '2024-06-05 10:57:30', '沈文芳', '', '', 'CRON', '0 30 0 * * ?', 'DO_NOTHING', 'ROUND', 'createTabLogDspUserReq', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-20 21:23:15', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (79, 2, '控频-创建dsp_user_req_limit_v视图', '2023-01-20 21:37:23', '2024-06-05 10:57:27', '沈文芳', '', '', 'CRON', '0 40 0 * * ?', 'DO_NOTHING', 'ROUND', 'createDspUserLimitView', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-20 21:37:23', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (80, 2, '控频-删除log_dsp_user_req_cp表', '2023-01-20 21:40:48', '2024-06-05 10:57:21', '沈文芳', '', '', 'CRON', '0 0 11 * * ?', 'DO_NOTHING', 'ROUND', 'dropTabLogDspUserReq', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-20 21:40:48', '', 0, 0, 0);
INSERT INTO `xxl_job_info` VALUES (81, 2, '删除job日志数据', '2023-01-21 01:09:24', '2023-01-22 00:08:16', '沈文芳', '', '', 'CRON', '0 0 23 * * ?', 'DO_NOTHING', 'ROUND', 'truncateLogTab', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-01-21 01:09:24', '', 1, 1723474800000, 1723647600000);
INSERT INTO `xxl_job_info` VALUES (82, 3, '过滤后填充数统计', '2023-02-13 16:22:07', '2023-02-13 19:43:20', '张炳阳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'effectiveResSmt', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-02-13 16:22:07', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (84, 3, '展示统计', '2023-03-03 20:18:06', '2023-03-03 20:18:16', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeReportShow', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-03-03 20:18:06', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (87, 3, '点击统计', '2023-03-17 11:47:32', '2023-03-17 11:48:15', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeReportClk', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-03-17 11:47:32', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (88, 3, '竟得统计', '2023-03-17 11:48:10', '2023-03-17 11:48:18', '沈文芳', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeReportWin', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-03-17 11:48:10', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (92, 2, '广告坐点击坐标异常-保存告警', '2023-03-22 17:30:18', '2023-04-27 18:21:02', '沈文芳', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'ROUND', 'saveAdWidthHighAlarmData', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-03-22 17:30:18', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (94, 3, '点击行为统计', '2023-04-19 15:58:45', '2023-04-19 15:59:33', '陈健藩', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeClkBehavior', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-04-19 15:58:45', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (95, 2, 'UA监测异常数据', '2023-05-21 15:53:42', '2023-05-21 15:55:07', '陈健藩', '', '', 'CRON', '0 0 * * * ?', 'DO_NOTHING', 'ROUND', 'uaWarning', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-05-21 15:53:42', '', 1, 1723618800000, 1723622400000);
INSERT INTO `xxl_job_info` VALUES (96, 3, '统计广点通参数是否合规', '2023-06-01 10:44:13', '2023-06-01 19:22:27', '沈忠龙', '', '', 'CRON', '0 */5 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeRule', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-06-01 10:44:13', '', 1, 1723619700000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (97, 2, '聚合广点通数据', '2023-06-01 10:52:11', '2023-06-08 16:54:55', '沈忠龙', '', '', 'CRON', '0 */20 * * * ?', 'DO_NOTHING', 'FIRST', 'groupReportRule', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-06-01 10:52:11', '', 1, 1723618800000, 1723620000000);
INSERT INTO `xxl_job_info` VALUES (98, 2, '聚合广点通数据（二段全部）', '2023-07-03 18:14:12', '2023-07-03 18:16:04', '沈忠龙', '', '', 'CRON', '0 0 * * * ?', 'DO_NOTHING', 'FIRST', 'groupReportRuleAll', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-07-03 18:14:12', '', 1, 1723618800000, 1723622400000);
INSERT INTO `xxl_job_info` VALUES (100, 2, '每月一个自动聚合预算主体结算报表数据', '2023-08-03 18:05:21', '2023-08-03 18:05:26', '沈忠龙', '', '', 'CRON', '0 0 1 10 * ?', 'DO_NOTHING', 'FIRST', 'subjectCollectMerge', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2023-08-03 18:05:21', '', 1, 1723222800000, 1725901200000);
INSERT INTO `xxl_job_info` VALUES (102, 3, '用户数据采集', '2024-01-25 16:26:01', '2024-01-25 16:35:23', '陈健藩', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeCounterUserInfo', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-01-25 16:26:01', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (103, 3, '每天凌晨删除dau共享统计总量key', '2024-03-07 10:51:55', '2024-03-07 10:52:02', '沈忠龙', '', '', 'CRON', '0 0 0 * * ?', 'DO_NOTHING', 'FIRST', 'removeDauProportionKey', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-03-07 10:51:55', '', 1, 1723478400000, 1723651200000);
INSERT INTO `xxl_job_info` VALUES (104, 3, '渠道CPA上报数据录入', '2024-08-06 16:52:39', '2024-08-06 16:53:26', '陈健藩', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeFeedback', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-08-06 16:52:39', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (105, 3, '广告主CPA回调数据录入', '2024-08-06 16:53:08', '2024-08-06 16:53:23', '陈健藩', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'SHARDING_BROADCAST', 'consumeCallback', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-08-06 16:53:08', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (106, 2, '每天删除渠道CAP上报数据', '2024-08-06 18:33:33', '2024-08-06 18:34:55', '陈健藩', '', '', 'CRON', '0 10 0 * * ?', 'DO_NOTHING', 'FIRST', 'deleteFeedbackDay', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-08-06 18:33:33', '', 1, 1723479000000, 1723651800000);
INSERT INTO `xxl_job_info` VALUES (107, 2, '合并CPA临时表数据', '2024-08-06 18:34:51', '2024-08-06 18:34:58', '陈健藩', '', '', 'CRON', '0 0/1 * * * ?', 'DO_NOTHING', 'FIRST', 'groupReportMinuteCpa', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-08-06 18:34:51', '', 1, 1723619820000, 1723619880000);
INSERT INTO `xxl_job_info` VALUES (108, 2, '合并CPA报表数据', '2024-08-06 18:35:32', '2024-08-06 18:35:37', '陈健藩', '', '', 'CRON', '0 10 * * * ?', 'DO_NOTHING', 'FIRST', 'groupReportCpa', '', 'SERIAL_EXECUTION', 0, 0, 'BEAN', '', 'GLUE代码初始化', '2024-08-06 18:35:32', '', 1, 1723619400000, 1723623000000);

-- ----------------------------
-- Table structure for xxl_job_lock
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_lock`;
CREATE TABLE `xxl_job_lock`  (
  `lock_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '锁名称',
  PRIMARY KEY (`lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_lock
-- ----------------------------
INSERT INTO `xxl_job_lock` VALUES ('schedule_lock');

-- ----------------------------
-- Table structure for xxl_job_log
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_log`;
CREATE TABLE `xxl_job_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `job_group` int NOT NULL COMMENT '执行器主键ID',
  `job_id` int NOT NULL COMMENT '任务，主键ID',
  `executor_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器地址，本次执行的地址',
  `executor_handler` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务handler',
  `executor_param` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务参数',
  `executor_sharding_param` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '执行器任务分片参数，格式如 1/2',
  `executor_fail_retry_count` int NOT NULL DEFAULT 0 COMMENT '失败重试次数',
  `trigger_time` datetime NULL DEFAULT NULL COMMENT '调度-时间',
  `trigger_code` int NOT NULL COMMENT '调度-结果',
  `trigger_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '调度-日志',
  `handle_time` datetime NULL DEFAULT NULL COMMENT '执行-时间',
  `handle_code` int NOT NULL COMMENT '执行-状态',
  `handle_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '执行-日志',
  `alarm_status` tinyint NOT NULL DEFAULT 0 COMMENT '告警状态：0-默认、1-无需告警、2-告警成功、3-告警失败',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `I_trigger_time`(`trigger_time` ASC) USING BTREE,
  INDEX `I_handle_code`(`handle_code` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_log_report
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_log_report`;
CREATE TABLE `xxl_job_log_report`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `trigger_day` datetime NULL DEFAULT NULL COMMENT '调度-时间',
  `running_count` int NOT NULL DEFAULT 0 COMMENT '运行中-日志数量',
  `suc_count` int NOT NULL DEFAULT 0 COMMENT '执行成功-日志数量',
  `fail_count` int NOT NULL DEFAULT 0 COMMENT '执行失败-日志数量',
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `i_trigger_day`(`trigger_day` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_log_report
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_logglue
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_logglue`;
CREATE TABLE `xxl_job_logglue`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `job_id` int NOT NULL COMMENT '任务，主键ID',
  `glue_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'GLUE类型',
  `glue_source` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT 'GLUE源代码',
  `glue_remark` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'GLUE备注',
  `add_time` datetime NULL DEFAULT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_logglue
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_registry
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_registry`;
CREATE TABLE `xxl_job_registry`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `registry_group` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `registry_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `registry_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `update_time` datetime NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `i_g_k_v`(`registry_group` ASC, `registry_key` ASC, `registry_value` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_registry
-- ----------------------------

-- ----------------------------
-- Table structure for xxl_job_user
-- ----------------------------
DROP TABLE IF EXISTS `xxl_job_user`;
CREATE TABLE `xxl_job_user`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `role` tinyint NOT NULL COMMENT '角色：0-普通用户、1-管理员',
  `permission` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限：执行器ID列表，多个逗号分割',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `i_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of xxl_job_user
-- ----------------------------
INSERT INTO `xxl_job_user` VALUES (1, 'test', 'bf7a8ba261c2ad0f7d40a140f16e7ac4', 1, '');

SET FOREIGN_KEY_CHECKS = 1;
