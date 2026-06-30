<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="提现金额" prop="amount">
        <el-input
          v-model="queryParams.amount"
          placeholder="请输入提现金额"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="打款状态" prop="state">
        <el-select v-model="queryParams.state" placeholder="请选择打款状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_pay_transfer_state"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="用户填写备注" prop="remark">
        <el-input
          v-model="queryParams.remark"
          placeholder="请输入用户填写备注"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拒绝打款原因" prop="remark2">
        <el-input
          v-model="queryParams.remark2"
          placeholder="请输入拒绝打款原因"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建时间">
        <el-date-picker
          v-model="daterangeCrateTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item label="提现订单号" prop="WithdrawalNum">
        <el-input
          v-model="queryParams.WithdrawalNum"
          placeholder="请输入提现订单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款人二维码" prop="payeeCode">
        <el-input
          v-model="queryParams.payeeCode"
          placeholder="请输入收款人二维码"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="收款人手机号" prop="payeePhone">
        <el-input
          v-model="queryParams.payeePhone"
          placeholder="请输入收款人手机号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建人" prop="createUserId">
        <el-input
          v-model="queryParams.createUserId"
          placeholder="请输入创建人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="打款状态更改时间" prop="completeTime">
        <el-date-picker clearable
          v-model="queryParams.completeTime"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择打款状态更改时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="primary"-->
<!--          plain-->
<!--          icon="el-icon-plus"-->
<!--          size="mini"-->
<!--          @click="handleAdd"-->
<!--          v-hasPermi="['system:withdrawal:add']"-->
<!--        >新增</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['system:withdrawal:edit']"-->
<!--        >修改</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['system:withdrawal:remove']"-->
<!--        >删除</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:withdrawal:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="withdrawalList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="" align="center" prop="Id" />
      <el-table-column label="提现金额" align="center" prop="amount" />
      <el-table-column label="打款状态" align="center" prop="state">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_pay_transfer_state" :value="scope.row.state"/>
        </template>
      </el-table-column>
      <el-table-column label="用户填写备注" align="center" prop="remark" />
      <el-table-column label="拒绝打款原因" align="center" prop="remark2" />
      <el-table-column label="创建时间" align="center" prop="crateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.crateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="提现订单号" align="center" prop="withdrawalNum" />
<!--      <el-table-column label="收款人二维码" align="center" prop="payeeCode" />-->
      <el-table-column label="收款人手机号" align="center" prop="payeePhone" />
      <el-table-column label="创建人" align="center" prop="createUserId" />
      <el-table-column label="打款状态更改时间" align="center" prop="completeTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.completeTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">

        <template  slot-scope="scope">
          <el-button  v-if="scope.row.state === 0"
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handlePay(scope.row)"
          >打款</el-button>
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['system:withdrawal:edit']"-->
<!--          >修改123</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['system:withdrawal:remove']"-->
<!--          >删除</el-button>-->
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

    <!-- 添加或修改提现申请对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="提现金额" prop="amount">
          <el-input v-model="form.amount" placeholder="请输入提现金额" />
        </el-form-item>
        <el-form-item label="打款状态" prop="state">
          <el-select v-model="form.state" placeholder="请选择打款状态">
            <el-option
              v-for="dict in dict.type.sys_pay_transfer_state"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="用户填写备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入用户填写备注" />
        </el-form-item>
        <el-form-item label="拒绝打款原因" prop="remark2">
          <el-input v-model="form.remark2" placeholder="请输入拒绝打款原因" />
        </el-form-item>
        <el-form-item label="创建时间" prop="crateTime">
          <el-date-picker clearable
            v-model="form.crateTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="提现订单号" prop="WithdrawalNum">
          <el-input v-model="form.withdrawalNum" placeholder="请输入提现订单号" />
        </el-form-item>
        <el-form-item label="收款人二维码" prop="payeeCode">
          <el-input v-model="form.payeeCode" placeholder="请输入收款人二维码" />
        </el-form-item>
        <el-form-item label="收款人手机号" prop="payeePhone">
          <el-input v-model="form.payeePhone" placeholder="请输入收款人手机号" />
        </el-form-item>
        <el-form-item label="创建人" prop="createUserId">
          <el-input v-model="form.createUserId" placeholder="请输入创建人" />
        </el-form-item>
        <el-form-item label="打款状态更改时间" prop="completeTime">
          <el-date-picker clearable
            v-model="form.completeTime"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="请选择打款状态更改时间">
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
    <!-- 打款确认弹窗 -->
    <el-dialog title="确认打款" :visible.sync="payOpen" width="500px" append-to-body>
      <div style="text-align:center; margin-bottom:20px">
<!--        <label>收款二维码</label>-->
        <el-image
          style="width:200px;height:200px;margin-top:10px"
          :src="processUrl(payForm.payeeCode)"
          fit="contain"
        >
          <div slot="error" class="image-slot">
            <i class="el-icon-picture-outline"></i>
          </div>
        </el-image>
      </div>

      <el-form ref="payFormRef" :model="payForm" label-width="100px">
        <!-- 👇 这里新加了 打款金额 -->
        <el-form-item label="打款金额">
          <el-input
            v-model="payForm.amount"
            placeholder="提现金额"
            disabled
          />
        </el-form-item>

        <el-form-item label="拒绝原因">
          <el-input
            v-model="payForm.remark2"
            type="textarea"
            rows="3"
            placeholder="仅拒绝时填写，打款留空"
          />
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button type="danger" @click="cancelPay">拒绝打款</el-button>
        <el-button type="primary" @click="submitPay">确定打款</el-button>
        <el-button @click="payOpen = false">取消</el-button>
      </div>
    </el-dialog>
  </div>

</template>

<script>
import { listWithdrawal, getWithdrawal, delWithdrawal, addWithdrawal, updateWithdrawal } from "@/api/system/withdrawal"

export default {
  name: "Withdrawal",
  dicts: ['sys_pay_transfer_state'],
  data() {
    return {
      // 打款弹窗
      payOpen: false,
      payForm: {
        id: null,
        payeeCode: null,
        amount: null,
        remark2: null
      },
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
      // 提现申请表格数据
      withdrawalList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 打款状态更改时间时间范围
      daterangeCrateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        amount: null,
        state: null,
        remark: null,
        remark2: null,
        crateTime: null,
        WithdrawalNum: null,
        payeeCode: null,
        payeePhone: null,
        createUserId: null,
        completeTime: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    }
  },
  created() {
    // // 假设直接写死字典
    // this.dict.type.sys_pay_transfer_state = [
    //   { value: 0, label: '未打款' },
    //   { value: 1, label: '打款中' },
    //   { value: 2, label: '已打款' }
    // ]
    this.getList()
  },
  methods: {
    // 打开打款弹窗
    handlePay(row) {
      this.payForm = {
        id: row.id        ,
        payeeCode: row.payeeCode,
        amount: row.amount,
        remark2: row.remark2 || ""
      };
      this.payOpen = true;
    },
    cancelPay(){
      this.$modal.confirm("确认要拒绝打款吗？").then(() => {

        // ========= 在这里调用你的后端打款接口 =========
        // 关键：自动设置状态为 1 = 已打款
        this.payForm.state = 2;
        // 直接调用你原来的修改接口
        updateWithdrawal(this.payForm).then(res => {
          // this.$modal.msgSuccess("成功");
          this.payOpen = false;
          this.getList();
        });

        // this.$modal.msgSuccess("打款成功");
        // this.payOpen = false;
        // this.getList();
      }).catch(() => {});

    },
// 提交打款
    submitPay() {
      // 这里可以调用你后端的打款接口
      this.$modal.confirm("确认要执行打款操作吗？").then(() => {

        // ========= 在这里调用你的后端打款接口 =========
        // 关键：自动设置状态为 1 = 已打款
        this.payForm.state = 1;
        // 直接调用你原来的修改接口
        updateWithdrawal(this.payForm).then(res => {
          this.$modal.msgSuccess("打款成功");
          this.payOpen = false;
          this.getList();
        });

        // this.$modal.msgSuccess("打款成功");
        // this.payOpen = false;
        // this.getList();
      }).catch(() => {});
    },
    processUrl(url) {
      if(!url) return '';
      return process.env.VUE_APP_BASE_API + url;
    },
    /** 查询提现申请列表 */
    getList() {
      this.loading = true
      this.queryParams.params = {}
      if (null != this.daterangeCrateTime && '' != this.daterangeCrateTime) {
        this.queryParams.params["beginCrateTime"] = this.daterangeCrateTime[0]
        this.queryParams.params["endCrateTime"] = this.daterangeCrateTime[1]
      }
      listWithdrawal(this.queryParams).then(response => {
        this.withdrawalList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        Id: null,
        amount: null,
        state: null,
        remark: null,
        remark2: null,
        crateTime: null,
        WithdrawalNum: null,
        payeeCode: null,
        payeePhone: null,
        createUserId: null,
        completeTime: null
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
      this.daterangeCrateTime = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.Id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加提现申请"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const Id = row.Id || this.ids
      getWithdrawal(Id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改提现申请"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.Id != null) {
            updateWithdrawal(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addWithdrawal(this.form).then(response => {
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
      const Ids = row.Id || this.ids
      this.$modal.confirm('是否确认删除提现申请编号为"' + Ids + '"的数据项？').then(function() {
        return delWithdrawal(Ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/withdrawal/export', {
        ...this.queryParams
      }, `withdrawal_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
