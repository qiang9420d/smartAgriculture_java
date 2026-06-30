package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.BusDevMapper;
import com.ruoyi.system.domain.BusDev;
import com.ruoyi.system.service.IBusDevService;

/**
 * 设备管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-04-20
 */
@Service
public class BusDevServiceImpl implements IBusDevService 
{
    @Autowired
    private BusDevMapper busDevMapper;

    /**
     * 查询设备管理
     * 
     * @param id 设备管理主键
     * @return 设备管理
     */
    @Override
    public BusDev selectBusDevById(Long id)
    {
        return busDevMapper.selectBusDevById(id);
    }

    /**
     * 查询设备管理列表
     * 
     * @param busDev 设备管理
     * @return 设备管理
     */
    @Override
    public List<BusDev> selectBusDevList(BusDev busDev)
    {
        return busDevMapper.selectBusDevList(busDev);
    }

    @Override
    public List<BusDev> selectBusDevByUseridAndUuid(BusDev busDev)
    {
        return busDevMapper.selectBusDevByUseridAndUuid(busDev);
    }
    public BusDev selectBusDevByUuid(String uuid)
    {
        return busDevMapper.selectBusDevByUuid(uuid);
    }
    public int updateBusDevByUuid(BusDev busDev)
    {
        return busDevMapper.updateBusDevByUuid(busDev);
    }

    /**
     * 新增设备管理
     * 
     * @param busDev 设备管理
     * @return 结果
     */
    @Override
    public int insertBusDev(BusDev busDev)
    {
        busDev.setCreateTime(DateUtils.getNowDate());
        return busDevMapper.insertBusDev(busDev);
    }

    /**
     * 修改设备管理
     * 
     * @param busDev 设备管理
     * @return 结果
     */
    @Override
    public int updateBusDev(BusDev busDev)
    {
        return busDevMapper.updateBusDev(busDev);
    }

    /**
     * 批量删除设备管理
     * 
     * @param ids 需要删除的设备管理主键
     * @return 结果
     */
    @Override
    public int deleteBusDevByIds(Long[] ids)
    {
        return busDevMapper.deleteBusDevByIds(ids);
    }

    /**
     * 删除设备管理信息
     * 
     * @param id 设备管理主键
     * @return 结果
     */
    @Override
    public int deleteBusDevById(Long id)
    {
        return busDevMapper.deleteBusDevById(id);
    }
}
