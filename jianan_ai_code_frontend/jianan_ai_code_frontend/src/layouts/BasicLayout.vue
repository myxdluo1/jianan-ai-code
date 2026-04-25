<script setup lang="ts">
import GlobalHeader from '@/components/GlobalHeader.vue'
import GlobalFooter from '@/components/GlobalFooter.vue'
</script>

<template>
  <a-layout class="basic-layout">
    <!-- 顶部导航栏 -->
    <GlobalHeader />

    <!-- 中间内容区域 -->
    <a-layout-content class="main-content">
      <div class="content-inner">
        <RouterView />
      </div>
    </a-layout-content>

    <!-- 底部版权信息 -->
    <GlobalFooter />
  </a-layout>
</template>

<style scoped>
.basic-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background: #f0f2f5;
}

.main-content {
  flex: 1;
  padding: 24px;
  background: #f0f2f5;
}

.content-inner {
  max-width: 1280px;
  margin: 0 auto;
  width: 100%;
}

/* 响应式适配 */
@media (max-width: 768px) {
  .main-content {
    padding: 16px 12px;
  }
}
</style>
