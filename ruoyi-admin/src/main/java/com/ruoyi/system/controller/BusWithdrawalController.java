package com.ruoyi.system.controller;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.service.IBusPayorderService;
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
import com.ruoyi.system.domain.BusWithdrawal;
import com.ruoyi.system.service.IBusWithdrawalService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 提现申请Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@RestController
@RequestMapping("/system/withdrawal")
public class BusWithdrawalController extends BaseController
{
    @Autowired
    private IBusWithdrawalService busWithdrawalService;
    @Autowired
    private IBusPayorderService busPayorderService;
    /**
     * 查询提现申请列表
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:list')")
    @GetMapping("/list")
    public TableDataInfo list(BusWithdrawal busWithdrawal)
    {
        startPage();
        List<BusWithdrawal> list = busWithdrawalService.selectBusWithdrawalList(busWithdrawal);
        return getDataTable(list);
    }

    /**
     * 导出提现申请列表
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:export')")
    @Log(title = "提现申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BusWithdrawal busWithdrawal)
    {
        List<BusWithdrawal> list = busWithdrawalService.selectBusWithdrawalList(busWithdrawal);
        ExcelUtil<BusWithdrawal> util = new ExcelUtil<BusWithdrawal>(BusWithdrawal.class);
        util.exportExcel(response, list, "提现申请数据");
    }

    /**
     * 获取提现申请详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:query')")
    @GetMapping(value = "/{Id}")
    public AjaxResult getInfo(@PathVariable("Id") Long Id)
    {
        return success(busWithdrawalService.selectBusWithdrawalById(Id));
    }

    /**
     * 新增提现申请
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:add')")
    @Log(title = "提现申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BusWithdrawal busWithdrawal)
    {
        return toAjax(busWithdrawalService.insertBusWithdrawal(busWithdrawal));
    }

    /**
     * 修改提现申请
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:edit')")
    @Log(title = "提现申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BusWithdrawal busWithdrawal)
    {
        try {
            busWithdrawal.setCompleteTime(new Date());
            int ist=busWithdrawalService.updateBusWithdrawal(busWithdrawal);

            BusWithdrawal busWithdrawal_all= busWithdrawalService.selectBusWithdrawalById(busWithdrawal.getId()); //通过打款申请ID，查询打款申请详细
            if(busWithdrawal_all!=null){
              String OrderNumStr= busWithdrawal_all.getWithdrawalNum(); //获取对应的支付订单号
              if(OrderNumStr!=null&&OrderNumStr!=""){
                  for(int i=0;i<OrderNumStr.split(",").length;i++){ //逗号截取支付订单号
                      BusPayorder  busPayorder_temp=new BusPayorder();
                      busPayorder_temp.setOrderNum(OrderNumStr.split(",")[i]);//填入订单号
                      List<BusPayorder> BusPayorderList=  busPayorderService.selectBusPayorderList(busPayorder_temp);//通过支付订单号，查询支付订单详细
                      if(BusPayorderList!=null&& !BusPayorderList.isEmpty()){
                          //BusPayorderList.get(0).setWithdrawalStatus(1L);
                          BusPayorder busPayorder_temp2= new BusPayorder();
                          busPayorder_temp2.setId(BusPayorderList.get(0).getId());
                          if(busWithdrawal.getState()==1) { //打款
                              busPayorder_temp2.setWithdrawalStatus(2L);
                          }
                          else if(busWithdrawal.getState()==2) {//拒绝打款
                              busPayorder_temp2.setWithdrawalStatus(0L); //状态改为待打款（不改拒绝打款）
                          }
//

                         ist= busPayorderService.updateBusPayorder(busPayorder_temp2);
                      }
                  }
              }
            }
            return toAjax(ist);
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 删除提现申请
     */
    @PreAuthorize("@ss.hasPermi('system:withdrawal:remove')")
    @Log(title = "提现申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{Ids}")
    public AjaxResult remove(@PathVariable Long[] Ids)
    {
        return toAjax(busWithdrawalService.deleteBusWithdrawalByIds(Ids));
    }
}
