import {createI18n} from 'vue-i18n'
import zh from './zh.js'
import en from './en.js'
import ru from './ru.js'

const i18n = createI18n({
    legacy: false,
    // 默认使用的语言
    locale: 'zh',
    // 如果语言系统没有则回退到指定语言
    fallbackLocale: 'zh',
    messages: {
        zh, en , ru
    }
})


export default i18n