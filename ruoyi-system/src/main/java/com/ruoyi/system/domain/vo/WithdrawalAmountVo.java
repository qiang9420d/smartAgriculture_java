package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class WithdrawalAmountVo extends BaseEntity {
    /** 未提现提成金额 */
    @Excel(name = "未提现提成金额")
    private long un_withdraw_commission_sum;

    /** 提现中提成金额 */
    @Excel(name = "提现中提成金额")
    private long ing_withdraw_commission_sum;

    /** 提现完成提成金额 */
    @Excel(name = "提现完成提成金额")
    private long com_withdraw_commission_sum;

    /** 设备总数 */
    @Excel(name = "设备总数")
    private long dev_Count;


    public Long getUn_withdraw_commission_sum() {
        return un_withdraw_commission_sum;
    }

    public void setUn_withdraw_commission_sum(Long un_withdraw_commission_sum) {
        this.un_withdraw_commission_sum = un_withdraw_commission_sum;
    }

    public Long getIng_withdraw_commission_sum() {
        return ing_withdraw_commission_sum;
    }

    public void setIng_withdraw_commission_sum(Long ing_withdraw_commission_sum) {
        this.ing_withdraw_commission_sum = ing_withdraw_commission_sum;
    }

    public Long getCom_withdraw_commission_sum() {
        return com_withdraw_commission_sum;
    }

    public void setCom_withdraw_commission_sum(Long com_withdraw_commission_sum) {
        this.com_withdraw_commission_sum = com_withdraw_commission_sum;
    }

    public Long getDev_Count() {
        return dev_Count;
    }

    public void setDev_Count(Long dev_Count) {
        this.dev_Count = dev_Count;
    }

}
