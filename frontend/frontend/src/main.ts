import './assets/main.css'

import { createApp } from 'vue'
import App from './App.vue'
import router from './router/index.js'

createApp(App)
    .use(router)  // <-- this is crucial
    .mount('#app');