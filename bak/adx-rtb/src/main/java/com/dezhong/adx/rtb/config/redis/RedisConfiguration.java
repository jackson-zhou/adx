package com.dezhong.adx.rtb.config.redis;


import com.dezhong.adx.rtb.constant.RedisConstants;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.io.Serializable;

/**
 * Redis 配置
 *
 * @author by cjf on 2019/02/24.
 */
@Configuration
@AutoConfigureAfter(RedisAutoConfiguration.class)
public class RedisConfiguration {

    @Bean
    public RedisTemplate<String, Serializable> redisCacheTemplate(LettuceConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, Serializable> template = new RedisTemplate<>();
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        template.setConnectionFactory(redisConnectionFactory);
        return template;
    }

    @Bean
    public RedisMessageListenerContainer container(LettuceConnectionFactory connectionFactory,
                                                   MessageListenerAdapter listenerSlotAdapter,
                                                   MessageListenerAdapter listenerDataUpdateAdapter,
                                                   MessageListenerAdapter listenerSlotDspAdapter
    ) {
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(connectionFactory);
        container.addMessageListener(listenerSlotAdapter, new PatternTopic(RedisConstants.SLOT_SWITCH_TOPIC));
        container.addMessageListener(listenerSlotDspAdapter, new PatternTopic(RedisConstants.SLOT_DSP_SWITCH_TOPIC));
        container.addMessageListener(listenerDataUpdateAdapter, new PatternTopic(RedisConstants.DATA_UPDATE));
        return container;
    }


    @Bean
    public MessageListenerAdapter listenerSlotAdapter(FlowSwitchReceiver receiver) {
        return new MessageListenerAdapter(receiver, "receiveSlotMessage");
    }

    @Bean
    public MessageListenerAdapter listenerSlotDspAdapter(FlowSwitchReceiver receiver) {
        return new MessageListenerAdapter(receiver, "receiveSlotDspMessage");
    }

    @Bean
    public MessageListenerAdapter listenerDataUpdateAdapter(FlowSwitchReceiver receiver) {
        return new MessageListenerAdapter(receiver, "receiveDataUpdateMessage");
    }

    @Bean("byteRedisTemplate")
    public RedisTemplate<String, byte[]> byteRedisCacheTemplate(LettuceConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, byte[]> template = new RedisTemplate<>();
        template.setKeySerializer(RedisSerializer.string());
        template.setValueSerializer(RedisSerializer.byteArray());
        template.setHashKeySerializer(RedisSerializer.byteArray());
        template.setHashValueSerializer(RedisSerializer.byteArray());
        template.setConnectionFactory(redisConnectionFactory);
        return template;
    }

}
