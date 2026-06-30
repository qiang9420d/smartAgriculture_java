package com.ruoyi.mqtt;

import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.mqtt.MqttMessageEvent;
import com.ruoyi.system.domain.BusDev;
import com.ruoyi.system.service.IBusDevService;
import com.ruoyi.system.service.impl.BusDevServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

// 事件监听器（admin 模块接收 common 抛出的消息）
@Component
public class mqttListener {
    @Autowired
    private  IBusDevService busDevService;

    /**
     * 监听 CommonMessageEvent 事件（接收消息）
     * @EventListener：Spring 注解，自动监听对应类型的事件
     */
    @EventListener(MqttMessageEvent.class)
    public void onCommonMessageReceived(MqttMessageEvent event) {
        // 从事件中获取消息数据
        String data = event.getData();
        String topic = event.getTopic();
        String[] topicarray = event.getArrayTopic();

        // 处理消息（比如打印日志、执行业务逻辑、入库等）
       // System.out.println("ruoyi-admin 接收来自 common 的消息：");
       // System.out.println("消息内容：" + data);
       // System.out.println("topic：" + topic);
        if(Objects.equals(topicarray[1], "insertData")){ //数据新增
            InsertData(topicarray[3],data);
        }
        // 若依框架内的业务处理（比如调用服务、发送通知等）
        // example: sysNoticeService.sendNotice(businessId, message);
    }
    public  void InsertData(String uuid,String data){
            // 1. 将字符串转为 JSONObject
            JSONObject jsonObj = JSONObject.parseObject(data);
            // 2. 获取简单字段
            String DevVersion = jsonObj.getString("DevVersion");
            String DevType = jsonObj.getString("DevType");

          BusDev busDev= busDevService.selectBusDevByUuid(uuid);
          if(busDev!=null){ //数据库已经存在
              busDev.setDevVersion(DevVersion);
              busDev.setDevType(DevType);
              busDevService.updateBusDevByUuid(busDev);
          }else{

              BusDev busDevData=new BusDev();
              busDevData.setDevVersion(DevVersion);
              busDevData.setDevUuid(uuid);
              busDevData.setCreateTime(new Date());
              busDevData.setDevType(DevType);
              busDevService.insertBusDev(busDevData);
                // 3. 获取嵌套对象
//              JSONObject address = jsonObj.getJSONObject("address");
//              String city = address.getString("city");
//              String district = address.getString("district");
//
                // 4. 获取数组
//              JSONArray hobbies = jsonObj.getJSONArray("hobbies");
//              for (int i = 0; i < hobbies.size(); i++) {
//                  String hobby = hobbies.getString(i);
//                  System.out.println("爱好: " + hobby);
//              }
          }
    }

}
