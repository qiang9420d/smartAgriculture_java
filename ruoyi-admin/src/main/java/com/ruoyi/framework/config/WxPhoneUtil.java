package com.ruoyi.framework.config;

import com.alibaba.fastjson2.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WxPhoneUtil {
    private static String APP_ID;
    private static String APP_SECRET;

    @Value("${wx.pay.appId}")
    public void setAppId(String appId) {
        APP_ID = appId;
    }

    @Value("${wx.pay.appSecret}")
    public void setAppSecret(String appSecret) {
        APP_SECRET = appSecret;
    }

    public static String getPhoneNumber(String code) {
        if (APP_ID == null || APP_SECRET == null) {
            throw new RuntimeException("微信小程序配置未初始化");
        }
        try {
            String tokenUrl = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid="
                    + APP_ID + "&secret=" + APP_SECRET;

            RestTemplate restTemplate = new RestTemplate();
            String tokenRes = restTemplate.getForObject(tokenUrl, String.class);
            JSONObject tokenJson = JSONObject.parseObject(tokenRes);
            String accessToken = tokenJson.getString("access_token");

            String phoneUrl = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + accessToken;
            JSONObject param = new JSONObject();
            param.put("code", code);

            String phoneRes = restTemplate.postForObject(phoneUrl, param, String.class);
            JSONObject phoneJson = JSONObject.parseObject(phoneRes);
            return phoneJson.getJSONObject("phone_info").getString("phoneNumber");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getOpenid(String code) {
        if (APP_ID == null || APP_SECRET == null) {
            throw new RuntimeException("微信小程序配置未初始化");
        }
        try {
            String url = "https://api.weixin.qq.com/sns/jscode2session" +
                    "?appid=" + APP_ID +
                    "&secret=" + APP_SECRET +
                    "&js_code=" + code +
                    "&grant_type=authorization_code";

            RestTemplate restTemplate = new RestTemplate();
            String result = restTemplate.getForObject(url, String.class);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}