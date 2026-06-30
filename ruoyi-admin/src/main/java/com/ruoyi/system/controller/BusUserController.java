package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.BusUser;
import com.ruoyi.system.service.IBusUserService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 第三方用户体系Controller
 * 
 * @author ruoyi
 * @date 2026-03-25
 */
@RestController
@RequestMapping("/system/bususer")
public class BusUserController extends BaseController
{
    @Autowired
    private IBusUserService busUserService;

    /**
     * 查询第三方用户体系列表
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusUser busUser)
    {
        startPage();
        List<BusUser> list = busUserService.selectBusUserList(busUser);
        return getDataTable(list);
    }

    /**
     * 导出第三方用户体系列表
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:export')")
    @Log(title = "第三方用户体系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusUser busUser)
    {
        List<BusUser> list = busUserService.selectBusUserList(busUser);
        ExcelUtil<BusUser> util = new ExcelUtil<BusUser>(BusUser.class);
        util.exportExcel(response, list, "第三方用户体系数据");
    }

    /**
     * 获取第三方用户体系详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(busUserService.selectBusUserById(id));
    }

    /**
     * 新增第三方用户体系
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:add')")
    @Log(title = "第三方用户体系", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusUser busUser)
    {
        return toAjax(busUserService.insertBusUser(busUser));
    }

    /**
     * 修改第三方用户体系
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:edit')")
    @Log(title = "第三方用户体系", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusUser busUser)
    {
        return toAjax(busUserService.updateBusUser(busUser));
    }

    /**
     * 删除第三方用户体系
     */
    @PreAuthorize("@ss.hasPermi('system:bususer:remove')")
    @Log(title = "第三方用户体系", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(busUserService.deleteBusUserByIds(ids));
    }
}
