<script setup name="Header">
import en from 'element-plus/dist/locale/en.mjs'
import ru from 'element-plus/dist/locale/ru.js'
import zhCn from 'element-plus/dist/locale/zh-cn.mjs'
import {Sunny, Moon, Expand, Fold} from '@element-plus/icons-vue'
import {useDark, useToggle} from '@vueuse/core'
import screenfull from 'screenfull';
import {baseStore} from "@/store/baseStore.js";
import UserInfo from "@/pages/index/header/comp/UserInfo.vue";

zhCn.name = 'zh'
const t = inject('$t')
const bs = baseStore()
const {menuFoldState, localState, fullscreenState, token} = storeToRefs(bs)
const router = useRouter();
const isDark = useDark()
const toggleDark = useToggle(isDark)
const name = import.meta.env.ENV_PROJECT_NAME
const html = document.getElementsByTagName("html")[0]
const userInfo = ref(null)
const socket = inject('socket')


const fullscreen = () => {
    if (!screenfull.isFullscreen) {
        // 给 html 加样式
        html.classList.add('hide')
        fullscreenState.value = true
        screenfull.request();
    } else {
        html.classList.remove('hide')
        fullscreenState.value = false
        screenfull.exit()
    }
}

window.addEventListener('fullscreenchange', () => {
    if (screenfull.isFullscreen) {
        return
    }
    fullscreenState.value = false
    html.classList.remove('hide')
})

const out = () => {
    token.value = null
    socket.close()
    location.reload()
}

</script>
<template>
    <el-menu
        class="header-el-menu"
        mode="horizontal"
        :ellipsis="false"
    >

        <el-row class="header-row is-active">
            {{ name }}
        </el-row>

        <el-row @click="menuFoldState = !menuFoldState" addable class="header-row is-active">
            <el-icon v-show="menuFoldState" class="header-icon">
                <Expand/>
            </el-icon>
            <el-icon v-show="!menuFoldState" class="header-icon">
                <Fold/>
            </el-icon>
        </el-row>

        <MenuTab />

        <div class="flex-grow"/>

        <el-row class="header-row is-active" @click="fullscreen">
            <el-icon class="header-icon">
                <FullScreen/>
            </el-icon>
        </el-row>

        <el-dropdown :trigger="'click'" class="header-row is-active">
            <svg-icon iconName="language" class="icon-class" />
            <el-icon class="header-icon">
                <Switch/>
            </el-icon>
            <template #dropdown>
                <el-dropdown-menu>
                    <el-dropdown-item @click="localState = zhCn">{{ $t('header.language.zh') }}</el-dropdown-item>
                    <el-dropdown-item @click="localState = en">{{ $t('header.language.en') }}</el-dropdown-item>
                    <el-dropdown-item @click="localState = ru">{{ $t('header.language.ru') }}</el-dropdown-item>
                </el-dropdown-menu>
            </template>
        </el-dropdown>

        <el-row class="header-row is-active">
            <el-switch
                index="3"
                v-model="isDark"
                inline-prompt
                :active-icon="Moon"
                :inactive-icon="Sunny"
                @change="toggleDark"
                style="--el-switch-on-color: #4C4D4F; --el-switch-off-color: #dcdfe6"
            />
        </el-row>

        <el-dropdown :trigger="'click'" class="header-row is-active">
      <span class="header-row-span">
        <el-icon class="header-icon"><UserFilled/></el-icon>
        <el-icon class="el-icon--right">
          <arrow-down/>
        </el-icon>
      </span>
            <template #dropdown>
                <el-dropdown-menu>
                    <el-dropdown-item @click="userInfo.show()">{{ $t('header.user.info') }}</el-dropdown-item>
                    <el-dropdown-item @click="out" divided>{{ $t('header.user.out') }}</el-dropdown-item>
                </el-dropdown-menu>
            </template>
        </el-dropdown>

    </el-menu>

    <UserInfo ref="userInfo" />

</template>

<style lang="scss" scoped>
.flex-grow {
    flex-grow: 1;
}

.header-el-menu {
    height: 59px;
    padding-right: 2%;
    user-select: none;
}

.header-row {
    padding-left: 20px;
    padding-right: 20px;
    cursor: pointer;
    height: 100%;
    align-items: center;
    white-space: nowrap;
    user-select: none;
}

.header-icon {
    font-size: 20px;
}

.el-icon--right {
    font-size: 1.1em;
    top: -1px;
}
</style>
