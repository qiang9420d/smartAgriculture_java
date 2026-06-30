package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 支付订单对象 bus_payorder
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class BusPayorder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long Id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String orderNum;

    /** 订单金额 */
    @Excel(name = "订单金额")
    private Long orderAmount;

    /** 用户名 */
    @Excel(name = "用户名")
    private String username;

    /** 用户的openid */
    @Excel(name = "用户的openid")
    private String openid;

    /** 支付方式 */
    private Long payType;

    /** 提成金额 */
    @Excel(name = "提成金额")
    private Long commissionAmount;

    /** 支付状态 */
    @Excel(name = "支付状态")
    private String state;

    /** 提现状态 */
    @Excel(name = "提现状态")
    private Long withdrawalStatus;

    /** 创建人ID */
    @Excel(name = "创建人ID")
    private Long createUserid;

    /** 设备ID */
    @Excel(name = "设备ID")
    private Long devId;

    /** 充值了多长时间（年） */
    @Excel(name = "充值了多长时间（年）")
    private Long rechargeLength;

    /** 微信订单号 */
    @Excel(name = "微信订单号")
    private String transactionId;

    public void setId(Long Id) 
    {
        this.Id = Id;
    }

    public Long getId() 
    {
        return Id;
    }

    public void setOrderNum(String orderNum) 
    {
        this.orderNum = orderNum;
    }

    public String getOrderNum() 
    {
        return orderNum;
    }

    public void setOrderAmount(Long orderAmount) 
    {
        this.orderAmount = orderAmount;
    }

    public Long getOrderAmount() 
    {
        return orderAmount;
    }

    public void setUsername(String username) 
    {
        this.username = username;
    }

    public String getUsername() 
    {
        return username;
    }

    public void setOpenid(String openid) 
    {
        this.openid = openid;
    }

    public String getOpenid() 
    {
        return openid;
    }

    public void setPayType(Long payType) 
    {
        this.payType = payType;
    }

    public Long getPayType() 
    {
        return payType;
    }

    public void setCommissionAmount(Long commissionAmount) 
    {
        this.commissionAmount = commissionAmount;
    }

    public Long getCommissionAmount() 
    {
        return commissionAmount;
    }

    public void setState(String state) 
    {
        this.state = state;
    }

    public String getState() 
    {
        return state;
    }

    public void setWithdrawalStatus(Long withdrawalStatus) 
    {
        this.withdrawalStatus = withdrawalStatus;
    }

    public Long getWithdrawalStatus() 
    {
        return withdrawalStatus;
    }

    public void setCreateUserid(Long createUserid) 
    {
        this.createUserid = createUserid;
    }

    public Long getCreateUserid() 
    {
        return createUserid;
    }

    public void setDevId(Long devId)
    {
        this.devId = devId;
    }

    public Long getDevId()
    {
        return devId;
    }

    public void setRechargeLength(Long rechargeLength)
    {
        this.rechargeLength = rechargeLength;
    }
    public Long getRechargeLength()
    {
        return rechargeLength;
    }

    public void setTransactionId(String transactionId)
    {
        this.transactionId = transactionId;
    }

    public String getTransactionId()
    {
        return transactionId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("Id", getId())
            .append("orderNum", getOrderNum())
            .append("orderAmount", getOrderAmount())
            .append("username", getUsername())
            .append("openid", getOpenid())
            .append("payType", getPayType())
            .append("commissionAmount", getCommissionAmount())
            .append("state", getState())
            .append("withdrawalStatus", getWithdrawalStatus())
            .append("createTime", getCreateTime())
            .append("createUserid", getCreateUserid())
            .append("devId", getDevId())
            .append("rechargeLength", getRechargeLength())
            .append("transactionId", getTransactionId())
            .toString();
    }
}
