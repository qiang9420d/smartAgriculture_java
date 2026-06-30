package com.ruoyi.system.controller;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.appToken.AppTokenService;
import com.ruoyi.appToken.AppUserContextHolder;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.*;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.framework.config.WxPhoneUtil;
import com.ruoyi.system.domain.BusDev;
import com.ruoyi.system.domain.BusPayorder;
import com.ruoyi.system.domain.BusUser;
import com.ruoyi.system.domain.BusWithdrawal;
import com.ruoyi.system.domain.vo.BusPayorderVo;
import com.ruoyi.system.domain.vo.WithdrawalAmountVo;
import com.ruoyi.system.service.IBusDevService;
import com.ruoyi.system.service.IBusPayorderService;
import com.ruoyi.system.service.IBusUserService;
import com.ruoyi.system.service.IBusWithdrawalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/system/APPBususer")
public class APPBusUserController extends BaseController {
    // 关键：注入服务端配置
    @Autowired
    private ServerConfig serverConfig;
    @Autowired
    private IBusUserService busUserService;
    @Autowired
    private AppTokenService appTokenService;
    @Autowired
    private IBusDevService busDevService;
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IBusPayorderService busPayorderService;
    @Autowired
    private IBusWithdrawalService busWithdrawalService;


    @Anonymous
    @PostMapping("/login")
    public AjaxResult login(@RequestBody JSONObject jsondata) {
        try{
            WxPhoneUtil wxPhoneUtil=new WxPhoneUtil();
            String LoginCode = jsondata.getString("LoginCode");
            String PhoneCode = jsondata.getString("PhoneCode");
            String OpenidStr =  wxPhoneUtil.getOpenid(LoginCode);
            JSONObject jsonObject = JSON.parseObject(OpenidStr);
            String Openid = jsonObject.getString("openid");
            //通过openid查询账号
            BusUser body=new BusUser();
            body.setOpenid(Openid);
            List<BusUser> userList = busUserService.selectBusUserList(body);
            if(!userList.isEmpty()){ //已经存在该账号
                if(!userList.get(0).getStatus().toString().equals("0")){ //不是正常状态
                    return AjaxResult.error("用户非正常状态，不允许登录！");
                }
            }else{//新账号，未注册
                String phone = wxPhoneUtil.getPhoneNumber(PhoneCode);//解密手机号
                body.setUsername(phone); //手机号
                body.setStatus(0L); //状态是否正常 0=正常
                body.setCreateTime(new Date()); //当前时间
                body.setIsAgent(0L); //是否代理 0-=否
                body.setProxyLevel(0);//代理等级
                body.setOpenid(Openid);
                busUserService.insertBusUser(body);
                BusUser body_2=new BusUser();
                body_2.setUsername(phone);
                body_2.setOpenid(Openid);
                userList = busUserService.selectBusUserList(body_2);
            }
            appTokenService.RemoveTokenByUserId(userList.get(0).getId().toString());//删除旧token
            String token = appTokenService.generateToken(userList.get(0));
            JSONObject datajson = new JSONObject();
            datajson.put("token", token);
            datajson.put("user", userList.get(0));
            return AjaxResult.success(datajson);
        }
        catch (Exception e)
        {
            return AjaxResult.error("获取手机号失败！");
        }

//        if (phone == null) {
//            return AjaxResult.error("登录失败");
//        }
//
//        // 根据手机号查询/注册用户
//        // ...... 你自己的逻辑 ......
//
//        // 生成 JWT token（若依自带）
//        String token = JwtUtil.createToken(phone);
//
//        // 返回给前端
//        AjaxResult ajax = AjaxResult.success();
//        ajax.put("token", token);
//        return ajax;
    }
    @Anonymous
    @PostMapping("/login2")
    public AjaxResult login2(@RequestBody JSONObject json) {
        try{
            WxPhoneUtil wxPhoneUtil=new WxPhoneUtil();
            String code = json.getString("username");
            // 解密手机号
            String phone = wxPhoneUtil.getPhoneNumber(code);
            BusUser body=new BusUser();
            List<BusUser> userList=new ArrayList<>();
            body.setUsername(phone);
            userList = busUserService.selectBusUserList(body);
            if(!userList.isEmpty()){ //已经存在该账号
               if(!userList.get(0).getStatus().toString().equals("0")){ //不是正常状态
                   return AjaxResult.error("用户非正常状态，不允许登录！");
               }
            }else{ //新账号，未注册
                body.setUsername(phone); //手机号
                body.setStatus(0L); //状态是否正常 0=正常
                body.setCreateTime(new Date()); //当前时间
                body.setIsAgent(0L); //是否代理 0-=否
                busUserService.insertBusUser(body);
                BusUser body_2=new BusUser();
                body_2.setUsername(phone);
                userList = busUserService.selectBusUserList(body_2);
            }
            appTokenService.RemoveTokenByUserId(userList.get(0).getId().toString());//删除旧token

            String token = appTokenService.generateToken(userList.get(0));
            JSONObject datajson = new JSONObject();
            datajson.put("token", token);
            datajson.put("user", userList.get(0));
            return AjaxResult.success(datajson);
        }
        catch (Exception e)
        {
            return AjaxResult.error("获取手机号失败！");
        }

//        if (phone == null) {
//            return AjaxResult.error("登录失败");
//        }
//
//        // 根据手机号查询/注册用户
//        // ...... 你自己的逻辑 ......
//
//        // 生成 JWT token（若依自带）
//        String token = JwtUtil.createToken(phone);
//
//        // 返回给前端
//        AjaxResult ajax = AjaxResult.success();
//        ajax.put("token", token);
//        return ajax;
    }
    @Anonymous
    @PostMapping("/login1")
    public AjaxResult login1(@RequestBody BusUser body) {
        if(body.getUsername()==null||body.getUsername()==""){
            return AjaxResult.error("用户名或密码错误");
        }
        if(body.getPassword()==null||body.getPassword()==""){
            return AjaxResult.error("用户名或密码错误");
        }
        List<BusUser> userList = busUserService.selectBusUserList(body);
        if (userList == null || userList.size()<=0) {
            return AjaxResult.error("用户名或密码错误");
        }
        if(userList.get(0).getStatus()==1){
            return AjaxResult.error("账户被禁用");
        }
        appTokenService.RemoveTokenByUserId(userList.get(0).getId().toString());//删除旧token

        String token = appTokenService.generateToken(userList.get(0));
        JSONObject json = new JSONObject();
        json.put("token", token);
        json.put("user", userList.get(0));
        return AjaxResult.success(json);
    }
    /**
     * 微信小程序获取 openid
     */
    @PostMapping("/getOpenid")
    public AjaxResult getOpenid(@RequestBody HashMap<String, String> map) {
        WxPhoneUtil wxPhoneUtil=new WxPhoneUtil();
        String code = map.get("code");

        String result = wxPhoneUtil.getOpenid(code);

        // 返回给前端
        return AjaxResult.success("获取成功", result);
    }
    /**
     * 查询第三方用户体系列表
     */
    @GetMapping("/appuserinfo")
    public AjaxResult appuserinfo()
    {
        BusUser user = AppUserContextHolder.getUser(); // 获取当前用户信息
        // List<BusUser> list = busUserService.selectBusUserList(busUser);
        return  AjaxResult.success(user);
    }
    /**
     * 查询设备列表
     */
    @PostMapping("/getDevList")
    public AjaxResult getDevList(@RequestBody BusDev busDevRe)
    {
        BusUser user = AppUserContextHolder.getUser(); // 获取当前用户信息
        BusDev busDev=new BusDev();
        busDev.setBelongUserid(user.getId());
        if(!Objects.equals(busDevRe.getDevType(), "0")){ //0=全部
            busDev.setDevType(busDevRe.getDevType());
        }
        List<BusDev> list = busDevService.selectBusDevList(busDev);
        return AjaxResult.success(list);
    }
    @PostMapping("/getDevListByproxyUser")
    public AjaxResult getDevListByproxyUser(@RequestBody BusDev busDevRe)
    {
        List<BusDev> list = busDevService.selectBusDevList(busDevRe);
        return AjaxResult.success(list);
    }
    @PostMapping("/getWithdrawalAmountVoByProxyUser")
    public AjaxResult getWithdrawalAmountVoByProxyUser(@RequestBody BusPayorder busPayorder)
    {
        List<WithdrawalAmountVo> list = busPayorderService.getWithdrawalAmountVoByProxyUser(busPayorder);
        return AjaxResult.success(list);
    }

    @PostMapping("/ListVoByProxyUser")
    public AjaxResult ListVoByProxyUser(@RequestBody BusPayorder busPayorder)
    {
        startPage();
        List<BusPayorderVo> list = busPayorderService.selectPayorderListVoByProxyUser(busPayorder);
        return  AjaxResult.success(list);
    }
    @PostMapping("/add")
    public AjaxResult add(@RequestBody BusDev busDev)
    {
        BusDev busDev_temp_1=new BusDev();
        busDev_temp_1.setDevUuid(busDev.getDevUuid().replaceAll("\\s+", ""));
        busDev_temp_1.setBelongUserid(busDev.getBelongUserid());
        List<BusDev> busDev_temp= busDevService.selectBusDevByUseridAndUuid(busDev_temp_1);
        if(busDev_temp.stream().count()>0){ //数据库已经存在
            return AjaxResult.error("您的账号已经添加过该设备");
        }else{
             busDev.setDevUuid(busDev_temp_1.getDevUuid());
             busDev.setDevDisable(0L);
            // 当天0点
            LocalDateTime todayZero = LocalDate.now().atStartOfDay();
            // 当天0点 +1年
            LocalDateTime oneYearAfter = todayZero.plusYears(1);
            Date  ExpirationTime =  Date.from(oneYearAfter.atZone(ZoneId.systemDefault()).toInstant());
            busDev.setExpirationTime(ExpirationTime);
            return toAjax(busDevService.insertBusDev(busDev));
        }

    }
    /**
     * 修改设备管理
     */
    @PostMapping("/EditDev")

    public AjaxResult EditDev(@RequestBody BusDev busDev)
    {
        return toAjax(busDevService.updateBusDev(busDev));
    }
    /**
     * 修改设备管理
     */
    @PostMapping("/BindingAgent")

    public AjaxResult BindingAgent(@RequestBody BusDev busDev)
    {
        if(busDev.getProxyUser()!=null&&busDev.getDevUuid()!=null){
            BusDev  busDev_temp_1=new BusDev();
            busDev_temp_1=busDevService.selectBusDevByUuid(busDev.getDevUuid());
            if(busDev_temp_1!=null){
                if(busDev_temp_1.getProxyUser()!=busDev.getProxyUser()){
                    if(busDev_temp_1.getBelongUserid()!=busDev.getProxyUser()){
                        return toAjax(busDevService.updateBusDevByUuid(busDev));
                    }else{
                        return AjaxResult.error("这个设备属于您自己，不能绑定成代理设备！");
                    }
                }else{
                    return AjaxResult.error("已经是您的代理设备，不能再次绑定！");
                }
            }else{
                return AjaxResult.error("未查询到此设备，或此设备还未绑定使用用户！");
            }
        }else{
            return AjaxResult.error("代理用户或设备ID不能为空");
        }

    }

    /**
     * 删除设备管理
     */
    @PostMapping("/RemoveDev")
    public AjaxResult RemoveDev(@RequestBody BusDev busDev)
    {
        Long[] ids=  new Long[1];
        ids[0] = busDev.getId();
        return toAjax(busDevService.deleteBusDevByIds(ids));
    }
    /**
     * 查询第三方用户体系列表
     */
    @GetMapping("/GetAppUserInfo")
    public AjaxResult GetAppUserInfo(HttpServletRequest request)
    {
        String token = request.getHeader("Authorization");
        if (StringUtils.isBlank(token)) {
            int code = HttpStatus.UNAUTHORIZED;
            String msg = StringUtils.format("app请求访问：{}，认证失败，无法访问系统资源", request.getRequestURI());
            return AjaxResult.error(msg);
        }
        BusUser user = appTokenService.getUserByToken(token);
        if(user==null){
            return AjaxResult.error("图片上传失败，未获取登录信息！");
        }
        BusUser busUser= busUserService.selectBusUserById(user.getId());
        return AjaxResult.success(busUser);
    }
    /**
     * 新增提现申请
     */
      @PostMapping("/BusWithdrawalAdd")
    public AjaxResult BusWithdrawalAdd(@RequestBody Map<String,Long[]> params)
    {
        try{
            Long[] PayOrderId = params.get("PayOrderId");

            BusUser user = AppUserContextHolder.getUser(); // 获取当前用户信息
        if(user==null){
            return   AjaxResult.error("未获取到登录用户，失败！");
        }
        BusUser busUser = busUserService.selectBusUserById(user.getId());
        if(busUser==null){
            return   AjaxResult.error("未获取到用户信息，失败！");
        }
        List<BusPayorder> BusPayorderList=new ArrayList<BusPayorder>();
        for (int i = 0; i < PayOrderId.length; i++) {
            BusPayorder busPayorder=  busPayorderService.selectBusPayorderById(PayOrderId[i]);
            if(busPayorder != null
                    && Objects.equals(busPayorder.getState(), "1")
                    && Objects.equals(busPayorder.getWithdrawalStatus() != null ? busPayorder.getWithdrawalStatus().toString() : null, "0")
            ){
                BusPayorderList.add(busPayorder);
            }else{
                return AjaxResult.error("选取的数据不合法，请重试！");
            }
        }
        String OrderNumStr="";
        long amount=0;
         for(BusPayorder busPayorder:BusPayorderList){
            OrderNumStr+=busPayorder.getOrderNum()+",";
            amount+=busPayorder.getCommissionAmount();
            busPayorder.setWithdrawalStatus(1L); //修改成 提现中
            int ist= busPayorderService.updateBusPayorder(busPayorder);
             if(ist<=0){
                 return AjaxResult.error("支付订单状态修改失败！");
             }
        }
        OrderNumStr=OrderNumStr.substring(0,OrderNumStr.length()-1); //去掉最后一个逗号
        BusWithdrawal busWithdrawal=new BusWithdrawal();
        busWithdrawal.setAmount(amount);
        busWithdrawal.setState(0L);//未打款
        busWithdrawal.setCrateTime(new Date());
        busWithdrawal.setWithdrawalNum(OrderNumStr);
        busWithdrawal.setPayeePhone(busUser.getUsername());
        busWithdrawal.setPayeeCode(busUser.getPaymentImage());
        busWithdrawal.setCreateUserId(user.getId());
        int ist= busWithdrawalService.insertBusWithdrawal(busWithdrawal);


        return AjaxResult.success(ist);
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
        //return toAjax(busWithdrawalService.insertBusWithdrawal(busWithdrawal));
    }
    /**
     * 新增提现申请
     */
    @PostMapping("/GetBusWithdrawalByUserID")
    public AjaxResult GetBusWithdrawalByUserID(@RequestBody BusWithdrawal busWithdrawal)
    {
        BusUser user = AppUserContextHolder.getUser(); // 获取当前用户信息
        busWithdrawal.setCreateUserId(user.getId());
        return AjaxResult.success(busWithdrawalService.selectBusWithdrawalList(busWithdrawal));
    }
    /**
     * 通用上传请求（单个文件，小程序直接调用）
     */
    @PostMapping("/upload")
    public AjaxResult uploadFile(MultipartFile file, HttpServletRequest request) throws Exception
    {
        try
        {
            String token = request.getHeader("Authorization");
            if (StringUtils.isBlank(token)) {
                 int code = HttpStatus.UNAUTHORIZED;
                String msg = StringUtils.format("app请求访问：{}，认证失败，无法访问系统资源", request.getRequestURI());
                 return AjaxResult.error(msg);
            }
            BusUser user = appTokenService.getUserByToken(token);
            if(user==null){
                return AjaxResult.error("图片上传失败，未获取登录信息！");
            }
            // 上传根路径
            String filePath = RuoYiConfig.getUploadPath();
            // 保存文件，自动重命名防重
            String fileName = FileUploadUtils.upload(filePath, file);
            // 拼接完整访问域名
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);          // 图片访问地址（小程序展示用）
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());

            BusUser busUser= new BusUser();
            busUser.setId(user.getId());
            busUser.setPaymentImage(fileName);
            int ist=  busUserService.updateBusUser(busUser);
            if(ist>0){
                 return AjaxResult.success(ajax);
            }
            return AjaxResult.error("上传失败！");
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }
}
