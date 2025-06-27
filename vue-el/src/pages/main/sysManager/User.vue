<script setup>

import userService from "@/service/impl/UserService.js"
import moduleJson from "@/components/page/moduleJson"
import dataJson from "@/components/page/dataJson"
import {onMounted} from "vue";
import {log} from "@/util/Log.js";
import UserPasswordModel from "@/model/UserPasswordModel.js"
import UserModel from "@/model/UserModel.js"
import Dialog from "@/components/dialog/Dialog.vue";
import dialogJson from "@/components/dialog/dialogJson.js";
import AuthorityBtn from "@/components/AuthorityBtn.vue";
import {message} from "@/service/index.js";

const t = inject("$t")
const data = dataJson()
const module = moduleJson()
const user = ref(new UserModel())
const roles = ref(null)
const passwordDialog = dialogJson()


onMounted(() => {
    module.value.init(userService.url.edit, userService.url.edit,
        userService.url.del, null, null)
    module.value.operations.width = "300px"
    init()
})

const init = () => {
    userService.find(data.value.source()).then(res => {
        let obj = {};
        Object.assign(obj,res)
        obj.data = res.data.page
        roles.value = res.data.roles
        data.value.init(obj)
    }).catch(e => {
        log.info(e)
    })
}

const editOpen = (data, index, type) => {
    let fun = {
        0: () => user.value = new UserModel(),
        1: () => Object.assign(user.value, data)
    }
    fun[type]()
    module.value.dialog.load = false
}

const editConfirm = (type) => {
    const d = Object.assign({},user.value)
    delete d.rules
    userService.edit(d).then(res => {
        message.success(t("btn.success"))
        data.value.load = true
        init()
        module.value.dialog.show = false
    })
}

const updatePassword = (row) => {
    passwordDialog.value.data = new UserPasswordModel()
    passwordDialog.value.data.id = row.id
    userService.updatePassword(passwordDialog.value.data).then(res => {
        message.success(t("btn.success"))
        passwordDialog.show = false
        data.value.load = true
        init()
    })
}

const del = (row) => {
    userService.del(row).then(res => {
        message.success(t("btn.success"))
        data.value.load = true
        init()
    })
}


</script>
<template>
    <Page
        :data="data"
        :module="module"
        @edit-open="editOpen"
        @edit-confirm="editConfirm"
        @del-confirm="del"
        @refresh="init"
        @pageSizeChange="(size) => data.pageSizeChange(size,init)"
        @pageCurrentChange="(current) =>data.pageCurrentChange(current,init)"
        @onShow="init"
    >
        <!-- 定义表格中的列有哪些 -->
        <template #table-column>
            <el-table-column prop="nickName" :label="$t('user.name')"/>
            <el-table-column prop="roleName" :label="$t('user.roleName')"/>
            <el-table-column prop="account" :label="$t('user.account')"/>
            <el-table-column prop="email" :label="$t('user.email')"/>
            <el-table-column prop="enableTag" :label="$t('user.enable')">
                <template #default="scope">
                    {{ scope.row.enableTag ? $t('btn.enable') : $t('btn.disable') }}
                </template>
            </el-table-column>
        </template>
        <!-- 当表格中的操作按钮没有你需要的时候可以额外再table-event中扩展 -->
        <template #after-table-event="row">
            <AuthorityBtn :path="userService.url.updatePassword" >
                <el-popconfirm
                    class="box-item"
                    title="确认要初始化密码吗？"
                    placement="top"
                    @confirm="updatePassword(row.data)"
                >
                    <template #reference>
                        <el-button type="primary">{{$t("user.updatePassword")}}</el-button>
                    </template>
                </el-popconfirm>
            </AuthorityBtn>
        </template>
        <!-- 定义详情、添加、编辑弹出层中的字段和数据 -->
        <template #table-dialog>
            <el-form :rules="user.rules" :model="user" :label-width="100" :label-position="'left'" style="width: 100%;padding: 5px">
                <el-form-item :label="$t('user.name')" prop="nickName">
                    <el-input v-model="user.nickName" autocomplete="off" clearable/>
                </el-form-item>
                <el-form-item :label="$t('user.email')" prop="email">
                    <el-input v-model="user.email" autocomplete="off" clearable/>
                </el-form-item>
                <el-form-item v-if="!user.id" :label="$t('user.account')" prop="account">
                    <el-input v-model="user.account" autocomplete="off" clearable/>
                </el-form-item>
                <el-form-item :label="$t('user.role')" prop="roleId">
                    <el-select
                        v-model="user.roleId" placeholder=""
                    >
                        <el-option
                            v-for="item in roles"
                            :key="item.id"
                            :label="item.roleName"
                            :value="item.id"
                        />
                    </el-select>
                </el-form-item>
                <el-form-item :label="$t('user.enable')" prop="enableTag">
                    <el-switch
                        v-model="user.enableTag"
                        size="small"
                        active-text="启用"
                        inactive-text="停用"
                        :active-value="true"
                        :inactive-value="false"
                    />
                </el-form-item>
            </el-form>
        </template>
        <!-- 搜索 -->
        <template #table-search>

        </template>
    </Page>


</template>

<style lang="scss" scoped>

</style>
