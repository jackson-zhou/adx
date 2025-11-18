package com.adx.rtb;

/**
 * 保留入口类以兼容历史启动脚本，实际运行的 Spring Boot 主类为
 * {@link com.dezhong.adx.rtb.AdxRtbApplication}.
 */
public class RtbApplication {

    public static void main(String[] args) {
        com.dezhong.adx.rtb.AdxRtbApplication.main(args);
    }
}

