# 插件
https://github.com/unjs/unplugin 更多的插件支持

### unplugin-vue-components
官网地址 https://github.com/antfu/unplugin-vue-components
```
yarn add unplugin-vue-components -D
```
在 vite.config.js 中引入，配置如下后我们就可以引入自定义的组件直接到我们的文件中
```
// 按需加载自定义组件
import Components from 'unplugin-vue-components/vite' 
plugins: [
    ...,
    Components
]
```
unplugin-vue-components 还提供了解析器，如ElementPlus等，只需要添加到这个组件中，可以不在main中use就可以是用
```
// 按需加载自定义组件
import Components from 'unplugin-vue-components/vite' 
import {
    ElementPlusResolver
} from 'unplugin-vue-components/resolvers'
plugins: [
    ...,
    Components({
        resolvers: [ElementPlusResolver()]
    })
]
```

### unplugin-auto-import
官网地址 https://github.com/antfu/unplugin-auto-import
包括我们总是要引入 ref等，也可以帮我们按需引入
```
1. yarn add unplugin-auto-import -D
2. 在vite.config.js中配置
import AutoImport from 'unplugin-auto-import/vite'

plugins:[
    AutoInport({
        'vue','vue-router','pinia'
    })
] 
3. 实际运用
之前
import {ref} from 'vue'
let a = ref(0)
现在
let a = ref(0)
```

### vite-auto-import-resolvers
unplugin-auto-import 的 vite resolvers，主要处理 vite 项目本身的 api 按需自动引入
官网地址 https://github.com/dishait/vite-auto-import-resolvers
```
依赖于 unplugin-auto-import
yarn add vite-auto-import-resolvers
```

### vite-plugin-pages
当路由特别多的时候，管理路由是一件很麻烦的事情，可以使用文件路由系统来解决
官网地址 https://github.com/hannoeru/vite-plugin-pages
```
yarn add vite-plugin-pages
```
单个人建议还是不要使用该插件，统一的管理还是比较方便的，当路由比较多
我们可以封装如 userRouter，sysRouter等文件来维护

### unplugin-icons
```
yarn add  unplugin-icons -D

// vite.config.js
import Icons from 'unplugin-icons/vite'
export default defineConfig({
  plugins: [
    Icons({ compiler: 'vue3' }),
  ],
})
```
### screenfull全屏
地址 https://www.npmjs.com/package/screenfull
```
yarn add screenfull
```

### vue-i18n
地址：https://vue-i18n.intlify.dev/guide/installation.html
```shell
yarn add vue-i18n@9
```

```js
import { createApp } from 'vue'
import { createI18n } from 'vue-i18n'

const i18n = createI18n({
  // something vue-i18n options here ...
})

const app = createApp({
  // something vue options here ...
})

app.use(i18n)
app.mount('#app')
```

### socket管理
地址：https://www.npmjs.com/package/ws


### dayjs 
是一个轻量的处理时间和日期的 JavaScript 库
地址：https://github.com/iamkun/dayjs/blob/HEAD/docs/zh-cn/README.zh-CN.md

### lodash
Lodash 是一个一致性、模块化、高性能的 JavaScript 实用工具库。提供了对数组、集合、函数、对象、字符串和日期等多种数据的操作方法，
对于数据处理来说是一个非常强大的工具。
https://www.lodashjs.com/

### svg-pan-zoom
svg 学习地址 https://www.runoob.com/svg/svg-line.html

以下是支持 HTML 中 SVG 的简单平移/缩放解决方案。它添加了鼠标滚动、双击和平移的事件监听器
地址：https://github.com/bumbu/svg-pan-zoom#readme

### 牛逼的markdown
适合文本编辑 预览 查看
https://code-farmer-i.github.io/vue-markdown-editor/zh/senior/image-size.html

### fabric
canvas 作图很牛，可以框选，加文字，导出图片等，适合作图工具
```js
// 建议版本 太高版本不好把控
"fabric": "^5.3.0"
```

### vue3-markdown-it
适合显示ai回复的文本带markdown内容

main
```js
import Markdown from 'vue3-markdown-it';
import 'highlight.js/styles/monokai.css';

app.component('Markdown',Markdown);
```
使用
```vue
<Markdown class="gpt-main-content-source" :source="content.content" />
```