package com.dezhong.adx.rtb.service;

import com.dezhong.adx.rtb.bean.CallbackReq;

public interface CallbackService {
    void handleFeedback(CallbackReq req);
}
