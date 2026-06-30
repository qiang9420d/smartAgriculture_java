<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="id" prop="id">
        <el-input
          v-model="queryParams.id"
          placeholder="请输入id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="devName">
        <el-input
          v-model="queryParams.devName"
          placeholder="请输入设备名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备ID" prop="devUuid">
        <el-input
          v-model="queryParams.devUuid"
          placeholder="请输入设备ID"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备类型" prop="devType">
        <el-select v-model="queryParams.devType" placeholder="请选择设备类型" clearable>
          <el-option
            v-for="dict in dict.type.dev_type"
            :key="dict.value"
            :label="dict.value"
            :value="dict.label"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="设备版本" prop="devVersion">
        <el-input
          v-model="queryParams.devVersion"
          placeholder="请输入设备版本"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="上次心跳时间">
        <el-date-picker
          v-model="daterangeHeartbeatTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="创建时间" prop="createTime">
        <el-date-picker clearable
          v-model="queryParams.createTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择创建时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="备注" prop="remarks">
        <el-input
          v-model="queryParams.remarks"
          placeholder="请输入备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="到期时间" prop="expirationTime">
        <el-date-picker clearable
          v-model="queryParams.expirationTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择到期时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="禁用" prop="devDisable">
        <el-select v-model="queryParams.devDisable" placeholder="请选择禁用" clearable>
          <el-option
            v-for="dict in dict.type.dev_disable_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="所属用户" prop="belongUserId">
        <el-input
          v-model="queryParams.belongUserId"
          placeholder="请输入所属用户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代理用户" prop="proxyUser">
        <el-input
          v-model="queryParams.proxyUser"
          placeholder="请输入代理用户"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:busdev:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:busdev:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:busdev:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:busdev:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="busdevList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="设备名称" align="center" prop="devName" />
      <el-table-column label="设备ID" align="center" prop="devUuid" />
      <el-table-column label="设备类型" align="center" prop="devType">
        <template slot-scope="scope">
          <!-- 强制转字符串 + 严格匹配 -->
          <span>
    {{
              scope.row.devType + '' === '1' ? '开关' :
                scope.row.devType + '' === '2' ? '放风机' :
                  scope.row.devType + '' === '3' ? '环境监测' :
                    scope.row.devType + '' === '4' ? '卷帘机' : '未知'
            }}
  </span>
        </template>
      </el-table-column>
      <el-table-column label="设备版本" align="center" prop="devVersion" />
<!--      <el-table-column label="所属用户" align="center" prop="belongUserid" />-->
      <el-table-column label="所属用户" align="center">
        <template #default="scope">
          {{ getBusNameById(scope.row.belongUserid) }}
        </template>
      </el-table-column>
      <el-table-column label="代理用户" align="center">
        <template #default="scope">
          {{ getBusNameById(scope.row.proxyUser) }}
        </template>
      </el-table-column>
      <el-table-column label="上次心跳时间" align="center" prop="heartbeatTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.heartbeatTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remarks" />
      <el-table-column label="到期时间" align="center" prop="expirationTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expirationTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="禁用" align="center" prop="devDisable">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dev_disable_type" :value="scope.row.devDisable"/>
        </template>
      </el-table-column>
<!--      <el-table-column label="代理用户" align="center" prop="proxyUser" />-->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:busdev:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:busdev:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改设备管理对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="设备名称" prop="devName">
          <el-input v-model="form.devName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="设备ID" prop="devUuid">
          <el-input v-model="form.devUuid" placeholder="请输入设备ID" />
        </el-form-item>
        <el-form-item label="设备类型" prop="devType">
          <el-select v-model="form.devType" placeholder="请选择设备类型">
            <el-option
              v-for="dict in dict.type.dev_type"
              :key="dict.value"
              :label="dict.value"
              :value="dict.label"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="设备版本" prop="devVersion">
          <el-input v-model="form.devVersion" placeholder="请输入设备版本" />
        </el-form-item>
        <el-form-item label="上次心跳时间" prop="heartbeatTime">
          <el-date-picker clearable
            v-model="form.heartbeatTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择上次心跳时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="备注" prop="remarks">
          <el-input v-model="form.remarks" placeholder="请输入备注" />
        </el-form-item>
        <el-form-item label="到期时间" prop="expirationTime">
          <el-date-picker clearable
            v-model="form.expirationTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择到期时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="禁用" prop="devDisable">
          <el-select v-model="form.devDisable" placeholder="请选择禁用">
            <el-option
              v-for="dict in dict.type.dev_disable_type"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="代理用户" prop="proxyUser">
          <el-input v-model="form.proxyUser" placeholder="请输入代理用户" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBusdev, getBusdev, delBusdev, addBusdev, updateBusdev } from "@/api/system/busdev"
import { listBususer } from "@/api/system/bususer"


export default {
  name: "Busdev",
  dicts: ['dev_type', 'sys_online_type', 'dev_disable_type'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 设备管理表格数据
      busdevList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 代理用户时间范围
      daterangeHeartbeatTime: [],
      // 第三方账号数据
      busUserList : [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: null,
        devName: null,
        devUuid: null,
        devType: null,
        devVersion: null,
        belongUserid: null,
        heartbeatTime: null,
        createTime: null,
        remarks: null,
        expirationTime: null,
        devDisable: null,
        proxyUser: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    }
  },
  created() {
    this.getList();
    this.getUserList();

  },
  methods: {
    /** 查询设备管理列表 */
    getList() {
      this.loading = true
      this.queryParams.params = {}
      if (null != this.daterangeHeartbeatTime && '' != this.daterangeHeartbeatTime) {
        this.queryParams.params["beginHeartbeatTime"] = this.daterangeHeartbeatTime[0]
        this.queryParams.params["endHeartbeatTime"] = this.daterangeHeartbeatTime[1]
      }
      listBusdev(this.queryParams).then(response => {
        this.busdevList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 查询第三方用户体系列表 */
    getUserList() {
      this.queryParams.params = {}
      listBususer(this.queryParams).then(response => {
        this.busUserList = response.rows
      })
    },
    // 根据 Id 查找用户名
    getBusNameById(userId) {
      const dept = this.busUserList.find(d => d.id === userId)
      console.log(dept);
      return dept ? dept.username : '-'
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        devName: null,
        devUuid: null,
        devType: null,
        devVersion: null,
        isOnline: null,
        belongUserid: null,
        heartbeatTime: null,
        createTime: null,
        remarks: null,
        expirationTime: null,
        devDisable: null,
        proxyUser: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeHeartbeatTime = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加设备管理"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getBusdev(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改设备管理"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateBusdev(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addBusdev(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除设备管理编号为"' + ids + '"的数据项？').then(function() {
        return delBusdev(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/busdev/export', {
        ...this.queryParams
      }, `busdev_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
