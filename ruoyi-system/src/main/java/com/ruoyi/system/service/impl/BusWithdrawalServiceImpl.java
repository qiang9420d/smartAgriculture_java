package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusWithdrawalMapper;
import com.ruoyi.system.domain.BusWithdrawal;
import com.ruoyi.system.service.IBusWithdrawalService;

/**
 * 提现申请Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class BusWithdrawalServiceImpl implements IBusWithdrawalService 
{
    @Autowired
    private BusWithdrawalMapper busWithdrawalMapper;

    /**
     * 查询提现申请
     * 
     * @param Id 提现申请主键
     * @return 提现申请
     */
    @Override
    public BusWithdrawal selectBusWithdrawalById(Long Id)
    {
        return busWithdrawalMapper.selectBusWithdrawalById(Id);
    }

    /**
     * 查询提现申请列表
     * 
     * @param busWithdrawal 提现申请
     * @return 提现申请
     */
    @Override
    public List<BusWithdrawal> selectBusWithdrawalList(BusWithdrawal busWithdrawal)
    {
        return busWithdrawalMapper.selectBusWithdrawalList(busWithdrawal);
    }

    /**
     * 新增提现申请
     * 
     * @param busWithdrawal 提现申请
     * @return 结果
     */
    @Override
    public int insertBusWithdrawal(BusWithdrawal busWithdrawal)
    {
        return busWithdrawalMapper.insertBusWithdrawal(busWithdrawal);
    }

    /**
     * 修改提现申请
     * 
     * @param busWithdrawal 提现申请
     * @return 结果
     */
    @Override
    public int updateBusWithdrawal(BusWithdrawal busWithdrawal)
    {
        return busWithdrawalMapper.updateBusWithdrawal(busWithdrawal);
    }

    /**
     * 批量删除提现申请
     * 
     * @param Ids 需要删除的提现申请主键
     * @return 结果
     */
    @Override
    public int deleteBusWithdrawalByIds(Long[] Ids)
    {
        return busWithdrawalMapper.deleteBusWithdrawalByIds(Ids);
    }

    /**
     * 删除提现申请信息
     * 
     * @param Id 提现申请主键
     * @return 结果
     */
    @Override
    public int deleteBusWithdrawalById(Long Id)
    {
        return busWithdrawalMapper.deleteBusWithdrawalById(Id);
    }
}
