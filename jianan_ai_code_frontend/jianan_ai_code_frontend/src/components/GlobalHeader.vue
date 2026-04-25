<script setup lang="ts">
import { RouterLink, useRouter } from 'vue-router'
import { h, ref } from 'vue'
import type { ItemType } from 'ant-design-vue'

const router = useRouter()

// 菜单项配置
const menuItems: ItemType[] = [
  {
    key: '/',
    label: h(RouterLink, { to: '/' }, () => '首页'),
  },
  {
    key: '/about',
    label: h(RouterLink, { to: '/about' }, () => '关于'),
  },
]

// 当前选中的菜单项
const selectedKeys = ref<string[]>([router.currentRoute.value.path])

// 路由变化时同步菜单选中状态
router.afterEach((to) => {
  selectedKeys.value = [to.path]
})
</script>

<template>
  <a-layout-header class="global-header">
    <div class="header-inner">
      <!-- 左侧：Logo + 站点标题 -->
      <div class="logo-area">
        <img src="@/assets/logo.svg" alt="logo" class="logo-img" />
        <span class="site-title">编程导航 AI 平台</span>
      </div>

      <!-- 中间：导航菜单 -->
      <a-menu
        v-model:selectedKeys="selectedKeys"
        mode="horizontal"
        :items="menuItems"
        class="nav-menu"
      />

      <!-- 右侧：用户区域 -->
      <div class="user-area">
        <a-button type="primary" shape="round">登录</a-button>
      </div>
    </div>
  </a-layout-header>
</template>

<style scoped>
.global-header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  padding: 0;
  position: sticky;
  top: 0;
  z-index: 100;
  width: 100%;
}

.header-inner {
  max-width: 1280px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  height: 64px;
  padding: 0 24px;
  gap: 16px;
}

.logo-area {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-shrink: 0;
  cursor: pointer;
  text-decoration: none;
}

.logo-img {
  width: 36px;
  height: 36px;
  object-fit: contain;
}

.site-title {
  font-size: 18px;
  font-weight: 700;
  color: #1a1a2e;
  white-space: nowrap;
  letter-spacing: 0.5px;
}

.nav-menu {
  flex: 1;
  border-bottom: none !important;
  line-height: 64px;
  min-width: 0;
}

.user-area {
  flex-shrink: 0;
  display: flex;
  align-items: center;
  gap: 12px;
}
</style>
