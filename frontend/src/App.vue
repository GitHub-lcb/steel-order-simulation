<template>
  <div id="app">
    <header class="app-header">
      <h1 class="app-title">钢材订单交付规则模拟系统</h1>
      <p class="app-subtitle">STEEL ORDER DELIVERY SIMULATION</p>
    </header>

    <div class="tabs">
      <button 
        class="tab-btn" 
        :class="{ active: activeTab === 'config' }"
        @click="activeTab = 'config'"
      >
        规则配置
      </button>
      <button 
        class="tab-btn" 
        :class="{ active: activeTab === 'simulation' }"
        @click="activeTab = 'simulation'"
      >
        订单模拟
      </button>
    </div>

    <div v-if="activeTab === 'config'" class="content-panel">
      <div class="config-grid">
        <div class="config-card">
          <h3 class="config-card-title">钢材品类配置</h3>
          <table class="data-table">
            <thead>
              <tr>
                <th>品类名称</th>
                <th>生产周期调整(天)</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="cat in categories" :key="cat.id">
                <td>{{ cat.name }}</td>
                <td>{{ cat.productionCycleAdjust >= 0 ? '+' : '' }}{{ cat.productionCycleAdjust }}</td>
                <td class="actions">
                  <button class="btn btn-sm btn-danger" @click="deleteCategory(cat.id)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <button class="btn btn-primary add-btn" @click="showCategoryModal = true">+ 添加品类</button>
        </div>

        <div class="config-card">
          <h3 class="config-card-title">区域配置</h3>
          <table class="data-table">
            <thead>
              <tr>
                <th>区域名称</th>
                <th>附加费用(元/吨)</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="region in regions" :key="region.id">
                <td>{{ region.name }}</td>
                <td>+{{ region.extraCost }}</td>
                <td class="actions">
                  <button class="btn btn-sm btn-danger" @click="deleteRegion(region.id)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <button class="btn btn-primary add-btn" @click="showRegionModal = true">+ 添加区域</button>
        </div>

        <div class="config-card">
          <h3 class="config-card-title">运输方式配置</h3>
          <table class="data-table">
            <thead>
              <tr>
                <th>运输方式</th>
                <th>基础时间(天)</th>
                <th>基础费用(元/吨)</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="transport in transports" :key="transport.id">
                <td>{{ transport.name }}</td>
                <td>{{ transport.baseDays }}</td>
                <td>{{ transport.baseCost }}</td>
                <td class="actions">
                  <button class="btn btn-sm btn-danger" @click="deleteTransport(transport.id)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <button class="btn btn-primary add-btn" @click="showTransportModal = true">+ 添加运输方式</button>
        </div>

        <div class="config-card">
          <h3 class="config-card-title">数量规则配置</h3>
          <table class="data-table">
            <thead>
              <tr>
                <th>数量条件(吨)</th>
                <th>生产周期调整(天)</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="rule in quantityRules" :key="rule.id">
                <td>≥ {{ rule.minQuantity }}</td>
                <td>+{{ rule.productionDaysAdjust }}</td>
                <td class="actions">
                  <button class="btn btn-sm btn-danger" @click="deleteQuantityRule(rule.id)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <button class="btn btn-primary add-btn" @click="showQuantityRuleModal = true">+ 添加数量规则</button>
        </div>
      </div>
    </div>

    <div v-if="activeTab === 'simulation'" class="content-panel">
      <h3 class="section-title">订单模拟</h3>
      <form class="simulation-form" @submit.prevent="runSimulation">
        <div class="form-group">
          <label class="form-label">钢材品类</label>
          <select class="form-select" v-model="simulationForm.categoryId" required>
            <option value="">请选择品类</option>
            <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
          </select>
        </div>
        <div class="form-group">
          <label class="form-label">订单数量(吨)</label>
          <input type="number" class="form-input" v-model="simulationForm.quantity" min="1" placeholder="请输入订单数量" required />
        </div>
        <div class="form-group">
          <label class="form-label">客户区域</label>
          <select class="form-select" v-model="simulationForm.regionId" required>
            <option value="">请选择区域</option>
            <option v-for="region in regions" :key="region.id" :value="region.id">{{ region.name }}</option>
          </select>
        </div>
        <div class="form-group">
          <label class="form-label">运输方式</label>
          <select class="form-select" v-model="simulationForm.transportId" required>
            <option value="">请选择运输方式</option>
            <option v-for="transport in transports" :key="transport.id" :value="transport.id">{{ transport.name }}</option>
          </select>
        </div>
        <div class="form-group full-width">
          <button type="submit" class="btn btn-primary" style="width: 100%; padding: 1rem;">开始模拟计算</button>
        </div>
      </form>

      <div v-if="simulationResult" class="result-card">
        <div class="result-grid">
          <div class="result-item">
            <div class="result-label">生产周期</div>
            <div class="result-value">{{ simulationResult.productionDays }} 天</div>
          </div>
          <div class="result-item">
            <div class="result-label">运输时间</div>
            <div class="result-value">{{ simulationResult.transportDays }} 天</div>
          </div>
          <div class="result-item">
            <div class="result-label">总交付时间</div>
            <div class="result-value large">{{ simulationResult.totalDeliveryDays }} 天</div>
          </div>
          <div class="result-item">
            <div class="result-label">单吨运费</div>
            <div class="result-value">{{ simulationResult.perTonCost }} 元/吨</div>
          </div>
          <div class="result-item">
            <div class="result-label">总运输费用</div>
            <div class="result-value large">{{ simulationResult.totalCost }} 元</div>
          </div>
        </div>
        <div class="explanation">
          <h4 class="explanation-title">规则命中说明</h4>
          <pre class="explanation-content">{{ simulationResult.ruleExplanation }}</pre>
        </div>
      </div>
    </div>

    <div v-if="showCategoryModal" class="modal-overlay" @click.self="showCategoryModal = false">
      <div class="modal">
        <div class="modal-header">
          <h3 class="modal-title">添加钢材品类</h3>
          <button class="modal-close" @click="showCategoryModal = false">&times;</button>
        </div>
        <form @submit.prevent="addCategory">
          <div class="form-group">
            <label class="form-label">品类名称</label>
            <input type="text" class="form-input" v-model="categoryForm.name" placeholder="例如：螺纹钢" required />
          </div>
          <div class="form-group">
            <label class="form-label">生产周期调整(天)</label>
            <input type="number" class="form-input" v-model="categoryForm.productionCycleAdjust" placeholder="0" />
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" @click="showCategoryModal = false">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>

    <div v-if="showRegionModal" class="modal-overlay" @click.self="showRegionModal = false">
      <div class="modal">
        <div class="modal-header">
          <h3 class="modal-title">添加区域</h3>
          <button class="modal-close" @click="showRegionModal = false">&times;</button>
        </div>
        <form @submit.prevent="addRegion">
          <div class="form-group">
            <label class="form-label">区域名称</label>
            <input type="text" class="form-input" v-model="regionForm.name" placeholder="例如：华东" required />
          </div>
          <div class="form-group">
            <label class="form-label">运输附加费用(元/吨)</label>
            <input type="number" class="form-input" v-model="regionForm.extraCost" placeholder="0" step="0.01" />
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" @click="showRegionModal = false">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>

    <div v-if="showTransportModal" class="modal-overlay" @click.self="showTransportModal = false">
      <div class="modal">
        <div class="modal-header">
          <h3 class="modal-title">添加运输方式</h3>
          <button class="modal-close" @click="showTransportModal = false">&times;</button>
        </div>
        <form @submit.prevent="addTransport">
          <div class="form-group">
            <label class="form-label">运输方式名称</label>
            <input type="text" class="form-input" v-model="transportForm.name" placeholder="例如：公路" required />
          </div>
          <div class="form-group">
            <label class="form-label">基础运输时间(天)</label>
            <input type="number" class="form-input" v-model="transportForm.baseDays" placeholder="0" />
          </div>
          <div class="form-group">
            <label class="form-label">基础费用(元/吨)</label>
            <input type="number" class="form-input" v-model="transportForm.baseCost" placeholder="0" step="0.01" />
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" @click="showTransportModal = false">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>

    <div v-if="showQuantityRuleModal" class="modal-overlay" @click.self="showQuantityRuleModal = false">
      <div class="modal">
        <div class="modal-header">
          <h3 class="modal-title">添加数量规则</h3>
          <button class="modal-close" @click="showQuantityRuleModal = false">&times;</button>
        </div>
        <form @submit.prevent="addQuantityRule">
          <div class="form-group">
            <label class="form-label">最小数量条件(吨)</label>
            <input type="number" class="form-input" v-model="quantityRuleForm.minQuantity" placeholder="例如：300" required />
          </div>
          <div class="form-group">
            <label class="form-label">生产周期调整(天)</label>
            <input type="number" class="form-input" v-model="quantityRuleForm.productionDaysAdjust" placeholder="0" />
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" @click="showQuantityRuleModal = false">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const API_BASE = 'http://localhost:8080/api'

export default {
  name: 'App',
  setup() {
    const activeTab = ref('config')
    const categories = ref([])
    const regions = ref([])
    const transports = ref([])
    const quantityRules = ref([])

    const showCategoryModal = ref(false)
    const showRegionModal = ref(false)
    const showTransportModal = ref(false)
    const showQuantityRuleModal = ref(false)

    const categoryForm = ref({ name: '', productionCycleAdjust: 0 })
    const regionForm = ref({ name: '', extraCost: 0 })
    const transportForm = ref({ name: '', baseDays: 0, baseCost: 0 })
    const quantityRuleForm = ref({ minQuantity: 0, productionDaysAdjust: 0 })

    const simulationForm = ref({
      categoryId: '',
      quantity: null,
      regionId: '',
      transportId: ''
    })
    const simulationResult = ref(null)

    const loadData = async () => {
      try {
        const [catRes, regRes, transRes, ruleRes] = await Promise.all([
          axios.get(`${API_BASE}/categories`),
          axios.get(`${API_BASE}/regions`),
          axios.get(`${API_BASE}/transports`),
          axios.get(`${API_BASE}/quantity-rules`)
        ])
        categories.value = catRes.data
        regions.value = regRes.data
        transports.value = transRes.data
        quantityRules.value = ruleRes.data
      } catch (error) {
        console.error('加载数据失败:', error)
      }
    }

    const addCategory = async () => {
      await axios.post(`${API_BASE}/categories`, categoryForm.value)
      showCategoryModal.value = false
      categoryForm.value = { name: '', productionCycleAdjust: 0 }
      await loadData()
    }

    const deleteCategory = async (id) => {
      await axios.delete(`${API_BASE}/categories/${id}`)
      await loadData()
    }

    const addRegion = async () => {
      await axios.post(`${API_BASE}/regions`, regionForm.value)
      showRegionModal.value = false
      regionForm.value = { name: '', extraCost: 0 }
      await loadData()
    }

    const deleteRegion = async (id) => {
      await axios.delete(`${API_BASE}/regions/${id}`)
      await loadData()
    }

    const addTransport = async () => {
      await axios.post(`${API_BASE}/transports`, transportForm.value)
      showTransportModal.value = false
      transportForm.value = { name: '', baseDays: 0, baseCost: 0 }
      await loadData()
    }

    const deleteTransport = async (id) => {
      await axios.delete(`${API_BASE}/transports/${id}`)
      await loadData()
    }

    const addQuantityRule = async () => {
      await axios.post(`${API_BASE}/quantity-rules`, quantityRuleForm.value)
      showQuantityRuleModal.value = false
      quantityRuleForm.value = { minQuantity: 0, productionDaysAdjust: 0 }
      await loadData()
    }

    const deleteQuantityRule = async (id) => {
      await axios.delete(`${API_BASE}/quantity-rules/${id}`)
      await loadData()
    }

    const runSimulation = async () => {
      try {
        const response = await axios.post(`${API_BASE}/simulation`, {
          categoryId: simulationForm.value.categoryId,
          quantity: simulationForm.value.quantity,
          regionId: simulationForm.value.regionId,
          transportId: simulationForm.value.transportId
        })
        simulationResult.value = response.data
      } catch (error) {
        console.error('模拟计算失败:', error)
        alert('模拟计算失败，请检查输入')
      }
    }

    onMounted(() => {
      loadData()
    })

    return {
      activeTab,
      categories,
      regions,
      transports,
      quantityRules,
      showCategoryModal,
      showRegionModal,
      showTransportModal,
      showQuantityRuleModal,
      categoryForm,
      regionForm,
      transportForm,
      quantityRuleForm,
      simulationForm,
      simulationResult,
      addCategory,
      deleteCategory,
      addRegion,
      deleteRegion,
      addTransport,
      deleteTransport,
      addQuantityRule,
      deleteQuantityRule,
      runSimulation
    }
  }
}
</script>
