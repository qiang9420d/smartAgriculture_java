package com.ruoyi.api.controller;

import com.github.binarywang.wxpay.bean.notify.WxPayNotifyResponse;
import com.github.binarywang.wxpay.bean.notify.WxPayOrderNotifyResult;
import com.github.binarywang.wxpay.exception.WxPayException;
import com.github.binarywang.wxpay.service.WxPayService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.BusDev;
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.service.IBusDevService;
import com.ruoyi.system.service.IBusPayorderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;


@RestController
@RequestMapping("/api/wxpay")
public class WxPayNotifyController extends BaseController{

    @Autowired
    private WxPayService wxPayService;
    @Autowired
    private IBusPayorderService busPayorderService;
    @Autowired
    private IBusDevService busDevService;

    @PostMapping("/notify")
    public String payNotify(HttpServletRequest request) throws IOException, WxPayException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(request.getInputStream()));
        StringBuilder xmlSb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            xmlSb.append(line);
        }
        String xmlData = xmlSb.toString();

        WxPayOrderNotifyResult notifyResult = wxPayService.parseOrderNotifyResult(xmlData);

        // 修复：只判断两个标准返回码，移除不存在的getTradeState()
        if ("SUCCESS".equals(notifyResult.getReturnCode()) && "SUCCESS".equals(notifyResult.getResultCode())) {
            String outTradeNo = notifyResult.getOutTradeNo();
            String transactionId = notifyResult.getTransactionId();
            // 业务逻辑：更新订单为已支付
//            logger.info("outTradeNo！" + outTradeNo);
//            logger.info("transactionId！" + transactionId);
            BusPayorder busPayorder=new BusPayorder();
            busPayorder.setOrderNum(outTradeNo);
            List<BusPayorder> BusPayorderList= busPayorderService.selectBusPayorderList(busPayorder);
            if(!BusPayorderList.isEmpty()){
                BusPayorderList.get(0).setState("1");//支付成功
               int ist= busPayorderService.updateBusPayorder(BusPayorderList.get(0));
               if(ist>0){
                   BusDev busDev= busDevService.selectBusDevById(BusPayorderList.get(0).getDevId());
                   if(busDev!=null){
                       long RechargeLength=BusPayorderList.get(0).getRechargeLength();//获取充值时长
                       Date expirationTime=busDev.getExpirationTime();
                       Date NewExpirationTime=addYears(expirationTime, RechargeLength);
                       busDev.setExpirationTime(NewExpirationTime);
                       busDevService.updateBusDev(busDev);  //增加过期时长
                   }
               }
            }
        }
        return WxPayNotifyResponse.success("ok");
    }
    /**
     * Date增加指定年数
     * @param source 原日期
     * @param years 要增加的年数（正数加、负数减）
     * @return 计算后的Date
     */
    public static Date addYears(Date source, long years) {
        if (source == null) {
            return null;
        }
        Instant instant = source.toInstant();
        LocalDateTime localDateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
        // 加指定年
        LocalDateTime target = localDateTime.plusYears(years);
        // 转回Date
        return Date.from(target.atZone(ZoneId.systemDefault()).toInstant());
    }
    /**
     * 查询订单支付状态
     */
    @GetMapping("/queryOrder")
    public AjaxResult queryOrder(String orderNo) {
        return AjaxResult.success();
    }
}