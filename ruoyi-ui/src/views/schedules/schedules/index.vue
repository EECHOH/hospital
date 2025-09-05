<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="医生姓名" prop="doctorName">
        <el-select v-model="queryParams.doctorName" placeholder="请选择医生" style="width: 220px">
          <el-option
            v-for="doctor in doctorList"
            :key="doctor.doctorName"
            :label="doctor.doctorName"
            :value="doctor.doctorName"
          ></el-option>
        </el-select>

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
          v-hasPermi="['schedules:schedules:add']"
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
          v-hasPermi="['schedules:schedules:edit']"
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
          v-hasPermi="['schedules:schedules:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['schedules:schedules:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="schedulesList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="医生姓名" align="center" prop="doctorName" />
      <el-table-column label="科室名称" align="center" prop="deptName" />
      <el-table-column label="排班日期" align="center" prop="date" width="150" />
      <el-table-column label="上午开始时间" align="center" prop="morningStart" width="170" >
        <template slot-scope="scope">
          <el-card style="width: 170px; height: 170px;">
              <el-tag>
                <div v-if="scope.row.morningStart === null && scope.row.morningEnd === null">
                  <span style="font-weight: bolder; display: flex; align-items: center; justify-content: center;">无排班信息</span>
                </div>
                <div v-else>
                <div>
                  <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">开始时间：</span>
                  <span v-if="scope.row.morningStart != null"> {{scope.row.morningStart.toString().slice(11,16) }}</span>
                </div>
                <div>
                  <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">结束时间：</span>
                  <span v-if="scope.row.morningEnd != null">{{scope.row.morningEnd.toString().slice(11,16) }}</span>
                </div>
                <div>
                  <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">号源数量：</span>
                  <span>{{scope.row.morningQuota }}</span>
                </div>
                </div>
              </el-tag>
          </el-card>
        </template>
      </el-table-column>
      <el-table-column label="下午开始时间" align="center" prop="afternoonStart" width="170">
        <template slot-scope="scope">
          <el-card style="width: 170px; height: 170px;">
            <el-tag>
              <div v-if="scope.row.afternoonStart === null && scope.row.afternoonEnd === null">
                <span style="font-weight: bolder; display: flex; align-items: center; justify-content: center;">无排班信息</span>
              </div>
              <div v-else>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">开始时间：</span>
                <span v-if="scope.row.afternoonStart != null"> {{scope.row.afternoonStart.toString().slice(11,16) }}</span>
              </div>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">结束时间：</span>
                <span v-if="scope.row.afternoonEnd != null">{{scope.row.afternoonEnd.toString().slice(11,16) }}</span>
              </div>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">号源数量：</span>
                <span>{{scope.row.afternoonQuota }}</span>
              </div>
              </div>
            </el-tag>
          </el-card>
        </template>
      </el-table-column>

      <el-table-column label="夜间开始时间" align="center" prop="nightStart" width="170">
        <template slot-scope="scope">
          <el-card style="width: 170px; height: 170px;">
            <el-tag>
              <div v-if="scope.row.nightStart === null && scope.row.nightEnd === null">
                <span style="font-weight: bolder; display: flex; align-items: center; justify-content: center;">无排班信息</span>
              </div>
              <div v-else>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">开始时间：</span>
                <span v-if="scope.row.nightStart!= null">{{scope.row.nightStart.toString().slice(11,16) }}</span>
              </div>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">结束时间：</span>
                <span v-if="scope.row.nightEnd!= null">{{scope.row.nightEnd.toString().slice(11,16) }}</span>
              </div>
              <div>
                <span style="font-weight:bolder;display: flex; align-items: center; justify-content: center;">号源数量：</span>
                <span>{{scope.row.nightQuota }}</span>
              </div>
              </div>
            </el-tag>
          </el-card>
        </template>
      </el-table-column>
      <el-table-column label="上午剩余号源" align="center" prop="morningRemaining" />
      <el-table-column label="下午剩余号源" align="center" prop="afternoonRemaining" />
      <el-table-column label="夜间剩余号源" align="center" prop="nightRemaining" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['schedules:schedules:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['schedules:schedules:remove']"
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

    <!-- 添加或修改医生排班对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" style="margin: 0 auto" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="医生姓名" prop="doctorName">
              <el-select v-model="form.doctorId" placeholder="请选择医生" style="width: 220px">
                <el-option
                  v-for="doctor in doctorList"
                  :key="doctor.doctorId"
                  :label="doctor.doctorName"
                  :value="doctor.doctorId">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="排班日期" prop="date">
              <el-input v-model="form.date" placeholder="请输入排班日期" style="width: 220px"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="上午开始时间" prop="morningStart">
              <el-date-picker clearable
                              v-model="form.morningStart"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择上午开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="上午结束时间" prop="morningEnd">
              <el-date-picker clearable
                              v-model="form.morningEnd"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择上午结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="下午开始时间" prop="afternoonStart">
              <el-date-picker clearable
                              v-model="form.afternoonStart"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择下午开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下午结束时间" prop="afternoonEnd">
              <el-date-picker clearable
                              v-model="form.afternoonEnd"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择下午结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="夜间开始时间" prop="nightStart">
              <el-date-picker clearable
                              v-model="form.nightStart"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择夜间开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="夜间结束时间" prop="nightEnd">
              <el-date-picker clearable
                              v-model="form.nightEnd"
                              type="datetime"
                              value-format="yyyy-MM-dd HH:mm:ss"
                              placeholder="请选择夜间结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="上午号源数量" prop="morningQuota">
              <el-input v-model="form.morningQuota" placeholder="请输入上午号源数量" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="下午号源数量" prop="afternoonQuota">
              <el-input v-model="form.afternoonQuota" placeholder="请输入下午号源数量" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="夜间号源数量" prop="nightQuota">
              <el-input v-model="form.nightQuota" placeholder="请输入夜间号源数量" />
            </el-form-item>
          </el-col>
        </el-row>
        <!--        <el-row>
                  <el-col :span="8">
                    <el-form-item label="上午剩余号源" prop="morningRemaining">
                      <el-input v-model="form.morningRemaining" placeholder="请输入上午剩余号源" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label="下午剩余号源" prop="afternoonRemaining">
                      <el-input v-model="form.afternoonRemaining" placeholder="请输入下午剩余号源" />
                    </el-form-item>
                  </el-col>
                  <el-col :span="8">
                    <el-form-item label="夜间剩余号源" prop="nightRemaining">
                      <el-input v-model="form.nightRemaining" placeholder="请输入夜间剩余号源" />
                    </el-form-item>
                  </el-col>
                </el-row>-->
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSchedules, getSchedules, delSchedules, addSchedules, updateSchedules } from "@/api/schedules/schedules"
import {getAllDoctors} from "@/api/doctors/doctors";

export default {
  name: "Schedules",
  data() {
    return {
      doctorList:[],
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
      // 医生排班表格数据
      schedulesList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        doctorId: null,
        doctorName: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        doctorId: [
          { required: true, message: "必须选择医生姓名", trigger: "change" }
        ],
        date: [
          { required: true, message: "排班日期不能为空", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList();
    this.getDoctorList()
  },
  methods: {

    // 获取医生列表
    getDoctorList() {
      getAllDoctors().then(response => {
        this.doctorList = response.data;
      });
    },
    /** 查询医生排班列表 */
    getList() {
      this.loading = true
      listSchedules(this.queryParams).then(response => {
        this.schedulesList = response.rows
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
        scheduleId: null,
        doctorId: null,
        date: null,
        morningStart: null,
        morningEnd: null,
        afternoonStart: null,
        afternoonEnd: null,
        nightStart: null,
        nightEnd: null,
        morningQuota: null,
        afternoonQuota: null,
        nightQuota: null,
        morningRemaining: null,
        afternoonRemaining: null,
        nightRemaining: null,
        createTime: null,
        updateTime: null,
        deleted: null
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
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.scheduleId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加医生排班"
      getAllDoctors().then(response => {
        console.log(response);
        this.doctorList = response.data
      })
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const scheduleId = row.scheduleId || this.ids
      getSchedules(scheduleId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改医生排班"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.scheduleId != null) {
            updateSchedules(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addSchedules(this.form).then(response => {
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
      const scheduleIds = row.scheduleId || this.ids
      this.$modal.confirm('是否确认删除医生排班编号为"' + scheduleIds + '"的数据项？').then(function() {
        return delSchedules(scheduleIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('schedules/schedules/export', {
        ...this.queryParams
      }, `schedules_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
