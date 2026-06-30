package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备管理对象 bus_dev
 * 
 * @author ruoyi
 * @date 2026-04-20
 */
public class BusDev extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 设备名称 */
    @Excel(name = "设备名称")
    private String devName;

    /** 设备ID */
    @Excel(name = "设备ID")
    private String devUuid;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private String devType;

    /** 设备版本 */
    @Excel(name = "设备版本")
    private String devVersion;

    /** 是否在线 */
    private String isOnline;

    /** 所属用户 */
    @Excel(name = "所属用户")
    private Long belongUserid;

    /** 上次心跳时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "上次心跳时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date heartbeatTime;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expirationTime;

    /** 禁用 */
    @Excel(name = "禁用")
    private Long devDisable;

    /** 代理用户 */
    @Excel(name = "代理用户")
    private Long proxyUser;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setDevName(String devName) 
    {
        this.devName = devName;
    }

    public String getDevName() 
    {
        return devName;
    }

    public void setDevUuid(String devUuid) 
    {
        this.devUuid = devUuid;
    }

    public String getDevUuid() 
    {
        return devUuid;
    }

    public void setDevType(String devType) 
    {
        this.devType = devType;
    }

    public String getDevType() 
    {
        return devType;
    }

    public void setDevVersion(String devVersion) 
    {
        this.devVersion = devVersion;
    }

    public String getDevVersion() 
    {
        return devVersion;
    }

    public void setIsOnline(String isOnline) 
    {
        this.isOnline = isOnline;
    }

    public String getIsOnline() 
    {
        return isOnline;
    }

    public void setBelongUserid(Long belongUserid) 
    {
        this.belongUserid = belongUserid;
    }

    public Long getBelongUserid() 
    {
        return belongUserid;
    }

    public void setHeartbeatTime(Date heartbeatTime) 
    {
        this.heartbeatTime = heartbeatTime;
    }

    public Date getHeartbeatTime() 
    {
        return heartbeatTime;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    public void setExpirationTime(Date expirationTime) 
    {
        this.expirationTime = expirationTime;
    }

    public Date getExpirationTime() 
    {
        return expirationTime;
    }

    public void setDevDisable(Long devDisable) 
    {
        this.devDisable = devDisable;
    }

    public Long getDevDisable() 
    {
        return devDisable;
    }

    public void setProxyUser(Long proxyUser) 
    {
        this.proxyUser = proxyUser;
    }

    public Long getProxyUser() 
    {
        return proxyUser;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("devName", getDevName())
            .append("devUuid", getDevUuid())
            .append("devType", getDevType())
            .append("devVersion", getDevVersion())
            .append("isOnline", getIsOnline())
            .append("belongUserid", getBelongUserid())
            .append("heartbeatTime", getHeartbeatTime())
            .append("createTime", getCreateTime())
            .append("remarks", getRemarks())
            .append("expirationTime", getExpirationTime())
            .append("devDisable", getDevDisable())
            .append("proxyUser", getProxyUser())
            .toString();
    }
}
