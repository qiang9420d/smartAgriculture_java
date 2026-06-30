package com.ruoyi.system.domain;

 import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 第三方用户体系对象 bus_user
 * 
 * @author ruoyi
 * @date 2026-04-10
 */
public class BusUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 用户名 */
    @Excel(name = "用户名")
    private String username;

    /** 密码 */
    @Excel(name = "密码")
    private String password;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String companyName;

    /** 代理 */
    @Excel(name = "代理")
    private Long isAgent;

    /** openId */
    @Excel(name = "openId")
    private String openid;

    /** proxyLevel */
    @Excel(name = "代理等级")
    private int proxyLevel;

    /** proxyLevel */
    @Excel(name = "收款二维码地址")
    private String paymentImage;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setUsername(String username) 
    {
        this.username = username;
    }

    public String getUsername() 
    {
        return username;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    public void setCompanyName(String companyName) 
    {
        this.companyName = companyName;
    }

    public String getCompanyName() 
    {
        return companyName;
    }

    public void setIsAgent(Long isAgent) 
    {
        this.isAgent = isAgent;
    }

    public Long getIsAgent() 
    {
        return isAgent;
    }

    public void setOpenid(String openid) 
    {
        this.openid = openid;
    }

    public String getOpenid() 
    {
        return openid;
    }

    public void setProxyLevel(int proxyLevel)
    {
        this.proxyLevel = proxyLevel;
    }

    public int getProxyLevel()
    {
        return proxyLevel;
    }

    public void setPaymentImage(String PaymentImage)
    {
        this.paymentImage = PaymentImage;
    }

    public String getPaymentImage()
    {
        return paymentImage;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("username", getUsername())
            .append("password", getPassword())
            .append("status", getStatus())
            .append("remarks", getRemarks())
            .append("companyName", getCompanyName())
            .append("createTime", getCreateTime())
            .append("isAgent", getIsAgent())
            .append("openid", getOpenid())
            .append("proxyLevel", getProxyLevel())
            .append("paymentImage", getPaymentImage())
            .toString();
    }
}
