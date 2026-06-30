package com.ruoyi.system.controller;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.utils.mqtt.MqttPushClient;
import com.ruoyi.common.utils.mqtt.MqttResponseCache;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.domain.BusDev;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MQTTMethod   {
    @Autowired
    private MqttPushClient mqttPushClient;
    @Autowired
    private MqttResponseCache mqttResponseCache;

    public String MQTTCommand(BusDev busDev) {
        try{
            String topic="device/command/"+busDev.getDevType()+"/"+busDev.getDevUuid();
            String RequestId= UUID.randomUUID().toString();
            JSONObject jsonObj = new JSONObject();
            jsonObj.put("type", busDev.getRemarks());
//            jsonObj.put("type", busDev.getDevType());
            jsonObj.put("RequestId",RequestId);
            String jsonStr = jsonObj.toString();
            mqttPushClient.publish(0,false,topic,jsonStr);
            // 4. 等待回复（最多 5 秒）
            String reply = waitForReply(RequestId, 5000);
            return reply;
        }
        catch (Exception e)
        {
            throw (e);
            //logger.info("接口处理mqtt消息失败！" + e.getMessage());
            //return null;
        }
    }
    private String waitForReply(String requestId, long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            String reply = mqttResponseCache.getAndRemove(requestId);
            if (reply != null) {
                return reply;
            }
            try {
                Thread.sleep(100); // 每 100ms 检查一次
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        return null; // 超时
    }
}
