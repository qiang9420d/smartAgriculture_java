package com.ruoyi.system.controller;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.appToken.AppUserContextHolder;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.mqtt.MqttPushClient;
import com.ruoyi.common.utils.mqtt.MqttResponseCache;
import com.ruoyi.common.utils.mqtt.PushCallback;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.domain.BusDev;
import com.ruoyi.system.domain.BusUser;
import com.ruoyi.system.service.IBusDevService;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/system/mqtt")
public class MqttController  extends BaseController {

    @Autowired
    private MQTTMethod mqttMethod;
    @Autowired
    private MqttPushClient mqttPushClient;
    @Autowired
    private MqttResponseCache mqttResponseCache;
    @PreAuthorize("@ss.hasPermi('system:bususer:list')")
    @PostMapping("/getHomeInfo")
    public AjaxResult getHomeInfo(BusDev busDev) throws InterruptedException {
        try{
             String reply = mqttMethod.MQTTCommand(busDev);
//            String topic="device/command/"+busDev.getDevType()+"/"+busDev.getDevUuid();
//            logger.info("发送指令节点 : " +topic);
//            String RequestId= UUID.randomUUID().toString();
//            JSONObject jsonObj = new JSONObject();
//            jsonObj.put("type", busDev.getRemarks());
//            jsonObj.put("RequestId",RequestId);
//            String jsonStr = jsonObj.toString();
//            mqttPushClient.publish(0,false,topic,jsonStr);
//            // 4. 等待回复（最多 5 秒）
//            String reply = waitForReply(RequestId, 5000);
//            logger.info("队列里取出数据！" +reply);
            if (reply != null) {
                return success(reply);
            } else {
                return error("等待 MQTT 回复超时");
            }
        }
        catch (Exception e)
        {
            logger.info("接口处理mqtt消息失败！" + e.getMessage());
            return error("解析信息处理错误，"+ e.getMessage());
        }

    }

}
