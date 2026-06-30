package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.domain.vo.BusPayorderVo;
import com.ruoyi.system.domain.vo.WithdrawalAmountVo;

/**
 * 支付订单Mapper接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface BusPayorderMapper 
{
    /**
     * 查询支付订单
     * 
     * @param Id 支付订单主键
     * @return 支付订单
     */
    public BusPayorder selectBusPayorderById(Long Id);

    /**
     * 查询支付订单列表
     * 
     * @param busPayorder 支付订单
     * @return 支付订单集合
     */
    public List<BusPayorder> selectBusPayorderList(BusPayorder busPayorder);

    /**
     * 新增支付订单
     * 
     * @param busPayorder 支付订单
     * @return 结果
     */
    public int insertBusPayorder(BusPayorder busPayorder);

    /**
     * 修改支付订单
     * 
     * @param busPayorder 支付订单
     * @return 结果
     */
    public int updateBusPayorder(BusPayorder busPayorder);

    /**
     * 删除支付订单
     * 
     * @param Id 支付订单主键
     * @return 结果
     */
    public int deleteBusPayorderById(Long Id);

    /**
     * 批量删除支付订单
     * 
     * @param Ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusPayorderByIds(Long[] Ids);
    /**
     * 查询，给后台管理系统用的
     */
    public List<BusPayorderVo> selectPayorderListVo(BusPayorder busPayorder);
    /**
     * 查询 给APP接口用的
     */
    public List<BusPayorderVo> selectPayorderListVoByProxyUser(BusPayorder busPayorder);
    /**
     * APP里显示 未提现金额 已提现金额 提现完成金额 设备总数
     */
    public List<WithdrawalAmountVo> getWithdrawalAmountVoByProxyUser(BusPayorder busPayorder);



}
