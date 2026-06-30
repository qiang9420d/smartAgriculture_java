package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.BusDev;

/**
 * 设备管理Mapper接口
 * 
 * @author ruoyi
 * @date 2026-04-20
 */
public interface BusDevMapper 
{
    /**
     * 查询设备管理
     * 
     * @param id 设备管理主键
     * @return 设备管理
     */
    public BusDev selectBusDevById(Long id);

    /**
     * 查询设备管理列表
     * 
     * @param busDev 设备管理
     * @return 设备管理集合
     */
    public List<BusDev> selectBusDevList(BusDev busDev);
    public List<BusDev> selectBusDevByUseridAndUuid(BusDev busDev);
    public BusDev selectBusDevByUuid(String uuid);
    public int updateBusDevByUuid(BusDev busDev);
    /**
     * 新增设备管理
     * 
     * @param busDev 设备管理
     * @return 结果
     */
    public int insertBusDev(BusDev busDev);

    /**
     * 修改设备管理
     * 
     * @param busDev 设备管理
     * @return 结果
     */
    public int updateBusDev(BusDev busDev);

    /**
     * 删除设备管理
     * 
     * @param id 设备管理主键
     * @return 结果
     */
    public int deleteBusDevById(Long id);

    /**
     * 批量删除设备管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBusDevByIds(Long[] ids);
}
