package com.dezhong.adx.rtb;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author zby  2022/11/10 17:12
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorJSONRes {
    String msg;
    String errorInfo;

    public ErrorJSONRes(String msg) {
        this.msg = msg;
    }
}
