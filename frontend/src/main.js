import './assets/main.css'

import { createApp } from 'vue'
import App from './App.vue'
import router from './router'

const app = createApp(App)  // create app once
app.use(router)             // register router
app.mount('#app')           // mount last
