<script setup>

</script>

<template>
  <div class="public-page" style="margin: 20px">

    <div class="parent">
      <div class="left-div">{{this.CompanyName}}</div>
      <div class="right-div">
        <el-button type="text" class="button"  @click="outlogin">返回登录</el-button>
      </div>
    </div>
<!--    <el-divider style="margin: 0px"></el-divider>-->
<!--  <div style="margin: 10px 10px 10px 10px">{{this.CompanyName}}</div>-->
    <el-row v-show="!this.devDetailed"  >
      <el-col :span="24" v-for="(o, index) in this.devlist"  >
        <el-card :body-style="{ padding: '0px' }">
          <div style="padding: 14px;">
            <div>
              <span>设备名称：</span><span>{{ o.devName }}</span>

            </div>
            <div>
              <span>设备类型：</span><span>{{o.devType}}</span>
            </div>
            <div>
              <span>是否在线：</span><span>{{ o.isOnline === "0" ? '在线' : '离线' }}</span>
            </div>
            <div>
              <span>是否禁用：</span><span>{{o.devDisable=== 0 ? '正常' : '禁用'}}</span>
            </div>
            <div>
              <span>上次心跳时间：</span><span> {{ o.heartbeatTime }}</span>
            </div>
            <div class="bottom clearfix">
              <el-button type="text" class="button"  @click="commandHandleUpdate(o)">指令和详细</el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <div v-show="this.devDetailed">
  <el-tabs v-model="mqttTabName"  @tab-click="MqttTabHandleClick" >
    <el-tab-pane label="首页" :disabled="activeTab"  name="homepage">
      <el-form ref="form" :model="form" label-width="80px">
        <el-form-item label="模式">
          <!--              <el-input v-model="homeInfo.IsManual"></el-input>-->
          <div>{{ homeInfo.IsManual }}</div>
        </el-form-item>
        <el-form-item label="温度">
          <!--              <el-input v-model="homeInfo.IsManual"></el-input>-->
          <div>{{ homeInfo.Temperature }}</div>
        </el-form-item>
        <el-form-item label="真空度">
          <!--              <el-input v-model="homeInfo.IsManual"></el-input>-->
          <div>{{ homeInfo.VacuumGauge }}</div>
        </el-form-item>
      </el-form>
    </el-tab-pane>
    <el-tab-pane label="报警信息" :disabled="activeTab" name="alarm">报警</el-tab-pane>
    <el-tab-pane label="靶材1/直流电源1" :disabled="activeTab"  name="dianyuan1">靶材1/直流电源1</el-tab-pane>
  </el-tabs>
      <div class="bottom clearfix">
        <el-button type="text" class="button"  @click="devDetailed=false">返回</el-button>
      </div>
    </div>
  </div>
</template>

<script>
import {getInfo, login} from "@/api/AppLogin"
import { getToken_2, setToken_2, removeToken_2 } from '@/utils/auth'
import {app_get_devlist, app_get_home_info} from "@/api/system/mqtt"

export default {
  name: 'Login',
  data() {
    return {
      CompanyName: "",
      // tab是否可以点击
      activeTab: true,
      //指令tab页选中项
      mqttTabName: 'homepage',
      devlist: [],//设备列表
      devDetailed:false,//设备详细tab是否显示
      thisdev: [],//当前选中的设备
      form: {
        username: '',
        password: ''
      },
      homeInfo: {
        VacuumGauge: null, //真空
        Temperature: null, //温度
        IsManual: null, //模式
      },
      //mqtt查询参数
      mqttQueryParams: {
        devVersion: null, //版本
        devUuid: null,//uuid
        remarks: null,//指令类型
        devType: null,//设备类型
      },
    }
  },
  mounted() {
    this.getuserinfo();
    this.getDevList();
  },
  methods: {
    getuserinfo() {
      var token = getToken_2()
      if (token != null && token != "") {
        getInfo().then(response => {
          if (response.code == "200") {
            this.CompanyName = response.data.companyName;

          }
          // console.log(response);
        })
      }

    },
    /** mqtt查询 */
    GetHomeInfo(row, comtype) {
        // console.log( comtype)
      this.activeTab = true;
      this.resetMQdata();
      this.mqttQueryParams.devUuid = row.devUuid
      this.mqttQueryParams.devType = row.devType
      this.mqttQueryParams.remarks = comtype;//首页信息
      // console.log( this.mqttQueryParams)
      app_get_home_info(this.mqttQueryParams).then(response => {
        if (response.code == 200) {
          var datajson = JSON.parse(response.msg);
          if (comtype == 1) {
            if (datajson.IsManual == false) {
              this.homeInfo.IsManual = "手动";
            } else {
              this.homeInfo.IsManual = "自动";
            }
            this.homeInfo.VacuumGauge = datajson.VacuumGauge;
            this.homeInfo.Temperature = datajson.Temperature;
          }
        }
        this.activeTab = false;
        // console.log( response);
      })
    },
    getDevList(){
      app_get_devlist().then(res=>{
        // console.log(res);
        this.devlist=res.data;
      })
    },
    /** 指令按钮操作 */
    commandHandleUpdate(row) {
      // console.log(row)
        this.thisdev=row;
      // //const id = row.id || this.ids
       this.devDetailed=true
       this.GetHomeInfo(row,1);

    },
    //退出登录
    outlogin(){
      removeToken_2();//删除token
      this.$router.push({ name: 'applogin' });
    },
    //mqtt菜单切换
    MqttTabHandleClick(tab, event) {
      //console.log(tab, event);
      // console.log(tab.paneName);
      if (tab.paneName == "homepage") {
        this.GetHomeInfo(this.thisdev, 1);
      } else if (tab.paneName == "alarm") {
        this.GetHomeInfo(this.thisdev, 2);
      }
    },
    // 表单重置
    resetMQdata() {
      this.homeInfo = {
        VacuumGauge: null, //真空
        Temperature: null, //温度
        IsManual: null, //模式
      }
    }
  }
}
</script>
<style scoped lang="scss">
.parent {
  display: flex;
  width: 100%;
  height: 50px;
  //border: 1px solid #eee;
  align-items: center;
  //padding: 0 20px;
}

.left-div {
  font-size: 16px;
}

.right-div {
  margin-left: auto; /* 关键：自动靠左填充空间，实现靠右 */
  //background: #67c23a;
  color: #fff;
  //padding: 6px 12px;
  cursor: pointer;
}
</style>
