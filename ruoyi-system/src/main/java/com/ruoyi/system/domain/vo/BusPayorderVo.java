package com.ruoyi.system.domain.vo;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;


@Data
public class BusPayorderVo extends BaseEntity{
    /** 主键ID */
    private Long Id;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String orderNum;

    /** 订单金额(单位：分) */
    @Excel(name = "订单金额")
    private Long orderAmount;

    /** 用户名 */
    @Excel(name = "用户名")
    private String username;

    /** 用户的openid */
    @Excel(name = "用户的openid")
    private String openid;

    /** 支付方式 */
    @Excel(name = "支付方式")
    private Long payType;

    /** 提成金额(单位：分) */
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

    /** 设备uuid（修正：String类型，UUID为字符串） */
    @Excel(name = "设备uuid")
    private String devUuid;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private Long devType;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(String orderNum) {
        this.orderNum = orderNum;
    }

    public Long getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(Long orderAmount) {
        this.orderAmount = orderAmount;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public Long getPayType() {
        return payType;
    }

    public void setPayType(Long payType) {
        this.payType = payType;
    }

    public Long getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(Long commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Long getWithdrawalStatus() {
        return withdrawalStatus;
    }

    public void setWithdrawalStatus(Long withdrawalStatus) {
        this.withdrawalStatus = withdrawalStatus;
    }

    public Long getCreateUserid() {
        return createUserid;
    }

    public void setCreateUserid(Long createUserid) {
        this.createUserid = createUserid;
    }

    public Long getDevId() {
        return devId;
    }

    public void setDevId(Long devId) {
        this.devId = devId;
    }

    public String getDevUuid() {
        return devUuid;
    }

    public void setDevUuid(String devUuid) {
        this.devUuid = devUuid;
    }

    public Long getDevType() {
        return devType;
    }

    public void setDevType(Long devType) {
        this.devType = devType;
    }
}