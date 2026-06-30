package com.ruoyi.common.utils.mqtt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

// 事件发布器（common 模块内用于抛出消息）
@Component
public class CommonEventPublisher {
    // Spring 内置的事件发布器
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    /**
     * 发布消息事件（common 模块调用此方法抛出消息）
     */
    public void publishMessage(Object source, String message, String topic) {
        // 发布自定义事件（消息通过事件传递）
        MqttMessageEvent event = new MqttMessageEvent(source, message, topic);
        eventPublisher.publishEvent(event);
    }
}
