<script setup>
import NavBar from "@/components/NavBar.vue";
</script>

<template>
  <div id="app">
    <NavBar />
    <main class="main-content">
      <RouterView />
    </main>
  </div>
</template>

<style>
* {
  box-sizing: border-box;
}

html, body {
  padding-top: 80px;
  height: 100%;
  width: 100%;
  font-family: Arial, sans-serif;
  background-color: #f3ffeb;
}

#app {
  min-height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
}

.main-content {
  flex: 1;
  width: 100%;
}
</style>