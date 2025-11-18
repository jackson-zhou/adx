package com.dezhong.adx.rtb.support.factory;

import nl.basjes.parse.useragent.UserAgent;
import nl.basjes.parse.useragent.UserAgentAnalyzer;
import org.apache.commons.pool2.BasePooledObjectFactory;
import org.apache.commons.pool2.PooledObject;
import org.apache.commons.pool2.impl.DefaultPooledObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ObjectPoolFactory extends BasePooledObjectFactory<UserAgentAnalyzer> {
    private static final Logger templog = LoggerFactory.getLogger("temp");

    @Override
    public UserAgentAnalyzer create() {
        templog.info("UserAgentAnalyzer create");
        // 创建一个新的对象
        return UserAgentAnalyzer
                .newBuilder()
                .withFields(UserAgent.OPERATING_SYSTEM_VERSION, UserAgent.DEVICE_NAME)
                .useJava8CompatibleCaching()
                .withCache(10000)
                .build();
    }

    @Override
    public PooledObject<UserAgentAnalyzer> wrap(UserAgentAnalyzer obj) {
        // 包装对象，使其适用于对象池
        return new DefaultPooledObject<>(obj);
    }

    @Override
    public void destroyObject(PooledObject<UserAgentAnalyzer> p) throws Exception {
        // 销毁对象
        UserAgentAnalyzer object = p.getObject();
        object = null;
    }

}
