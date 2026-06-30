package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusUserMapper;
import com.ruoyi.system.domain.BusUser;
import com.ruoyi.system.service.IBusUserService;

/**
 * 第三方用户体系Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-10
 */
@Service
public class BusUserServiceImpl implements IBusUserService 
{
    @Autowired
    private BusUserMapper busUserMapper;

    /**
     * 查询第三方用户体系
     * 
     * @param id 第三方用户体系主键
     * @return 第三方用户体系
     */
    @Override
    public BusUser selectBusUserById(Long id)
    {
        return busUserMapper.selectBusUserById(id);
    }

    /**
     * 查询第三方用户体系列表
     * 
     * @param busUser 第三方用户体系
     * @return 第三方用户体系
     */
    @Override
    public List<BusUser> selectBusUserList(BusUser busUser)
    {
        return busUserMapper.selectBusUserList(busUser);
    }

    /**
     * 新增第三方用户体系
     * 
     * @param busUser 第三方用户体系
     * @return 结果
     */
    @Override
    public int insertBusUser(BusUser busUser)
    {
        busUser.setCreateTime(DateUtils.getNowDate());
        return busUserMapper.insertBusUser(busUser);
    }

    /**
     * 修改第三方用户体系
     * 
     * @param busUser 第三方用户体系
     * @return 结果
     */
    @Override
    public int updateBusUser(BusUser busUser)
    {
        return busUserMapper.updateBusUser(busUser);
    }

    /**
     * 批量删除第三方用户体系
     * 
     * @param ids 需要删除的第三方用户体系主键
     * @return 结果
     */
    @Override
    public int deleteBusUserByIds(Long[] ids)
    {
        return busUserMapper.deleteBusUserByIds(ids);
    }

    /**
     * 删除第三方用户体系信息
     * 
     * @param id 第三方用户体系主键
     * @return 结果
     */
    @Override
    public int deleteBusUserById(Long id)
    {
        return busUserMapper.deleteBusUserById(id);
    }
}
