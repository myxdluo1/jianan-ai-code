<script setup lang="ts"></script>

<template>
  <a-layout-footer class="global-footer">
    <p class="footer-text">
      编程导航原创项目 by
      <a href="https://www.codefather.cn" target="_blank" rel="noopener noreferrer">程序员鱼皮</a>
    </p>
  </a-layout-footer>
</template>

<style scoped>
.global-footer {
  text-align: center;
  background: #f7f8fa;
  border-top: 1px solid #eaedf1;
  padding: 16px 24px;
  color: #888;
  font-size: 14px;
  flex-shrink: 0;
}

.footer-text {
  margin: 0;
  line-height: 1.6;
}

.footer-text a {
  color: #1677ff;
  text-decoration: none;
  font-weight: 500;
  transition: color 0.2s;
}

.footer-text a:hover {
  color: #4096ff;
  text-decoration: underline;
}
</style>
