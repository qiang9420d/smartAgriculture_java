package com.ruoyi.framework.config;

import com.github.binarywang.wxpay.config.WxPayConfig;
import com.github.binarywang.wxpay.service.WxPayService;
import com.github.binarywang.wxpay.service.impl.WxPayServiceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Configuration
public class WeiXinPayConfig {

    @Value("${wx.pay.appId}")
    public String appId;

    @Value("${wx.pay.appSecret}")
    public String appSecret;
    @Value("${wx.pay.mchId}")
    public String mchId;
    @Value("${wx.pay.mchKey}")
    public String mchKey;

    @Value("${wx.pay.keyPath}")
    public Resource keyPath;

    @Value("${wx.pay.notifyUrl}")
    public String notifyUrl;

    @Bean
    public WxPayService wxPayService() throws Exception {
        WxPayConfig payConfig = new WxPayConfig();
        payConfig.setAppId(appId);
        payConfig.setMchId(mchId);
        payConfig.setMchKey(mchKey);
        payConfig.setNotifyUrl(notifyUrl);
        payConfig.setSignType("MD5");

        // 读取流转为 byte[] 适配 setKeyContent
        try (InputStream is = keyPath.getInputStream()) {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            int len;
            while ((len = is.read(buf)) != -1) {
                bos.write(buf, 0, len);
            }
            byte[] keyBytes = bos.toByteArray();
           // payConfig.setKeyContent(keyBytes);
        }

        WxPayService wxPayService = new WxPayServiceImpl();
        wxPayService.setConfig(payConfig);
        return wxPayService;
    }
}