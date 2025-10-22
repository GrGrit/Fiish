import './assets/main.css'

import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import apiClient from "@/services/api.js";

const app = createApp(App)  // create app once
app.use(router)             // register router
app.mount('#app')           // mount last
const token = localStorage.getItem('user-token')
if (token) {
    apiClient.defaults.headers.common['Authorization'] = 'Bearer ' + token
}

