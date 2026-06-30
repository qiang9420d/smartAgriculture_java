package com.ruoyi.common.utils.mqtt;

import org.springframework.context.ApplicationEvent;

public class MqttMessageEvent extends ApplicationEvent {
    // 消息内容（可自定义字段，比如业务类型、数据ID、消息体等）
    private String data;
    private String topic;
    private String[] topicarray;

    // 构造器：source 是事件源（比如触发事件的对象），message 是传递的消息
    public MqttMessageEvent(Object source, String data, String topic) {
        super(source);
        this.data = data;
        this.topic = topic;
        this.topicarray=topic.split("/");
    }

    // getter/setter
    public String getData() { return data; }
    public String getTopic() { return topic; }
    public String[] getArrayTopic() { return topicarray; }
}
