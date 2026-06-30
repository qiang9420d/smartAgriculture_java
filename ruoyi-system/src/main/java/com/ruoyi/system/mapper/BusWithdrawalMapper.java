package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusWithdrawal;

/**
 * 提现申请Mapper接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface BusWithdrawalMapper 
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
     * 删除提现申请
     * 
     * @param Id 提现申请主键
     * @return 结果
     */
    public int deleteBusWithdrawalById(Long Id);

    /**
     * 批量删除提现申请
     * 
     * @param Ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusWithdrawalByIds(Long[] Ids);
}
