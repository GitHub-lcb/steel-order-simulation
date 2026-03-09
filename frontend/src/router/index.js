import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/components/Layout.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    redirect: '/simulation',
    children: [
      {
        path: '/simulation',
        name: 'OrderSimulation',
        component: () => import('@/views/OrderSimulation.vue')
      },
      {
        path: '/category-manage',
        name: 'CategoryManage',
        component: () => import('@/views/SteelCategoryManage.vue')
      },
      {
        path: '/region-manage',
        name: 'RegionManage',
        component: () => import('@/views/RegionManage.vue')
      },
      {
        path: '/transport-manage',
        name: 'TransportManage',
        component: () => import('@/views/TransportMethodManage.vue')
      },
      {
        path: '/quantity-rule-manage',
        name: 'QuantityRuleManage',
        component: () => import('@/views/QuantityRuleManage.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
