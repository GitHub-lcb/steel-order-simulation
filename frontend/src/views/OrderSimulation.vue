<template>
  <div class="simulation-container">
    <el-card class="form-card">
      <template #header>
        <div class="card-header">
          <span>订单模拟</span>
        </div>
      </template>
      <el-form :model="form" label-width="120px" ref="formRef">
        <el-form-item label="钢材品类" required>
          <el-select v-model="form.categoryId" placeholder="请选择品类" style="width: 100%">
            <el-option
              v-for="item in categories"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="订单数量（吨）" required>
          <el-input-number
            v-model="form.quantity"
            :min="0"
            :precision="2"
            :step="1"
            placeholder="请输入订单数量"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="客户区域" required>
          <el-select v-model="form.regionId" placeholder="请选择区域" style="width: 100%">
            <el-option
              v-for="item in regions"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="运输方式" required>
          <el-select v-model="form.transportMethodId" placeholder="请选择运输方式" style="width: 100%">
            <el-option
              v-for="item in transportMethods"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSimulate" :loading="loading" class="submit-btn">
            开始模拟
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card v-if="result" class="result-card">
      <template #header>
        <div class="card-header">
          <span>计算结果</span>
        </div>
      </template>
      <div class="result-section">
        <el-descriptions title="交付时间" :column="2" border>
          <el-descriptions-item label="生产周期">{{ result.productionCycle }} 天</el-descriptions-item>
          <el-descriptions-item label="运输时间">{{ result.transportDays }} 天</el-descriptions-item>
          <el-descriptions-item label="总交付时间" :span="2">
            <el-tag type="success" size="large" class="highlight-value">{{ result.totalDeliveryDays }} 天</el-tag>
          </el-descriptions-item>
        </el-descriptions>
      </div>

      <div class="result-section">
        <el-descriptions title="运输费用" :column="2" border>
          <el-descriptions-item label="单吨运输费用">{{ result.transportFeePerTon }} 元/吨</el-descriptions-item>
          <el-descriptions-item label="总运输费用">
            <el-tag type="success" size="large" class="highlight-value">{{ result.totalTransportFee }} 元</el-tag>
          </el-descriptions-item>
        </el-descriptions>
      </div>
    </el-card>

    <el-card v-if="result && result.ruleExplanation" class="explanation-card">
      <template #header>
        <div class="card-header">
          <span>规则命中说明</span>
        </div>
      </template>
      <el-row :gutter="20">
        <el-col :span="12">
          <h4>生产周期计算：</h4>
          <ul>
            <li v-for="(item, index) in result.ruleExplanation.productionCycle" :key="index">
              <span class="rule-number">{{ index + 1 }}</span>{{ item }}
            </li>
          </ul>
        </el-col>
        <el-col :span="12">
          <h4>运输费用计算：</h4>
          <ul>
            <li v-for="(item, index) in result.ruleExplanation.transport" :key="index">
              <span class="rule-number">{{ index + 1 }}</span>{{ item }}
            </li>
          </ul>
        </el-col>
      </el-row>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import {
  getSteelCategories,
  getRegions,
  getTransportMethods,
  simulateOrder
} from '@/api'

const form = ref({
  categoryId: null,
  quantity: 0,
  regionId: null,
  transportMethodId: null
})

const categories = ref([])
const regions = ref([])
const transportMethods = ref([])
const result = ref(null)
const loading = ref(false)

const loadOptions = async () => {
  try {
    const [catRes, regionRes, transportRes] = await Promise.all([
      getSteelCategories(),
      getRegions(),
      getTransportMethods()
    ])
    categories.value = catRes.data || []
    regions.value = regionRes.data || []
    transportMethods.value = transportRes.data || []
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
}

const handleSimulate = async () => {
  if (!form.value.categoryId || !form.value.quantity || !form.value.regionId || !form.value.transportMethodId) {
    ElMessage.warning('请填写完整的订单信息')
    return
  }

  loading.value = true
  try {
    const res = await simulateOrder(form.value)
    result.value = res.data
    ElMessage.success('模拟计算成功')
  } catch (error) {
    ElMessage.error('模拟计算失败：' + (error.response?.data?.message || error.message))
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadOptions()
})
</script>

<style scoped>
.simulation-container {
  max-width: 1200px;
  margin: 0 auto;
  animation: fadeInUp 0.5s ease-out;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.form-card,
.result-card,
.explanation-card {
  margin-bottom: 20px;
  background: var(--bg-card);
  border-radius: 12px;
  border: 1px solid var(--border-color);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
}

.form-card {
  animation: fadeInUp 0.5s ease-out;
}

.result-card {
  animation: fadeInUp 0.5s ease-out 0.1s both;
}

.explanation-card {
  animation: fadeInUp 0.5s ease-out 0.2s both;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  position: relative;
}

.card-header::after {
  content: '';
  position: absolute;
  bottom: -8px;
  left: 0;
  right: 0;
  height: 3px;
  background: linear-gradient(90deg, var(--color-primary), var(--color-secondary));
  border-radius: 2px;
}

:deep(.el-form-item__label) {
  color: var(--text-primary);
}

:deep(.el-input__wrapper),
:deep(.el-select__wrapper),
:deep(.el-input-number) {
  background: var(--bg-secondary) !important;
  border-radius: 8px;
  box-shadow: 0 0 0 1px var(--border-color) inset;
  transition: all 0.3s ease;
}

:deep(.el-input__wrapper:hover),
:deep(.el-select__wrapper:hover),
:deep(.el-input-number:hover) {
  box-shadow: 0 0 0 1px var(--color-primary) inset;
}

:deep(.el-input__wrapper.is-focus),
:deep(.el-select__wrapper.is-focus),
:deep(.el-input-number.is-focus) {
  box-shadow: 0 0 0 1px var(--color-primary) inset, 0 0 8px rgba(233, 69, 96, 0.3);
}

:deep(.el-input__inner),
:deep(.el-select__inner) {
  color: var(--text-primary);
}

.result-section {
  background: var(--bg-secondary);
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 16px;
}

.result-section:last-child {
  margin-bottom: 0;
}

:deep(.el-descriptions__header) {
  margin-bottom: 12px;
}

:deep(.el-descriptions__title) {
  color: var(--text-primary);
  font-weight: 600;
}

:deep(.el-descriptions-item__label) {
  color: var(--text-secondary);
}

:deep(.el-descriptions-item__content) {
  color: var(--text-primary);
}

.highlight-value {
  color: var(--color-success) !important;
  font-weight: 600;
  font-size: 16px;
  background: rgba(63, 185, 80, 0.15);
  border-color: var(--color-success);
}

.submit-btn {
  background: linear-gradient(135deg, var(--color-primary), #ff6b6b);
  border: none;
  border-radius: 8px;
  padding: 12px 32px;
  font-weight: 600;
  transition: all 0.3s ease;
}

.submit-btn:hover {
  box-shadow: 0 0 20px rgba(233, 69, 96, 0.5);
  transform: translateY(-2px);
}

h4 {
  margin-top: 0;
  margin-bottom: 15px;
  color: var(--text-primary);
}

ul {
  list-style-type: none;
  padding-left: 0;
}

li {
  line-height: 2;
  color: var(--text-secondary);
  display: flex;
  align-items: flex-start;
  margin-bottom: 8px;
}

.rule-number {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 22px;
  height: 22px;
  background: var(--color-primary);
  color: #fff;
  border-radius: 50%;
  font-size: 12px;
  font-weight: 600;
  margin-right: 10px;
  flex-shrink: 0;
}
</style>
