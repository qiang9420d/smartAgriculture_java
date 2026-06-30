package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.BusUser;

/**
 * 第三方用户体系Service接口
 * 
 * @author ruoyi
 * @date 2026-04-10
 */
public interface IBusUserService 
{
    /**
     * 查询第三方用户体系
     * 
     * @param id 第三方用户体系主键
     * @return 第三方用户体系
     */
    public BusUser selectBusUserById(Long id);

    /**
     * 查询第三方用户体系列表
     * 
     * @param busUser 第三方用户体系
     * @return 第三方用户体系集合
     */
    public List<BusUser> selectBusUserList(BusUser busUser);

    /**
     * 新增第三方用户体系
     * 
     * @param busUser 第三方用户体系
     * @return 结果
     */
    public int insertBusUser(BusUser busUser);

    /**
     * 修改第三方用户体系
     * 
     * @param busUser 第三方用户体系
     * @return 结果
     */
    public int updateBusUser(BusUser busUser);

    /**
     * 批量删除第三方用户体系
     * 
     * @param ids 需要删除的第三方用户体系主键集合
     * @return 结果
     */
    public int deleteBusUserByIds(Long[] ids);

    /**
     * 删除第三方用户体系信息
     * 
     * @param id 第三方用户体系主键
     * @return 结果
     */
    public int deleteBusUserById(Long id);
}
