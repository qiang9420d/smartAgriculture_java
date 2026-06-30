package com.ruoyi.common.utils.mqtt;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.mqtt.MqttConfig;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Component
public class PushCallback implements MqttCallback {

    @Autowired
    private CommonMessageSender commonMessageSender;
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private MqttResponseCache mqttResponseCache;
    private static final Logger logger = LoggerFactory.getLogger(MqttPushClient.class);
    @Autowired
    private MqttConfig mqttConfig;

    private static MqttClient client;

    private static String _topic;
    private static String _qos;
    private static String _msg;

    @Override
    public void connectionLost(Throwable throwable) {
        // 连接丢失后，一般在这里面进行重连
        logger.info("连接断开，可以做重连");
        System.out.println("连接断开，可以做重连");
        if (client == null || !client.isConnected()) {
            mqttConfig.getMqttPushClient();
        }
    }

    @Override
    public void messageArrived(String topic, MqttMessage mqttMessage) throws Exception {
        try
        {
            // subscribe后得到的消息会执行到这里面
//            logger.info("接收消息主题 : " + topic);
//            logger.info("接收消息Qos : " + mqttMessage.getQos());
//            logger.info("接收消息内容 : " + new String(mqttMessage.getPayload()));

            _topic = topic;
            _qos = mqttMessage.getQos()+"";
            _msg = new String(mqttMessage.getPayload());
            String commandType=StringSplit(topic)[1];
            if(Objects.equals(commandType, "insertData")){ //数据新增
                // 发布自定义事件（消息通过事件传递）
                commonMessageSender.sendMessage(new String(mqttMessage.getPayload()), topic);
            }else if(Objects.equals(commandType, "heartbeat")){
                // 1. 创建若依JSONObject对象（核心）
                JSONObject jsonObj = new JSONObject();
                String formattedTime = DateUtils.getTime(); // 格式化为 "yyyy-MM-dd HH:mm:ss"
                // 2. 逐个添加字段（支持String、Integer、Long、Boolean等基础类型）
                jsonObj.put("heartbeatTime", formattedTime); // 心跳时间 yyyy-MM-dd HH:mm:ss

                // 3. 转为JSON字符串（默认紧凑格式）
                String jsonStr = jsonObj.toString();
                String rediskey = CacheConstants.DEV_INFO_KEY + StringSplit(topic)[3];
                // 存入缓存，设置过期时间1分钟
                redisCache.setCacheObject(rediskey, jsonStr, 1, TimeUnit.MINUTES);
            }
            else if(Objects.equals(commandType, "replyCommand")){
                String ResData=new String(mqttMessage.getPayload());
                // 1. 将字符串转为 JSONObject
                JSONObject jsonObj = JSONObject.parseObject(ResData);
                // 2. 获取简单字段
                String requestId = jsonObj.getString("RequestId"); //请求时带的消息ID
                if (requestId != null) {
                    mqttResponseCache.put(requestId, ResData);
                }
            }
        }
        catch (Exception e)
        {
           // logger.info("接收mqtt消息处理失败！---------" + e.getMessage());
        }

    }

    /**
     * 参数回调的方法
     * @param iMqttDeliveryToken
     */
    @Override
    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
        logger.info("deliveryComplete---------" + iMqttDeliveryToken.isComplete());
    }

    //别的Controller层会调用这个方法来  获取  接收到的硬件数据
    public String receive() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("topic", _topic);
        jsonObject.put("qos", _qos);
        jsonObject.put("msg", _msg);
        return jsonObject.toString();
    }
    //新增数据
     public  void insertData(){


     }
     public String[] StringSplit(String str){
         String[] strArr = str.split("/");
         return strArr;
     }
}