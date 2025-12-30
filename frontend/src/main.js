import './assets/main.css'

import apiClient from "@/services/api.js"
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import { auth } from './stores/auth'


async function bootstrap() {
  try {
    const res = await fetch('/api/me', { credentials: 'include' })
    auth.user = res.ok ? await res.json() : null
    const token = localStorage.getItem('user-token')
    if (token) {
        apiClient.defaults.headers.common['Authorization'] = 'Bearer ' + token
    }
  } catch (e) {
    auth.user = null
  } finally {
    auth.loaded = true
    createApp(App).use(router).mount('#app')
  }
}

bootstrap()
