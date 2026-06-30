package com.ruoyi.common.utils.mqtt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

// 示例：common 模块中的某个组件触发消息
@Component
public class CommonMessageSender {
    @Autowired
    private CommonEventPublisher eventPublisher;

    /**
     * common 模块内部触发消息（比如业务逻辑执行后抛出）
     */
    public void sendMessage(String message, String topic) {
        // 调用发布器抛出消息
        eventPublisher.publishMessage(this, message, topic);
    }
}