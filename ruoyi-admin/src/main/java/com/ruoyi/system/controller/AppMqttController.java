package com.ruoyi.system.controller;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.BusDev;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Anonymous
@RequestMapping("/system/APPMqtt")
public class AppMqttController  extends BaseController {
    @Autowired
    private MQTTMethod mqttMethod;

    @PostMapping("/getHomeInfo")
    public AjaxResult getHomeInfo(BusDev busDev) throws InterruptedException {
        try{
            String reply = mqttMethod.MQTTCommand(busDev);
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
