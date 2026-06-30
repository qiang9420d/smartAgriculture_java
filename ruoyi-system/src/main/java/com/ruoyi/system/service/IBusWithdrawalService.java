package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusWithdrawal;

/**
 * 提现申请Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface IBusWithdrawalService 
{
    /**
     * 查询提现申请
     * 
     * @param Id 提现申请主键
     * @return 提现申请
     */
    public BusWithdrawal selectBusWithdrawalById(Long Id);

    /**
     * 查询提现申请列表
     * 
     * @param busWithdrawal 提现申请
     * @return 提现申请集合
     */
    public List<BusWithdrawal> selectBusWithdrawalList(BusWithdrawal busWithdrawal);

    /**
     * 新增提现申请
     * 
     * @param busWithdrawal 提现申请
     * @return 结果
     */
    public int insertBusWithdrawal(BusWithdrawal busWithdrawal);

    /**
     * 修改提现申请
     * 
     * @param busWithdrawal 提现申请
     * @return 结果
     */
    public int updateBusWithdrawal(BusWithdrawal busWithdrawal);

    /**
     * 批量删除提现申请
     * 
     * @param Ids 需要删除的提现申请主键集合
     * @return 结果
     */
    public int deleteBusWithdrawalByIds(Long[] Ids);

    /**
     * 删除提现申请信息
     * 
     * @param Id 提现申请主键
     * @return 结果
     */
    public int deleteBusWithdrawalById(Long Id);
}
