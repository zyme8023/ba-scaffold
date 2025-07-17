<script setup>

import Page from "@/components/page/Page.vue";
import moduleJson from "@/components/page/moduleJson.js";
import {onMounted} from "vue";
import SettingService from "@/service/impl/SettingService.js";
import dataJson from "@/components/page/dataJson.js";

const module = moduleJson()
const data = dataJson()
const form = ref({
    user: {
        accountLength: null,
        passwordLength: null,
        passwordInit: null,
        forcedModification: false,
        errorCount: null,
        passwordLever: [],
        passwordExpired: null,
        tokenExpired: null,
        closedTime: null,
    }
})

const init = () => {
    SettingService.find().then(res => {
        form.value = res.data
    }).catch(e => {

    })
}
const onSave = () => {
    SettingService.update(form.value).then(res => {
        init()
    }).catch(e => {

    })
}

onMounted(() => {
    module.value.layout = {
        tableLeft: false,
        width: "0px",
        page: false,
        table: false,
        refresh: false
    }
    module.value.search.show = false
    init()
})

</script>

<template>
    <Page
        :data="data"
        :module="module"
        @on-show="init"
    >
        <template #operate-before>
            <el-button type="primary" @click="onSave">保存</el-button>
        </template>
        <template #table>
            <el-tabs type="border-card" style="height: 100vh">
                <el-form label-position="top">
                    <el-tab-pane label="用户安全设置">
                        <el-row style="width: 100%;">
                            <!-- 左边 -->
                            <el-col :span="11">
                                <el-form-item label="账号长度">
                                    <el-input v-model="form.user.accountLength"/>
                                </el-form-item>
                                <el-form-item label="密码复杂度">
                                    <el-checkbox-group v-model="form.user.passwordLever">
                                        <el-checkbox :value="0" name="up">
                                            包含大写
                                        </el-checkbox>
                                        <el-checkbox :value="1" name="low">
                                            包含小写
                                        </el-checkbox>
                                        <el-checkbox :value="2" name="x">
                                            包含特殊字符
                                        </el-checkbox>
                                    </el-checkbox-group>
                                </el-form-item>
                                <el-form-item label="密码过期时间 (天)">
                                    <el-input v-model="form.user.passwordExpired"/>
                                </el-form-item>
                                <el-form-item label="初始化密码登陆后要求修改">
                                    <el-switch v-model="form.user.forcedModification" :active-value="true" :inactive-value="false" class="ml-2" />
                                </el-form-item>
                                <el-form-item label="错误封禁时间 (分钟)">
                                    <el-input v-model="form.user.closedTime"/>
                                </el-form-item>
                            </el-col>
                            <el-col :span="1"></el-col>
                            <!-- 右边 -->
                            <el-col :span="12">
                                <el-form-item label="密码长度">
                                    <el-input v-model="form.user.passwordLength"/>
                                </el-form-item>
                                <el-form-item label="初始密码">
                                    <el-input v-model="form.user.passwordInit"/>
                                </el-form-item>

                                <el-form-item label="会话持续时间 (天)">
                                    <el-input v-model="form.user.tokenExpired"/>
                                </el-form-item>
                                <el-form-item label="连续错误次数">
                                    <el-input v-model="form.user.errorCount"/>
                                </el-form-item>
                            </el-col>
                        </el-row>
                    </el-tab-pane>
                    <el-tab-pane label="应用安全设置">

                    </el-tab-pane>
                </el-form>
            </el-tabs>
        </template>
    </Page>

</template>

<style scoped lang="scss">

</style>