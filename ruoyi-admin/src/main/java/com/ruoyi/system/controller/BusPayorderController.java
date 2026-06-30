package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.vo.BusPayorderVo;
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
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.service.IBusPayorderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 支付订单Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@RestController
@RequestMapping("/system/payorder")
public class BusPayorderController extends BaseController
{
    @Autowired
    private IBusPayorderService busPayorderService;

    /**
     * 查询支付订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusPayorder busPayorder)
    {
        startPage();
        List<BusPayorder> list = busPayorderService.selectBusPayorderList(busPayorder);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('system:payorder:listVo')")
    @GetMapping("/listVo")
    public TableDataInfo listVo(BusPayorder busPayorder)
    {
        startPage();
        List<BusPayorderVo> list = busPayorderService.selectPayorderListVo(busPayorder);
        return getDataTable(list);
    }
    @PreAuthorize("@ss.hasPermi('system:payorder:ListVoByProxyUser')")
    @GetMapping("/ListVoByProxyUser")
    public TableDataInfo ListVoByProxyUser(BusPayorder busPayorder)
    {
        startPage();
        List<BusPayorderVo> list = busPayorderService.selectPayorderListVoByProxyUser(busPayorder);
        return getDataTable(list);
    }

    /**
     * 导出支付订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:export')")
    @Log(title = "支付订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusPayorder busPayorder)
    {
        List<BusPayorder> list = busPayorderService.selectBusPayorderList(busPayorder);
        ExcelUtil<BusPayorder> util = new ExcelUtil<BusPayorder>(BusPayorder.class);
        util.exportExcel(response, list, "支付订单数据");
    }

    /**
     * 获取支付订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:query')")
    @GetMapping(value = "/{Id}")
    public AjaxResult getInfo(@PathVariable("Id") Long Id)
    {
        return success(busPayorderService.selectBusPayorderById(Id));
    }

    /**
     * 新增支付订单
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:add')")
    @Log(title = "支付订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusPayorder busPayorder)
    {
        return toAjax(busPayorderService.insertBusPayorder(busPayorder));
    }

    /**
     * 修改支付订单
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:edit')")
    @Log(title = "支付订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusPayorder busPayorder)
    {
        return toAjax(busPayorderService.updateBusPayorder(busPayorder));
    }

    /**
     * 删除支付订单
     */
    @PreAuthorize("@ss.hasPermi('system:payorder:remove')")
    @Log(title = "支付订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{Ids}")
    public AjaxResult remove(@PathVariable Long[] Ids)
    {
        return toAjax(busPayorderService.deleteBusPayorderByIds(Ids));
    }
}
