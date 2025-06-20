# pinia

### 安装
```
yarn add pinia
# or with npm
npm install pinia
```
建立 store/index.js
```
import { createPinia } from 'pinia'
const store = createPinia()
export default store
```
main.js 使用
```
import store from './store'
app.use(store)
```

建立 store/user.js
```
import { defineStore } from 'pinia'

export const useStore = defineStore('user', {
  state: () => {
    return {
      counter: 0,
    }
  },
  getters:{},
  actions:{}
})
```
使用
```
<script setup>
import { useStore } from '../store/user.js'
const store = useStore();
</script>
```

### State
Pinia定义state数据
```
import { defineStore } from 'pinia'

export const useStore = defineStore('user', {
  state: () => {
    return {
      counter: 0,
      name: 'Eduardo',
      isAdmin: true,
    }
  },
  getters:{},
  actions:{}
})
```
组件使用pinia的state数据
```
<template>
	<div>
		<h1>A组件</h1>
		{{ name }}
	</div>
</template>

<script setup>
import { useStore } from '../store/user.js'
const store = useStore();
let { name } = store;
</script>
```
组件修改pinia的state数据
> 本身pinia可以直接修改state数据，无需像vuex一样通过mutations才可以修改，但是上面写的let { name } = store;这种解构是不可以的，所以要换解构的方式。
```
<template>
	<div>
		<h1>A组件</h1>
		{{ name }}
		<button @click='btn'>按钮</button>
	</div>
</template>
<script setup>
import { storeToRefs } from 'pinia'
import { useStore } from '../store'
const store = useStore();
let { name }  = storeToRefs(store);
const btn = ()=>{
	name.value = '123';
}
</script>
```
如果state数据需要批量更新
```
import { defineStore } from 'pinia'

export const useStore = defineStore('user', {
  state: () => {
    return {
      counter: 0,
      name: 'Eduardo',
      arr:['a','b','c']
    }
  },
  getters:{},
  actions:{}
})
```
组件代码
```
<template>
	<div>
		<h1>A组件</h1>
		{{ name }}
		{{ counter }}
		{{ arr }}
		<button @click='btn'>按钮</button>
	</div>
</template>
<script setup>
import { storeToRefs } from 'pinia'
import { useStore } from '../store'
const store = useStore();
let { name,counter,arr }  = storeToRefs(store);
const btn = ()=>{
	//批量更新
	store.$patch(state=>{
		state.counter++;
		state.arr.push(4);
		state.name = '456';
	})
}
</script>
```
使用$patch进行批量更新

### actions
actions就比较简单了，写入方法，比如我们可以让state中的某一个值+=，而且传入参数
```
import { defineStore } from 'pinia'

export const useStore = defineStore('user', {
  state: () => {
    return {
      counter: 0
    }
  },
  getters:{},
  actions:{
  	changeCounter( val ){
  		this.counter += val;
  	}
  }
})
<template>
	<div>
		<h1>A组件</h1>
		{{ counter }}
		<button @click='add'>加10</button>
	</div>
</template>
<script setup>
import { storeToRefs } from 'pinia'
import { useStore } from '../store/user.js'
const store = useStore();
let { counter }  = storeToRefs(store);
const add = ()=>{
	store.changeCounter(10);
}
</script>
```
### getters
getters和vuex的getters几乎类似，也是有缓存的机制
```
import { defineStore } from 'pinia'

export const useStore = defineStore('user', {
  state: () => {
    return {
      counter: 0,
    }
  },
  getters:{
  	counterPar(  ){
  		console.log(111);
  		return this.counter + 100;
  	}
  },
  actions:{}
})
<template>
	<div>
		{{ counterPar }}
		{{ counterPar }}
		{{ counterPar }}
		<h1>A组件</h1>
		{{ counter }}
	</div>
</template>
<script setup>
import { storeToRefs } from 'pinia'
import { useStore } from '../store/user.js'
const store = useStore();
let { counter, counterPar }  = storeToRefs(store);
</script>
```

### 分模块
Pinia不需要像Vuex一样使用modules分模块，Pinia可在store目录中直接定义对应模块就可以了
```
store/user.js
store/shop.js
```

### pinia 持久化存储
```
yarn add pinia-plugin-persist
```
修改 store/index.js
```
import { createPinia } from 'pinia'
import piniaPluginPersist from 'pinia-plugin-persist'

const store = createPinia()
store.use(piniaPluginPersist)

export default store
```
使用案列
```
import { defineStore } from 'pinia'

export const useUserStore = defineStore({
  id: 'user',

  state: () => {
    return {
      name: '张三'
    }
  },
  // 开启数据缓存
  persist: {
    enabled: true
  }
})
```
自定义 key，数据默认存在 sessionStorage 里，并且会以 store 的 id 作为 key。
```
persist: {
  enabled: true,
  strategies: [
    {
      key: 'my_user',
      storage: localStorage,
    }
  ]
}
```
持久化局部 state,默认所有 state 都会进行缓存，你能够通过 paths 指定要长久化的字段，其余的则不会进行长久化。
```
state: () => {
  return {
    name: '张三',
    age: 18,
    gender: '男'
  }  
},

persist: {
  enabled: true,
  strategies: [
    {
      storage: localStorage,
      paths: ['name', 'age']
    }
  ]
}
```
### 使用中的问题
1. 再别的js中使用提示
```
getActivePinia was called with no active Pinia. Did you forget to install pinia?~
const pinia = createPinia()
app.use(pinia)
This will fail in production.
```
原因 pinia 的缓存只能在vue组件中使用，如果在js使用，他会是单独的其他一个组件，不会是一个实力
   
2. 发现没有持久化，这种原因就是你在某个 js 中单独使用了 createPinia() 又创建了一个实例