<template>
  <div class="manage-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>数量规则管理</span>
          <el-button type="primary" @click="handleAdd">新增规则</el-button>
        </div>
      </template>
      <el-table :data="tableData" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="minQuantity" label="最小数量 (吨)" />
        <el-table-column prop="productionCycleAdjust" label="生产周期调整 (天)" />
        <el-table-column prop="priority" label="优先级" />
        <el-table-column label="操作" width="180">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button size="small" type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="formData" label-width="120px" ref="formRef">
        <el-form-item label="最小数量 (吨)" required>
          <el-input-number v-model="formData.minQuantity" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="生产周期调整 (天)" required>
          <el-input-number v-model="formData.productionCycleAdjust" :min="-10" :max="10" />
        </el-form-item>
        <el-form-item label="优先级" required>
          <el-input-number v-model="formData.priority" :min="0" />
          <div class="form-tip">优先级数值越大，优先级越高</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getQuantityRules, saveQuantityRule, updateQuantityRule, deleteQuantityRule } from '@/api'

const tableData = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增规则')
const formData = ref({
  id: null,
  minQuantity: 0,
  productionCycleAdjust: 0,
  priority: 0
})

const loadData = async () => {
  try {
    const res = await getQuantityRules()
    tableData.value = res.data || []
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const handleAdd = () => {
  dialogTitle.value = '新增规则'
  formData.value = {
    id: null,
    minQuantity: 0,
    productionCycleAdjust: 0,
    priority: 0
  }
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑规则'
  formData.value = { ...row }
  dialogVisible.value = true
}

const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除该规则吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await deleteQuantityRule(id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleSubmit = async () => {
  try {
    if (formData.value.id) {
      await updateQuantityRule(formData.value.id, formData.value)
      ElMessage.success('更新成功')
    } else {
      await saveQuantityRule(formData.value)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.manage-container {
  max-width: 1200px;
  margin: 0 auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.form-tip {
  font-size: 12px;
  color: var(--text-secondary);
  margin-top: 5px;
}

.el-card {
  background-color: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: 12px;
}

.el-card :deep(.el-card__header) {
  background-color: var(--bg-secondary);
  border-bottom: 1px solid var(--border-color);
  padding: 16px 20px;
}

.el-card :deep(.el-card__body) {
  padding: 20px;
}

.el-table {
  border-radius: 8px;
  overflow: hidden;
}

.el-table :deep(th.el-table__cell) {
  background-color: var(--bg-secondary) !important;
  color: var(--text-primary);
  font-weight: 600;
}

.el-table :deep(td.el-table__cell) {
  color: var(--text-primary);
}

.el-table :deep(tr) {
  background-color: var(--bg-card);
}

.el-table :deep(td.el-table__cell) {
  border-bottom: 1px solid var(--border-color);
}

.el-table :deep(.el-table__row--striped td.el-table__cell) {
  background-color: rgba(255, 255, 255, 0.02);
}

.el-table :deep(.el-table__row:hover > td) {
  background-color: var(--bg-secondary) !important;
}

.el-dialog {
  background-color: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: 12px;
}

.el-dialog :deep(.el-dialog__header) {
  background-color: var(--bg-secondary);
  border-bottom: 1px solid var(--border-color);
  padding: 16px 20px;
  margin-right: 0;
  border-top-left-radius: 12px;
  border-top-right-radius: 12px;
}

.el-dialog :deep(.el-dialog__title) {
  color: var(--text-primary);
  font-weight: 600;
}

.el-dialog :deep(.el-dialog__body) {
  padding: 20px;
  color: var(--text-primary);
}

.el-dialog :deep(.el-form-item__label) {
  color: var(--text-primary);
}

.el-dialog :deep(.el-dialog__footer) {
  border-top: 1px solid var(--border-color);
  padding: 16px 20px;
}

.el-button--primary {
  background-color: var(--color-primary);
  border-color: var(--color-primary);
}

.el-button--primary:hover {
  background-color: #ff6b81;
  border-color: #ff6b81;
}
</style>
