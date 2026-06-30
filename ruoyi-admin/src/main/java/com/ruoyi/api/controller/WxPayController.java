package com.ruoyi.api.controller;

import com.github.binarywang.wxpay.bean.order.WxPayMpOrderResult;
import com.github.binarywang.wxpay.bean.request.WxPayUnifiedOrderRequest;
import com.github.binarywang.wxpay.service.WxPayService;
import com.ruoyi.appToken.AppUserContextHolder;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.domain.BusUser;
import com.ruoyi.system.service.IBusPayorderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 * 小程序支付对外API
 * 地址：POST /api/wxpay/create
 */
@RestController
@RequestMapping("/api/wxpay")
public class WxPayController {

    @Autowired
    private WxPayService wxPayService;
    @Autowired
    private IBusPayorderService busPayorderService;


    /**
     * 小程序JSAPI下单接口
     * 入参：openid 用户小程序标识、money 金额(单位分)、body 商品描述
     */
    @PostMapping("/createPayOrder")
    public AjaxResult createPayOrder(@RequestBody PayParam param) {
        try {
            // 校验入参
            if (param.getOpenid() == null || param.getMoney() == null|| param.getDevId() == null || param.getMoney() <= 0) {
                return AjaxResult.error("参数非法");
            }

            // 组装统一下单参数
            WxPayUnifiedOrderRequest request = new WxPayUnifiedOrderRequest();
            request.setOpenid(param.getOpenid());
            request.setBody(param.getBody());
            request.setTotalFee(param.getMoney());
            // 自定义商户订单号，保证唯一
            String outTradeNo =  System.currentTimeMillis() + UUID.randomUUID().toString().substring(0,8);
            request.setOutTradeNo(outTradeNo);
            // 小程序固定交易类型 JSAPI
            request.setTradeType("JSAPI");
            String clientIp = "127.0.0.1";
            request.setSpbillCreateIp(clientIp);
            // 调用微信生成预支付订单，返回小程序拉起支付所需全部参数

           int  ist=CreateOrder(request,param);
           if(ist>0){
               WxPayMpOrderResult payResult = wxPayService.createOrder(request);
               return AjaxResult.success(payResult);
           }else{
               return AjaxResult.error("数据库订单新增失败！");
           }

        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("创建支付订单失败：" + e.getMessage());
        }
    }
  public int CreateOrder(WxPayUnifiedOrderRequest request,PayParam param){
        BusPayorder busPayorder=new BusPayorder();
      busPayorder.setOrderNum(request.getOutTradeNo());
      busPayorder.setOrderAmount((long)request.getTotalFee());
     // BusUser user = AppUserContextHolder.getUser(); // 获取当前用户信息
      busPayorder.setUsername(param.getUsername());
      busPayorder.setOpenid(request.getOpenid());
      busPayorder.setPayType(1L);
      double commission_amount=busPayorder.getOrderAmount()*0.3;
      busPayorder.setCommissionAmount((long)commission_amount);//提成金额
      busPayorder.setRechargeLength(param.getRechargeLength()); //充值时长
      busPayorder.setState("0");
      busPayorder.setWithdrawalStatus(0L);
      busPayorder.setDevId(param.getDevId()); //设备ID
      busPayorder.setCreateTime(new Date());
      busPayorder.setCreateUserid(param.getUserId());
       return busPayorderService.insertBusPayorder(busPayorder);
  }
    /** 小程序请求入参实体 */
    public static class PayParam {
        private String openid;
        private Integer money;
        private Long devId;
        private String desc;
        private String body;
        private String username;
        private Long userid;
        private Long rechargeLength;


        public String getOpenid() {
            return openid;
        }

        public void setOpenid(String openid) {
            this.openid = openid;
        }

        public Integer getMoney() {
            return money;
        }

        public void setMoney(Integer money) {
            this.money = money;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }
        public Long getDevId() {
            return devId;
        }

        public void setDevId(Long devId) {
            this.devId = devId;
        }
        public Long getUserId() {
            return userid;
        }

        public void setUserId(Long userid) {
            this.userid = userid;
        }
        public Long getRechargeLength() {
            return rechargeLength;
        }

        public void setRechargeLength(Long rechargeLength) {
            this.rechargeLength = rechargeLength;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String Username) {
            this.username = Username;
        }
    }
}