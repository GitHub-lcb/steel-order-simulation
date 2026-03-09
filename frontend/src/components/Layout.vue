<template>
  <div class="layout">
    <el-container>
      <el-aside width="220px">
        <div class="logo">
          <span class="logo-text">钢材订单模拟</span>
        </div>
        <el-menu
          :default-active="$route.path"
          router
          class="sidebar-menu"
        >
          <el-menu-item index="/simulation">
            <el-icon><DataAnalysis /></el-icon>
            <span>订单模拟</span>
          </el-menu-item>
          <el-sub-menu index="rule-config">
            <template #title>
              <el-icon><Setting /></el-icon>
              <span>规则配置</span>
            </template>
            <el-menu-item index="/category-manage">品类管理</el-menu-item>
            <el-menu-item index="/region-manage">区域管理</el-menu-item>
            <el-menu-item index="/transport-manage">运输方式</el-menu-item>
            <el-menu-item index="/quantity-rule-manage">数量规则</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-aside>
      <el-container>
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { DataAnalysis, Setting } from '@element-plus/icons-vue'
</script>

<style scoped>
.layout {
  height: 100vh;
}

.el-container {
  height: 100%;
}

.el-aside {
  background: linear-gradient(180deg, var(--bg-secondary) 0%, #0f1318 100%);
  color: var(--text-primary);
  overflow-x: hidden;
  border-right: 1px solid var(--border-color);
  box-shadow: 
    inset 1px 0 0 0 rgba(255, 255, 255, 0.03),
    0 0 20px rgba(0, 0, 0, 0.3);
}

.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  background: linear-gradient(135deg, #1a2332 0%, #0d1117 50%, #1a2332 100%);
  border-bottom: 1px solid var(--border-color);
  position: relative;
  overflow: hidden;
}

.logo::before {
  content: '';
  position: absolute;
  top: 0;
  left: -100%;
  width: 100%;
  height: 100%;
  background: linear-gradient(90deg, transparent, rgba(233, 69, 96, 0.1), transparent);
  transition: left 0.5s ease;
}

.logo:hover::before {
  left: 100%;
}

.logo:hover {
  box-shadow: 
    0 0 20px rgba(233, 69, 96, 0.2),
    inset 0 0 20px rgba(233, 69, 96, 0.05);
}

.logo-text {
  font-size: 18px;
  font-weight: 600;
  background: linear-gradient(135deg, var(--text-primary) 0%, var(--color-primary) 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  text-shadow: 0 0 30px rgba(233, 69, 96, 0.3);
}

.sidebar-menu {
  background-color: transparent !important;
  border-right: none !important;
}

:deep(.el-menu-item) {
  color: var(--text-secondary) !important;
  margin: 4px 8px;
  border-radius: 8px;
  transition: all 0.3s ease;
  position: relative;
  border-left: 3px solid transparent;
}

:deep(.el-menu-item:hover) {
  color: var(--text-primary) !important;
  background-color: rgba(233, 69, 96, 0.1) !important;
  border-left-color: var(--color-primary);
}

:deep(.el-menu-item.is-active) {
  color: #fff !important;
  background: linear-gradient(90deg, var(--color-primary) 0%, rgba(233, 69, 96, 0.7) 100%) !important;
  border-left-color: var(--color-primary);
  box-shadow: 0 0 15px rgba(233, 69, 96, 0.4);
}

:deep(.el-sub-menu__title) {
  color: var(--text-secondary) !important;
  transition: all 0.3s ease;
}

:deep(.el-sub-menu__title:hover) {
  color: var(--text-primary) !important;
  background-color: rgba(233, 69, 96, 0.1) !important;
}

:deep(.el-menu--inline) {
  background-color: transparent !important;
}

.main-content {
  background-color: var(--bg-primary);
  padding: 24px;
  min-height: 100vh;
  box-shadow: inset 0 0 50px rgba(0, 0, 0, 0.2);
}
</style>
