import {createApp} from 'vue'
import App from './App.vue'
import router from './router/index.js'
import store from './store/index.js'
import './style.css'
import i18n from './language/index'
import {ElMessage} from 'element-plus'
import 'element-plus/dist/index.css'
import 'virtual:svg-icons-register';
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import components from '@/components/index'
import {log} from "@/util/Log.js"
import socket from "@/util/WebSocket.js";
import Bus from "@/util/Bus.js";

// 全局异常
const errorHandler = (err, vm, info) => {
    // 在这里可以添加额外的日志记录、通知或错误报告
    log.error(`Error: ${err.toString()} \nInfo: ${info}`);
};

const app = createApp(App)
app.config.errorHandler = errorHandler;
app.use(router)
app.use(store)
app.use(i18n)
app.provide('log',log)
app.provide('socket',socket())
app.provide('$t', i18n.global.t)
app.provide('message', ElMessage)
app.provide('bus', Bus)
app.use(components)
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}

app.mount('#app')
