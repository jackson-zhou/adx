package com.dezhong.adx.rtb.bean;

import com.dezhong.adx.rtb.constant.enums.ActionTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2024/05/14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CallbackReq {
    private FeedbackReq feedback;
    private ActionTypeEnum actionType;
    /** 用户在广告应用内的行为 UTC 时间戳，精确
     到毫秒 例如 1593608299858*/
    private Long actionTime;
}
