package com.dezhong.adx.rtb.manager.didi.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * @author by cjf on 2022/06/02.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DiDiGetuiReq {

    /** Android/IOS                                                  | */
    private String os;
    /** 对imei原始值进行32位MD5加密                                  | */
    private String imeiMD5;
    /** oaid原始值                                                   | */
    private String oaid;
    /** 对oaid原始值进行32位MD5加密                                  | */
    private String oaidMD5;
    /** idfa 为大写形式的原始值                                      | */
    private String idfa;
    /** 对idfa原始值进行32位md5加密                                  | */
    private String idfaMD5;
    /** 对mac原始值去冒号小写后进行32位MD5加密（mobileMacMD5）       | */
    private String macMD5;
    /** androidId原始值                                              | */
    private String androidId;
    /** 对androidId原始值进行32位MD5加密                             | */
    private String androidIdMD5;
    /** 手机端登录ip                                                 | */
    private String ip;
    /** 手机号码进行32位MD5加密                                      | */
    private String mobileMD5;
    /** ott设备mac原始值去冒号大写进行32位MD5加密                    | */
    private String ottMacMD5;
    /** 需要查询的项目及任务id 列表(由个推线下提供)。key为项目ID，必填；value为任务ID数组，如不为空则查询指定任务，空数组或null则查询项目下的全部任务。例如：{"projectId1":["taskId1","taskId2"],"projectId2":[],"projectId3":null} | */
    private Map<String, List<String>> projectTaskList;


}
