package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.domain.vo.BusPayorderVo;
import com.ruoyi.system.domain.vo.WithdrawalAmountVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusPayorderMapper;
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.service.IBusPayorderService;

/**
 * 支付订单Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class BusPayorderServiceImpl implements IBusPayorderService 
{
    @Autowired
    private BusPayorderMapper busPayorderMapper;

    /**
     * 查询支付订单
     * 
     * @param Id 支付订单主键
     * @return 支付订单
     */
    @Override
    public BusPayorder selectBusPayorderById(Long Id)
    {
        return busPayorderMapper.selectBusPayorderById(Id);
    }

    /**
     * 查询支付订单列表
     * 
     * @param busPayorder 支付订单
     * @return 支付订单
     */
    @Override
    public List<BusPayorder> selectBusPayorderList(BusPayorder busPayorder)
    {
        return busPayorderMapper.selectBusPayorderList(busPayorder);
    }

    /**
     * 新增支付订单
     * 
     * @param busPayorder 支付订单
     * @return 结果
     */
    @Override
    public int insertBusPayorder(BusPayorder busPayorder)
    {
        busPayorder.setCreateTime(DateUtils.getNowDate());
        return busPayorderMapper.insertBusPayorder(busPayorder);
    }

    /**
     * 修改支付订单
     * 
     * @param busPayorder 支付订单
     * @return 结果
     */
    @Override
    public int updateBusPayorder(BusPayorder busPayorder)
    {
        return busPayorderMapper.updateBusPayorder(busPayorder);
    }

    /**
     * 批量删除支付订单
     * 
     * @param Ids 需要删除的支付订单主键
     * @return 结果
     */
    @Override
    public int deleteBusPayorderByIds(Long[] Ids)
    {
        return busPayorderMapper.deleteBusPayorderByIds(Ids);
    }

    /**
     * 删除支付订单信息
     * 
     * @param Id 支付订单主键
     * @return 结果
     */
    @Override
    public int deleteBusPayorderById(Long Id)
    {
        return busPayorderMapper.deleteBusPayorderById(Id);
    }

    /**
     * 查询
     */
    @Override
    public List<BusPayorderVo> selectPayorderListVo(BusPayorder busPayorder){
        return busPayorderMapper.selectPayorderListVo(busPayorder);
    };
    /**
     * 查询
     */
    @Override
    public List<BusPayorderVo> selectPayorderListVoByProxyUser(BusPayorder busPayorder){
        return busPayorderMapper.selectPayorderListVoByProxyUser(busPayorder);
    };
    /**
     * APP里显示 未提现金额 已提现金额 提现完成金额 设备总数
     */
    public List<WithdrawalAmountVo> getWithdrawalAmountVoByProxyUser(BusPayorder busPayorder){

        return busPayorderMapper.getWithdrawalAmountVoByProxyUser(busPayorder);
    };



}
