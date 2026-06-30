package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 提现申请对象 bus_withdrawal
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class BusWithdrawal extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long Id;

    /** 提现金额 */
    @Excel(name = "提现金额")
    private Long amount;

    /** 打款状态 */
    @Excel(name = "打款状态")
    private Long state;

    /** 拒绝打款原因 */
    @Excel(name = "拒绝打款原因")
    private String remark2;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date crateTime;

    /** 提现订单号 */
    @Excel(name = "提现订单号")
    private String WithdrawalNum;

    /** 收款人二维码 */
    @Excel(name = "收款人二维码")
    private String payeeCode;

    /** 收款人手机号 */
    @Excel(name = "收款人手机号")
    private String payeePhone;

    /** 创建人 */
    @Excel(name = "创建人")
    private Long createUserId;

    /** 打款状态更改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "打款状态更改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date completeTime;

    public void setId(Long Id) 
    {
        this.Id = Id;
    }

    public Long getId() 
    {
        return Id;
    }

    public void setAmount(Long amount) 
    {
        this.amount = amount;
    }

    public Long getAmount() 
    {
        return amount;
    }

    public void setState(Long state) 
    {
        this.state = state;
    }

    public Long getState() 
    {
        return state;
    }

    public void setRemark2(String remark2) 
    {
        this.remark2 = remark2;
    }

    public String getRemark2() 
    {
        return remark2;
    }

    public void setCrateTime(Date crateTime) 
    {
        this.crateTime = crateTime;
    }

    public Date getCrateTime() 
    {
        return crateTime;
    }

    public void setWithdrawalNum(String WithdrawalNum) 
    {
        this.WithdrawalNum = WithdrawalNum;
    }

    public String getWithdrawalNum() 
    {
        return WithdrawalNum;
    }

    public void setPayeeCode(String payeeCode) 
    {
        this.payeeCode = payeeCode;
    }

    public String getPayeeCode() 
    {
        return payeeCode;
    }

    public void setPayeePhone(String payeePhone) 
    {
        this.payeePhone = payeePhone;
    }

    public String getPayeePhone() 
    {
        return payeePhone;
    }

    public void setCreateUserId(Long createUserId) 
    {
        this.createUserId = createUserId;
    }

    public Long getCreateUserId() 
    {
        return createUserId;
    }

    public void setCompleteTime(Date completeTime) 
    {
        this.completeTime = completeTime;
    }

    public Date getCompleteTime() 
    {
        return completeTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("Id", getId())
            .append("amount", getAmount())
            .append("state", getState())
            .append("remark", getRemark())
            .append("remark2", getRemark2())
            .append("crateTime", getCrateTime())
            .append("WithdrawalNum", getWithdrawalNum())
            .append("payeeCode", getPayeeCode())
            .append("payeePhone", getPayeePhone())
            .append("createUserId", getCreateUserId())
            .append("completeTime", getCompleteTime())
            .toString();
    }
}
