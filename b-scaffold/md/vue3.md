# vue3一些变化
官方文档 https://cn.vuejs.org/guide/introduction.html
api文档 https://cn.vuejs.org/api/#onmounted

### watch 和 watchEffect
watchEffect 在进入页面的时候就会执行一次，不需要监听任何属性，在方法里，只要用到哪个对象他就监听哪个对象
watch 需要指定监听对象，当对象发生改变才会执行
watch 和 watchEffect都可以停止监听

### setup 定义 Props
如果你是 <script setup> 则需要在里面先定义
```
defineProps({
    // 定一一个posts属性，值类型为数组
    posts: Array
})
```
如果是 setup() 方法，则setup第一个参数就是 Props

### 子组件获取父组件
需要在父组件中把要暴露的变量名称写到 defineExpose()
```
defineExpose({
    变量名,
    方法名称,
})
```
在子组件获取父组件有两种方式，如下是第一种，在js里获取
```
import {ref,getCurrentInstance} from 'vue'

const currentIns = getCurrentInstance();
// 获取父组件的实例
let parentComponent currentIns.proxy.$parent
console.log(parentComponent.变量名)
```
在 <template> 中获取可以
```
<button @click="$parent.父组件方法名称()">调用父组件方法</button>
```

### 子组件自定义事件
该方式也是子组件调用父组件方法的一种方式
```
1. 在子组件对自定义事件进行声明
const emits = defineEmits(['自定义事件名称']);
 
2. 在子组件里对需要触发的dom使用自定义事件
<button @click="$emit('自定义事件名称')">触发自定义事件</button>
也可以是
<button @click="rest">触发自定义事件</button>
reset = () =>{
    console.log('在调用之前做一些事情')
    emits('自定义事件名称') // $emit('自定义事件名称')
    console.log('在调用之后做一些事情')
}

3. 在使用子组件的地方给子组件添加事件
<Child @自定义事件名称="reset" />
```

### Mixin 混入
分发vue组件中的可服用功能，我们可以把多个相同的核心功能封装到一个.js中 并使用他的方法和属性。
他的属性和发放在不同的组件内使用不会造成共享，都是各自的值。
```
// mixin.js
import {ref} from 'vue'
export default function(){
    let num = ref(1);
    let fav = ref(false);
    let favBtn = () => {
        num.value += 1;
        fav.value = true;
        srtTimeput(() => {
            fav.value = false;
        },2000)
    }
    
    return {
        num,
        fav,
        favBtn
    }
}
```

### Provide 和 Inject 依赖注入
用于多层嵌套组件的值(引用)传递，虽然我们可以通过vuex做值共享，或EventBus等，但这种方式并不会是响应式的，
依赖注入在我改变孙子组件的值的时候，父组件的值也会被修改。 依赖注入中Provide相当于传，Inject相当于接入
```
# 父组件
let num = ref(100);
provide('名字',num);
# 子组件
let Anum = inject('名字')
# 孙子组件
let Bnum = inject('名字')
```

### 使用Element Plus
```
1. yarn add element-plus
2. 在main.js
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
app.use(ElementPlus)
```

### 使用Vue-Router
```
1. yarn add vue-router@4
2. 编写 router/index 文件
3. main.js 使用
import router from './router/index.js'
app.use(router)
```


### 使用Axios
```
1. yarn add axios
2. 封装 axios.js
```




### 相关学习网址
能让你1.5倍的快速学习
* 组合式API学习
```
https://www.bilibili.com/video/BV1Yu411D77T/?spm_id_from=333.337.search-card.all.click&vd_source=6a05de430f42c8cb5383175ef0092c96
https://www.bilibili.com/video/BV1S8411W71C/?spm_id_from=333.337.search-card.all.click&vd_source=6a05de430f42c8cb5383175ef0092c96
```
* teleport 穿梭
```
https://www.bilibili.com/video/BV19u411v73D/?p=4&spm_id_from=pageDriver&vd_source=6a05de430f42c8cb5383175ef0092c96
```
* vue3 整体介绍
```
https://www.bilibili.com/video/BV1jD4y1C752?p=12&vd_source=6a05de430f42c8cb5383175ef0092c96
```

### 自定义SVG
```
yarn add fast-glob
yarn add vite-plugin-svg-icons
```
vite.config.js
```
  import { createSvgIconsPlugin } from 'vite-plugin-svg-icons'

  plugins: [
  	vue(),
    createSvgIconsPlugin({
        iconDirs: [path.resolve(process.cwd(), 'src/assets/icon/svg')], // svg图片要放到这里
        symbolId: '[name]'
    })
  ],
```
创建 icon-component.vue 组件
```
<template>
  <svg :class="'svg-icon ' + ($attrs.iconClass ? $attrs.iconClass : '')" aria-hidden="true">
    <use class="svg-use" :href="'#' + $attrs.iconName" />
  </svg>
</template>
 
<script setup>
 
</script>
 
<style scoped>
  .svg-icon {
    vertical-align: -0.1em;
    /* 因icon大小被设置为和字体大小一致，而span等标签的下边缘会和字体的基线对齐，故需设置一个往下的偏移比例，来纠正视觉上的未对齐效果 */
    /* fill: currentColor; */
    /* 定义元素的颜色，currentColor是一个变量，这个变量的值就表示当前元素的color值，如果当前元素未设置color值，则从父元素继承 */
    overflow: hidden;
    margin : auto auto;
  }
</style>
```
修改 main.js
```
import SvgIcon from './components/icon-component.vue';
import 'virtual:svg-icons-register';

app.component('svg-icon', SvgIcon);
```
使用
```
<svg-icon iconName="store" class="iconClass"></svg-icon>
```