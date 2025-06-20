import {createApp} from 'vue'
import App from './App.vue'
import router from './router/index.js'
import store from './store/index.js'
import './style.css'
import i18n from './language/index'
import 'virtual:svg-icons-register';
import components from '@/components/index'
import {log} from "@/util/Log.js"
import socket from "@/util/WebSocket.js";
import Bus from "@/util/Bus.js";
import Antd from "ant-design-vue"
import 'ant-design-vue/es/layout/style';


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
app.use(Antd)
app.provide('log',log)
app.provide('socket',socket())
app.provide('$t', i18n.global.t)
app.provide('bus', Bus)
app.use(components)

app.mount('#app')
